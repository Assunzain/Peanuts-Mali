// Adapted from MaliPeanutGPT-G720 (MIT, Copyright (c) 2026 seedds and Swap2-Native contributors) via 3decker-NX.
// Avoids advancing vertex format/buffer stamps (d->s_vfmt / d->s_vbuf) when a bind repeats what is already bound.
#pragma once
#include <stdint.h>
#include <string.h>
static inline int vkbm_put(void *dst, const void *src, size_t n, int guard) {
    if (guard && (!n || !memcmp(dst, src, n))) return 0;
    if (n) memcpy(dst, src, n);
    return 1;
}
static inline int vkbm_put_run(void *arr, size_t sz, size_t cap, int *count, const void *src, int first, int n, int clear) {
    uint8_t *a = (uint8_t *)arr;
    const size_t f = sz * (size_t)first, l = sz * (size_t)n, all = sz * cap;
    int c = clear ? first + n : (first + n > *count ? first + n : *count), moved = c != *count;
    *count = c;
    if (clear) {
        for (size_t i = 0; i < f; i++) if (a[i]) { a[i] = 0; moved = 1; }
        for (size_t i = f + l; i < all; i++) if (a[i]) { a[i] = 0; moved = 1; }
    }
    return vkbm_put(a + f, src, l, 1) | moved;
}
