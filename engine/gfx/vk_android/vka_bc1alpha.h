// 3DECKER-NX: opt-in NVN RGB_DXT1 three-colour transparency compatibility.
#pragma once
#include <stdatomic.h>
#include <stdlib.h>

static inline int bc1a_fmt(int nvn_format, int on) {
    return on && (nvn_format == 0x41 || nvn_format == 0x45) ? nvn_format + 1 : nvn_format;
}

// DM_VK_BC1_ALPHA=1, read once per process.
static inline int bc1a_on(void) {
    static _Atomic int v = -1;
    int on = atomic_load_explicit(&v, memory_order_relaxed);
    if (on < 0) {
        const char *e = getenv("DM_VK_BC1_ALPHA");
        on = e && atoi(e) != 0;
        atomic_store_explicit(&v, on, memory_order_relaxed);
    }
    return on;
}
