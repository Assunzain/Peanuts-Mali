#version 450
// FXAA 3.11-style single-pass anti-aliasing with subpixel removal (vka_present.c fxaa_copy, DM_VK_PRESENT_FXAA).
// Uses highp UVs and textureLod(..., 0.0) matching sgsr/sgsr_present.frag to avoid FP16 jitter on ARM Mali.
// pc.FxaaParams = (spanMax, subpixStrength, edgeThresholdMin, edgeThresholdRel).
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

mediump float luma(mediump vec3 c) {
    return dot(c, vec3(0.299, 0.587, 0.114));
}

void main() {
    ivec2 q = ivec2(gl_FragCoord.xy);
    highp vec2 lp = vec2(q.x * pc.m.xy + q.y * pc.m.zw + pc.t) + 0.5;
    highp vec2 uv = pc.uv.xy + (lp / pc.size) * pc.uv.zw;
    highp vec2 rcp = pc.ViewportInfo.xy;

    mediump float spanMax = pc.FxaaParams.x > 0.0 ? pc.FxaaParams.x : 8.0;
    mediump float subpix  = pc.FxaaParams.y > 0.0 ? pc.FxaaParams.y : 0.65;
    mediump float edgeMin = pc.FxaaParams.z > 0.0 ? pc.FxaaParams.z : 0.0312;
    mediump float edgeRel = pc.FxaaParams.w > 0.0 ? pc.FxaaParams.w : 0.125;

    // 9-tap neighborhood at LOD 0
    mediump vec3 rgbM  = textureLod(ps0, uv, 0.0).rgb;
    mediump vec3 rgbN  = textureLod(ps0, uv + vec2( 0.0, -1.0) * rcp, 0.0).rgb;
    mediump vec3 rgbS  = textureLod(ps0, uv + vec2( 0.0,  1.0) * rcp, 0.0).rgb;
    mediump vec3 rgbW  = textureLod(ps0, uv + vec2(-1.0,  0.0) * rcp, 0.0).rgb;
    mediump vec3 rgbE  = textureLod(ps0, uv + vec2( 1.0,  0.0) * rcp, 0.0).rgb;

    mediump float lM = luma(rgbM);
    mediump float lN = luma(rgbN);
    mediump float lS = luma(rgbS);
    mediump float lW = luma(rgbW);
    mediump float lE = luma(rgbE);

    mediump float lMin = min(lM, min(min(lN, lS), min(lW, lE)));
    mediump float lMax = max(lM, max(max(lN, lS), max(lW, lE)));
    mediump float range = lMax - lMin;

    if (range < max(edgeMin, lMax * edgeRel)) {
        o = vec4(rgbM, 1.0);
        return;
    }

    mediump vec3 rgbNW = textureLod(ps0, uv + vec2(-1.0, -1.0) * rcp, 0.0).rgb;
    mediump vec3 rgbNE = textureLod(ps0, uv + vec2( 1.0, -1.0) * rcp, 0.0).rgb;
    mediump vec3 rgbSW = textureLod(ps0, uv + vec2(-1.0,  1.0) * rcp, 0.0).rgb;
    mediump vec3 rgbSE = textureLod(ps0, uv + vec2( 1.0,  1.0) * rcp, 0.0).rgb;

    mediump float lNW = luma(rgbNW);
    mediump float lNE = luma(rgbNE);
    mediump float lSW = luma(rgbSW);
    mediump float lSE = luma(rgbSE);

    // Subpixel aliasing factor (FXAA 3.11)
    mediump float lAvg = (2.0 * (lN + lS + lW + lE) + (lNW + lNE + lSW + lSE)) * (1.0 / 12.0);
    mediump float subpixA = clamp(abs(lAvg - lM) / max(range, 1e-4), 0.0, 1.0);
    mediump float subpixB = (-2.0 * subpixA + 3.0) * subpixA * subpixA;
    mediump float subpixF = subpixB * subpixB * subpix;

    // Choose horizontal vs vertical edge orientation
    mediump float edgeH = abs((0.25 * lNW) + (-0.5 * lN) + (0.25 * lNE))
                        + abs((0.50 * lW ) + (-1.0 * lM) + (0.50 * lE ))
                        + abs((0.25 * lSW) + (-0.5 * lS) + (0.25 * lSE));
    mediump float edgeV = abs((0.25 * lNW) + (-0.5 * lW) + (0.25 * lSW))
                        + abs((0.50 * lN ) + (-1.0 * lM) + (0.50 * lS ))
                        + abs((0.25 * lNE) + (-0.5 * lE) + (0.25 * lSE));
    bool isHorz = (edgeH >= edgeV);

    mediump float lNeg = isHorz ? lN : lW;
    mediump float lPos = isHorz ? lS : lE;
    mediump float gNeg = abs(lNeg - lM);
    mediump float gPos = abs(lPos - lM);
    bool isNegSteep = (gNeg >= gPos);

    // Directional edge tangent step
    mediump vec2 dir;
    dir.x = -((lNW + lNE) - (lSW + lSE));
    dir.y =  ((lNW + lSW) - (lNE + lSE));
    mediump float dirReduce = max((lNW + lNE + lSW + lSE) * 0.03125, 1.0 / 128.0);
    mediump float rcpDirMin = 1.0 / (min(abs(dir.x), abs(dir.y)) + dirReduce);
    dir = clamp(dir * rcpDirMin, vec2(-spanMax), vec2(spanMax)) * rcp;

    mediump vec3 edgeA = 0.5 * (
        textureLod(ps0, uv + dir * (1.0 / 3.0 - 0.5), 0.0).rgb +
        textureLod(ps0, uv + dir * (2.0 / 3.0 - 0.5), 0.0).rgb
    );
    mediump vec3 edgeB = edgeA * 0.5 + 0.25 * (
        textureLod(ps0, uv + dir * -0.5, 0.0).rgb +
        textureLod(ps0, uv + dir *  0.5, 0.0).rgb
    );
    mediump float lB = luma(edgeB);
    mediump float lAllMin = min(lMin, min(min(lNW, lNE), min(lSW, lSE)));
    mediump float lAllMax = max(lMax, max(max(lNW, lNE), max(lSW, lSE)));
    mediump vec3 edgeCol = (lB < lAllMin || lB > lAllMax) ? edgeA : edgeB;

    // Perpendicular subpixel blend along the steepest normal
    highp vec2 stepN = isHorz ? vec2(0.0, rcp.y * (isNegSteep ? -0.5 : 0.5))
                              : vec2(rcp.x * (isNegSteep ? -0.5 : 0.5), 0.0);
    mediump vec3 subCol = textureLod(ps0, uv + stepN, 0.0).rgb;
    mediump vec3 res = mix(edgeCol, 0.5 * (rgbM + subCol), subpixF);

    o = vec4(clamp(res, 0.0, 1.0), 1.0);
}
