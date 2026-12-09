package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.GradientTemplateStyle
import com.example.ui.theme.LocalAtmosphereChoice
import kotlinx.coroutines.delay

/**
 * Full-screen animated obsidian multi-color prism backdrop for the Home screen.
 * Respects the user's selected [LocalAtmosphereChoice] (defaulting to [GradientTemplateStyle.GOOGLE_PRISM]
 * in Auto mode). Zero per-frame composable recompositions.
 */
fun Modifier.everChangingHomeAuroraBackdrop(): Modifier = composed {
    val atmosphere = LocalAtmosphereChoice.current
    val resolved = atmosphere.resolve(GradientTemplateStyle.GOOGLE_PRISM)
    this.premiumGradientTemplate(
        style = resolved,
        intensity = 0.42f,
        scrimOverlay = false
    )
}

/**
 * Signature editorial dark hero container powered by the dual-path AGSL/Canvas template engine.
 * Respects [LocalAtmosphereChoice] and preserves optional [overrideColors] tinting for
 * era-, course-, and block-specific heroes while guaranteeing >= 7:1 text contrast.
 */
@Composable
fun AnimatedLivingPrismHero(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(28.dp),
    overrideColors: List<Color>? = null,
    templateStyle: GradientTemplateStyle = GradientTemplateStyle.AURORA_SILK,
    intensity: Float = 0.96f,
    showContours: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    val atmosphere = LocalAtmosphereChoice.current
    val resolvedStyle = atmosphere.resolve(templateStyle)
    // Only apply contextual tint overrides when Atmosphere is in AUTO mode so explicit template
    // picks (Aurora Silk, Cobalt Noir, Ember Ribbon, Google Prism) show their pure signature palette.
    val useOverrides = atmosphere.fixedTemplate == null && !overrideColors.isNullOrEmpty()

    PremiumTemplateHeroCard(
        style = resolvedStyle,
        modifier = modifier,
        shape = shape,
        intensity = intensity,
        scrimOverlay = true,
        voidTint = if (useOverrides) overrideColors?.getOrNull(0) else null,
        midTint = if (useOverrides) overrideColors?.getOrNull(1) else null,
        luminousTint = if (useOverrides) overrideColors?.getOrNull(2) else null,
        accentGlowColor = overrideColors?.getOrNull(1) ?: MaterialTheme.colorScheme.primary,
        showContours = showContours,
        content = content
    )
}

/**
 * Content-reactive dark ambient backdrop for Journey, Lesson, Timeline, Codex, and Thesis screens.
 * Smoothly morphs its template tint colors whenever the era, course, or lesson block changes,
 * while respecting the user's selected [LocalAtmosphereChoice].
 */
fun Modifier.contextualMultiColorBackdrop(
    colors: List<Color>,
    intensity: Float = 0.42f,
    preferredTemplate: GradientTemplateStyle = GradientTemplateStyle.GOOGLE_PRISM
): Modifier = composed {
    val atmosphere = LocalAtmosphereChoice.current
    val resolvedStyle = atmosphere.resolve(preferredTemplate)
    val useOverrides = atmosphere.fixedTemplate == null && colors.size >= 3
    val normalizedIntensity = (intensity * 0.45f).coerceIn(0.24f, 0.72f)

    this.premiumGradientTemplate(
        style = resolvedStyle,
        intensity = normalizedIntensity,
        scrimOverlay = false,
        voidTint = if (useOverrides) colors[0] else null,
        midTint = if (useOverrides) colors[1] else null,
        luminousTint = if (useOverrides) colors[2] else null
    )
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
 * Directional specular multi-color hairline border helper tuned for obsidian glass cards.
 */
fun Modifier.multiColorGradientBorder(
    colors: List<Color>,
    width: Dp = 1.15.dp,
    shape: Shape = RoundedCornerShape(24.dp),
    alpha: Float = 0.52f
): Modifier = this.border(
    width = width,
    brush = Brush.linearGradient(
        listOf(
            Color.White.copy(alpha = 0.18f),
            colors.firstOrNull()?.copy(alpha = alpha * 0.45f) ?: Color.White.copy(alpha = 0.08f),
            colors.lastOrNull()?.copy(alpha = alpha) ?: Color.White.copy(alpha = 0.16f)
        )
    ),
    shape = shape
)
