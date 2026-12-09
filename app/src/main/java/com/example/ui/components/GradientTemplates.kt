package com.example.ui.components

import android.graphics.Bitmap
import android.graphics.RuntimeShader
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageShader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.GradientTemplateStyle
import com.example.ui.theme.LocalReducedMotion
import com.example.ui.theme.ObsidianVoid
import kotlin.math.cos
import kotlin.math.sin

// ──────────────────────────────────────────────────────────────────────────────
// Pre-cached 128x128 tileable procedural monochrome grain texture (API 24–32)
// Allocated once per process for zero per-frame memory churn.
// ──────────────────────────────────────────────────────────────────────────────

private object ProceduralGrainCache {
    val grainBrush: ShaderBrush? by lazy {
        try {
            val bitmap = createTileableMonochromeGrain(size = 128)
            ShaderBrush(
                ImageShader(
                    image = bitmap,
                    tileModeX = TileMode.Repeated,
                    tileModeY = TileMode.Repeated
                )
            )
        } catch (_: Throwable) {
            null
        }
    }

    private fun createTileableMonochromeGrain(size: Int): ImageBitmap {
        val pixels = IntArray(size * size)
        var seed = 0x5F3759DF
        for (i in pixels.indices) {
            seed = seed * 1664525 + 1013904223
            val mixed = seed xor (seed ushr 13)
            val v = (mixed ushr 24) and 0xFF
            val tone = ((v * 0.86f) + 18f).toInt().coerceIn(0, 255)
            pixels[i] = (0xFF shl 24) or (tone shl 16) or (tone shl 8) or tone
        }
        return Bitmap.createBitmap(pixels, size, size, Bitmap.Config.ARGB_8888).asImageBitmap()
    }
}

// ──────────────────────────────────────────────────────────────────────────────
// Parameterized Custom AGSL RuntimeShader Programs (Android 13+ / API 33+)
// Coordinates: fragCoord.y = 0 at top, fragCoord.y = iResolution.y at bottom.
// Uniforms: iResolution (float2), iTime (float), iIntensity (float),
//           iColorVoid (float3), iColorMid (float3), iColorGlow (float3),
//           iPhaseOffset (float).
// ──────────────────────────────────────────────────────────────────────────────

/**
 * Shader 1: AURORA_SILK_AGSL (Parameterized Diagonal Liquid Plasma & Incandescent Core)
 */
private const val AURORA_SILK_AGSL = """
uniform float2 iResolution;
uniform float iTime;
uniform float iIntensity;
uniform float3 iColorVoid;
uniform float3 iColorMid;
uniform float3 iColorGlow;
uniform float iPhaseOffset;

float hash21(float2 p) {
    p = fract(p * float2(123.34, 456.21));
    p += dot(p, p + 45.32);
    return fract(p.x * p.y);
}

half4 main(float2 fragCoord) {
    float2 uv = fragCoord / max(iResolution, float2(1.0));
    float t = (iTime + iPhaseOffset) * 0.35;

    // Parameterized deep void -> jewel mid-tone -> luminous plume -> specular core
    float3 voidA     = iColorVoid;
    float3 voidB     = mix(iColorVoid, iColorMid * 0.30 + float3(0.02, 0.03, 0.055), 0.38);
    float3 midBand   = iColorMid;
    float3 brightMid = mix(iColorMid, iColorGlow, 0.54);
    float3 glowCore  = iColorGlow;
    float3 whitePeak = mix(iColorGlow, float3(0.97, 0.99, 1.0), 0.72);

    // Diagonal fluid warp
    float2 p = uv;
    float diag = (p.x * 0.72 + p.y * 0.68) - 0.58;
    float wave = 0.16 * sin(p.x * 3.1 + t) + 0.12 * cos(p.y * 2.6 - t * 0.8);
    float ribbon = exp(-pow((diag + wave) * 2.6, 2.0));

    // Orbiting luminous plume
    float2 plumePos = float2(0.55 + 0.28 * cos(t * 0.9), 0.52 + 0.24 * sin(t * 0.7));
    float plume = exp(-pow(length((uv - plumePos) * float2(1.1, 0.85)) * 1.9, 2.0));

    // Incandescent specular light-leak core gliding along the ribbon
    float2 corePos = float2(0.74 - 0.52 * (0.5 + 0.5 * sin(t * 0.75)), 0.38 + 0.34 * cos(t * 0.55));
    float core = exp(-pow(length((uv - corePos) * float2(1.4, 1.0)) * 2.9, 2.0));

    float3 col = mix(voidA, voidB, uv.y);
    col = mix(col, midBand, clamp(ribbon * 0.85 + plume * 0.45, 0.0, 1.0) * iIntensity);
    col = mix(col, brightMid, clamp(ribbon * plume * 1.15 + core * 0.55, 0.0, 1.0) * iIntensity);
    col = mix(col, glowCore, clamp(pow(core, 1.35) * 0.92, 0.0, 1.0) * iIntensity);
    col = mix(col, whitePeak, clamp(pow(core, 2.8) * 0.80, 0.0, 1.0) * iIntensity);

    // Ultra-subtle anti-banding dither only (keeps silk smoothness)
    float dither = (hash21(fragCoord) - 0.5) * 0.014;
    col = clamp(col + dither, 0.0, 1.0);
    return half4(col, 1.0);
}
"""

/**
 * Shader 2: COBALT_STIPPLE_AGSL (Parameterized Matte Sculptural Masses & Risograph Boundary-Stippling)
 */
private const val COBALT_STIPPLE_AGSL = """
uniform float2 iResolution;
uniform float iTime;
uniform float iIntensity;
uniform float3 iColorVoid;
uniform float3 iColorMid;
uniform float3 iColorGlow;
uniform float iPhaseOffset;

float hash21(float2 p) {
    p = fract(p * float2(127.1, 311.7));
    p += dot(p, p + 34.53);
    return fract(p.x * p.y);
}

half4 main(float2 fragCoord) {
    float2 uv = fragCoord / max(iResolution, float2(1.0));
    float t = (iTime + iPhaseOffset) * 0.25;

    // Parameterized obsidian masses -> jewel ridge -> soft mist glow
    float3 obsidian   = iColorVoid * 0.45;
    float3 charcoal   = iColorVoid;
    float3 deepMid    = mix(iColorVoid, iColorMid, 0.44);
    float3 primaryBand = iColorMid;
    float3 ridgeTone  = mix(iColorMid, iColorGlow, 0.52);
    float3 mistGlow   = iColorGlow;

    // Two sculptural dark-mass lobes shearing slowly over the canvas
    float2 lobeA = uv - float2(0.18 + 0.09 * cos(t * 0.8), 0.22 + 0.07 * sin(t * 0.6));
    float2 lobeB = uv - float2(0.82 - 0.08 * sin(t * 0.7), 0.78 - 0.07 * cos(t * 0.9));
    float dA = length(lobeA * float2(1.18, 0.90));
    float dB = length(lobeB * float2(0.92, 1.15));

    // Organic domain-warped fault ridge between the two sculptural masses
    float warp = 0.13 * sin(uv.y * 4.4 + t) + 0.09 * cos(uv.x * 3.5 - t * 0.85);
    float ridgeField = (dA - dB) + warp;

    // Authentic risograph boundary-stippling: stochastic grain modulates the contour transitions
    float stippleCoarse = hash21(floor(fragCoord * 0.80));
    float stippleFine   = hash21(fragCoord);
    float boundaryNoise = (stippleCoarse - 0.5) * 0.18;

    float mainBand  = exp(-pow((ridgeField + boundaryNoise * 0.75) * 2.55, 2.0));
    float ridgeGlow = exp(-pow((ridgeField - 0.08 * sin(t) + boundaryNoise * 0.55) * 4.3, 2.0));
    float softMist  = exp(-pow((ridgeField - 0.14 * cos(t * 0.8) + boundaryNoise * 0.45) * 6.4, 2.0));

    // Preserve sculptural dark corners with stippled falloff
    float massEdge = smoothstep(0.16, 0.54, min(dA, dB) + boundaryNoise * 0.55);

    float3 col = mix(obsidian, charcoal, 0.68 + 0.32 * uv.y);
    col = mix(col, deepMid, clamp(mainBand * 0.95, 0.0, 1.0) * iIntensity);
    col = mix(col, primaryBand, clamp(mainBand * 0.72 + ridgeGlow * 0.48, 0.0, 1.0) * iIntensity);
    col = mix(col, ridgeTone, clamp(ridgeGlow * 0.78, 0.0, 1.0) * iIntensity);
    col = mix(col, mistGlow, clamp(softMist * 0.60, 0.0, 1.0) * iIntensity);
    col = mix(obsidian * 1.12, col, 0.50 + 0.50 * massEdge);

    // Tactile risograph stipple grain concentrated softly across mid-tones & boundaries
    float edgeFocus = 0.55 + 0.45 * clamp(mainBand + ridgeGlow, 0.0, 1.0);
    float grain = ((stippleCoarse * 0.65 + stippleFine * 0.35) - 0.5) * (0.125 * edgeFocus * (0.45 + 0.55 * iIntensity));
    col = clamp(col + grain, 0.0, 1.0);
    return half4(col, 1.0);
}
"""

/**
 * Shader 3: EMBER_RIBBON_AGSL (Parameterized Cool Upper Atmosphere -> Warm Mid Bridge -> Thermal Lower Horizon)
 */
private const val EMBER_RIBBON_AGSL = """
uniform float2 iResolution;
uniform float iTime;
uniform float iIntensity;
uniform float3 iColorVoid;
uniform float3 iColorMid;
uniform float3 iColorGlow;
uniform float iPhaseOffset;

float hash21(float2 p) {
    p = fract(p * float2(234.34, 435.345));
    p += dot(p, p + 34.23);
    return fract(p.x * p.y);
}

half4 main(float2 fragCoord) {
    float2 uv = fragCoord / max(iResolution, float2(1.0));
    float t = (iTime + iPhaseOffset) * 0.32;
    // Android AGSL coordinates: uv.y = 0.0 (top) -> uv.y = 1.0 (bottom)
    float yDown = uv.y;

    float3 obsidian   = iColorVoid * 0.45;
    float3 upperDark  = iColorVoid;
    // Cool upper atmospheric lift derived cleanly from iColorVoid
    float3 upperSky   = clamp(float3(iColorVoid.r * 0.88, iColorVoid.g * 1.48 + 0.04, iColorVoid.b * 1.62 + 0.05), 0.0, 1.0);
    float3 midBridge  = mix(iColorVoid, iColorMid, 0.74);
    float3 warmGlow   = iColorGlow;
    float3 deepEmber  = mix(iColorMid, iColorGlow * float3(0.95, 0.48, 0.38), 0.56);
    float3 emberPeak  = mix(iColorGlow, float3(1.0, 0.90, 0.78), 0.52);

    // Upper 45% cool sky -> warm mid-band -> lower 40% thermal glow horizon
    float upperMask = 1.0 - smoothstep(0.18, 0.62, yDown);
    float midBand = exp(-pow((yDown - 0.56 + 0.07 * sin(uv.x * 3.2 + t * 0.8)) * 4.4, 2.0));
    float thermalHorizon = smoothstep(0.46, 0.98, yDown + 0.07 * cos(uv.x * 2.8 - t * 0.65));

    // Two sinuous domain-warped ribbons rising out of the lower thermal glow
    float warpA = uv.x + 0.16 * sin((1.0 - yDown) * 3.8 - t) + 0.05 * cos(yDown * 2.3 + t * 0.7);
    float warpB = uv.x - 0.14 * cos((1.0 - yDown) * 3.2 - t * 0.85) + 0.045 * sin(yDown * 4.6 - t * 0.55);

    float d1 = abs(warpA - (0.64 + 0.06 * sin(t * 0.6)));
    float d2 = abs(warpB - (0.34 - 0.05 * cos(t * 0.5)));

    float ribbon1 = exp(-pow(d1 * 5.0, 2.0)) * smoothstep(0.18, 0.88, yDown);
    float ribbon2 = exp(-pow(d2 * 5.8, 2.0)) * smoothstep(0.28, 0.95, yDown);
    float core1 = exp(-pow(d1 * 10.5, 2.0)) * smoothstep(0.45, 0.98, yDown) * (0.60 + 0.40 * sin(yDown * 4.0 + t));

    // Cool upper atmosphere
    float3 col = mix(obsidian, upperDark, 0.75 + 0.25 * (1.0 - uv.x));
    float skyPlume = upperMask * (0.45 + 0.55 * exp(-pow((uv.x - 0.28 + 0.08 * sin(t * 0.5)) * 1.6, 2.0)));
    col = mix(col, upperSky, clamp(skyPlume * 0.85, 0.0, 0.82) * iIntensity);

    // Warm bridge across the middle band (45%..65%)
    col = mix(col, midBridge, clamp((midBand * 0.68 + ribbon1 * 0.35), 0.0, 0.80) * iIntensity);

    // Incandescent lower 40% horizon & rising ribbons
    col = mix(col, warmGlow, clamp((thermalHorizon * 0.68 + ribbon1 * 0.65), 0.0, 0.92) * iIntensity);
    col = mix(col, deepEmber, clamp((pow(thermalHorizon, 1.55) * 0.76 + ribbon2 * 0.62), 0.0, 0.92) * iIntensity);
    col += emberPeak * clamp(core1 * 0.46 + pow(thermalHorizon, 2.8) * 0.20, 0.0, 0.56) * iIntensity;

    // Grounded top-left obsidian vignette for crisp typography
    float topVignette = smoothstep(0.0, 0.75, length(uv - float2(0.08, 0.08)));
    col = mix(obsidian, col, 0.62 + 0.38 * topVignette);

    // Subtle 35mm analog cinema grain
    float grain = (hash21(fragCoord) - 0.5) * (0.042 + 0.035 * iIntensity);
    col = clamp(col + grain, 0.0, 1.0);
    return half4(col, 1.0);
}
"""

/**
 * Shader 4: GOOGLE_PRISM_AGSL (Parameterized Obsidian Chamber & Orbiting Low-Saturation Plumes)
 */
private const val GOOGLE_PRISM_AGSL = """
uniform float2 iResolution;
uniform float iTime;
uniform float iIntensity;
uniform float3 iColorVoid;
uniform float3 iColorMid;
uniform float3 iColorGlow;
uniform float iPhaseOffset;

float hash21(float2 p) {
    p = fract(p * float2(123.34, 456.21));
    p += dot(p, p + 45.32);
    return fract(p.x * p.y);
}

float rotatedPlume(float2 uv, float2 center, float2 invRadius, float angle) {
    float2 d = uv - center;
    float ca = cos(angle);
    float sa = sin(angle);
    float2 r = float2(d.x * ca - d.y * sa, d.x * sa + d.y * ca) * invRadius;
    return exp(-dot(r, r) * 3.4);
}

half4 main(float2 fragCoord) {
    float2 uv = fragCoord / max(iResolution, float2(1.0));
    float t = (iTime + iPhaseOffset) * 0.22;

    float3 obsidian = iColorVoid;
    float3 plumeA   = mix(float3(0.259, 0.522, 0.957), iColorMid, 0.55);
    float3 plumeB   = mix(float3(0.118, 0.557, 0.243), iColorGlow, 0.48);
    float3 plumeC   = mix(float3(0.976, 0.671, 0.000), iColorGlow, 0.35);
    float3 plumeD   = mix(float3(0.851, 0.188, 0.145), iColorMid, 0.45);

    float pBlue = rotatedPlume(
        uv,
        float2(0.76 + 0.15 * cos(t * 0.9), 0.18 + 0.12 * sin(t * 0.7)),
        float2(1.10, 1.75),
        0.42 + 0.25 * sin(t * 0.6)
    );
    float pEmerald = rotatedPlume(
        uv,
        float2(0.18 + 0.16 * sin(t * 0.8), 0.44 + 0.13 * cos(t * 0.65)),
        float2(1.22, 1.80),
        -0.55 + 0.22 * cos(t * 0.7)
    );
    float pAmber = rotatedPlume(
        uv,
        float2(0.74 - 0.14 * sin(t * 0.75), 0.74 + 0.10 * cos(t * 0.95)),
        float2(1.30, 1.95),
        0.78 - 0.18 * sin(t * 0.8)
    );
    float pCoral = rotatedPlume(
        uv,
        float2(0.24 + 0.13 * cos(t * 0.85), 0.85 - 0.10 * sin(t * 0.7)),
        float2(1.20, 1.85),
        -0.38 + 0.20 * cos(t * 0.65)
    );

    float3 glow = plumeA * (pBlue * 0.58)
        + plumeB * (pEmerald * 0.44)
        + plumeC * (pAmber * 0.26)
        + plumeD * (pCoral * 0.24);

    // Filmic tonal rolloff keeps obsidian depth luxurious with zero neon blowout
    float3 toned = glow / (1.0 + glow * 0.58);
    float3 col = obsidian + toned * (0.86 * iIntensity);

    // Matte micro-grain (0.038)
    float grain = (hash21(fragCoord) - 0.5) * 0.038;
    col = clamp(col + grain, 0.0, 1.0);
    return half4(col, 1.0);
}
"""

private data class TemplateDefaultColors(
    val voidColor: Color,
    val midColor: Color,
    val luminousColor: Color
)

private fun defaultColorsFor(style: GradientTemplateStyle): TemplateDefaultColors = when (style) {
    GradientTemplateStyle.AURORA_SILK -> TemplateDefaultColors(
        voidColor = Color(0xFF081516),
        midColor = Color(0xFF1B9661),
        luminousColor = Color(0xFF86FFF6)
    )
    GradientTemplateStyle.COBALT_STIPPLE -> TemplateDefaultColors(
        voidColor = Color(0xFF161622),
        midColor = Color(0xFF5865F2),
        luminousColor = Color(0xFFD2B7E3)
    )
    GradientTemplateStyle.EMBER_RIBBON -> TemplateDefaultColors(
        voidColor = Color(0xFF141B20),
        midColor = Color(0xFFB45309),
        luminousColor = Color(0xFFFA883F)
    )
    GradientTemplateStyle.GOOGLE_PRISM -> TemplateDefaultColors(
        voidColor = Color(0xFF090B12),
        midColor = Color(0xFF1E40AF),
        luminousColor = Color(0xFF8AB4F8)
    )
}

private fun agslSourceFor(style: GradientTemplateStyle): String = when (style) {
    GradientTemplateStyle.AURORA_SILK -> AURORA_SILK_AGSL
    GradientTemplateStyle.COBALT_STIPPLE -> COBALT_STIPPLE_AGSL
    GradientTemplateStyle.EMBER_RIBBON -> EMBER_RIBBON_AGSL
    GradientTemplateStyle.GOOGLE_PRISM -> GOOGLE_PRISM_AGSL
}

private fun cycleDurationMsFor(style: GradientTemplateStyle): Int = when (style) {
    GradientTemplateStyle.AURORA_SILK -> 46000
    GradientTemplateStyle.COBALT_STIPPLE -> 52000
    GradientTemplateStyle.EMBER_RIBBON -> 48000
    GradientTemplateStyle.GOOGLE_PRISM -> 58000
}

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
private object AgslShaderSupport {
    fun createOrNull(style: GradientTemplateStyle): RuntimeShader? = try {
        RuntimeShader(agslSourceFor(style))
    } catch (_: Throwable) {
        null
    }

    fun createBrush(shader: RuntimeShader): ShaderBrush = ShaderBrush(shader)

    fun updateUniforms(
        shader: RuntimeShader,
        width: Float,
        height: Float,
        time: Float,
        intensity: Float,
        voidColor: Color,
        midColor: Color,
        luminousColor: Color,
        phaseOffset: Float
    ): Boolean = try {
        shader.setFloatUniform("iResolution", width, height)
        shader.setFloatUniform("iTime", time)
        shader.setFloatUniform("iIntensity", intensity)
        shader.setFloatUniform("iColorVoid", voidColor.red, voidColor.green, voidColor.blue)
        shader.setFloatUniform("iColorMid", midColor.red, midColor.green, midColor.blue)
        shader.setFloatUniform("iColorGlow", luminousColor.red, luminousColor.green, luminousColor.blue)
        shader.setFloatUniform("iPhaseOffset", phaseOffset)
        true
    } catch (_: Throwable) {
        false
    }
}

/**
 * Dual-path parameterized animated editorial dark gradient template modifier:
 * - **API 33+ (Android 13+)**: Custom AGSL [RuntimeShader] cached via `remember(style)` and wrapped
 *   in a single [ShaderBrush] inside [drawWithCache]; only uniforms (`iResolution`, `iTime`,
 *   `iIntensity`, `iColorVoid`, `iColorMid`, `iColorGlow`, `iPhaseOffset`) update in `onDrawBehind`
 *   for zero per-frame allocations & zero recompositions.
 * - **API 24–32 (and Robolectric fallback)**: Zero-allocation Compose Canvas elliptical plumes
 *   tinted with the exact card palette and phase offset, layered with a cached 128x128 grain texture.
 */
fun Modifier.premiumGradientTemplate(
    style: GradientTemplateStyle,
    intensity: Float = 1.0f,
    scrimOverlay: Boolean = false,
    voidTint: Color? = null,
    midTint: Color? = null,
    luminousTint: Color? = null,
    phaseOffset: Float = 0f,
    phaseOffsetProvider: (() -> Float)? = null,
    animate: Boolean = true
): Modifier = composed {
    val clampedIntensity = intensity.coerceIn(0.15f, 1.15f)
    val defaults = remember(style) { defaultColorsFor(style) }
    val reducedMotion = LocalReducedMotion.current
    val shouldAnimate = animate && !reducedMotion

    val targetVoid = voidTint ?: defaults.voidColor
    val targetMid = midTint ?: defaults.midColor
    val targetLuminous = luminousTint ?: defaults.luminousColor

    // Skip infinite animation completely when static or under reduced-motion to save GPU/battery
    val timeState: State<Float> = if (shouldAnimate) {
        val infiniteTransition = rememberInfiniteTransition(label = "tpl_loop_${style.name}")
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 62.83185f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = cycleDurationMsFor(style), easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "tpl_time_${style.name}"
        )
    } else {
        remember { mutableFloatStateOf(0f) }
    }

    val runtimeShader = remember(style) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            AgslShaderSupport.createOrNull(style)
        } else {
            null
        }
    }

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && runtimeShader != null) {
        // Smooth contextual color transitions read strictly inside draw lambdas (zero allocations)
        val animVoidState: State<Color> = animateColorAsState(
            targetValue = targetVoid,
            animationSpec = tween(if (reducedMotion) 0 else 720),
            label = "tpl_void_${style.name}"
        )
        val animMidState: State<Color> = animateColorAsState(
            targetValue = targetMid,
            animationSpec = tween(if (reducedMotion) 0 else 720),
            label = "tpl_mid_${style.name}"
        )
        val animLuminousState: State<Color> = animateColorAsState(
            targetValue = targetLuminous,
            animationSpec = tween(if (reducedMotion) 0 else 720),
            label = "tpl_lum_${style.name}"
        )

        this.drawWithCache {
            // Allocated once per size/shader change — zero per-frame allocations!
            val shaderBrush = AgslShaderSupport.createBrush(runtimeShader)
            val scrimBrush = if (scrimOverlay) createReadabilityScrimBrush() else null

            onDrawBehind {
                val w = size.width
                val h = size.height
                if (w <= 0f || h <= 0f) return@onDrawBehind

                val resolvedVoid = animVoidState.value
                val resolvedMid = animMidState.value
                val resolvedGlow = animLuminousState.value
                val currentTime = timeState.value
                val effectivePhase = phaseOffsetProvider?.invoke() ?: phaseOffset

                val uniformsReady = AgslShaderSupport.updateUniforms(
                    shader = runtimeShader,
                    width = w,
                    height = h,
                    time = currentTime,
                    intensity = clampedIntensity,
                    voidColor = resolvedVoid,
                    midColor = resolvedMid,
                    luminousColor = resolvedGlow,
                    phaseOffset = effectivePhase
                )
                if (uniformsReady) {
                    drawRect(brush = shaderBrush)
                } else {
                    drawCanvasFallbackDynamic(
                        style = style,
                        time = currentTime + effectivePhase,
                        intensity = clampedIntensity,
                        voidColor = resolvedVoid,
                        midColor = resolvedMid,
                        luminousColor = resolvedGlow
                    )
                }

                if (scrimBrush != null) {
                    drawRect(brush = scrimBrush)
                }
            }
        }
    } else {
        // API 24–32 zero-allocation Canvas + cached procedural noise bitmap fallback.
        // Keyed strictly on target colors (never reading animated State inside drawWithCache)
        // so Brush objects are never reallocated per frame during tint transitions.
        this.drawWithCache {
            val scrimBrush = if (scrimOverlay) createReadabilityScrimBrush() else null
            val cachedFallbacks = buildCachedFallbackBrushes(
                style = style,
                width = size.width,
                height = size.height,
                intensity = clampedIntensity,
                voidColor = targetVoid,
                midColor = targetMid,
                luminousColor = targetLuminous
            )

            onDrawBehind {
                val w = size.width
                val h = size.height
                if (w <= 0f || h <= 0f) return@onDrawBehind

                val effectivePhase = phaseOffsetProvider?.invoke() ?: phaseOffset
                drawCachedCanvasFallback(
                    style = style,
                    time = timeState.value + effectivePhase,
                    brushes = cachedFallbacks
                )

                if (scrimBrush != null) {
                    drawRect(brush = scrimBrush)
                }
            }
        }
    }
}

/**
 * High-contrast, top-lit specular hero container powered by any parameterized [GradientTemplateStyle].
 */
@Composable
fun PremiumTemplateHeroCard(
    style: GradientTemplateStyle,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(28.dp),
    intensity: Float = 1.0f,
    scrimOverlay: Boolean = true,
    voidTint: Color? = null,
    midTint: Color? = null,
    luminousTint: Color? = null,
    phaseOffset: Float = 0f,
    phaseOffsetProvider: (() -> Float)? = null,
    animate: Boolean = true,
    accentGlowColor: Color = MaterialTheme.colorScheme.primary,
    showContours: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .clip(shape)
            .premiumGradientTemplate(
                style = style,
                intensity = intensity,
                scrimOverlay = scrimOverlay,
                voidTint = voidTint,
                midTint = midTint,
                luminousTint = luminousTint,
                phaseOffset = phaseOffset,
                phaseOffsetProvider = phaseOffsetProvider,
                animate = animate
            )
            .border(
                width = 1.15.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.22f),
                        Color.White.copy(alpha = 0.06f),
                        accentGlowColor.copy(alpha = 0.24f)
                    )
                ),
                shape = shape
            )
    ) {
        if (showContours) {
            TopographicContourCanvas(
                lineColor = Color.White,
                ridgeCount = 5,
                alphaBase = 0.10f,
                modifier = Modifier.fillMaxSize()
            )
        }
        content()
    }
}

private fun createReadabilityScrimBrush(): Brush = Brush.verticalGradient(
    colorStops = arrayOf(
        0.0f to ObsidianVoid.copy(alpha = 0.14f),
        0.52f to ObsidianVoid.copy(alpha = 0.26f),
        1.0f to ObsidianVoid.copy(alpha = 0.50f)
    )
)

// ──────────────────────────────────────────────────────────────────────────────
// Zero-Allocation API 24–32 Compose Canvas + Cached Procedural Grain Fallback
// ──────────────────────────────────────────────────────────────────────────────

private class CachedFallbackBrushes(
    val baseWash: Brush,
    val plume1: Brush,
    val plume2: Brush,
    val plume3: Brush,
    val plume4: Brush?,
    val grainAlpha: Float
)

private fun unitRadialBrush(color: Color, alpha: Float): Brush {
    val safeAlpha = alpha.coerceIn(0f, 1f)
    return Brush.radialGradient(
        colors = listOf(
            color.copy(alpha = safeAlpha),
            color.copy(alpha = safeAlpha * 0.38f),
            Color.Transparent
        ),
        center = Offset.Zero,
        radius = 1f
    )
}

private fun buildCachedFallbackBrushes(
    style: GradientTemplateStyle,
    width: Float,
    height: Float,
    intensity: Float,
    voidColor: Color,
    midColor: Color,
    luminousColor: Color
): CachedFallbackBrushes = when (style) {
    GradientTemplateStyle.AURORA_SILK -> {
        val brightMid = lerp(midColor, luminousColor, 0.52f)
        val peak = lerp(luminousColor, Color.White, 0.65f)
        CachedFallbackBrushes(
            baseWash = Brush.linearGradient(
                colors = listOf(ObsidianVoid, voidColor.copy(alpha = 0.92f), lerp(voidColor, midColor, 0.22f)),
                start = Offset(0f, 0f),
                end = Offset(width, height)
            ),
            plume1 = unitRadialBrush(midColor, 0.65f * intensity),
            plume2 = unitRadialBrush(brightMid, 0.44f * intensity),
            plume3 = unitRadialBrush(luminousColor, 0.52f * intensity),
            plume4 = unitRadialBrush(peak, 0.34f * intensity),
            grainAlpha = 0.03f
        )
    }
    GradientTemplateStyle.COBALT_STIPPLE -> {
        val ridgeTone = lerp(midColor, luminousColor, 0.50f)
        CachedFallbackBrushes(
            baseWash = Brush.linearGradient(
                colors = listOf(voidColor, ObsidianVoid, voidColor.copy(alpha = 0.94f)),
                start = Offset.Zero,
                end = Offset(width, height)
            ),
            plume1 = unitRadialBrush(midColor, 0.64f * intensity),
            plume2 = unitRadialBrush(ridgeTone, 0.42f * intensity),
            plume3 = unitRadialBrush(luminousColor, 0.38f * intensity),
            plume4 = unitRadialBrush(ObsidianVoid, 0.72f),
            grainAlpha = 0.14f
        )
    }
    GradientTemplateStyle.EMBER_RIBBON -> {
        val coolSky = Color(
            red = (voidColor.red * 0.88f).coerceIn(0f, 1f),
            green = (voidColor.green * 1.48f + 0.04f).coerceIn(0f, 1f),
            blue = (voidColor.blue * 1.62f + 0.05f).coerceIn(0f, 1f)
        )
        val deepEmber = lerp(midColor, luminousColor, 0.45f)
        CachedFallbackBrushes(
            baseWash = Brush.verticalGradient(
                colorStops = arrayOf(
                    0.0f to voidColor,
                    0.38f to coolSky.copy(alpha = 0.84f * intensity),
                    0.62f to midColor.copy(alpha = 0.52f * intensity),
                    0.86f to luminousColor.copy(alpha = 0.62f * intensity),
                    1.0f to deepEmber.copy(alpha = 0.72f * intensity)
                ),
                startY = 0f,
                endY = height.coerceAtLeast(1f)
            ),
            plume1 = unitRadialBrush(midColor, 0.46f * intensity),
            plume2 = unitRadialBrush(luminousColor, 0.60f * intensity),
            plume3 = unitRadialBrush(deepEmber, 0.50f * intensity),
            plume4 = unitRadialBrush(coolSky, 0.52f * intensity),
            grainAlpha = 0.09f
        )
    }
    GradientTemplateStyle.GOOGLE_PRISM -> CachedFallbackBrushes(
        baseWash = Brush.verticalGradient(colors = listOf(voidColor, ObsidianVoid)),
        plume1 = unitRadialBrush(lerp(Color(0xFF4285F4), midColor, 0.55f), 0.44f * intensity),
        plume2 = unitRadialBrush(lerp(Color(0xFF1E8E3E), luminousColor, 0.48f), 0.36f * intensity),
        plume3 = unitRadialBrush(lerp(Color(0xFFF9AB00), luminousColor, 0.35f), 0.24f * intensity),
        plume4 = unitRadialBrush(lerp(Color(0xFFD93025), midColor, 0.45f), 0.22f * intensity),
        grainAlpha = 0.05f
    )
}

private fun DrawScope.drawCachedCanvasFallback(
    style: GradientTemplateStyle,
    time: Float,
    brushes: CachedFallbackBrushes
) {
    val w = size.width
    val h = size.height
    val t = time * 0.32f
    val s = sin(t)
    val c = cos(t)

    drawRect(color = ObsidianVoid)
    drawRect(brush = brushes.baseWash)

    when (style) {
        GradientTemplateStyle.AURORA_SILK -> {
            drawUnitPlume(brushes.plume1, w * (0.55f + 0.18f * c), h * (0.48f + 0.12f * s), w * 0.74f, h * 0.25f, -30f + 5f * s)
            drawUnitPlume(brushes.plume2, w * (0.52f + 0.20f * cos(t * 0.9f)), h * (0.52f + 0.18f * sin(t * 0.7f)), w * 0.52f, h * 0.34f, -22f)
            drawUnitPlume(brushes.plume3, w * (0.64f - 0.22f * sin(t * 0.75f)), h * (0.38f + 0.20f * cos(t * 0.55f)), w * 0.38f, h * 0.16f, -34f)
            brushes.plume4?.let {
                drawUnitPlume(it, w * (0.64f - 0.22f * sin(t * 0.75f)), h * (0.38f + 0.20f * cos(t * 0.55f)), w * 0.20f, h * 0.09f, -34f)
            }
        }
        GradientTemplateStyle.COBALT_STIPPLE -> {
            drawUnitPlume(brushes.plume1, w * (0.52f + 0.10f * c), h * (0.48f + 0.08f * s), w * 0.74f, h * 0.30f, 34f + 5f * s)
            drawUnitPlume(brushes.plume2, w * (0.60f - 0.08f * s), h * (0.40f + 0.06f * c), w * 0.50f, h * 0.20f, 30f)
            drawUnitPlume(brushes.plume3, w * (0.66f - 0.09f * s), h * (0.34f + 0.07f * c), w * 0.42f, h * 0.15f, 26f)
            brushes.plume4?.let {
                drawUnitPlume(it, w * (0.15f + 0.06f * c), h * (0.18f + 0.05f * s), w * 0.48f, h * 0.36f, -18f)
            }
        }
        GradientTemplateStyle.EMBER_RIBBON -> {
            brushes.plume4?.let {
                drawUnitPlume(it, w * (0.28f + 0.09f * s), h * (0.22f + 0.05f * c), w * 0.62f, h * 0.34f, -10f)
            }
            drawUnitPlume(brushes.plume1, w * (0.56f + 0.12f * s), h * (0.58f + 0.06f * c), w * 0.68f, h * 0.24f, 6f + 4f * s)
            drawUnitPlume(brushes.plume2, w * (0.66f + 0.10f * c), h * (0.78f - 0.06f * s), w * 0.52f, h * 0.32f, -10f + 5f * c)
            drawUnitPlume(brushes.plume3, w * (0.34f - 0.10f * s), h * (0.88f - 0.04f * c), w * 0.56f, h * 0.28f, 12f - 4f * s)
        }
        GradientTemplateStyle.GOOGLE_PRISM -> {
            drawUnitPlume(brushes.plume1, w * (0.76f + 0.12f * c), h * (0.18f + 0.08f * s), w * 0.62f, h * 0.36f, 22f + 6f * s)
            drawUnitPlume(brushes.plume2, w * (0.18f + 0.12f * s), h * (0.44f + 0.09f * c), w * 0.56f, h * 0.34f, -28f + 6f * c)
            drawUnitPlume(brushes.plume3, w * (0.74f - 0.10f * s), h * (0.74f + 0.07f * c), w * 0.54f, h * 0.30f, 35f)
            brushes.plume4?.let {
                drawUnitPlume(it, w * (0.24f + 0.10f * c), h * (0.85f - 0.06f * s), w * 0.52f, h * 0.30f, -18f)
            }
        }
    }

    applyProceduralGrain(alpha = brushes.grainAlpha)
}

private fun DrawScope.drawCanvasFallbackDynamic(
    style: GradientTemplateStyle,
    time: Float,
    intensity: Float,
    voidColor: Color,
    midColor: Color,
    luminousColor: Color
) {
    val brushes = buildCachedFallbackBrushes(
        style = style,
        width = size.width,
        height = size.height,
        intensity = intensity,
        voidColor = voidColor,
        midColor = midColor,
        luminousColor = luminousColor
    )
    drawCachedCanvasFallback(style = style, time = time, brushes = brushes)
}

private fun DrawScope.drawUnitPlume(
    brush: Brush,
    cx: Float,
    cy: Float,
    radiusX: Float,
    radiusY: Float,
    rotationDeg: Float
) {
    val safeRx = radiusX.coerceAtLeast(1f)
    val safeRy = radiusY.coerceAtLeast(1f)
    withTransform({
        translate(left = cx, top = cy)
        rotate(degrees = rotationDeg, pivot = Offset.Zero)
        scale(scaleX = safeRx, scaleY = safeRy, pivot = Offset.Zero)
    }) {
        drawCircle(
            brush = brush,
            radius = 1f,
            center = Offset.Zero
        )
    }
}

private fun DrawScope.applyProceduralGrain(alpha: Float) {
    val brush = ProceduralGrainCache.grainBrush ?: return
    drawRect(
        brush = brush,
        size = Size(size.width, size.height),
        alpha = alpha.coerceIn(0f, 0.25f),
        blendMode = BlendMode.Softlight
    )
}
