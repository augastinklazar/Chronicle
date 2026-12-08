package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.ui.theme.CormorantDisplayFamily
import com.example.ui.theme.DeepExhibitionCharcoal
import com.example.ui.theme.ExhibitionMarigold
import com.example.ui.theme.LocalChronicleDarkMode
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Tactile speckled vintage archival paper & quiet gallery backdrop.
 * Blends fine deterministic fiber flecks (bloom / ReVillage) with warm ambient light washes.
 */
@Composable
fun Modifier.vintagePaperBackdrop(): Modifier {
    val bg = MaterialTheme.colorScheme.background
    val ink = MaterialTheme.colorScheme.onBackground
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val isDark = LocalChronicleDarkMode.current

    val infiniteTransition = rememberInfiniteTransition(label = "paper_light_drift")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 22000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "paper_phase"
    )

    return this
        .background(bg)
        .drawBehind {
            val w = size.width
            val h = size.height
            val dx = cos(phase) * w * 0.06f
            val dy = sin(phase) * h * 0.03f

            // Subtle warm gallery sunlight bloom
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        secondary.copy(alpha = if (isDark) 0.14f else 0.12f),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.85f + dx, h * 0.10f + dy),
                    radius = w * 0.82f
                ),
                radius = w * 0.82f,
                center = Offset(w * 0.85f + dx, h * 0.10f + dy)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        primary.copy(alpha = if (isDark) 0.12f else 0.08f),
                        Color.Transparent
                    ),
                    center = Offset(w * 0.10f - dx, h * 0.62f - dy),
                    radius = w * 0.72f
                ),
                radius = w * 0.72f,
                center = Offset(w * 0.10f - dx, h * 0.62f - dy)
            )

            // Fine deterministic vintage paper speckles (tactile cotton rag texture)
            val cols = 16
            val rows = 28
            val cellW = w / cols
            val cellH = h / rows
            for (r in 0 until rows) {
                for (c in 0 until cols) {
                    val hash = ((r * 37 + c * 19 + 7) * 2654435761L) and 0xFFFF
                    val ox = (hash % 100) / 100f * cellW
                    val oy = ((hash / 100) % 100) / 100f * cellH
                    val dotAlpha = if (hash % 5L == 0L) {
                        if (isDark) 0.09f else 0.11f
                    } else {
                        if (isDark) 0.04f else 0.06f
                    }
                    drawCircle(
                        color = ink.copy(alpha = dotAlpha),
                        radius = if (hash % 4L == 0L) 1.55f else 0.9f,
                        center = Offset(c * cellW + ox, r * cellH + oy)
                    )
                }
            }
        }
}

/**
 * Hand-drawn style topographic contour terrain illustration inspired by ReVillage & editorial prints.
 */
@Composable
fun TopographicContourCanvas(
    lineColor: Color,
    modifier: Modifier = Modifier,
    ridgeCount: Int = 8,
    alphaBase: Float = 0.32f
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas

        for (i in 0 until ridgeCount) {
            val t = i.toFloat() / ridgeCount.toFloat()
            val baseY = h * (0.28f + t * 0.70f)
            val amp1 = h * (0.12f - t * 0.04f)
            val amp2 = h * (0.06f + (i % 3) * 0.02f)
            val path = Path()
            val steps = 36
            for (s in 0..steps) {
                val frac = s.toFloat() / steps.toFloat()
                val x = w * frac
                val y = baseY +
                    sin(frac * PI * 2.1 + i * 0.55).toFloat() * amp1 +
                    cos(frac * PI * 4.3 - i * 0.35).toFloat() * amp2
                if (s == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            drawPath(
                path = path,
                color = lineColor.copy(alpha = (alphaBase * (0.55f + t * 0.5f)).coerceIn(0.08f, 0.75f)),
                style = Stroke(width = if (i % 3 == 0) 1.6.dp.toPx() else 1.0.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        // Small organic contour ring peak on right ridge
        val peakX = w * 0.78f
        val peakY = h * 0.34f
        for (r in listOf(10f, 18f, 27f)) {
            drawOval(
                color = lineColor.copy(alpha = alphaBase * 0.7f),
                topLeft = Offset(peakX - r * 1.4f, peakY - r * 0.65f),
                size = androidx.compose.ui.geometry.Size(r * 2.8f, r * 1.3f),
                style = Stroke(width = 1.dp.toPx())
            )
        }
    }
}

/**
 * Circular archival ink stamp seal (inspired by the top-right 'bloom' coffee journal stamp).
 * Slowly rotates its outer dashed ring while keeping the center monogram crisp.
 */
@Composable
fun CircularArchivalStamp(
    topLabel: String = "CHRONICLE",
    bottomLabel: String = "ARCHIVE",
    inkColor: Color = MaterialTheme.colorScheme.onBackground,
    accentColor: Color = MaterialTheme.colorScheme.secondary,
    size: Dp = 64.dp,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "stamp_spin")
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 36000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "stamp_angle"
    )

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val r = this.size.minDimension / 2f
            val center = Offset(this.size.width / 2f, this.size.height / 2f)

            // Outer solid stamp rim
            drawCircle(
                color = inkColor.copy(alpha = 0.72f),
                radius = r - 1.5.dp.toPx(),
                center = center,
                style = Stroke(width = 1.4.dp.toPx())
            )
            // Slowly rotating notched ring
            rotate(degrees = angle, pivot = center) {
                drawCircle(
                    color = inkColor.copy(alpha = 0.42f),
                    radius = r - 5.5.dp.toPx(),
                    center = center,
                    style = Stroke(
                        width = 1.1.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 6f), 0f)
                    )
                )
                for (deg in 0 until 360 step 45) {
                    val rad = Math.toRadians(deg.toDouble())
                    val dot = Offset(
                        center.x + ((r - 3.5.dp.toPx()) * cos(rad)).toFloat(),
                        center.y + ((r - 3.5.dp.toPx()) * sin(rad)).toFloat()
                    )
                    drawCircle(
                        color = if (deg % 90 == 0) accentColor else inkColor.copy(alpha = 0.55f),
                        radius = if (deg % 90 == 0) 2.2f else 1.3f,
                        center = dot
                    )
                }
            }
            // Inner medallion circle
            drawCircle(
                color = accentColor.copy(alpha = 0.16f),
                radius = r * 0.48f,
                center = center
            )
            drawCircle(
                color = inkColor.copy(alpha = 0.65f),
                radius = r * 0.48f,
                center = center,
                style = Stroke(width = 1.dp.toPx())
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = topLabel.take(3),
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp, letterSpacing = 1.sp),
                color = inkColor,
                fontWeight = FontWeight.Bold
            )
            Icon(
                imageVector = Icons.Default.Explore,
                contentDescription = "$topLabel $bottomLabel archival stamp",
                tint = accentColor,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = bottomLabel.take(3),
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 7.sp, letterSpacing = 1.sp),
                color = inkColor.copy(alpha = 0.8f)
            )
        }
    }
}

/**
 * Tall arched museum/botanical print window with crisp ink outline and optional giant
 * overlapping Cormorant Garamond exhibition index numeral ('01', '02', etc.).
 */
@Composable
fun ArchedExhibitionFrame(
    modifier: Modifier = Modifier,
    indexNumeral: String? = null,
    borderColor: Color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.72f),
    numeralColor: Color = MaterialTheme.colorScheme.onBackground,
    content: @Composable BoxScope.() -> Unit
) {
    val archShape = RoundedCornerShape(
        topStartPercent = 50,
        topEndPercent = 50,
        bottomStartPercent = 8,
        bottomEndPercent = 8
    )
    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(archShape)
                .border(1.2.dp, borderColor, archShape),
            content = content
        )
        if (indexNumeral != null) {
            Text(
                text = indexNumeral,
                fontFamily = CormorantDisplayFamily,
                fontWeight = FontWeight.Normal,
                fontSize = 54.sp,
                lineHeight = 52.sp,
                color = numeralColor.copy(alpha = 0.90f),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 4.dp, top = 0.dp)
            )
        }
    }
}

data class ManilaFolderTabItem(
    val id: String,
    val label: String,
    val badge: String? = null,
    val stockColor: Color
)

/**
 * Physical stacked manila folder tabs (inspired directly by the 'bloom' GUJI / NYERI / HUILA UI).
 * Active tab lifts seamlessly into the foreground dossier sheet with tactile spring physics.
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
    val surfaceColor = MaterialTheme.colorScheme.surface
    val outlineColor = MaterialTheme.colorScheme.outline
    val inkColor = MaterialTheme.colorScheme.onSurface

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        horizontalArrangement = Arrangement.spacedBy((-6).dp),
        verticalAlignment = Alignment.Bottom
    ) {
        tabs.forEachIndexed { index, tab ->
            val isSelected = tab.id == selectedId
            val liftDp by animateDpAsState(
                targetValue = if (isSelected) 0.dp else 5.dp,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium
                ),
                label = "folder_tab_lift_$index"
            )
            val tabBg by animateColorAsState(
                targetValue = if (isSelected) surfaceColor else tab.stockColor,
                label = "folder_tab_bg_$index"
            )
            val tabShape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp, bottomStart = 0.dp, bottomEnd = 0.dp)

            Surface(
                shape = tabShape,
                color = tabBg,
                border = BorderStroke(
                    width = if (isSelected) 1.2.dp else 1.dp,
                    color = if (isSelected) outlineColor else outlineColor.copy(alpha = 0.7f)
                ),
                shadowElevation = if (isSelected) 2.dp else 0.dp,
                modifier = Modifier
                    .weight(1f)
                    .zIndex(if (isSelected) 10f else (tabs.size - index).toFloat())
                    .offset(y = liftDp)
                    .height(if (isSelected) 46.dp else 42.dp)
                    .clickable(role = Role.Tab) {
                        if (!isSelected) {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onSelect(tab.id)
                        }
                    }
                    .testTag("${testTagPrefix}_${tab.id}")
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = tab.label.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) inkColor else inkColor.copy(alpha = 0.72f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (!tab.badge.isNullOrBlank()) {
                        Text(
                            text = tab.badge,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                            color = if (isSelected) MaterialTheme.colorScheme.primary else inkColor.copy(alpha = 0.55f),
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

/**
 * Iconic Artmea-inspired Marigold / Terracotta Exhibition Ticket CTA strip
 * featuring archival barcode ticks, folio index, and crisp high-contrast action button.
 */
@Composable
fun ExhibitionTicketFooter(
    catalogCode: String,
    dateStamp: String,
    ctaText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    ticketColor: Color = ExhibitionMarigold,
    inkColor: Color = DeepExhibitionCharcoal
) {
    val haptic = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = ticketColor,
        modifier = modifier
            .fillMaxWidth()
            .tactileSpringPress(interactionSource)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button
            ) {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                onClick()
            }
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = catalogCode.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = inkColor.copy(alpha = 0.80f),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = dateStamp,
                    style = MaterialTheme.typography.labelSmall,
                    color = inkColor.copy(alpha = 0.85f),
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Crisp archival barcode rhythm marks
                Row(
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val widths = listOf(2.dp, 1.dp, 3.dp, 1.dp, 2.dp, 4.dp, 1.dp, 2.dp, 1.dp, 3.dp, 1.dp, 2.dp)
                    widths.forEach { w ->
                        Box(
                            modifier = Modifier
                                .width(w)
                                .height(22.dp)
                                .background(inkColor.copy(alpha = 0.82f))
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(
                        text = ctaText,
                        style = MaterialTheme.typography.titleMedium,
                        color = inkColor,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(inkColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = ticketColor,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

/**
 * Minimal museum catalog specification row with razor-thin horizontal rule (inspired by Image 5).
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
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.labelMedium,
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
 * Artmea-style delicate horizontal hairline interrupted by a centered museum star-dot.
 */
@Composable
fun HairlineCenterDotDivider(
    modifier: Modifier = Modifier,
    lineColor: Color = MaterialTheme.colorScheme.outline,
    dotColor: Color = MaterialTheme.colorScheme.onBackground
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = lineColor.copy(alpha = 0.7f)
        )
        Box(
            modifier = Modifier
                .padding(horizontal = 10.dp)
                .size(6.dp)
                .clip(CircleShape)
                .background(dotColor)
        )
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = lineColor.copy(alpha = 0.7f)
        )
    }
}
