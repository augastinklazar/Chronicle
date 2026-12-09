package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.HistoricalEra
import com.example.ui.theme.CormorantDisplayFamily
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.LocalReducedMotion
import com.example.ui.theme.eraAccentFor
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun InkHairlineCard(
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.84f),
    borderColor: Color = Color.Unspecified,
    accentColor: Color = MaterialTheme.colorScheme.primary,
    cornerRadius: Dp = 24.dp,
    gradientOverlay: Brush? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val resolvedBorder = when {
        borderColor == Color.Transparent -> null
        borderColor == Color.Unspecified -> BorderStroke(
            width = 1.dp,
            brush = Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.18f),
                    Color.White.copy(alpha = 0.06f),
                    accentColor.copy(alpha = 0.22f)
                )
            )
        )
        else -> BorderStroke(
            width = 1.dp,
            brush = Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.18f),
                    borderColor.copy(alpha = (borderColor.alpha * 0.45f).coerceIn(0.06f, 0.30f)),
                    borderColor.copy(alpha = borderColor.alpha.coerceAtLeast(0.24f))
                )
            )
        )
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(cornerRadius),
        color = containerColor,
        border = resolvedBorder,
        tonalElevation = 1.dp
    ) {
        val innerMod = if (gradientOverlay != null) {
            Modifier.background(gradientOverlay)
        } else {
            Modifier
        }
        Column(modifier = innerMod, content = content)
    }
}

@Composable
fun WaxSealBadge(
    icon: ImageVector,
    contentDescription: String,
    backgroundColor: Color,
    contentColor: Color,
    ringColor: Color,
    size: Dp = 54.dp,
    pulseHalo: Boolean = false,
    modifier: Modifier = Modifier
) {
    val reducedMotion = LocalReducedMotion.current
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        if (pulseHalo && !reducedMotion) {
            val infiniteTransition = rememberInfiniteTransition(label = "seal_pulse")
            val pulseScaleState = infiniteTransition.animateFloat(
                initialValue = 1.0f,
                targetValue = 1.15f,
                animationSpec = infiniteRepeatable(
                    animation = tween(durationMillis = 1900),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "seal_halo_scale"
            )
            val pulseAlphaState = infiniteTransition.animateFloat(
                initialValue = 0.36f,
                targetValue = 0f,
                animationSpec = infiniteRepeatable(
                    animation = tween(durationMillis = 1900),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "seal_halo_alpha"
            )
            Box(
                modifier = Modifier
                    .size(size)
                    .graphicsLayer {
                        val s = pulseScaleState.value
                        scaleX = s
                        scaleY = s
                        alpha = pulseAlphaState.value
                    }
                    .clip(CircleShape)
                    .background(ringColor)
            )
        }
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            backgroundColor,
                            backgroundColor.copy(alpha = 0.90f)
                        )
                    )
                )
                .border(2.dp, ringColor, CircleShape)
                .padding(4.dp)
                .border(1.dp, contentColor.copy(alpha = 0.38f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = contentColor,
                modifier = Modifier.size(size * 0.44f)
            )
        }
    }
}

/**
 * Exhibition-framed Era Illustration Banner inspired by Artmea arched botanical prints
 * and Historical Science showroom cards (giant serif numeral + arched gallery frame).
 */
@Composable
fun EraIllustrationBanner(
    era: HistoricalEra,
    isUnlocked: Boolean,
    isMastered: Boolean,
    modifier: Modifier = Modifier,
    parallaxOffsetPxProvider: () -> Float = { 0f }
) {
    val isDark = LocalChronicleDarkMode.current
    val reducedMotion = LocalReducedMotion.current
    val accent = eraAccentFor(era.id, isDark)
    val outlineColor = MaterialTheme.colorScheme.outline
    val surfaceColor = MaterialTheme.colorScheme.surface
    val inkColor = MaterialTheme.colorScheme.onSurface
    val numeral = era.orderIndex.toString().padStart(2, '0')

    val bannerWash = Brush.linearGradient(
        colors = listOf(
            accent.gradientStart.copy(alpha = if (isDark) 0.28f else 0.18f),
            accent.gradientMid.copy(alpha = if (isDark) 0.22f else 0.13f),
            accent.gradientEnd.copy(alpha = if (isDark) 0.20f else 0.14f)
        )
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(bannerWash)
            .padding(horizontal = 18.dp, vertical = 16.dp)
    ) {
        // Subtle Material 3 wave lines behind the artwork with 0.30x scroll parallax
        TopographicContourCanvas(
            lineColor = accent.gradientMid,
            ridgeCount = 4,
            alphaBase = 0.22f,
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
                .align(Alignment.BottomCenter)
                .graphicsLayer {
                    translationY = if (reducedMotion) 0f else (parallaxOffsetPxProvider() * 0.30f).coerceIn(-36f, 36f)
                }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier.weight(0.48f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = numeral,
                    fontFamily = CormorantDisplayFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 44.sp,
                    lineHeight = 46.sp,
                    color = accent.primary,
                    modifier = Modifier.graphicsLayer {
                        translationY = if (reducedMotion) 0f else (parallaxOffsetPxProvider() * 0.15f).coerceIn(-22f, 22f)
                    }
                )
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(
                            if (isMastered) {
                                Brush.horizontalGradient(
                                    listOf(MaterialTheme.colorScheme.tertiary, accent.gradientMid)
                                )
                            } else {
                                accent.horizontalBrush()
                            }
                        )
                ) {
                    Text(
                        text = if (isMastered) "Sealed · Era ${era.romanNumeral}" else "Era ${era.romanNumeral}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = era.dateRange,
                    style = MaterialTheme.typography.labelMedium,
                    color = inkColor.copy(alpha = 0.88f),
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = accent.paletteLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = accent.primary,
                    fontWeight = FontWeight.SemiBold
                )
            }

            ArchedExhibitionFrame(
                borderColor = accent.gradientMid.copy(alpha = 0.45f),
                modifier = Modifier
                    .weight(0.52f)
                    .aspectRatio(1.0f)
            ) {
                val grayscaleFilter = if (!isUnlocked) {
                    ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0.18f) })
                } else null

                if (era.bannerResId != null) {
                    Image(
                        painter = painterResource(id = era.bannerResId),
                        contentDescription = "${era.title} editorial exhibition print",
                        contentScale = ContentScale.Crop,
                        colorFilter = grayscaleFilter,
                        alpha = if (isUnlocked) 1f else 0.55f,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    ModernOrbitalCanvasArt(
                        inkColor = if (isUnlocked) inkColor else inkColor.copy(alpha = 0.45f),
                        accentColor = if (isUnlocked) accent.gradientStart else outlineColor,
                        secondaryColor = if (isUnlocked) accent.gradientEnd else outlineColor,
                        paperColor = surfaceColor,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                if (!isUnlocked) {
                    Surface(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(8.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = surfaceColor.copy(alpha = 0.92f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "Era preview",
                                tint = inkColor,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("CH. 1 OPEN", style = MaterialTheme.typography.labelSmall, color = inkColor)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ModernOrbitalCanvasArt(
    inkColor: Color,
    accentColor: Color,
    secondaryColor: Color,
    paperColor: Color,
    modifier: Modifier = Modifier
) {
    val reducedMotion = LocalReducedMotion.current
    val orbitAngleState = if (!reducedMotion) {
        val infiniteTransition = rememberInfiniteTransition(label = "orbital_banner")
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = (2f * PI).toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 16000, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "satellite_orbit"
        )
    } else {
        null
    }

    Canvas(
        modifier = modifier.background(
            Brush.linearGradient(
                colors = listOf(
                    paperColor,
                    accentColor.copy(alpha = 0.14f),
                    secondaryColor.copy(alpha = 0.18f)
                )
            )
        )
    ) {
        val orbitAngle = orbitAngleState?.value ?: 0.8f
        val cx = size.width * 0.5f
        val cy = size.height * 0.52f
        val radius = size.minDimension * 0.34f

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(secondaryColor.copy(alpha = 0.28f), Color.Transparent),
                center = Offset(cx, cy),
                radius = radius * 1.85f
            ),
            radius = radius * 1.85f,
            center = Offset(cx, cy)
        )

        drawCircle(
            color = secondaryColor.copy(alpha = 0.60f),
            radius = radius * 1.38f,
            center = Offset(cx, cy),
            style = Stroke(
                width = 1.6f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
            )
        )

        drawCircle(
            color = accentColor.copy(alpha = 0.16f),
            radius = radius,
            center = Offset(cx, cy)
        )
        drawCircle(
            color = inkColor.copy(alpha = 0.80f),
            radius = radius,
            center = Offset(cx, cy),
            style = Stroke(width = 2.0f)
        )

        for (lat in listOf(-0.55f, 0.0f, 0.55f)) {
            val y = cy + radius * lat
            val halfW = kotlin.math.sqrt((1f - lat * lat).coerceAtLeast(0f)) * radius
            drawLine(
                color = inkColor.copy(alpha = 0.45f),
                start = Offset(cx - halfW, y),
                end = Offset(cx + halfW, y),
                strokeWidth = if (lat == 0f) 1.8f else 1.1f
            )
        }

        val satX = cx + (radius * 1.38f * cos(orbitAngle))
        val satY = cy + (radius * 1.38f * sin(orbitAngle))
        drawCircle(color = secondaryColor.copy(alpha = 0.32f), radius = 14f, center = Offset(satX, satY))
        drawCircle(color = secondaryColor, radius = 7.5f, center = Offset(satX, satY))
        drawCircle(color = paperColor, radius = 3f, center = Offset(satX, satY))
    }
}
