package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.ChronicleMotion
import com.example.ui.theme.GoogleAmberDark
import com.example.ui.theme.GoogleBlue
import com.example.ui.theme.GoogleDisplayFamily
import com.example.ui.theme.GoogleGreen
import com.example.ui.theme.GoogleRed
import com.example.ui.theme.GoogleYellow
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.LocalReducedMotion
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Clean Google Material 3 Expressive backdrop with ultra-subtle ambient tonal washes.
 * Pre-caches radial brushes in [drawWithCache] and defers phase reads strictly to [onDrawBehind]
 * for zero per-frame composable recompositions.
 */
@Composable
fun Modifier.vintagePaperBackdrop(): Modifier {
    val bg = MaterialTheme.colorScheme.background
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val secondaryContainer = MaterialTheme.colorScheme.secondaryContainer
    val isDark = LocalChronicleDarkMode.current
    val reducedMotion = LocalReducedMotion.current

    val phaseState = if (!reducedMotion) {
        val infiniteTransition = rememberInfiniteTransition(label = "m3_ambient_drift")
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = (2f * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 26000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "m3_ambient_phase"
        )
    } else {
        null
    }

    return this
        .background(bg)
        .drawWithCache {
            val w = size.width
            val h = size.height
            val aura1Radius = (w * 0.85f).coerceAtLeast(1f)
            val aura2Radius = (w * 0.75f).coerceAtLeast(1f)

            val aura1Brush = Brush.radialGradient(
                colors = listOf(
                    primaryContainer.copy(alpha = if (isDark) 0.16f else 0.34f),
                    Color.Transparent
                ),
                center = Offset.Zero,
                radius = aura1Radius
            )
            val aura2Brush = Brush.radialGradient(
                colors = listOf(
                    secondaryContainer.copy(alpha = if (isDark) 0.12f else 0.24f),
                    Color.Transparent
                ),
                center = Offset.Zero,
                radius = aura2Radius
            )

            onDrawBehind {
                val phase = phaseState?.value ?: 0.5f
                val dx = cos(phase) * w * 0.05f
                val dy = sin(phase) * h * 0.025f

                translate(left = w * 0.86f + dx, top = h * 0.06f + dy) {
                    drawCircle(brush = aura1Brush, radius = aura1Radius, center = Offset.Zero)
                }
                translate(left = w * 0.12f - dx, top = h * 0.68f - dy) {
                    drawCircle(brush = aura2Brush, radius = aura2Radius, center = Offset.Zero)
                }
            }
        }
}

/**
 * Animated Google 4-color accent dot wave used in headers for lively Material 3 identity.
 */
@Composable
fun GoogleFourColorDots(
    modifier: Modifier = Modifier,
    dotSize: Dp = 6.dp
) {
    val reducedMotion = LocalReducedMotion.current
    val wavePhase = if (!reducedMotion) {
        val infiniteTransition = rememberInfiniteTransition(label = "google_dots_wave")
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = (2f * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 2800, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "google_dots_phase"
        )
    } else {
        null
    }
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        listOf(GoogleBlue, GoogleRed, GoogleYellow, GoogleGreen).forEachIndexed { idx, color ->
            Box(
                modifier = Modifier
                    .size(dotSize)
                    .then(
                        if (wavePhase != null) {
                            Modifier.graphicsLayer {
                                val wave = sin(wavePhase.value - idx * 0.7f)
                                translationY = -wave * 2.2f
                                val scale = 0.92f + (wave + 1f) * 0.08f
                                scaleX = scale
                                scaleY = scale
                            }
                        } else {
                            Modifier
                        }
                    )
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

/**
 * Subtle Material 3 organic wave contour backdrop for hero cards.
 * Pre-computes all ridge [Path] objects and [Stroke] inside [drawWithCache] for zero per-frame allocations.
 */
@Composable
fun TopographicContourCanvas(
    lineColor: Color,
    modifier: Modifier = Modifier,
    ridgeCount: Int = 6,
    alphaBase: Float = 0.12f
) {
    Spacer(
        modifier = modifier.drawWithCache {
            val w = size.width
            val h = size.height
            if (w <= 0f || h <= 0f || ridgeCount <= 0) {
                return@drawWithCache onDrawBehind {}
            }
            val stroke = Stroke(width = 1.1.dp.toPx(), cap = StrokeCap.Round)
            val steps = 32
            val ridges = List(ridgeCount) { i ->
                val t = i.toFloat() / ridgeCount.toFloat()
                val baseY = h * (0.34f + t * 0.62f)
                val amp1 = h * (0.10f - t * 0.03f)
                val amp2 = h * (0.04f + (i % 2) * 0.02f)
                val path = Path()
                for (s in 0..steps) {
                    val frac = s.toFloat() / steps.toFloat()
                    val x = w * frac
                    val y = baseY +
                        sin(frac * PI * 1.8 + i * 0.5).toFloat() * amp1 +
                        cos(frac * PI * 3.4 - i * 0.3).toFloat() * amp2
                    if (s == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                val color = lineColor.copy(alpha = (alphaBase * (0.5f + t * 0.45f)).coerceIn(0.04f, 0.24f))
                path to color
            }

            onDrawBehind {
                for (index in ridges.indices) {
                    val (path, color) = ridges[index]
                    drawPath(path = path, color = color, style = stroke)
                }
            }
        }
    )
}

/**
 * Material 3 Expressive Tonal Medallion Badge with smooth rotating accent orbital ring.
 * Caches ring geometry, [Stroke], and [PathEffect] via [drawWithCache] for zero per-frame allocations.
 */
@Composable
fun CircularArchivalStamp(
    topLabel: String = "CHRONICLE",
    bottomLabel: String = "M3",
    inkColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
    accentColor: Color = MaterialTheme.colorScheme.primary,
    size: Dp = 60.dp,
    modifier: Modifier = Modifier
) {
    val reducedMotion = LocalReducedMotion.current
    val angleState = if (!reducedMotion) {
        val infiniteTransition = rememberInfiniteTransition(label = "m3_badge_spin")
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 36000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "m3_badge_angle"
        )
    } else {
        null
    }

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Spacer(
            modifier = Modifier
                .fillMaxSize()
                .drawWithCache {
                    val r = (this.size.minDimension / 2f - 2.dp.toPx()).coerceAtLeast(1f)
                    val center = Offset(this.size.width / 2f, this.size.height / 2f)
                    val fillColor = accentColor.copy(alpha = 0.14f)
                    val borderColor = accentColor.copy(alpha = 0.32f)
                    val borderStroke = Stroke(width = 1.2.dp.toPx())
                    onDrawBehind {
                        drawCircle(color = fillColor, radius = r, center = center)
                        drawCircle(color = borderColor, radius = r, center = center, style = borderStroke)
                    }
                }
        )

        Spacer(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer { rotationZ = angleState?.value ?: 0f }
                .drawWithCache {
                    val r = (this.size.minDimension / 2f - 5.5.dp.toPx()).coerceAtLeast(1f)
                    val center = Offset(this.size.width / 2f, this.size.height / 2f)
                    val dashColor = accentColor.copy(alpha = 0.40f)
                    val dashStroke = Stroke(
                        width = 1.2.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 8f), 0f)
                    )
                    onDrawBehind {
                        drawCircle(color = dashColor, radius = r, center = center, style = dashStroke)
                    }
                }
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            Text(
                text = topLabel,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 8.sp,
                    lineHeight = 9.sp,
                    letterSpacing = 0.4.sp
                ),
                color = inkColor,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                softWrap = false
            )
            Icon(
                imageVector = Icons.Default.Explore,
                contentDescription = "$topLabel $bottomLabel badge",
                tint = accentColor,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = bottomLabel,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 7.sp,
                    lineHeight = 8.sp,
                    letterSpacing = 0.3.sp
                ),
                color = inkColor.copy(alpha = 0.82f),
                maxLines = 1,
                softWrap = false
            )
        }
    }
}

/**
 * Material 3 Expressive rounded media frame for era exhibition artwork.
 */
@Composable
fun ArchedExhibitionFrame(
    modifier: Modifier = Modifier,
    indexNumeral: String? = null,
    borderColor: Color = MaterialTheme.colorScheme.outlineVariant,
    numeralColor: Color = MaterialTheme.colorScheme.onSurface,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(22.dp)
    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(shape)
                .border(1.dp, borderColor.copy(alpha = 0.55f), shape),
            content = content
        )
        if (indexNumeral != null) {
            Text(
                text = indexNumeral,
                fontFamily = GoogleDisplayFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 44.sp,
                lineHeight = 46.sp,
                color = numeralColor.copy(alpha = 0.90f),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 8.dp, top = 4.dp)
            )
        }
    }
}

data class ManilaFolderTabItem(
    val id: String,
    val label: String,
    val badge: String? = null,
    val stockColor: Color,
    val gradientColors: List<Color>? = null,
    val showDotIndicator: Boolean = false,
    val dotColor: Color = GoogleAmberDark
)

private data class TabPillBounds(
    val xPx: Float,
    val widthPx: Int,
    val heightPx: Int
)

/**
 * Material 3 Expressive Segmented Pill Selector Strip.
 * Uses clean tonal containers, a spring-animated sliding pill indicator tracking measured tab bounds,
 * auto-scrolling for 5+ tabs, and tactile haptic feedback.
 */
@Composable
fun StackedManilaFolderTabs(
    tabs: List<ManilaFolderTabItem>,
    selectedId: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
    testTagPrefix: String = "folder_tab"
) {
    val haptic = LocalHapticFeedback.current
    val reducedMotion = LocalReducedMotion.current
    val density = LocalDensity.current
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val onPrimaryContainer = MaterialTheme.colorScheme.onPrimaryContainer
    val surfaceContainer = MaterialTheme.colorScheme.surfaceContainer
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant

    val useScrollable = tabs.size > 4
    val scrollState = rememberScrollState()
    val tabBounds = remember { mutableStateMapOf<String, TabPillBounds>() }
    val selectedTab = tabs.firstOrNull { it.id == selectedId }
    val selectedBounds = tabBounds[selectedId]

    val targetStartColor = selectedTab?.gradientColors?.firstOrNull() ?: primaryContainer
    val targetEndColor = selectedTab?.gradientColors?.lastOrNull() ?: primaryContainer
    val pillStartColor by animateColorAsState(
        targetValue = targetStartColor,
        animationSpec = ChronicleMotion.effectFast(),
        label = "m3_sliding_pill_start"
    )
    val pillEndColor by animateColorAsState(
        targetValue = targetEndColor,
        animationSpec = ChronicleMotion.effectFast(),
        label = "m3_sliding_pill_end"
    )

    val targetOffsetDp = with(density) { (selectedBounds?.xPx ?: 0f).toDp() }
    val targetWidthDp = with(density) { (selectedBounds?.widthPx ?: 0).toDp() }
    val targetHeightDp = with(density) { (selectedBounds?.heightPx ?: 0).toDp() }

    val animatedOffsetX by animateDpAsState(
        targetValue = targetOffsetDp,
        animationSpec = if (reducedMotion) tween(0) else ChronicleMotion.snappySpring(),
        label = "m3_sliding_pill_x"
    )
    val animatedWidth by animateDpAsState(
        targetValue = targetWidthDp,
        animationSpec = if (reducedMotion) tween(0) else ChronicleMotion.snappySpring(),
        label = "m3_sliding_pill_w"
    )

    LaunchedEffect(selectedId, selectedBounds, useScrollable) {
        if (useScrollable && selectedBounds != null) {
            val targetScroll = (selectedBounds.xPx - 48f).coerceAtLeast(0f).toInt()
            if (reducedMotion) {
                scrollState.scrollTo(targetScroll)
            } else {
                scrollState.animateScrollTo(targetScroll)
            }
        }
    }

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = surfaceContainer.copy(alpha = 0.84f),
        border = BorderStroke(
            width = 1.dp,
            brush = Brush.linearGradient(
                listOf(
                    Color.White.copy(alpha = 0.16f),
                    Color.White.copy(alpha = 0.05f),
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.20f)
                )
            )
        ),
        modifier = modifier.fillMaxWidth()
    ) {
        val containerModifier = if (useScrollable) {
            Modifier
                .fillMaxWidth()
                .horizontalScroll(scrollState)
                .padding(4.dp)
        } else {
            Modifier
                .fillMaxWidth()
                .padding(4.dp)
        }

        Box(modifier = containerModifier) {
            if (selectedBounds != null && targetWidthDp > 0.dp && targetHeightDp > 0.dp) {
                Box(
                    modifier = Modifier
                        .offset(x = animatedOffsetX)
                        .size(width = animatedWidth, height = targetHeightDp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.horizontalGradient(listOf(pillStartColor, pillEndColor))
                        )
                )
            }

            Row(
                modifier = if (useScrollable) Modifier else Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                tabs.forEachIndexed { index, tab ->
                    val isSelected = tab.id == selectedId
                    val hasMultiGradient = isSelected && !tab.gradientColors.isNullOrEmpty() && tab.gradientColors.size >= 2
                    val fallbackSelectedBg = isSelected && selectedBounds == null
                    val pillFg by animateColorAsState(
                        targetValue = when {
                            hasMultiGradient -> Color.White
                            isSelected -> onPrimaryContainer
                            else -> onSurfaceVariant
                        },
                        animationSpec = ChronicleMotion.effectFast(),
                        label = "m3_pill_fg_$index"
                    )

                    val itemMod = if (useScrollable) {
                        Modifier
                            .heightIn(min = 48.dp)
                            .clip(RoundedCornerShape(20.dp))
                    } else {
                        Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .clip(RoundedCornerShape(20.dp))
                    }

                    Box(
                        modifier = itemMod
                            .onGloballyPositioned { coords ->
                                val next = TabPillBounds(
                                    xPx = coords.positionInParent().x,
                                    widthPx = coords.size.width,
                                    heightPx = coords.size.height
                                )
                                if (tabBounds[tab.id] != next) {
                                    tabBounds[tab.id] = next
                                }
                            }
                            .then(
                                if (fallbackSelectedBg) {
                                    if (hasMultiGradient) {
                                        Modifier.background(Brush.horizontalGradient(tab.gradientColors!!))
                                    } else {
                                        Modifier.background(primaryContainer)
                                    }
                                } else {
                                    Modifier
                                }
                            )
                            .clickable(role = Role.Tab) {
                                if (!isSelected) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onSelect(tab.id)
                                }
                            }
                            .testTag("${testTagPrefix}_${tab.id}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = pillFg,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (tab.showDotIndicator) {
                                    Box(
                                        modifier = Modifier
                                            .size(5.dp)
                                            .clip(CircleShape)
                                            .background(tab.dotColor)
                                    )
                                }
                            }
                            if (!tab.badge.isNullOrBlank()) {
                                Text(
                                    text = tab.badge,
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                                    color = when {
                                        hasMultiGradient -> Color.White.copy(alpha = 0.88f)
                                        isSelected -> MaterialTheme.colorScheme.primary
                                        else -> onSurfaceVariant.copy(alpha = 0.78f)
                                    },
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Material 3 Expressive Filled Pill Action Strip.
 * Supports rich multi-color linear gradient fills with tactile spring press feedback.
 */
@Composable
fun ExhibitionTicketFooter(
    catalogCode: String,
    dateStamp: String,
    ctaText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    ticketColor: Color = MaterialTheme.colorScheme.primary,
    inkColor: Color = MaterialTheme.colorScheme.onPrimary,
    gradientColors: List<Color>? = null,
    leadingIcon: ImageVector? = null
) {
    val haptic = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(22.dp)
    val useGradient = !gradientColors.isNullOrEmpty() && gradientColors.size >= 2

    Box(
        modifier = modifier
            .fillMaxWidth()
            .tactileSpringPress(interactionSource)
            .clip(shape)
            .then(
                if (useGradient) {
                    Modifier.background(Brush.horizontalGradient(gradientColors!!))
                } else {
                    Modifier.background(ticketColor)
                }
            )
            .border(
                width = 1.dp,
                color = inkColor.copy(alpha = 0.18f),
                shape = shape
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button
            ) {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                onClick()
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (leadingIcon != null) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(inkColor.copy(alpha = 0.18f))
                        .border(1.dp, inkColor.copy(alpha = 0.30f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = leadingIcon,
                        contentDescription = null,
                        tint = inkColor,
                        modifier = Modifier.size(19.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "$catalogCode · $dateStamp",
                    style = MaterialTheme.typography.labelSmall,
                    color = inkColor.copy(alpha = 0.84f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = ctaText,
                    style = MaterialTheme.typography.titleMedium,
                    color = inkColor,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(inkColor.copy(alpha = 0.18f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = ctaText,
                    tint = inkColor,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

/**
 * Clean Material 3 key-value specification row with soft outlineVariant divider.
 */
@Composable
fun EditorialSpecRuleRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    valueColor: Color = MaterialTheme.colorScheme.onSurface
) {
    Column(modifier = modifier.fillMaxWidth()) {
        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 9.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                color = valueColor,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.End,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Clean Material 3 subtle horizontal section divider.
 */
@Composable
fun HairlineCenterDotDivider(
    modifier: Modifier = Modifier,
    lineColor: Color = MaterialTheme.colorScheme.outlineVariant,
    dotColor: Color = MaterialTheme.colorScheme.primary
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = lineColor.copy(alpha = 0.50f)
        )
        Box(
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .size(width = 16.dp, height = 3.dp)
                .clip(CircleShape)
                .background(dotColor.copy(alpha = 0.55f))
        )
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = lineColor.copy(alpha = 0.50f)
        )
    }
}
