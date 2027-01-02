#version 450
// Fast Approximate Anti-Aliasing (FXAA) as a single-pass present filter (vka_present.c fxaa_copy, DM_VK_PRESENT_FXAA).
// Drawn with fsr.vert's covering triangle; fits inside the same 80-byte push constant block as sgsr/sgsr_present.frag.
// Levels via pc.FxaaParams = (spanMax, reduceMul, edgeThresholdMin, edgeThresholdRel).
precision mediump float;
precision highp int;
layout(set = 0, binding = 0) uniform mediump sampler2D ps0;
layout(push_constant) uniform P {
    ivec4 m; ivec2 t;
    highp vec2 size;
    highp vec4 uv;
    highp vec4 ViewportInfo;
    highp vec4 FxaaParams;
} pc;
layout(location = 0) out vec4 o;
const float FXAA_REDUCE_MIN = 1.0 / 128.0;
mediump float luma(mediump vec3 c) { return dot(c, vec3(0.299, 0.587, 0.114)); }
void main() {
    ivec2 q = ivec2(gl_FragCoord.xy);
    vec2 p = vec2(q.x * pc.m.x + q.y * pc.m.z + pc.t.x, q.x * pc.m.y + q.y * pc.m.w + pc.t.y) + 0.5;
    vec2 l = p / pc.size;
    highp vec2 uv = pc.uv.xy + l * pc.uv.zw;
    highp vec2 rcp = pc.ViewportInfo.xy;
    mediump float spanMax = pc.FxaaParams.x > 0.0 ? pc.FxaaParams.x : 8.0;
    mediump float reduceMul = pc.FxaaParams.y > 0.0 ? pc.FxaaParams.y : (1.0 / 8.0);
    mediump float edgeMin = pc.FxaaParams.z > 0.0 ? pc.FxaaParams.z : 0.0312;
    mediump float edgeRel = pc.FxaaParams.w > 0.0 ? pc.FxaaParams.w : 0.125;
    mediump vec4 cM = texture(ps0, uv);
    mediump vec3 cNW = texture(ps0, uv + vec2(-1.0, -1.0) * rcp).rgb;
    mediump vec3 cNE = texture(ps0, uv + vec2(1.0, -1.0) * rcp).rgb;
    mediump vec3 cSW = texture(ps0, uv + vec2(-1.0, 1.0) * rcp).rgb;
    mediump vec3 cSE = texture(ps0, uv + vec2(1.0, 1.0) * rcp).rgb;
    mediump float lM = luma(cM.rgb), lNW = luma(cNW), lNE = luma(cNE), lSW = luma(cSW), lSE = luma(cSE);
    mediump float lMin = min(lM, min(min(lNW, lNE), min(lSW, lSE)));
    mediump float lMax = max(lM, max(max(lNW, lNE), max(lSW, lSE)));
    // Early out on flat areas to save bandwidth on Mali TBDR
    if (lMax - lMin < max(edgeMin, lMax * edgeRel)) { o = vec4(cM.rgb, 1.0); return; }
    mediump vec2 dir;
    dir.x = -((lNW + lNE) - (lSW + lSE));
    dir.y = ((lNW + lSW) - (lNE + lSE));
    mediump float dirReduce = max((lNW + lNE + lSW + lSE) * (0.25 * reduceMul), FXAA_REDUCE_MIN);
    mediump float rcpDirMin = 1.0 / (min(abs(dir.x), abs(dir.y)) + dirReduce);
    dir = clamp(dir * rcpDirMin, vec2(-spanMax), vec2(spanMax)) * rcp;
    mediump vec3 rgbA = 0.5 * (texture(ps0, uv + dir * (1.0 / 3.0 - 0.5)).rgb + texture(ps0, uv + dir * (2.0 / 3.0 - 0.5)).rgb);
    mediump vec3 rgbB = rgbA * 0.5 + 0.25 * (texture(ps0, uv + dir * -0.5).rgb + texture(ps0, uv + dir * 0.5).rgb);
    mediump float lB = luma(rgbB);
    mediump vec3 res = (lB < lMin || lB > lMax) ? rgbA : rgbB;
    o = vec4(clamp(res, 0.0, 1.0), 1.0);
}
