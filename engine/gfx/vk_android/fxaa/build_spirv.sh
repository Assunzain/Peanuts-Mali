#!/usr/bin/env bash
set -euo pipefail
# Compile FXAA fragment shader to vka_present_fxaa.h using NDK glslc.
# Usage: ./engine/gfx/vk_android/fxaa/build_spirv.sh [path/to/glslc]
GLSLC="${1:-glslc}"
DIR="$(cd "$(dirname "$0")" && pwd)"
SRC="$DIR/fxaa_present.frag"
OUT="$(dirname "$DIR")/vka_present_fxaa.h"
{
  echo "// SPIR-V of the present's FXAA pass (DM_VK_PRESENT_FXAA)."
  echo "// Generated from engine/gfx/vk_android/fxaa/fxaa_present.frag"
  echo "#pragma once"
  echo "#include <stdint.h>"
  echo "static const uint32_t vka_fxaa_present_frag[] = {"
  "$GLSLC" -O --target-env=vulkan1.1 -mfmt=num "$SRC" -o -
  echo "};"
} > "$OUT"
echo "Wrote $OUT"
