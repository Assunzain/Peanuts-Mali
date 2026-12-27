// SPDX-License-Identifier: MIT
// Isolated GPU BCn compute decoder for Mali (M9B-1)
#if defined(__ANDROID__)
#include "vka.h"
#include "vka_bc_gpu.h"
#include "vka_bc_dec.h"
#include "bcn_spv/s3tc_spv.h"
#include "bcn_spv/rgtc_spv.h"
#include "bcn_spv/bc6_spv.h"
#include "bcn_spv/bc7_spv.h"

#include <pthread.h>
#include <string.h>

enum { BC_PIPE_S3TC = 0, BC_PIPE_RGTC = 1, BC_PIPE_BC6 = 2, BC_PIPE_BC7 = 3, BC_PIPE_N = 4 };

typedef struct {
    int32_t format;
    int32_t width;
    int32_t height;
    int32_t depth;
    int32_t offset;
    int32_t bufferRowLength;
    int32_t bufferImageHeight;
    int32_t offsetX;
    int32_t offsetY;
} bc_gpu_pc_t;

static pthread_mutex_t g_bc_gpu_mu = PTHREAD_MUTEX_INITIALIZER;
static int g_bc_gpu_inited; // 0=uninit, 1=ok, -1=failed
static VkDescriptorSetLayout g_bc_dsl;
static VkPipelineLayout g_bc_lay;
static VkPipeline g_bc_pipe[BC_PIPE_N];

static int nvn_to_vk_bcn(int nf, int *pipe_idx) {
    switch (nf) {
    case 0x41: *pipe_idx = BC_PIPE_S3TC; return VK_FORMAT_BC1_RGB_UNORM_BLOCK;
    case 0x42: *pipe_idx = BC_PIPE_S3TC; return VK_FORMAT_BC1_RGBA_UNORM_BLOCK;
    case 0x45: *pipe_idx = BC_PIPE_S3TC; return VK_FORMAT_BC1_RGB_SRGB_BLOCK;
    case 0x46: *pipe_idx = BC_PIPE_S3TC; return VK_FORMAT_BC1_RGBA_SRGB_BLOCK;
    case 0x43: *pipe_idx = BC_PIPE_S3TC; return VK_FORMAT_BC2_UNORM_BLOCK;
    case 0x47: *pipe_idx = BC_PIPE_S3TC; return VK_FORMAT_BC2_SRGB_BLOCK;
    case 0x44: *pipe_idx = BC_PIPE_S3TC; return VK_FORMAT_BC3_UNORM_BLOCK;
    case 0x48: *pipe_idx = BC_PIPE_S3TC; return VK_FORMAT_BC3_SRGB_BLOCK;
    case 0x49: *pipe_idx = BC_PIPE_RGTC; return VK_FORMAT_BC4_UNORM_BLOCK;
    case 0x4A: *pipe_idx = BC_PIPE_RGTC; return VK_FORMAT_BC4_SNORM_BLOCK;
    case 0x4B: *pipe_idx = BC_PIPE_RGTC; return VK_FORMAT_BC5_UNORM_BLOCK;
    case 0x4C: *pipe_idx = BC_PIPE_RGTC; return VK_FORMAT_BC5_SNORM_BLOCK;
    case 0x4D: *pipe_idx = BC_PIPE_BC7;  return VK_FORMAT_BC7_UNORM_BLOCK;
    case 0x4E: *pipe_idx = BC_PIPE_BC7;  return VK_FORMAT_BC7_SRGB_BLOCK;
    case 0x4F: *pipe_idx = BC_PIPE_BC6;  return VK_FORMAT_BC6H_SFLOAT_BLOCK;
    case 0x50: *pipe_idx = BC_PIPE_BC6;  return VK_FORMAT_BC6H_UFLOAT_BLOCK;
    default:   *pipe_idx = -1;           return VK_FORMAT_UNDEFINED;
    }
}

VkFormat vka_bc_gpu_dst_vkfmt(int nf) {
    switch (nf) {
    case 0x4F: case 0x50:
        return VK_FORMAT_R16G16B16A16_SFLOAT;
    case 0x4A: case 0x4C:
        return VK_FORMAT_R8G8B8A8_SNORM;
    case 0x45: case 0x46: case 0x47: case 0x48: case 0x4E:
        return VK_FORMAT_R8G8B8A8_SRGB;
    case 0x41: case 0x42: case 0x43: case 0x44:
    case 0x49: case 0x4B: case 0x4D:
        return VK_FORMAT_R8G8B8A8_UNORM;
    default:
        return VK_FORMAT_UNDEFINED;
    }
}

int vka_bc_gpu_supported(int nf) {
    int p = -1;
    // Keep this experimental path scoped to ARM Mali; Adreno/Turnip and other drivers retain the CPU fallback.
    if (!V.dev || !V.pd || V.props.vendorID != 0x13B5 || !V.push_desc || !vk.vkCmdPushDescriptorSetKHR) return 0;
    if (nvn_to_vk_bcn(nf, &p) == VK_FORMAT_UNDEFINED) return 0;
    if (V.props.limits.maxComputeWorkGroupCount[0] < 1 || V.props.limits.maxComputeWorkGroupCount[1] < 1) return 0;
    VkFormat dst = vka_bc_gpu_dst_vkfmt(nf);
    if (dst == VK_FORMAT_UNDEFINED) return 0;
    VkFormatProperties fp;
    vk.vkGetPhysicalDeviceFormatProperties(V.pd, dst, &fp);
    const VkFormatFeatureFlags need = VK_FORMAT_FEATURE_SAMPLED_IMAGE_BIT | VK_FORMAT_FEATURE_TRANSFER_DST_BIT;
    return (fp.optimalTilingFeatures & need) == need;
}

static VkPipeline make_comp_pipe(const uint32_t *spv, size_t spv_bytes) {
    VkShaderModule sm = VK_NULL_HANDLE;
    VkShaderModuleCreateInfo sci = {VK_STRUCTURE_TYPE_SHADER_MODULE_CREATE_INFO, .codeSize = spv_bytes, .pCode = spv};
    if (vk.vkCreateShaderModule(V.dev, &sci, NULL, &sm)) return VK_NULL_HANDLE;
    VkComputePipelineCreateInfo pci = {
        VK_STRUCTURE_TYPE_COMPUTE_PIPELINE_CREATE_INFO,
        .stage = {VK_STRUCTURE_TYPE_PIPELINE_SHADER_STAGE_CREATE_INFO, .stage = VK_SHADER_STAGE_COMPUTE_BIT, .module = sm, .pName = "main"},
        .layout = g_bc_lay,
    };
    VkPipeline pipe = VK_NULL_HANDLE;
    VkResult r = vk.vkCreateComputePipelines(V.dev, VK_NULL_HANDLE, 1, &pci, NULL, &pipe);
    vk.vkDestroyShaderModule(V.dev, sm, NULL);
    return r ? VK_NULL_HANDLE : pipe;
}

int vka_bc_gpu_init(void) {
    pthread_mutex_lock(&g_bc_gpu_mu);
    if (g_bc_gpu_inited != 0) {
        int ok = (g_bc_gpu_inited == 1);
        pthread_mutex_unlock(&g_bc_gpu_mu);
        return ok;
    }
    if (!V.dev || !V.push_desc || !vk.vkCmdPushDescriptorSetKHR) {
        g_bc_gpu_inited = -1;
        pthread_mutex_unlock(&g_bc_gpu_mu);
        return 0;
    }
    VkDescriptorSetLayoutBinding b[2] = {
        {0, VK_DESCRIPTOR_TYPE_STORAGE_BUFFER, 1, VK_SHADER_STAGE_COMPUTE_BIT, NULL},
        {1, VK_DESCRIPTOR_TYPE_STORAGE_BUFFER, 1, VK_SHADER_STAGE_COMPUTE_BIT, NULL},
    };
    VkDescriptorSetLayoutCreateInfo dli = {
        VK_STRUCTURE_TYPE_DESCRIPTOR_SET_LAYOUT_CREATE_INFO,
        .flags = VK_DESCRIPTOR_SET_LAYOUT_CREATE_PUSH_DESCRIPTOR_BIT_KHR,
        .bindingCount = 2,
        .pBindings = b,
    };
    if (vk.vkCreateDescriptorSetLayout(V.dev, &dli, NULL, &g_bc_dsl)) goto fail;
    VkPushConstantRange pcr = {VK_SHADER_STAGE_COMPUTE_BIT, 0, sizeof(bc_gpu_pc_t)};
    VkPipelineLayoutCreateInfo pli = {
        VK_STRUCTURE_TYPE_PIPELINE_LAYOUT_CREATE_INFO,
        .setLayoutCount = 1,
        .pSetLayouts = &g_bc_dsl,
        .pushConstantRangeCount = 1,
        .pPushConstantRanges = &pcr,
    };
    if (vk.vkCreatePipelineLayout(V.dev, &pli, NULL, &g_bc_lay)) goto fail;
    g_bc_pipe[BC_PIPE_S3TC] = make_comp_pipe(k_bcn_s3tc_spv, sizeof k_bcn_s3tc_spv);
    g_bc_pipe[BC_PIPE_RGTC] = make_comp_pipe(k_bcn_rgtc_spv, sizeof k_bcn_rgtc_spv);
    g_bc_pipe[BC_PIPE_BC6]  = make_comp_pipe(k_bcn_bc6_spv,  sizeof k_bcn_bc6_spv);
    g_bc_pipe[BC_PIPE_BC7]  = make_comp_pipe(k_bcn_bc7_spv,  sizeof k_bcn_bc7_spv);
    for (int i = 0; i < BC_PIPE_N; i++) if (!g_bc_pipe[i]) goto fail;
    g_bc_gpu_inited = 1;
    VLOG("M9B-1 vka_bc_gpu: initialized 4 compute pipelines (s3tc/rgtc/bc6/bc7)");
    pthread_mutex_unlock(&g_bc_gpu_mu);
    return 1;
fail:
    vka_bc_gpu_destroy();
    g_bc_gpu_inited = -1;
    VRED("M9B-1 vka_bc_gpu: initialization failed; CPU fallback active");
    pthread_mutex_unlock(&g_bc_gpu_mu);
    return 0;
}

void vka_bc_gpu_destroy(void) {
    for (int i = 0; i < BC_PIPE_N; i++) {
        if (g_bc_pipe[i]) { vk.vkDestroyPipeline(V.dev, g_bc_pipe[i], NULL); g_bc_pipe[i] = VK_NULL_HANDLE; }
    }
    if (g_bc_lay) { vk.vkDestroyPipelineLayout(V.dev, g_bc_lay, NULL); g_bc_lay = VK_NULL_HANDLE; }
    if (g_bc_dsl) { vk.vkDestroyDescriptorSetLayout(V.dev, g_bc_dsl, NULL); g_bc_dsl = VK_NULL_HANDLE; }
    g_bc_gpu_inited = 0;
}

int vka_bc_gpu_dispatch(VkCommandBuffer cb, int nvn_format,
                        VkBuffer src_buf, VkDeviceSize src_off, VkDeviceSize src_size,
                        VkBuffer dst_buf, VkDeviceSize dst_off, VkDeviceSize dst_size,
                        uint32_t width, uint32_t height, uint32_t depth,
                        uint32_t row_blocks, uint32_t slice_rows) {
    int pipe_idx = -1;
    int vk_fmt = nvn_to_vk_bcn(nvn_format, &pipe_idx);
    if (!cb || !src_buf || !dst_buf || vk_fmt == VK_FORMAT_UNDEFINED || !width || !height || !depth) return 0;
    uint32_t bpb = (nvn_format == 0x41 || nvn_format == 0x42 || nvn_format == 0x45 || nvn_format == 0x46 || nvn_format == 0x49 || nvn_format == 0x4A) ? 8u : 16u;
    uint32_t out_bpp = (uint32_t)vka_bc_dst_bpp(nvn_format);
    uint64_t min_src = (uint64_t)row_blocks * slice_rows * depth * bpb;
    uint64_t min_dst = (uint64_t)width * height * depth * out_bpp;
    VkDeviceSize align = V.sb_align ? V.sb_align : 16u;
    if (!out_bpp || row_blocks < (width + 3u) / 4u || slice_rows < (height + 3u) / 4u ||
        min_src > src_size || min_dst > dst_size ||
        src_off % align || dst_off % align ||
        src_size > V.props.limits.maxStorageBufferRange || dst_size > V.props.limits.maxStorageBufferRange ||
        (width + 7u) / 8u > V.props.limits.maxComputeWorkGroupCount[0] ||
        (height + 7u) / 8u > V.props.limits.maxComputeWorkGroupCount[1] ||
        depth > V.props.limits.maxComputeWorkGroupCount[2]) return 0;
    if (!vka_bc_gpu_init()) return 0;

    VkDescriptorBufferInfo dst_info = {dst_buf, dst_off, dst_size};
    VkDescriptorBufferInfo src_info = {src_buf, src_off, src_size};
    VkWriteDescriptorSet wr[2] = {
        {VK_STRUCTURE_TYPE_WRITE_DESCRIPTOR_SET, .dstBinding = 0, .descriptorCount = 1, .descriptorType = VK_DESCRIPTOR_TYPE_STORAGE_BUFFER, .pBufferInfo = &dst_info},
        {VK_STRUCTURE_TYPE_WRITE_DESCRIPTOR_SET, .dstBinding = 1, .descriptorCount = 1, .descriptorType = VK_DESCRIPTOR_TYPE_STORAGE_BUFFER, .pBufferInfo = &src_info},
    };
    bc_gpu_pc_t pc = {
        .format = vk_fmt,
        .width = (int32_t)width,
        .height = (int32_t)height,
        .depth = (int32_t)depth,
        .offset = 0,
        .bufferRowLength = (int32_t)(row_blocks * 4u),
        .bufferImageHeight = (int32_t)(slice_rows * 4u),
        .offsetX = 0,
        .offsetY = 0,
    };
    vk.vkCmdBindPipeline(cb, VK_PIPELINE_BIND_POINT_COMPUTE, g_bc_pipe[pipe_idx]);
    vk.vkCmdPushDescriptorSetKHR(cb, VK_PIPELINE_BIND_POINT_COMPUTE, g_bc_lay, 0, 2, wr);
    vk.vkCmdPushConstants(cb, g_bc_lay, VK_SHADER_STAGE_COMPUTE_BIT, 0, sizeof pc, &pc);
    vk.vkCmdDispatch(cb, (width + 7u) / 8u, (height + 7u) / 8u, depth);

    // Global memory barrier (COMPUTE -> TRANSFER | HOST) rather than sub-range VkBufferMemoryBarrier:
    // avoids Mali r49p1 CSF cache-line hazard on small sub-allocated scratch ranges before vkCmdCopyBufferToImage.
    VkMemoryBarrier mb = {
        VK_STRUCTURE_TYPE_MEMORY_BARRIER,
        .srcAccessMask = VK_ACCESS_SHADER_WRITE_BIT,
        .dstAccessMask = VK_ACCESS_TRANSFER_READ_BIT | VK_ACCESS_HOST_READ_BIT,
    };
    vk.vkCmdPipelineBarrier(cb, VK_PIPELINE_STAGE_COMPUTE_SHADER_BIT,
                            VK_PIPELINE_STAGE_TRANSFER_BIT | VK_PIPELINE_STAGE_HOST_BIT,
                            0, 1, &mb, 0, NULL, 0, NULL);
    return 1;
}

#endif // defined(__ANDROID__)
