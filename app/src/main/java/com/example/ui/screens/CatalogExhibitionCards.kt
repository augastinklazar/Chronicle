package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.CourseRegistry
import com.example.model.MainTopic
import com.example.model.SubtopicCourse
import com.example.ui.components.PremiumTemplateHeroCard
import com.example.ui.components.premiumGradientTemplate
import com.example.ui.components.tactileSpringPress
import com.example.ui.theme.CatalogSlotAppearance
import com.example.ui.theme.CormorantDisplayFamily
import com.example.ui.theme.FrauncesDisplayFamily
import com.example.ui.theme.GoogleSansBodyFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalAtmosphereChoice
import com.example.ui.theme.ObsidianContainer
import com.example.ui.theme.ObsidianContainerHigh
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PlayfairDisplayFamily
import com.example.ui.theme.PlusJakartaSansFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Tier 2: Frosted obsidian quick-resume dock for one-tap continuation of the active course.
 */
@Composable
internal fun ContinueExpeditionDock(
    courseTitle: String,
    nextLessonTitle: String,
    isFirstChapter: Boolean,
    slotAppearance: CatalogSlotAppearance,
    onResume: () -> Unit,
    modifier: Modifier = Modifier
) {
    val atmosphere = LocalAtmosphereChoice.current
    val useCustomPalette = atmosphere.fixedTemplate == null
    val spec = slotAppearance.palette
    val resolvedStyle = atmosphere.resolve(spec.template)
    val interactionSource = remember { MutableInteractionSource() }
    val dockShape = RoundedCornerShape(22.dp)

    Surface(
        shape = dockShape,
        color = ObsidianContainer.copy(alpha = 0.88f),
        border = BorderStroke(
            width = 1.dp,
            brush = Brush.linearGradient(
                listOf(
                    Color.White.copy(alpha = 0.18f),
                    Color.White.copy(alpha = 0.05f),
                    spec.luminousColor.copy(alpha = 0.30f)
                )
            )
        ),
        modifier = modifier
            .fillMaxWidth()
            .tactileSpringPress(interactionSource)
            .clip(dockShape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onResume
            )
            .testTag("catalog_quick_resume_dock")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Live animated vertical gradient accent pill
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(42.dp)
                    .clip(CircleShape)
                    .premiumGradientTemplate(
                        style = resolvedStyle,
                        intensity = 1.0f,
                        scrimOverlay = false,
                        voidTint = if (useCustomPalette) spec.voidColor else null,
                        midTint = if (useCustomPalette) spec.midColor else null,
                        luminousTint = if (useCustomPalette) spec.luminousColor else null,
                        phaseOffset = slotAppearance.phaseOffset + 3.1f
                    )
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = if (isFirstChapter) "Start your first chapter" else "Pick up where you left off",
                    style = MaterialTheme.typography.labelMedium,
                    fontFamily = PlusJakartaSansFamily,
                    color = spec.luminousColor,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1
                )
                Text(
                    text = "$courseTitle · $nextLessonTitle",
                    style = MaterialTheme.typography.titleSmall,
                    fontFamily = PlusJakartaSansFamily,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(spec.luminousColor, spec.midColor)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = if (isFirstChapter) "Start $courseTitle" else "Continue $courseTitle",
                    tint = ObsidianVoid,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

/**
 * Tier 3: Full-bleed parameterized shader-backed poster card for live courses.
 */
@Composable
internal fun FlagshipExhibitionPosterCard(
    course: SubtopicCourse,
    completedLessons: Int,
    totalLessons: Int,
    isCurrentlyActive: Boolean,
    slotAppearance: CatalogSlotAppearance,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val atmosphere = LocalAtmosphereChoice.current
    val spec = slotAppearance.palette
    val resolvedTemplate = atmosphere.resolve(spec.template)
    val useCourseTints = atmosphere.fixedTemplate == null
    val progressFraction = (completedLessons.toFloat() / totalLessons.coerceAtLeast(1).toFloat())
        .coerceIn(0f, 1f)
    val interactionSource = remember { MutableInteractionSource() }
    val isIndianHistory = course.id == CourseRegistry.COURSE_INDIAN_HISTORY
    val isIndianPolity = course.id == CourseRegistry.COURSE_INDIAN_POLITY

    PremiumTemplateHeroCard(
        style = resolvedTemplate,
        shape = RoundedCornerShape(28.dp),
        intensity = 1.0f,
        scrimOverlay = true,
        voidTint = if (useCourseTints) spec.voidColor else null,
        midTint = if (useCourseTints) spec.midColor else null,
        luminousTint = if (useCourseTints) spec.luminousColor else null,
        phaseOffset = slotAppearance.phaseOffset,
        accentGlowColor = spec.luminousColor,
        showContours = false,
        modifier = modifier
            .fillMaxWidth()
            .tactileSpringPress(interactionSource)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick
            )
            .testTag("catalog_course_${course.id}")
    ) {
        // Subtle procedural editorial motif (0.14f alpha) anchored in the top-right corner
        when {
            isIndianPolity -> ConstitutionalPillarSealMotif(
                modifier = Modifier
                    .size(164.dp)
                    .align(Alignment.TopEnd)
                    .padding(top = 6.dp, end = 6.dp)
            )
            isIndianHistory -> MonsoonMandalaCompassMotif(
                modifier = Modifier
                    .size(164.dp)
                    .align(Alignment.TopEnd)
                    .padding(top = 6.dp, end = 6.dp)
            )
            else -> OrbitalMeridianAstrolabeMotif(
                modifier = Modifier
                    .size(164.dp)
                    .align(Alignment.TopEnd)
                    .padding(top = 6.dp, end = 6.dp)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top row: Era/Module + Chapter count pill + optional Active indicator
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = ObsidianVoid.copy(alpha = 0.44f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.20f))
                ) {
                    val unitLabel = if (course.mainTopicId == "polity") "modules" else "eras"
                    Text(
                        text = "${course.eraCount} $unitLabel · ${course.lessonCount} chapters",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontFeatureSettings = "tnum"
                        ),
                        color = Color.White.copy(alpha = 0.92f),
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
                    )
                }

                if (isCurrentlyActive) {
                    ActivePulseBadge(accentColor = spec.luminousColor)
                }
            }

            // Middle: Expressive Fraunces Serif Title + crisp 1-line description
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(
                    text = course.title,
                    fontFamily = FrauncesDisplayFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 26.sp,
                    lineHeight = 31.sp,
                    letterSpacing = (-0.25).sp,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = course.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    fontFamily = GoogleSansBodyFamily,
                    color = Color.White.copy(alpha = 0.86f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Segmented Era Progress Bar with tabular numerals
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$completedLessons / $totalLessons completed",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontFeatureSettings = "tnum"
                        ),
                        color = Color.White.copy(alpha = 0.82f)
                    )
                    Text(
                        text = "${(progressFraction * 100).toInt()}%",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontFeatureSettings = "tnum"
                        ),
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }

                SegmentedEraMilestoneBar(
                    eraCount = course.eraCount,
                    progressFraction = progressFraction,
                    fillColor = Color.White,
                    accentColor = spec.luminousColor
                )
            }

            // Friendly tactile frosted CTA pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.32f))
                ) {
                    Row(
                        modifier = Modifier
                            .heightIn(min = 42.dp)
                            .padding(horizontal = 18.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (completedLessons > 0) "Continue" else "Start",
                            style = MaterialTheme.typography.labelLarge,
                            fontFamily = PlusJakartaSansFamily,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open ${course.title}",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ActivePulseBadge(accentColor: Color) {
    val transition = rememberInfiniteTransition(label = "active_dot_pulse")
    val pulseState = transition.animateFloat(
        initialValue = 0.55f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "active_dot_alpha"
    )

    Surface(
        shape = CircleShape,
        color = ObsidianVoid.copy(alpha = 0.52f),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.55f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .graphicsLayer {
                        val p = pulseState.value
                        alpha = p
                        scaleX = 0.85f + p * 0.25f
                        scaleY = 0.85f + p * 0.25f
                    }
                    .clip(CircleShape)
                    .background(accentColor)
            )
            Text(
                text = "Active",
                style = MaterialTheme.typography.labelSmall,
                fontFamily = PlusJakartaSansFamily,
                color = Color.White,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun SegmentedEraMilestoneBar(
    eraCount: Int,
    progressFraction: Float,
    fillColor: Color,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val segments = eraCount.coerceAtLeast(1)
    val scaledProgress = progressFraction.coerceIn(0f, 1f) * segments

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 0 until segments) {
            val segmentFill = (scaledProgress - i).coerceIn(0f, 1f)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(5.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.18f))
            ) {
                if (segmentFill > 0.01f) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(segmentFill)
                            .fillMaxHeight()
                            .clip(CircleShape)
                            .background(
                                Brush.horizontalGradient(
                                    listOf(accentColor, fillColor)
                                )
                            )
                    )
                }
            }
        }
    }
}

/**
 * Procedural World History motif: minimalist orbital meridians & astrolabe concentric arcs at 0.14f alpha.
 */
@Composable
private fun OrbitalMeridianAstrolabeMotif(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width * 0.62f
        val cy = size.height * 0.36f
        val r = size.minDimension * 0.44f
        val ink = Color.White.copy(alpha = 0.14f)
        val dashInk = Color.White.copy(alpha = 0.10f)

        drawCircle(color = ink, radius = r, center = Offset(cx, cy), style = Stroke(width = 1.15.dp.toPx()))
        drawCircle(
            color = dashInk,
            radius = r * 0.76f,
            center = Offset(cx, cy),
            style = Stroke(
                width = 1.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
            )
        )
        drawCircle(color = ink, radius = r * 0.46f, center = Offset(cx, cy), style = Stroke(width = 1.dp.toPx()))

        drawOval(
            color = ink,
            topLeft = Offset(cx - r * 0.42f, cy - r),
            size = Size(r * 0.84f, r * 2f),
            style = Stroke(width = 1.dp.toPx())
        )
        drawOval(
            color = dashInk,
            topLeft = Offset(cx - r, cy - r * 0.36f),
            size = Size(r * 2f, r * 0.72f),
            style = Stroke(width = 1.dp.toPx())
        )

        drawLine(color = dashInk, start = Offset(cx - r * 1.15f, cy), end = Offset(cx + r * 1.15f, cy), strokeWidth = 0.9.dp.toPx())
        drawLine(color = dashInk, start = Offset(cx, cy - r * 1.15f), end = Offset(cx, cy + r * 1.15f), strokeWidth = 0.9.dp.toPx())

        val nodeAngle = -PI / 5.0
        val nx = cx + (r * 0.76f * cos(nodeAngle)).toFloat()
        val ny = cy + (r * 0.76f * sin(nodeAngle)).toFloat()
        drawCircle(color = Color.White.copy(alpha = 0.24f), radius = 3.2.dp.toPx(), center = Offset(nx, ny))
        drawCircle(color = Color.White.copy(alpha = 0.18f), radius = 2.4.dp.toPx(), center = Offset(cx, cy))
    }
}

/**
 * Procedural Indian History motif: geometric monsoon-compass & stepped-mandala radial arcs at 0.14f alpha.
 */
@Composable
private fun MonsoonMandalaCompassMotif(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width * 0.62f
        val cy = size.height * 0.36f
        val r = size.minDimension * 0.44f
        val ink = Color.White.copy(alpha = 0.14f)
        val softInk = Color.White.copy(alpha = 0.10f)

        drawCircle(color = ink, radius = r, center = Offset(cx, cy), style = Stroke(width = 1.15.dp.toPx()))
        drawCircle(color = softInk, radius = r * 0.68f, center = Offset(cx, cy), style = Stroke(width = 1.dp.toPx()))
        drawCircle(color = ink, radius = r * 0.34f, center = Offset(cx, cy), style = Stroke(width = 1.dp.toPx()))

        for (i in 0 until 8) {
            val angle = i * (PI / 4.0)
            val inner = if (i % 2 == 0) r * 0.20f else r * 0.34f
            val outer = if (i % 2 == 0) r * 1.08f else r * 0.86f
            drawLine(
                color = if (i % 2 == 0) ink else softInk,
                start = Offset(cx + (inner * cos(angle)).toFloat(), cy + (inner * sin(angle)).toFloat()),
                end = Offset(cx + (outer * cos(angle)).toFloat(), cy + (outer * sin(angle)).toFloat()),
                strokeWidth = 1.dp.toPx(),
                cap = StrokeCap.Round
            )
        }

        val diamond = Path().apply {
            moveTo(cx, cy - r * 0.68f)
            lineTo(cx + r * 0.68f, cy)
            lineTo(cx, cy + r * 0.68f)
            lineTo(cx - r * 0.68f, cy)
            close()
        }
        drawPath(path = diamond, color = ink, style = Stroke(width = 1.1.dp.toPx()))

        drawArc(
            color = softInk,
            startAngle = 15f,
            sweepAngle = 120f,
            useCenter = false,
            topLeft = Offset(cx - r * 0.90f, cy - r * 0.90f),
            size = Size(r * 1.80f, r * 1.80f),
            style = Stroke(width = 1.dp.toPx(), cap = StrokeCap.Round)
        )
        drawCircle(color = Color.White.copy(alpha = 0.22f), radius = 2.8.dp.toPx(), center = Offset(cx, cy))
    }
}

/**
 * Procedural Indian Polity motif: balanced constitutional triad, three architectural pillars,
 * and a concentric Ashokan-inspired ring at subtle 0.14f alpha.
 */
@Composable
private fun ConstitutionalPillarSealMotif(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width * 0.62f
        val cy = size.height * 0.38f
        val r = size.minDimension * 0.42f
        val ink = Color.White.copy(alpha = 0.15f)
        val softInk = Color.White.copy(alpha = 0.10f)

        // Concentric constitutional seal rings
        drawCircle(color = ink, radius = r, center = Offset(cx, cy), style = Stroke(width = 1.15.dp.toPx()))
        drawCircle(
            color = softInk,
            radius = r * 0.72f,
            center = Offset(cx, cy),
            style = Stroke(width = 1.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f)))
        )

        // Architectural pediment & balanced triad triangle
        val triad = Path().apply {
            moveTo(cx, cy - r * 0.64f)
            lineTo(cx + r * 0.62f, cy + r * 0.34f)
            lineTo(cx - r * 0.62f, cy + r * 0.34f)
            close()
        }
        drawPath(path = triad, color = ink, style = Stroke(width = 1.15.dp.toPx()))

        // Three vertical pillars beneath the architrave
        val pillarOffsets = listOf(-0.34f, 0f, 0.34f)
        pillarOffsets.forEach { ox ->
            val px = cx + r * ox
            drawLine(
                color = softInk,
                start = Offset(px, cy - r * 0.12f),
                end = Offset(px, cy + r * 0.34f),
                strokeWidth = 1.2.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
        // Base plinth line
        drawLine(
            color = ink,
            start = Offset(cx - r * 0.68f, cy + r * 0.44f),
            end = Offset(cx + r * 0.68f, cy + r * 0.44f),
            strokeWidth = 1.2.dp.toPx(),
            cap = StrokeCap.Round
        )
        drawCircle(color = Color.White.copy(alpha = 0.24f), radius = 3.dp.toPx(), center = Offset(cx, cy - r * 0.64f))
        drawCircle(color = Color.White.copy(alpha = 0.18f), radius = 2.4.dp.toPx(), center = Offset(cx, cy))
    }
}

/**
 * Tier 4: Compact horizontal shelf card for upcoming subjects with bespoke parameterized gradient glow
 * and Cormorant Garamond folio numerals.
 */
@Composable
internal fun UpcomingDisciplineShelfCard(
    folioNumeral: String,
    topic: MainTopic,
    slotAppearance: CatalogSlotAppearance,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val atmosphere = LocalAtmosphereChoice.current
    val spec = slotAppearance.palette
    val resolvedStyle = atmosphere.resolve(spec.template)
    val useCustomPalette = atmosphere.fixedTemplate == null
    val interactionSource = remember { MutableInteractionSource() }
    val totalEras = remember(topic.subtopics) { topic.subtopics.sumOf { it.eraCount } }
    val cardShape = RoundedCornerShape(24.dp)

    Surface(
        shape = cardShape,
        color = ObsidianContainer.copy(alpha = 0.88f),
        border = BorderStroke(
            width = 1.dp,
            brush = Brush.linearGradient(
                listOf(
                    Color.White.copy(alpha = 0.18f),
                    Color.White.copy(alpha = 0.05f),
                    spec.luminousColor.copy(alpha = 0.30f)
                )
            )
        ),
        modifier = modifier
            .width(268.dp)
            .height(204.dp)
            .tactileSpringPress(interactionSource)
            .clip(cardShape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick
            )
            .testTag("catalog_topic_${topic.id}")
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Parameterized top ambient glow unique to this subject
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(104.dp)
                    .align(Alignment.TopCenter)
                    .premiumGradientTemplate(
                        style = resolvedStyle,
                        intensity = 0.62f,
                        scrimOverlay = false,
                        voidTint = if (useCustomPalette) spec.voidColor else null,
                        midTint = if (useCustomPalette) spec.midColor else null,
                        luminousTint = if (useCustomPalette) spec.luminousColor else null,
                        phaseOffset = slotAppearance.phaseOffset
                    )
            )
            // Seamless obsidian veil so typography stays crisp and readable
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colorStops = arrayOf(
                                0.0f to ObsidianContainer.copy(alpha = 0.24f),
                                0.46f to ObsidianContainer.copy(alpha = 0.88f),
                                1.0f to ObsidianContainer.copy(alpha = 0.96f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top row: Icon medallion + Cormorant Garamond folio numeral + calm pill
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(spec.midColor.copy(alpha = 0.26f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = iconForTopic(topic.iconKey),
                                contentDescription = null,
                                tint = spec.luminousColor,
                                modifier = Modifier.size(19.dp)
                            )
                        }
                        Text(
                            text = folioNumeral,
                            fontFamily = CormorantDisplayFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 28.sp,
                            color = Color.White.copy(alpha = 0.36f)
                        )
                    }

                    Surface(
                        shape = CircleShape,
                        color = ObsidianContainerHigh.copy(alpha = 0.88f),
                        border = BorderStroke(1.dp, spec.luminousColor.copy(alpha = 0.32f))
                    ) {
                        Text(
                            text = "Coming soon",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            fontFamily = PlusJakartaSansFamily,
                            color = spec.luminousColor,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                }

                // Middle: Fraunces serif title + DM Sans 2-line subtitle
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = topic.title,
                        fontFamily = FrauncesDisplayFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp,
                        lineHeight = 25.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = topic.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        fontFamily = GoogleSansBodyFamily,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Bottom: Tabular course/era count + Preview affordance
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = ObsidianVoid.copy(alpha = 0.55f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f))
                    ) {
                        Text(
                            text = "${topic.subtopics.size} courses · $totalEras eras",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontFeatureSettings = "tnum"
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Preview",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = PlusJakartaSansFamily,
                            color = spec.luminousColor,
                            fontWeight = FontWeight.SemiBold
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Preview ${topic.title} syllabus",
                            tint = spec.luminousColor,
                            modifier = Modifier.size(13.dp)
                        )
                    }
                }
            }
        }
    }
}

/**
 * Interactive Syllabus Preview ModalBottomSheet when tapping an upcoming subject card.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun UpcomingSyllabusPreviewSheet(
    topic: MainTopic,
    slotAppearance: CatalogSlotAppearance,
    onDismiss: () -> Unit
) {
    val spec = slotAppearance.palette
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp)
                .padding(bottom = 28.dp)
                .testTag("upcoming_syllabus_sheet_${topic.id}"),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(spec.midColor.copy(alpha = 0.28f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = iconForTopic(topic.iconKey),
                        contentDescription = null,
                        tint = spec.luminousColor,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Planned syllabus",
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = PlusJakartaSansFamily,
                        color = spec.luminousColor,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = topic.title,
                        fontFamily = FrauncesDisplayFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 24.sp,
                        lineHeight = 29.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Text(
                text = topic.subtitle,
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = PlayfairDisplayFamily,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))

            val plannedTracks = topic.subtopics.filter { !it.isAvailable }.ifEmpty { topic.subtopics }
            val unitLabel = if (topic.id == "polity") "modules" else "eras"
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                plannedTracks.forEach { planned ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = ObsidianContainer.copy(alpha = 0.88f),
                        border = BorderStroke(1.dp, spec.luminousColor.copy(alpha = 0.24f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = planned.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontFamily = PlusJakartaSansFamily,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.weight(1f)
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = spec.midColor.copy(alpha = 0.26f)
                                ) {
                                    Text(
                                        text = "${planned.eraCount} $unitLabel · ${planned.lessonCount} ch",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontFeatureSettings = "tnum"
                                        ),
                                        color = spec.luminousColor,
                                        fontWeight = FontWeight.Medium,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Text(
                                text = planned.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                fontFamily = GoogleSansBodyFamily,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            Button(
                onClick = onDismiss,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = spec.luminousColor,
                    contentColor = ObsidianVoid
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("upcoming_syllabus_close_button")
            ) {
                Text(
                    text = "Got it",
                    style = MaterialTheme.typography.labelLarge,
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

internal fun iconForTopic(iconKey: String): ImageVector = when (iconKey) {
    "history" -> Icons.Default.Public
    "polity" -> Icons.Default.Gavel
    "philosophy" -> Icons.Default.AccountBalance
    "economics" -> Icons.Default.TrendingUp
    "science" -> Icons.Default.Science
    else -> Icons.Default.AutoStories
}
