// Which image views ask for ASTC decoded to 8 bits per channel (VK_EXT_astc_decode_mode; DM_VK_ASTC_UNORM8,
// idea from Valhall Native v2.0.0 via 3decker-NX). Linear ASTC decodes to 16-bit floats unless overridden,
// using twice the GPU texture cache room; sRGB ASTC already decodes to 8 bits and is left untouched.
#pragma once
enum { VKAM_ASTC_FIRST = 157, VKAM_ASTC_LAST = 184 };   // VK_FORMAT_ASTC_4x4_UNORM_BLOCK .. VK_FORMAT_ASTC_12x12_SRGB_BLOCK
static inline int vka_astc_unorm8(int on, int fmt) { return on && fmt >= VKAM_ASTC_FIRST && fmt <= VKAM_ASTC_LAST && !((fmt - VKAM_ASTC_FIRST) & 1); }
