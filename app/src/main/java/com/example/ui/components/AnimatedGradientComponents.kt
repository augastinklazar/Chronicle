package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin

// 4 curated deep obsidian-jewel aurora worlds that continuously morph on the Home page
private val HomeAuroraObsidianKeyframes: List<List<Color>> = listOf(
    // 0: Deep Sapphire -> Abyssal Teal -> Forest Emerald -> Midnight Indigo
    listOf(Color(0xFF1D4ED8), Color(0xFF0E7490), Color(0xFF047857), Color(0xFF4338CA)),
    // 1: Dark Ruby -> Burnished Amber -> Deep Plum -> Abyssal Sky
    listOf(Color(0xFF9F1239), Color(0xFFB45309), Color(0xFF6B21A8), Color(0xFF0369A1)),
    // 2: Royal Indigo -> Deep Violet -> Dark Cyan -> Pine Emerald
    listOf(Color(0xFF3730A3), Color(0xFF5B21B6), Color(0xFF0E7490), Color(0xFF065F46)),
    // 3: Deep Emerald -> Peacock Teal -> Antique Bronze -> Cobalt Blue
    listOf(Color(0xFF065F46), Color(0xFF0F766E), Color(0xFF92400E), Color(0xFF1D4ED8))
)

// Velvet-dark jewel hero keyframes for AnimatedLivingPrismHero (high contrast with crisp white text)
private val HeroPrismObsidianKeyframes: List<List<Color>> = listOf(
    listOf(Color(0xFF0F285C), Color(0xFF0A3E4C), Color(0xFF281A5C), Color(0xFF0A4738)),
    listOf(Color(0xFF4E122B), Color(0xFF5C2B08), Color(0xFF32165C), Color(0xFF0B3B59)),
    listOf(Color(0xFF1B1959), Color(0xFF093E54), Color(0xFF0A402E), Color(0xFF4D1548)),
    listOf(Color(0xFF0A3D30), Color(0xFF0F2B5C), Color(0xFF471645), Color(0xFF593109))
)

private fun sampleMorphingPalette(keyframes: List<List<Color>>, progress: Float): List<Color> {
    val count = keyframes.size
    val scaled = ((progress % 1f) + 1f) % 1f * count
    val idxA = floor(scaled).toInt() % count
    val idxB = (idxA + 1) % count
    val fraction = scaled - floor(scaled)
    val smooth = fraction * fraction * (3f - 2f * fraction)
    val a = keyframes[idxA]
    val b = keyframes[idxB]
    return List(a.size) { i -> lerp(a[i], b[i], smooth) }
}

/**
 * Full-screen animated ever-changing dark-luxury multi-color mesh backdrop for the Home screen.
 * Deep obsidian base (#0B0C0E) illuminated by slowly morphing jewel-toned radial aurora blooms.
 * Reads animation state strictly inside [drawBehind] for zero per-frame composable recomposition.
 */
fun Modifier.everChangingHomeAuroraBackdrop(): Modifier = composed {
    val bg = MaterialTheme.colorScheme.background

    val infiniteTransition = rememberInfiniteTransition(label = "home_ever_changing_aurora")
    val colorCycleState = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 22000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "home_aurora_color_cycle"
    )
    val orbitState = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 16000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "home_aurora_orbit"
    )

    this
        .background(bg)
        .drawBehind {
            val w = size.width
            val h = size.height
            if (w <= 0f || h <= 0f) return@drawBehind

            val palette = sampleMorphingPalette(HomeAuroraObsidianKeyframes, colorCycleState.value)
            val theta = orbitState.value

            // Subtle dark obsidian chromatic atmosphere wash
            drawRect(
                brush = Brush.linearGradient(
                    colors = listOf(
                        palette[0].copy(alpha = 0.16f),
                        palette[1].copy(alpha = 0.10f),
                        Color.Transparent,
                        palette[2].copy(alpha = 0.11f)
                    ),
                    start = Offset(w * (0.15f + 0.15f * cos(theta)), 0f),
                    end = Offset(w * (0.85f - 0.15f * sin(theta)), h)
                )
            )

            // 4 drifting moody jewel aurora blooms
            drawAuroraOrb(
                color = palette[0],
                alpha = 0.30f,
                center = Offset(
                    w * (0.82f + 0.14f * cos(theta)),
                    h * (0.09f + 0.06f * sin(theta * 1.2f))
                ),
                radius = w * 0.86f
            )
            drawAuroraOrb(
                color = palette[1],
                alpha = 0.25f,
                center = Offset(
                    w * (0.14f + 0.14f * sin(theta)),
                    h * (0.30f + 0.08f * cos(theta))
                ),
                radius = w * 0.78f
            )
            drawAuroraOrb(
                color = palette[2],
                alpha = 0.24f,
                center = Offset(
                    w * (0.80f - 0.16f * sin(theta * 0.8f)),
                    h * (0.64f + 0.08f * cos(theta * 1.1f))
                ),
                radius = w * 0.80f
            )
            drawAuroraOrb(
                color = palette[3],
                alpha = 0.22f,
                center = Offset(
                    w * (0.20f + 0.12f * cos(theta * 1.3f)),
                    h * (0.90f - 0.06f * sin(theta))
                ),
                radius = w * 0.76f
            )
        }
}

/**
 * Ever-changing dark-velvet multi-color prism hero surface for the Home Page & Featured Heroes.
 * Continuously blends deep jewel-toned gradients with orbiting bokeh orbs and a subtle specular
 * dark-glass hairline border — keeping white typography ultra-crisp and effortlessly readable.
 */
@Composable
fun AnimatedLivingPrismHero(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(30.dp),
    overrideColors: List<Color>? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "living_prism_hero")
    val colorCycleState = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 16000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "prism_color_cycle"
    )
    val driftState = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "prism_drift"
    )

    val c0 by animateColorAsState(
        targetValue = overrideColors?.getOrNull(0) ?: Color(0xFF0F285C),
        animationSpec = tween(650),
        label = "prism_c0"
    )
    val c1 by animateColorAsState(
        targetValue = overrideColors?.getOrNull(1) ?: Color(0xFF0A3E4C),
        animationSpec = tween(650),
        label = "prism_c1"
    )
    val c2 by animateColorAsState(
        targetValue = overrideColors?.getOrNull(2) ?: Color(0xFF281A5C),
        animationSpec = tween(650),
        label = "prism_c2"
    )

    Box(
        modifier = modifier
            .clip(shape)
            .drawBehind {
                val w = size.width
                val h = size.height
                if (w <= 0f || h <= 0f) return@drawBehind

                val theta = driftState.value
                val activePalette = if (overrideColors != null) {
                    val shift = (sin(theta) + 1f) * 0.5f
                    // Deepen toward obsidian so contextual heroes stay moody & ultra-readable
                    val darkBase = Color(0xFF0A0D14)
                    val d0 = lerp(c0, darkBase, 0.24f)
                    val d1 = lerp(c1, darkBase, 0.24f)
                    val d2 = lerp(c2, darkBase, 0.24f)
                    listOf(
                        lerp(d0, d1, shift * 0.35f),
                        lerp(d1, d2, shift * 0.35f),
                        lerp(d2, d0, shift * 0.35f),
                        c1
                    )
                } else {
                    sampleMorphingPalette(HeroPrismObsidianKeyframes, colorCycleState.value)
                }

                // Deep velvet diagonal multi-color sweep
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(activePalette[0], activePalette[1], activePalette[2]),
                        start = Offset(w * (0.08f + 0.22f * cos(theta)), 0f),
                        end = Offset(w * (0.92f - 0.22f * sin(theta)), h)
                    )
                )

                // Orbiting luminous jewel glow orbs for dimensional depth
                drawAuroraOrb(
                    color = activePalette[3],
                    alpha = 0.44f,
                    center = Offset(
                        w * (0.84f + 0.14f * cos(theta)),
                        h * (0.18f + 0.16f * sin(theta))
                    ),
                    radius = w * 0.65f
                )
                drawAuroraOrb(
                    color = Color(0xFF8AB4F8),
                    alpha = 0.14f,
                    center = Offset(
                        w * (0.16f + 0.18f * sin(theta * 0.9f)),
                        h * (0.86f - 0.14f * cos(theta))
                    ),
                    radius = w * 0.52f
                )
                // Obsidian depth vignette ensuring crisp WCAG AAA white text across the whole card
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF07090E).copy(alpha = 0.18f),
                            Color(0xFF07090E).copy(alpha = 0.38f)
                        )
                    )
                )
            }
            .border(
                width = 1.15.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.26f),
                        Color.White.copy(alpha = 0.08f),
                        Color.White.copy(alpha = 0.18f)
                    )
                ),
                shape = shape
            ),
        content = content
    )
}

/**
 * Content-reactive dark ambient multi-color backdrop for Journey, Lesson, Timeline, Codex, and Thesis screens.
 * Smoothly morphs its deep jewel colors via [animateColorAsState] whenever the era, course, or lesson block changes.
 */
fun Modifier.contextualMultiColorBackdrop(
    colors: List<Color>,
    intensity: Float = 1f
): Modifier = composed {
    val target0 = colors.getOrElse(0) { Color(0xFF15438F) }
    val target1 = colors.getOrElse(1) { Color(0xFF0B5678) }
    val target2 = colors.getOrElse(2) { Color(0xFF4A2385) }

    val anim0 by animateColorAsState(targetValue = target0, animationSpec = tween(750), label = "ctx_bg_0")
    val anim1 by animateColorAsState(targetValue = target1, animationSpec = tween(750), label = "ctx_bg_1")
    val anim2 by animateColorAsState(targetValue = target2, animationSpec = tween(750), label = "ctx_bg_2")

    val infiniteTransition = rememberInfiniteTransition(label = "ctx_ambient_drift")
    val phaseState = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 18000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ctx_ambient_phase"
    )

    this.drawBehind {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@drawBehind

        val phase = phaseState.value
        val baseAlpha = 0.28f * intensity

        drawAuroraOrb(
            color = anim0,
            alpha = baseAlpha,
            center = Offset(w * (0.86f + 0.08f * cos(phase)), h * (0.08f + 0.04f * sin(phase))),
            radius = w * 0.84f
        )
        drawAuroraOrb(
            color = anim1,
            alpha = baseAlpha * 0.82f,
            center = Offset(w * (0.12f + 0.08f * sin(phase)), h * (0.44f + 0.06f * cos(phase))),
            radius = w * 0.74f
        )
        drawAuroraOrb(
            color = anim2,
            alpha = baseAlpha * 0.76f,
            center = Offset(w * (0.80f - 0.08f * sin(phase * 0.8f)), h * (0.84f - 0.05f * cos(phase))),
            radius = w * 0.76f
        )
    }
}

/**
 * Staggered spring-physics entrance reveal for cards and list items.
 * Delivers signature Google Material 3 Expressive upward glide + gentle scale-in.
 */
fun Modifier.staggeredMotionReveal(
    index: Int,
    key: Any? = Unit,
    staggerMs: Long = 55L,
    slideDistancePx: Float = 36f
): Modifier = composed {
    var visible by remember(key) { mutableStateOf(false) }
    LaunchedEffect(key) {
        delay((index.coerceAtMost(8)) * staggerMs)
        visible = true
    }
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 380, easing = FastOutSlowInEasing),
        label = "stagger_alpha_$index"
    )
    val offsetY by animateFloatAsState(
        targetValue = if (visible) 0f else slideDistancePx,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "stagger_y_$index"
    )
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.965f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "stagger_scale_$index"
    )
    this.graphicsLayer {
        this.alpha = alpha
        this.translationY = offsetY
        this.scaleX = scale
        this.scaleY = scale
    }
}

/**
 * Multi-color gradient hairline border helper tuned for dark obsidian cards.
 */
fun Modifier.multiColorGradientBorder(
    colors: List<Color>,
    width: Dp = 1.2.dp,
    shape: Shape = RoundedCornerShape(24.dp),
    alpha: Float = 0.65f
): Modifier = this.border(
    width = width,
    brush = Brush.linearGradient(colors.map { it.copy(alpha = alpha) }),
    shape = shape
)

private fun DrawScope.drawAuroraOrb(
    color: Color,
    alpha: Float,
    center: Offset,
    radius: Float
) {
    val safeRadius = radius.coerceAtLeast(1f)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                color.copy(alpha = alpha),
                color.copy(alpha = alpha * 0.36f),
                Color.Transparent
            ),
            center = center,
            radius = safeRadius
        ),
        radius = safeRadius,
        center = center
    )
}
