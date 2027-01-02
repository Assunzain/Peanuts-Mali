#version 450
// Fast Approximate Anti-Aliasing (FXAA) as a single-pass present filter (vka_present.c fxaa_copy, DM_VK_PRESENT_FXAA).
// Drawn with fsr.vert's covering triangle; shares the exact push-constant layout of sgsr/sgsr_present.frag.
precision mediump float;
precision highp int;
layout(set = 0, binding = 0) uniform mediump sampler2D ps0;
layout(push_constant) uniform P {
    ivec4 m; ivec2 t;
    highp vec2 size;
    highp vec4 uv;
    highp vec4 ViewportInfo;
} pc;
layout(location = 0) out vec4 o;
const float FXAA_SPAN_MAX = 8.0;
const float FXAA_REDUCE_MUL = 1.0 / 8.0;
const float FXAA_REDUCE_MIN = 1.0 / 128.0;
mediump float luma(mediump vec3 c) { return dot(c, vec3(0.299, 0.587, 0.114)); }
void main() {
    ivec2 q = ivec2(gl_FragCoord.xy);
    vec2 p = vec2(q.x * pc.m.x + q.y * pc.m.z + pc.t.x, q.x * pc.m.y + q.y * pc.m.w + pc.t.y) + 0.5;
    vec2 l = p / pc.size;
    highp vec2 uv = pc.uv.xy + l * pc.uv.zw;
    highp vec2 rcp = pc.ViewportInfo.xy;
    mediump vec4 cM = texture(ps0, uv);
    mediump vec3 cNW = texture(ps0, uv + vec2(-1.0, -1.0) * rcp).rgb;
    mediump vec3 cNE = texture(ps0, uv + vec2(1.0, -1.0) * rcp).rgb;
    mediump vec3 cSW = texture(ps0, uv + vec2(-1.0, 1.0) * rcp).rgb;
    mediump vec3 cSE = texture(ps0, uv + vec2(1.0, 1.0) * rcp).rgb;
    mediump float lM = luma(cM.rgb), lNW = luma(cNW), lNE = luma(cNE), lSW = luma(cSW), lSE = luma(cSE);
    mediump float lMin = min(lM, min(min(lNW, lNE), min(lSW, lSE)));
    mediump float lMax = max(lM, max(max(lNW, lNE), max(lSW, lSE)));
    if (lMax - lMin < max(0.0312, lMax * 0.125)) { o = vec4(cM.rgb, 1.0); return; }
    mediump vec2 dir;
    dir.x = -((lNW + lNE) - (lSW + lSE));
    dir.y = ((lNW + lSW) - (lNE + lSE));
    mediump float dirReduce = max((lNW + lNE + lSW + lSE) * (0.25 * FXAA_REDUCE_MUL), FXAA_REDUCE_MIN);
    mediump float rcpDirMin = 1.0 / (min(abs(dir.x), abs(dir.y)) + dirReduce);
    dir = clamp(dir * rcpDirMin, vec2(-FXAA_SPAN_MAX), vec2(FXAA_SPAN_MAX)) * rcp;
    mediump vec3 rgbA = 0.5 * (texture(ps0, uv + dir * (1.0 / 3.0 - 0.5)).rgb + texture(ps0, uv + dir * (2.0 / 3.0 - 0.5)).rgb);
    mediump vec3 rgbB = rgbA * 0.5 + 0.25 * (texture(ps0, uv + dir * -0.5).rgb + texture(ps0, uv + dir * 0.5).rgb);
    mediump float lB = luma(rgbB);
    mediump vec3 res = (lB < lMin || lB > lMax) ? rgbA : rgbB;
    o = vec4(clamp(res, 0.0, 1.0), 1.0);
}
