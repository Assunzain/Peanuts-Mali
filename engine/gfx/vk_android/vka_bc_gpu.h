// SPDX-License-Identifier: MIT
// GPU BCn compute decoder for Mali (ported from 3decker-NX with non-push-descriptor fallback)
#ifndef VKA_BC_GPU_H
#define VKA_BC_GPU_H

#include <stdint.h>
#include <vulkan/vulkan.h>

#ifdef __cplusplus
extern "C" {
#endif

// Returns 1 if DM_VK_MALI_BC_GPU=1 is enabled and the format is supported on this device.
int vka_bc_gpu_want(int nvn_format, uint32_t width, uint32_t height);

// Returns 1 if nvn_format (0x41..0x50) is supported by the GPU compute decoder on this device.
int vka_bc_gpu_supported(int nvn_format);

// Returns minimum storage buffer offset alignment (>= 16) for GPU BCn decode buffers.
VkDeviceSize vka_bc_gpu_align(void);

// Returns the uncompressed VkFormat for GPU decode output.
VkFormat vka_bc_gpu_dst_vkfmt(int nvn_format);

// Initializes compute pipelines lazily (thread-safe). Returns 1 on success, 0 on failure.
int vka_bc_gpu_init(void);

// Releases compute pipelines and layouts (descriptor pools are reset/reused across runs).
void vka_bc_gpu_destroy(void);

// Dispatches BCn -> uncompressed buffer decode on cb, followed by a COMPUTE -> TRANSFER|HOST barrier.
// Uses VK_KHR_push_descriptor when available, otherwise allocates from an internal VkDescriptorPool ring.
// Returns 1 on success, 0 on failure (caller should fall back to CPU decode).
int vka_bc_gpu_dispatch(VkCommandBuffer cb, int nvn_format,
                        VkBuffer src_buf, VkDeviceSize src_off, VkDeviceSize src_size,
                        VkBuffer dst_buf, VkDeviceSize dst_off, VkDeviceSize dst_size,
                        uint32_t width, uint32_t height, uint32_t depth,
                        uint32_t row_blocks, uint32_t slice_rows);

#ifdef __cplusplus
}
#endif

#endif
