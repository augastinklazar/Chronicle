package com.example.ui.components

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.HistoricalEra
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun Modifier.parchmentGrainBackdrop(): Modifier {
    val bg = MaterialTheme.colorScheme.background
    val grainTint = MaterialTheme.colorScheme.outline.copy(alpha = 0.22f)
    return this
        .background(bg)
        .drawBehind {
            // Subtle archival folio grid & fiber marks
            val step = 48.dp.toPx()
            var y = step
            while (y < size.height) {
                drawLine(
                    color = grainTint.copy(alpha = 0.08f),
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1f
                )
                y += step
            }
            // Delicate deterministic parchment flecks
            val cols = 14
            val rows = 24
            val dx = size.width / cols
            val dy = size.height / rows
            for (r in 0 until rows) {
                for (c in 0 until cols) {
                    val hash = ((r * 31 + c * 17) * 2654435761L) and 0xFFFF
                    val ox = (hash % 100) / 100f * dx
                    val oy = ((hash / 100) % 100) / 100f * dy
                    drawCircle(
                        color = grainTint.copy(alpha = 0.12f),
                        radius = if (hash % 3L == 0L) 1.5f else 0.9f,
                        center = Offset(c * dx + ox, r * dy + oy)
                    )
                }
            }
        }
}

@Composable
fun InkHairlineCard(
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    borderColor: Color = MaterialTheme.colorScheme.outline,
    cornerRadius: Dp = 10.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(cornerRadius),
        color = containerColor,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = 0.dp
    ) {
        Column(content = content)
    }
}

@Composable
fun TelemetryPill(
    icon: ImageVector,
    label: String,
    tint: Color,
    containerColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = containerColor,
        border = BorderStroke(1.dp, tint.copy(alpha = 0.28f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = tint,
                fontWeight = FontWeight.SemiBold
            )
        }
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
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(backgroundColor)
            .border(2.dp, ringColor, CircleShape)
            .padding(4.dp)
            .border(1.dp, contentColor.copy(alpha = 0.35f), CircleShape),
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

@Composable
fun EraIllustrationBanner(
    era: HistoricalEra,
    isUnlocked: Boolean,
    isMastered: Boolean,
    modifier: Modifier = Modifier
) {
    val outlineColor = MaterialTheme.colorScheme.outline
    val surfaceColor = MaterialTheme.colorScheme.surface
    val inkColor = MaterialTheme.colorScheme.onSurface
    val vermilion = MaterialTheme.colorScheme.primary
    val bronze = MaterialTheme.colorScheme.secondary
    val sage = MaterialTheme.colorScheme.tertiary

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 8.5f)
            .clip(RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        val grayscaleFilter = if (!isUnlocked) {
            ColorFilter.colorMatrix(ColorMatrix().apply { setToSaturation(0.15f) })
        } else null

        if (era.bannerResId != null) {
            Image(
                painter = painterResource(id = era.bannerResId),
                contentDescription = "${era.title} editorial woodblock illustration",
                contentScale = ContentScale.Crop,
                colorFilter = grayscaleFilter,
                alpha = if (isUnlocked) 1f else 0.55f,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            // Bespoke Era V Archival Celestial Meridian & Interconnected Globe Engraving
            ModernOrbitalCanvasArt(
                inkColor = if (isUnlocked) inkColor else inkColor.copy(alpha = 0.45f),
                accentColor = if (isUnlocked) vermilion else outlineColor,
                bronzeColor = if (isUnlocked) bronze else outlineColor,
                paperColor = surfaceColor,
                modifier = Modifier.fillMaxSize()
            )
        }

        // Bottom subtle vignette for crisp badge readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Transparent,
                            surfaceColor.copy(alpha = 0.88f)
                        )
                    )
                )
        )

        // Roman Numeral Hanko Seal top-left
        Surface(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(12.dp),
            shape = RoundedCornerShape(6.dp),
            color = if (isMastered) sage else if (isUnlocked) vermilion else MaterialTheme.colorScheme.surfaceVariant,
            border = BorderStroke(1.dp, surfaceColor.copy(alpha = 0.7f))
        ) {
            Text(
                text = "ERA ${era.romanNumeral}",
                style = MaterialTheme.typography.labelMedium,
                color = if (isUnlocked || isMastered) surfaceColor else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
            )
        }

        // Date Range Stamp top-right
        Surface(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(12.dp),
            shape = RoundedCornerShape(6.dp),
            color = surfaceColor.copy(alpha = 0.92f),
            border = BorderStroke(1.dp, outlineColor)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (!isUnlocked) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Locked era",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                }
                Text(
                    text = era.dateRange,
                    style = MaterialTheme.typography.labelSmall,
                    color = inkColor
                )
            }
        }
    }
}

@Composable
private fun ModernOrbitalCanvasArt(
    inkColor: Color,
    accentColor: Color,
    bronzeColor: Color,
    paperColor: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.background(paperColor)) {
        val cx = size.width * 0.5f
        val cy = size.height * 0.52f
        val radius = size.minDimension * 0.36f

        // Background engraved longitude hatch lines
        val step = size.width / 18f
        for (i in 1 until 18) {
            drawLine(
                color = inkColor.copy(alpha = 0.08f),
                start = Offset(i * step, 0f),
                end = Offset(i * step, size.height),
                strokeWidth = 1f
            )
        }

        // Concentric orbital rings
        drawCircle(
            color = bronzeColor.copy(alpha = 0.45f),
            radius = radius * 1.45f,
            center = Offset(cx, cy),
            style = Stroke(
                width = 1.6f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
            )
        )
        drawCircle(
            color = inkColor.copy(alpha = 0.22f),
            radius = radius * 1.85f,
            center = Offset(cx, cy),
            style = Stroke(width = 1.2f)
        )

        // Central engraved globe
        drawCircle(
            color = bronzeColor.copy(alpha = 0.14f),
            radius = radius,
            center = Offset(cx, cy)
        )
        drawCircle(
            color = inkColor.copy(alpha = 0.8f),
            radius = radius,
            center = Offset(cx, cy),
            style = Stroke(width = 2.4f)
        )

        // Latitude parallels
        for (lat in listOf(-0.55f, -0.25f, 0.0f, 0.25f, 0.55f)) {
            val y = cy + radius * lat
            val halfW = kotlin.math.sqrt((1f - lat * lat).coerceAtLeast(0f)) * radius
            drawLine(
                color = inkColor.copy(alpha = 0.45f),
                start = Offset(cx - halfW, y),
                end = Offset(cx + halfW, y),
                strokeWidth = if (lat == 0f) 2f else 1.2f
            )
        }

        // Meridians & compass ticks
        for (angleDeg in 0 until 360 step 30) {
            val rad = Math.toRadians(angleDeg.toDouble())
            val start = Offset(
                cx + (radius * 1.04f * cos(rad)).toFloat(),
                cy + (radius * 1.04f * sin(rad)).toFloat()
            )
            val end = Offset(
                cx + (radius * 1.15f * cos(rad)).toFloat(),
                cy + (radius * 1.15f * sin(rad)).toFloat()
            )
            drawLine(
                color = inkColor.copy(alpha = 0.5f),
                start = start,
                end = end,
                strokeWidth = if (angleDeg % 90 == 0) 2.5f else 1.2f
            )
        }

        // Orbital satellite / Voyager sun disc accent
        val satX = cx + radius * 1.45f * 0.72f
        val satY = cy - radius * 1.45f * 0.68f
        drawCircle(
            color = accentColor,
            radius = 10f,
            center = Offset(satX, satY)
        )
        drawCircle(
            color = paperColor,
            radius = 4f,
            center = Offset(satX, satY)
        )

        // Telegraph / radio arc waves on left
        val leftX = size.width * 0.16f
        val leftY = cy
        for (r in listOf(22f, 40f, 58f)) {
            drawCircle(
                color = accentColor.copy(alpha = 0.35f),
                radius = r,
                center = Offset(leftX, leftY),
                style = Stroke(width = 1.6f)
            )
        }
        drawCircle(color = inkColor, radius = 5f, center = Offset(leftX, leftY))
    }
}
