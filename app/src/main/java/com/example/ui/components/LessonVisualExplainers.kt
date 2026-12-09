package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.HistoryLesson
import com.example.model.LessonEnrichment
import com.example.model.StoryCard
import com.example.model.StoryVisualKind
import com.example.ui.theme.EraAccentPalette
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.ObsidianContainer
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PlusJakartaSansFamily
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.ln
import kotlin.math.sin

internal data class StoryVisualSpec(
    val kind: StoryVisualKind,
    val badgeLabel: String,
    val nodes: List<String>,
    val anchorYear: Int,
    val comparisonLeft: Pair<String, Float> = "Before" to 0.42f,
    val comparisonRight: Pair<String, Float> = "After" to 0.84f,
    val artifactMotif: ArtifactMotifKind = ArtifactMotifKind.TABLET,
    val originCoordinate: String = ""
)

internal enum class ArtifactMotifKind {
    TABLET,
    SEAL,
    STELE,
    ASTROLABE,
    PILLAR,
    PRESS
}

/**
 * Lightweight, animated 148.dp dark-glass visual explainer rendered at the top of every StoryCard.
 * Infinite animation state is read strictly inside Canvas draw lambdas (zero per-frame recomposition).
 */
@Composable
fun LessonVisualExplainerCard(
    lesson: HistoryLesson,
    card: StoryCard,
    enrichment: LessonEnrichment?,
    cardIndex: Int,
    eraAccent: EraAccentPalette,
    modifier: Modifier = Modifier
) {
    val spec = remember(lesson.id, card.id, cardIndex) {
        resolveStoryVisualSpec(lesson, card, enrichment, cardIndex)
    }

    val infiniteTransition = rememberInfiniteTransition(label = "visual_explainer_${card.id}")
    val pulsePhase: State<Float> = infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "explainer_phase_${card.id}"
    )

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = ObsidianVoid.copy(alpha = 0.72f),
        border = BorderStroke(
            width = 1.dp,
            brush = Brush.linearGradient(
                listOf(
                    Color.White.copy(alpha = 0.16f),
                    eraAccent.luminousColor.copy(alpha = 0.28f),
                    Color.White.copy(alpha = 0.06f)
                )
            )
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(148.dp)
            .testTag("story_visual_explainer_${card.id}")
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        listOf(
                            eraAccent.voidColor.copy(alpha = 0.92f),
                            ObsidianContainer.copy(alpha = 0.86f),
                            eraAccent.midColor.copy(alpha = 0.22f)
                        )
                    )
                )
        ) {
            when (spec.kind) {
                StoryVisualKind.MIGRATION_TRADE_ARC -> MigrationAndTradeArcDiagram(
                    spec = spec,
                    eraAccent = eraAccent,
                    phaseState = pulsePhase
                )
                StoryVisualKind.CAUSAL_RIPPLE -> CausalRippleGraph(
                    spec = spec,
                    eraAccent = eraAccent,
                    phaseState = pulsePhase,
                    cardId = card.id
                )
                StoryVisualKind.TIMELINE_SCALE -> TimelineScaleLens(
                    spec = spec,
                    dateStamp = card.dateStamp,
                    eraAccent = eraAccent,
                    phaseState = pulsePhase
                )
                StoryVisualKind.CIVILIZATION_COMPARISON -> CivilizationComparisonBars(
                    spec = spec,
                    eraAccent = eraAccent,
                    phaseState = pulsePhase
                )
                StoryVisualKind.PRIMARY_ARTIFACT -> PrimaryArtifactSpotlight(
                    spec = spec,
                    dateStamp = card.dateStamp,
                    eraAccent = eraAccent,
                    phaseState = pulsePhase
                )
                StoryVisualKind.INSTITUTIONAL_BALANCE -> InstitutionalBalanceDiagram(
                    spec = spec,
                    eraAccent = eraAccent,
                    phaseState = pulsePhase,
                    cardId = card.id
                )
            }
        }
    }
}

// ──────────────────────────────────────────────────────────────────────────────
// Archetype 1: Migration & Trade Arc Diagram
// ──────────────────────────────────────────────────────────────────────────────

@Composable
private fun MigrationAndTradeArcDiagram(
    spec: StoryVisualSpec,
    eraAccent: EraAccentPalette,
    phaseState: State<Float>
) {
    val stops = spec.nodes.take(3).ifEmpty { listOf("Origin", "Corridor", "Hub") }

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val t = phaseState.value

            drawSubtleCoordGrid(w, h, Color.White.copy(alpha = 0.055f))

            val p0 = Offset(w * 0.14f, h * 0.66f)
            val p1 = Offset(w * 0.50f, h * 0.44f)
            val p2 = Offset(w * 0.86f, h * 0.62f)

            val ctrlA = Offset(w * 0.30f, h * 0.24f)
            val ctrlB = Offset(w * 0.70f, h * 0.22f)

            val arcPath = Path().apply {
                moveTo(p0.x, p0.y)
                quadraticTo(ctrlA.x, ctrlA.y, p1.x, p1.y)
                quadraticTo(ctrlB.x, ctrlB.y, p2.x, p2.y)
            }

            // Soft glow under-stroke
            drawPath(
                path = arcPath,
                color = eraAccent.luminousColor.copy(alpha = 0.24f),
                style = Stroke(width = 5.dp.toPx(), cap = StrokeCap.Round)
            )
            // Dashed main route arc
            drawPath(
                path = arcPath,
                color = eraAccent.luminousColor.copy(alpha = 0.78f),
                style = Stroke(
                    width = 1.6.dp.toPx(),
                    cap = StrokeCap.Round,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 7f), -t * 48f)
                )
            )

            // Traveling luminous pulse dots along both arc segments
            val dotA = evalQuadBezier(p0, ctrlA, p1, t)
            val dotB = evalQuadBezier(p1, ctrlB, p2, (t + 0.48f) % 1f)
            drawGlowingNode(dotA, eraAccent.luminousColor, radiusPx = 4.2.dp.toPx())
            drawGlowingNode(dotB, eraAccent.primary, radiusPx = 3.8.dp.toPx())

            // Station nodes
            listOf(p0, p1, p2).forEachIndexed { idx, pt ->
                val activeGlow = 0.75f + 0.25f * sin((t * 2f * PI + idx * 1.4).toFloat())
                drawCircle(
                    color = eraAccent.luminousColor.copy(alpha = 0.22f * activeGlow),
                    radius = 11.dp.toPx(),
                    center = pt
                )
                drawCircle(
                    color = ObsidianVoid,
                    radius = 5.5.dp.toPx(),
                    center = pt
                )
                drawCircle(
                    color = if (idx == 1) eraAccent.luminousColor else Color.White,
                    radius = 3.2.dp.toPx(),
                    center = pt
                )
            }
        }

        ExplainerCornerBadge(
            label = spec.badgeLabel,
            accent = eraAccent.luminousColor,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(12.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            stops.forEachIndexed { idx, nodeLabel ->
                Text(
                    text = nodeLabel,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 10.sp,
                        fontWeight = if (idx == 1) FontWeight.Bold else FontWeight.Medium
                    ),
                    color = if (idx == 1) eraAccent.luminousColor else Color.White.copy(alpha = 0.88f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = when (idx) {
                        0 -> TextAlign.Start
                        stops.lastIndex -> TextAlign.End
                        else -> TextAlign.Center
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

// ──────────────────────────────────────────────────────────────────────────────
// Archetype 2: Interactive 3-Stage Causal Ripple Graph
// ──────────────────────────────────────────────────────────────────────────────

@Composable
private fun CausalRippleGraph(
    spec: StoryVisualSpec,
    eraAccent: EraAccentPalette,
    phaseState: State<Float>,
    cardId: String
) {
    val haptic = LocalHapticFeedback.current
    val stages = remember(spec.nodes) {
        val list = spec.nodes.take(3)
        listOf(
            "CATALYST" to (list.getOrElse(0) { "Shift" }),
            "MECHANISM" to (list.getOrElse(1) { "Process" }),
            "OUTCOME" to (list.getOrElse(2) { "Legacy" })
        )
    }
    var highlightedStage by remember(cardId) { mutableIntStateOf(0) }

    // Gentle entrance ripple through the 3 causal stages
    LaunchedEffect(cardId) {
        highlightedStage = 0
        delay(550)
        highlightedStage = 1
        delay(550)
        highlightedStage = 2
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(role = Role.Button) {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                highlightedStage = (highlightedStage + 1) % 3
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val t = phaseState.value
            val lineY = h * 0.56f

            drawSubtleCoordGrid(w, h, Color.White.copy(alpha = 0.045f))

            // Connecting causal rail behind the 3 cards
            drawLine(
                color = eraAccent.luminousColor.copy(alpha = 0.30f),
                start = Offset(w * 0.16f, lineY),
                end = Offset(w * 0.84f, lineY),
                strokeWidth = 2.dp.toPx(),
                cap = StrokeCap.Round
            )

            // Traveling energy pulse along the causal axis
            val pulseX = w * (0.16f + 0.68f * t)
            drawGlowingNode(Offset(pulseX, lineY), eraAccent.luminousColor, radiusPx = 3.5.dp.toPx())
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ExplainerCornerBadge(label = spec.badgeLabel, accent = eraAccent.luminousColor)
                Text(
                    text = "Tap to trace",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp),
                    fontFamily = PlusJakartaSansFamily,
                    color = Color.White.copy(alpha = 0.60f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                stages.forEachIndexed { idx, (roleLabel, stageText) ->
                    val isLit = idx <= highlightedStage
                    val isCurrent = idx == highlightedStage
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isCurrent) {
                            eraAccent.midColor.copy(alpha = 0.42f)
                        } else if (isLit) {
                            ObsidianContainer.copy(alpha = 0.88f)
                        } else {
                            ObsidianVoid.copy(alpha = 0.68f)
                        },
                        border = BorderStroke(
                            width = if (isCurrent) 1.25.dp else 1.dp,
                            color = if (isCurrent) {
                                eraAccent.luminousColor.copy(alpha = 0.85f)
                            } else if (isLit) {
                                Color.White.copy(alpha = 0.22f)
                            } else {
                                Color.White.copy(alpha = 0.08f)
                            }
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(78.dp)
                            .clickable(role = Role.Button) {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                highlightedStage = idx
                            }
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 9.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${idx + 1} · $roleLabel",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontSize = 8.5.sp,
                                    letterSpacing = 0.4.sp
                                ),
                                color = if (isLit) eraAccent.luminousColor else Color.White.copy(alpha = 0.48f),
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                            Text(
                                text = stageText,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = PlusJakartaSansFamily,
                                    fontSize = 11.5.sp,
                                    lineHeight = 14.sp
                                ),
                                color = if (isLit) Color.White else Color.White.copy(alpha = 0.62f),
                                fontWeight = if (isCurrent) FontWeight.SemiBold else FontWeight.Medium,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

// ──────────────────────────────────────────────────────────────────────────────
// Archetype 3: Timeline Scale Lens (Logarithmic / Proportional BCE-CE Ruler)
// ──────────────────────────────────────────────────────────────────────────────

@Composable
private fun TimelineScaleLens(
    spec: StoryVisualSpec,
    dateStamp: String,
    eraAccent: EraAccentPalette,
    phaseState: State<Float>
) {
    val currentYear = 2026
    val yearsAgo = (currentYear - spec.anchorYear).coerceAtLeast(1)
    val scaleAnchors = remember(spec.anchorYear) {
        buildTimelineBenchmarks(spec.anchorYear, dateStamp)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val t = phaseState.value
            val leftX = w * 0.08f
            val rightX = w * 0.92f
            val axisY = h * 0.56f

            drawSubtleCoordGrid(w, h, Color.White.copy(alpha = 0.045f))

            // Main proportional ruler line
            drawLine(
                color = Color.White.copy(alpha = 0.22f),
                start = Offset(leftX, axisY),
                end = Offset(rightX, axisY),
                strokeWidth = 2.dp.toPx(),
                cap = StrokeCap.Round
            )

            // Minor graduation ticks
            for (i in 0..16) {
                val tx = leftX + (rightX - leftX) * (i / 16f)
                val tickH = if (i % 4 == 0) 7.dp.toPx() else 3.5.dp.toPx()
                drawLine(
                    color = Color.White.copy(alpha = 0.16f),
                    start = Offset(tx, axisY - tickH),
                    end = Offset(tx, axisY + tickH),
                    strokeWidth = 1.dp.toPx()
                )
            }

            // Highlight span from anchor point to Today
            val anchorPos = scaleAnchors.firstOrNull { it.isFocus }?.normalizedX ?: 0.35f
            val focusX = leftX + (rightX - leftX) * anchorPos
            drawLine(
                brush = Brush.horizontalGradient(
                    colors = listOf(eraAccent.luminousColor, eraAccent.primary.copy(alpha = 0.45f)),
                    startX = focusX,
                    endX = rightX
                ),
                start = Offset(focusX, axisY),
                end = Offset(rightX, axisY),
                strokeWidth = 3.dp.toPx(),
                cap = StrokeCap.Round
            )

            // Draw benchmark dots & animated focus beacon
            scaleAnchors.forEach { marker ->
                val mx = leftX + (rightX - leftX) * marker.normalizedX
                if (marker.isFocus) {
                    val pulse = 1f + 0.35f * sin(t * 2f * PI.toFloat())
                    drawCircle(
                        color = eraAccent.luminousColor.copy(alpha = 0.25f),
                        radius = 12.dp.toPx() * pulse,
                        center = Offset(mx, axisY)
                    )
                    drawGlowingNode(Offset(mx, axisY), eraAccent.luminousColor, radiusPx = 5.5.dp.toPx())
                } else {
                    drawCircle(
                        color = ObsidianVoid,
                        radius = 4.dp.toPx(),
                        center = Offset(mx, axisY)
                    )
                    drawCircle(
                        color = Color.White.copy(alpha = 0.72f),
                        radius = 2.5.dp.toPx(),
                        center = Offset(mx, axisY)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ExplainerCornerBadge(label = "TIME SCALE", accent = eraAccent.luminousColor)
                Text(
                    text = formatYearsAgo(yearsAgo),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        fontFeatureSettings = "tnum",
                        fontSize = 10.sp
                    ),
                    color = eraAccent.luminousColor,
                    fontWeight = FontWeight.Bold
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                scaleAnchors.forEachIndexed { idx, marker ->
                    Column(
                        horizontalAlignment = when (idx) {
                            0 -> Alignment.Start
                            scaleAnchors.lastIndex -> Alignment.End
                            else -> Alignment.CenterHorizontally
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = marker.title,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = PlusJakartaSansFamily,
                                fontSize = 10.sp,
                                fontWeight = if (marker.isFocus) FontWeight.Bold else FontWeight.Medium
                            ),
                            color = if (marker.isFocus) eraAccent.luminousColor else Color.White.copy(alpha = 0.78f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = marker.yearLabel,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontFeatureSettings = "tnum",
                                fontSize = 9.sp
                            ),
                            color = Color.White.copy(alpha = 0.56f),
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

// ──────────────────────────────────────────────────────────────────────────────
// Archetype 4: Civilization Comparison Bars
// ──────────────────────────────────────────────────────────────────────────────

@Composable
private fun CivilizationComparisonBars(
    spec: StoryVisualSpec,
    eraAccent: EraAccentPalette,
    phaseState: State<Float>
) {
    val leftAnim by animateFloatAsState(
        targetValue = spec.comparisonLeft.second.coerceIn(0.18f, 0.96f),
        animationSpec = spring(dampingRatio = 0.85f, stiffness = 240f),
        label = "cmp_left"
    )
    val rightAnim by animateFloatAsState(
        targetValue = spec.comparisonRight.second.coerceIn(0.18f, 0.96f),
        animationSpec = spring(dampingRatio = 0.85f, stiffness = 210f),
        label = "cmp_right"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawSubtleCoordGrid(size.width, size.height, Color.White.copy(alpha = 0.045f))
            // Subtle shimmer along right edge
            val t = phaseState.value
            val glowY = size.height * (0.25f + 0.50f * sin(t * 2f * PI.toFloat()))
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(eraAccent.luminousColor.copy(alpha = 0.16f), Color.Transparent),
                    center = Offset(size.width * 0.88f, glowY),
                    radius = size.height * 0.75f
                ),
                radius = size.height * 0.75f,
                center = Offset(size.width * 0.88f, glowY)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ExplainerCornerBadge(label = spec.badgeLabel, accent = eraAccent.luminousColor)
                Text(
                    text = "CONTRAST LENS",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 9.5.sp
                    ),
                    color = Color.White.copy(alpha = 0.55f)
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ComparisonBarRow(
                    label = spec.comparisonLeft.first,
                    fraction = leftAnim,
                    barColors = listOf(Color.White.copy(alpha = 0.45f), Color.White.copy(alpha = 0.78f))
                )
                ComparisonBarRow(
                    label = spec.comparisonRight.first,
                    fraction = rightAnim,
                    barColors = listOf(eraAccent.midColor, eraAccent.luminousColor)
                )
            }
        }
    }
}

@Composable
private fun ComparisonBarRow(
    label: String,
    fraction: Float,
    barColors: List<Color>
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium.copy(
                fontFamily = PlusJakartaSansFamily,
                fontSize = 11.5.sp
            ),
            color = Color.White.copy(alpha = 0.90f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.12f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction)
                    .height(8.dp)
                    .clip(CircleShape)
                    .background(Brush.horizontalGradient(barColors))
            )
        }
    }
}

// ──────────────────────────────────────────────────────────────────────────────
// Archetype 5: Primary Artifact Spotlight (Procedural Geometric Line-Art Schematic)
// ──────────────────────────────────────────────────────────────────────────────

@Composable
private fun PrimaryArtifactSpotlight(
    spec: StoryVisualSpec,
    dateStamp: String,
    eraAccent: EraAccentPalette,
    phaseState: State<Float>
) {
    val artifactTitle = spec.nodes.firstOrNull() ?: "Historical Artifact"
    val artifactDetail = spec.nodes.getOrNull(1) ?: spec.originCoordinate

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Illuminated schematic blueprint canvas
        Box(
            modifier = Modifier
                .size(112.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(ObsidianVoid.copy(alpha = 0.65f))
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val t = phaseState.value
                val glowAlpha = 0.16f + 0.10f * sin(t * 2f * PI.toFloat())
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(eraAccent.luminousColor.copy(alpha = glowAlpha), Color.Transparent),
                        center = Offset(size.width * 0.5f, size.height * 0.5f),
                        radius = size.minDimension * 0.58f
                    ),
                    radius = size.minDimension * 0.58f,
                    center = Offset(size.width * 0.5f, size.height * 0.5f)
                )
                drawArtifactSchematic(
                    motif = spec.artifactMotif,
                    strokeColor = eraAccent.luminousColor.copy(alpha = 0.88f),
                    subtleColor = Color.White.copy(alpha = 0.28f),
                    phase = t
                )
            }
        }

        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            ExplainerCornerBadge(label = "ARTIFACT SPOTLIGHT", accent = eraAccent.luminousColor)
            Text(
                text = artifactTitle,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.SemiBold
                ),
                color = Color.White,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "$dateStamp · $artifactDetail",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = JetBrainsMonoFamily,
                    fontFeatureSettings = "tnum",
                    fontSize = 10.sp
                ),
                color = Color.White.copy(alpha = 0.72f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

private fun DrawScope.drawArtifactSchematic(
    motif: ArtifactMotifKind,
    strokeColor: Color,
    subtleColor: Color,
    phase: Float
) {
    val cx = size.width * 0.5f
    val cy = size.height * 0.5f
    val r = size.minDimension * 0.36f
    val strokeW = 1.4.dp.toPx()

    when (motif) {
        ArtifactMotifKind.TABLET -> {
            // Rounded clay cuneiform ledger with wedge grid
            drawRoundRect(
                color = strokeColor,
                topLeft = Offset(cx - r * 0.85f, cy - r),
                size = Size(r * 1.7f, r * 2f),
                cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx()),
                style = Stroke(width = strokeW)
            )
            for (row in 0..3) {
                val y = cy - r * 0.62f + row * (r * 0.42f)
                drawLine(subtleColor, Offset(cx - r * 0.62f, y), Offset(cx + r * 0.62f, y), strokeWidth = 1.dp.toPx())
                // Stylized cuneiform wedges
                for (col in 0..2) {
                    val wx = cx - r * 0.46f + col * (r * 0.44f)
                    drawLine(strokeColor, Offset(wx, y - 5.dp.toPx()), Offset(wx + 6.dp.toPx(), y - 2.dp.toPx()), strokeWidth = 1.5.dp.toPx(), cap = StrokeCap.Round)
                }
            }
        }
        ArtifactMotifKind.SEAL -> {
            // Square steatite seal frame with script row + geometric emblem
            drawRoundRect(
                color = strokeColor,
                topLeft = Offset(cx - r * 0.9f, cy - r * 0.9f),
                size = Size(r * 1.8f, r * 1.8f),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx()),
                style = Stroke(width = strokeW)
            )
            drawLine(subtleColor, Offset(cx - r * 0.72f, cy - r * 0.35f), Offset(cx + r * 0.72f, cy - r * 0.35f), strokeWidth = 1.dp.toPx())
            // Indus-style geometric script glyphs
            for (i in 0..3) {
                val gx = cx - r * 0.54f + i * (r * 0.36f)
                drawCircle(strokeColor, radius = 2.4.dp.toPx(), center = Offset(gx, cy - r * 0.62f), style = Stroke(width = 1.2.dp.toPx()))
            }
            // Central geometric diamond emblem
            val emblem = Path().apply {
                moveTo(cx, cy - r * 0.14f)
                lineTo(cx + r * 0.46f, cy + r * 0.28f)
                lineTo(cx, cy + r * 0.66f)
                lineTo(cx - r * 0.46f, cy + r * 0.28f)
                close()
            }
            drawPath(emblem, strokeColor, style = Stroke(width = strokeW))
            drawCircle(strokeColor, radius = 3.dp.toPx(), center = Offset(cx, cy + r * 0.28f))
        }
        ArtifactMotifKind.STELE -> {
            // Arched basalt law stele with inscribed columns
            val arch = Path().apply {
                moveTo(cx - r * 0.62f, cy + r)
                lineTo(cx - r * 0.62f, cy - r * 0.35f)
                quadraticTo(cx - r * 0.62f, cy - r, cx, cy - r)
                quadraticTo(cx + r * 0.62f, cy - r, cx + r * 0.62f, cy - r * 0.35f)
                lineTo(cx + r * 0.62f, cy + r)
                close()
            }
            drawPath(arch, strokeColor, style = Stroke(width = strokeW))
            drawCircle(subtleColor, radius = r * 0.24f, center = Offset(cx, cy - r * 0.48f), style = Stroke(width = 1.1.dp.toPx()))
            for (i in 0..4) {
                val y = cy - r * 0.05f + i * (r * 0.22f)
                drawLine(subtleColor, Offset(cx - r * 0.42f, y), Offset(cx + r * 0.42f, y), strokeWidth = 1.dp.toPx())
            }
        }
        ArtifactMotifKind.ASTROLABE -> {
            // Rotating concentric astrolabe rings & sighting alidade
            drawCircle(strokeColor, radius = r, center = Offset(cx, cy), style = Stroke(width = strokeW))
            drawCircle(subtleColor, radius = r * 0.70f, center = Offset(cx, cy), style = Stroke(width = 1.dp.toPx()))
            drawCircle(strokeColor.copy(alpha = 0.6f), radius = r * 0.36f, center = Offset(cx, cy), style = Stroke(width = 1.dp.toPx()))
            val angle = phase * 2f * PI.toFloat()
            val dx = cos(angle) * r * 0.92f
            val dy = sin(angle) * r * 0.92f
            drawLine(strokeColor, Offset(cx - dx, cy - dy), Offset(cx + dx, cy + dy), strokeWidth = 1.5.dp.toPx(), cap = StrokeCap.Round)
            drawCircle(strokeColor, radius = 3.dp.toPx(), center = Offset(cx, cy))
        }
        ArtifactMotifKind.PILLAR -> {
            // Ashokan / classical capital column + Dharmachakra wheel
            drawCircle(strokeColor, radius = r * 0.42f, center = Offset(cx, cy - r * 0.48f), style = Stroke(width = strokeW))
            for (i in 0 until 8) {
                val a = i * (PI / 4.0)
                drawLine(
                    subtleColor,
                    Offset(cx, cy - r * 0.48f),
                    Offset(cx + (r * 0.40f * cos(a)).toFloat(), cy - r * 0.48f + (r * 0.40f * sin(a)).toFloat()),
                    strokeWidth = 1.dp.toPx()
                )
            }
            drawRoundRect(
                color = strokeColor,
                topLeft = Offset(cx - r * 0.56f, cy - r * 0.02f),
                size = Size(r * 1.12f, r * 0.22f),
                cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx()),
                style = Stroke(width = strokeW)
            )
            drawRect(
                color = subtleColor,
                topLeft = Offset(cx - r * 0.26f, cy + r * 0.20f),
                size = Size(r * 0.52f, r * 0.80f),
                style = Stroke(width = strokeW)
            )
        }
        ArtifactMotifKind.PRESS -> {
            // Printing press / folio frame with movable type grid
            drawRoundRect(
                color = strokeColor,
                topLeft = Offset(cx - r * 0.85f, cy - r * 0.92f),
                size = Size(r * 1.7f, r * 1.84f),
                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
                style = Stroke(width = strokeW)
            )
            for (row in 0..2) {
                for (col in 0..2) {
                    val bx = cx - r * 0.58f + col * (r * 0.42f)
                    val by = cy - r * 0.62f + row * (r * 0.46f)
                    drawRect(
                        color = if ((row + col) % 2 == 0) strokeColor else subtleColor,
                        topLeft = Offset(bx, by),
                        size = Size(r * 0.30f, r * 0.30f),
                        style = Stroke(width = 1.1.dp.toPx())
                    )
                }
            }
        }
    }
}

// ──────────────────────────────────────────────────────────────────────────────
// Archetype 6: Polity Institutional Balance Diagram (Checks & Balances Triad)
// ──────────────────────────────────────────────────────────────────────────────

@Composable
private fun InstitutionalBalanceDiagram(
    spec: StoryVisualSpec,
    eraAccent: EraAccentPalette,
    phaseState: State<Float>,
    cardId: String
) {
    val haptic = LocalHapticFeedback.current
    val pillars = remember(spec.nodes) {
        val list = spec.nodes.take(3)
        listOf(
            list.getOrElse(0) { "Legislature" },
            list.getOrElse(1) { "Executive" },
            list.getOrElse(2) { "Judiciary" }
        )
    }
    var focusedPillar by remember(cardId) { mutableIntStateOf(0) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(role = Role.Button) {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                focusedPillar = (focusedPillar + 1) % 3
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val t = phaseState.value

            drawSubtleCoordGrid(w, h, Color.White.copy(alpha = 0.045f))

            val apex = Offset(w * 0.50f, h * 0.27f)
            val leftBase = Offset(w * 0.22f, h * 0.74f)
            val rightBase = Offset(w * 0.78f, h * 0.74f)
            val centroid = Offset(w * 0.50f, h * 0.56f)

            // Concentric constitutional seal ring at centroid
            drawCircle(
                color = eraAccent.luminousColor.copy(alpha = 0.14f),
                radius = 22.dp.toPx(),
                center = centroid,
                style = Stroke(width = 1.dp.toPx())
            )
            drawCircle(
                color = eraAccent.luminousColor.copy(alpha = 0.22f + 0.10f * sin(t * 2f * PI.toFloat())),
                radius = 12.dp.toPx(),
                center = centroid,
                style = Stroke(
                    width = 1.2.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), t * 28f)
                )
            )

            // Triangle check-and-balance edges
            val edges = listOf(apex to leftBase, leftBase to rightBase, rightBase to apex)
            edges.forEachIndexed { idx, (a, b) ->
                val isEdgeActive = idx == focusedPillar || ((idx + 1) % 3 == focusedPillar)
                drawLine(
                    color = if (isEdgeActive) eraAccent.luminousColor.copy(alpha = 0.62f) else Color.White.copy(alpha = 0.20f),
                    start = a,
                    end = b,
                    strokeWidth = if (isEdgeActive) 1.8.dp.toPx() else 1.1.dp.toPx(),
                    cap = StrokeCap.Round
                )
                // Animated check-and-balance equilibrium pulse traveling along each edge
                val edgeT = (t + idx * 0.33f) % 1f
                val px = a.x + (b.x - a.x) * edgeT
                val py = a.y + (b.y - a.y) * edgeT
                drawGlowingNode(
                    center = Offset(px, py),
                    color = if (idx == 1) eraAccent.primary else eraAccent.luminousColor,
                    radiusPx = 2.8.dp.toPx()
                )
            }

            // Vertex rings behind pillar chips
            listOf(apex, leftBase, rightBase).forEachIndexed { idx, pt ->
                val isFocused = idx == focusedPillar
                if (isFocused) {
                    drawCircle(
                        color = eraAccent.luminousColor.copy(alpha = 0.22f),
                        radius = 16.dp.toPx(),
                        center = pt
                    )
                }
                drawCircle(
                    color = if (isFocused) eraAccent.luminousColor else Color.White.copy(alpha = 0.50f),
                    radius = 3.2.dp.toPx(),
                    center = pt
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ExplainerCornerBadge(label = spec.badgeLabel, accent = eraAccent.luminousColor)
            Text(
                text = "Checks ↔ Balance",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = JetBrainsMonoFamily,
                    fontSize = 9.5.sp
                ),
                color = Color.White.copy(alpha = 0.62f)
            )
        }

        // Top apex pillar chip
        BalancePillarChip(
            label = pillars[0],
            isFocused = focusedPillar == 0,
            accent = eraAccent.luminousColor,
            midTint = eraAccent.midColor,
            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                focusedPillar = 0
            },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 34.dp)
        )

        // Bottom-left and bottom-right pillar chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(horizontal = 12.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BalancePillarChip(
                label = pillars[1],
                isFocused = focusedPillar == 1,
                accent = eraAccent.luminousColor,
                midTint = eraAccent.midColor,
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    focusedPillar = 1
                }
            )
            BalancePillarChip(
                label = pillars[2],
                isFocused = focusedPillar == 2,
                accent = eraAccent.luminousColor,
                midTint = eraAccent.midColor,
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    focusedPillar = 2
                }
            )
        }
    }
}

@Composable
private fun BalancePillarChip(
    label: String,
    isFocused: Boolean,
    accent: Color,
    midTint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (isFocused) midTint.copy(alpha = 0.56f) else ObsidianVoid.copy(alpha = 0.82f),
        border = BorderStroke(
            width = if (isFocused) 1.25.dp else 1.dp,
            color = if (isFocused) accent.copy(alpha = 0.90f) else Color.White.copy(alpha = 0.22f)
        ),
        modifier = modifier.clickable(role = Role.Button, onClick = onClick)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontFamily = PlusJakartaSansFamily,
                fontSize = 11.sp,
                fontWeight = if (isFocused) FontWeight.Bold else FontWeight.Medium
            ),
            color = if (isFocused) Color.White else Color.White.copy(alpha = 0.86f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
        )
    }
}

// ──────────────────────────────────────────────────────────────────────────────
// Shared Drawing & Data Resolver Helpers
// ──────────────────────────────────────────────────────────────────────────────

@Composable
private fun ExplainerCornerBadge(
    label: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = CircleShape,
        color = ObsidianVoid.copy(alpha = 0.62f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.36f)),
        modifier = modifier
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontFamily = JetBrainsMonoFamily,
                fontSize = 9.5.sp,
                letterSpacing = 0.5.sp
            ),
            color = accent,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
        )
    }
}

private fun DrawScope.drawSubtleCoordGrid(w: Float, h: Float, gridColor: Color) {
    val cols = 6
    val rows = 3
    for (c in 1 until cols) {
        val x = w * (c.toFloat() / cols)
        drawLine(gridColor, Offset(x, 0f), Offset(x, h), strokeWidth = 0.8.dp.toPx())
    }
    for (r in 1 until rows) {
        val y = h * (r.toFloat() / rows)
        drawLine(gridColor, Offset(0f, y), Offset(w, y), strokeWidth = 0.8.dp.toPx())
    }
}

private fun DrawScope.drawGlowingNode(center: Offset, color: Color, radiusPx: Float) {
    drawCircle(color = color.copy(alpha = 0.28f), radius = radiusPx * 2.2f, center = center)
    drawCircle(color = color, radius = radiusPx, center = center)
    drawCircle(color = Color.White, radius = radiusPx * 0.42f, center = center)
}

private fun evalQuadBezier(p0: Offset, ctrl: Offset, p1: Offset, t: Float): Offset {
    val u = 1f - t
    val x = u * u * p0.x + 2f * u * t * ctrl.x + t * t * p1.x
    val y = u * u * p0.y + 2f * u * t * ctrl.y + t * t * p1.y
    return Offset(x, y)
}

private data class ScaleAnchor(
    val title: String,
    val yearLabel: String,
    val normalizedX: Float,
    val isFocus: Boolean
)

private fun buildTimelineBenchmarks(focusYear: Int, focusLabel: String): List<ScaleAnchor> {
    val shortFocus = focusLabel.replace("c. ", "").take(14)
    val candidates = listOf(
        Triple("Göbekli Tepe", -9600, "9600 BCE"),
        Triple("Giza Pyramids", -2560, "2560 BCE"),
        Triple("Ashoka Edicts", -250, "250 BCE"),
        Triple("Printing Press", 1455, "1455 CE"),
        Triple("Today", 2026, "2026 CE")
    )

    // Pick 2 non-overlapping context benchmarks plus Focus + Today
    val leftRef = candidates.firstOrNull { it.second < focusYear - 150 } ?: Triple("Ice Age Ends", -10000, "10,000 BCE")
    val midRef = candidates.firstOrNull { it.second > focusYear + 150 && it.second < 2020 }

    val raw = buildList {
        if (focusYear > leftRef.second + 150) {
            add(Triple(leftRef.first, leftRef.second, leftRef.third) to false)
        }
        add(Triple("This Moment", focusYear, shortFocus) to true)
        if (midRef != null) {
            add(Triple(midRef.first, midRef.second, midRef.third) to false)
        }
        add(Triple("Today", 2026, "2026 CE") to false)
    }.take(4)

    // Map years via smooth compressed log scale relative to Today so deep BCE spans remain readable
    val maxAge = raw.maxOf { (2026 - it.first.second).coerceAtLeast(1) }.toFloat()
    val maxLog = ln(maxAge + 10f).coerceAtLeast(1f)

    return raw.mapIndexed { idx, (triple, isFocus) ->
        val age = (2026 - triple.second).coerceAtLeast(0).toFloat()
        val rawNorm = if (age == 0f) 1f else (1f - (ln(age + 10f) / maxLog)).coerceIn(0.05f, 0.92f)
        // Guarantee clean visual separation across labels
        val slotFloor = idx * 0.24f
        val norm = if (raw.size >= 3) {
            rawNorm.coerceIn(slotFloor.coerceAtMost(0.95f), 1f)
        } else rawNorm
        ScaleAnchor(
            title = triple.first,
            yearLabel = triple.third,
            normalizedX = if (triple.second == 2026) 1f else norm,
            isFocus = isFocus
        )
    }
}

private fun formatYearsAgo(yearsAgo: Int): String = when {
    yearsAgo >= 1000 -> "${String.format("%.1f", yearsAgo / 1000f)}k yrs ago"
    else -> "$yearsAgo yrs ago"
}

private fun parseApproximateYear(dateStamp: String, fallbackYear: Int): Int {
    val cleaned = dateStamp.replace(",", "")
    val match = Regex("(\\d{3,5})").find(cleaned) ?: return fallbackYear
    val num = match.groupValues[1].toIntOrNull() ?: return fallbackYear
    return if (cleaned.contains("BCE", ignoreCase = true) || cleaned.contains("BC", ignoreCase = true)) {
        -num
    } else {
        num
    }
}

/**
 * Smart automatic resolver mapping any of the 166+ StoryCards to a relevant, visually diverse
 * explainer archetype using explicit [StoryCard.visualKind], region, dateStamp, and theme tags.
 */
internal fun resolveStoryVisualSpec(
    lesson: HistoryLesson,
    card: StoryCard,
    enrichment: LessonEnrichment?,
    cardIndex: Int
): StoryVisualSpec {
    val combinedText = "${lesson.title} ${lesson.region} ${card.heading} ${card.narrative} ${enrichment?.themeTags?.joinToString(" ").orEmpty()}".lowercase()
    val anchorYear = parseApproximateYear(card.dateStamp, enrichment?.yearStart ?: -500)

    val resolvedKind = card.visualKind ?: when {
        // Prioritize unmistakable semantic matches while rotating smoothly across cardIndex
        cardIndex == 0 && (combinedText.contains("migrat") || combinedText.contains("silk") || combinedText.contains("maritime") || combinedText.contains("voyage") || combinedText.contains("trade") || combinedText.contains("ocean")) ->
            StoryVisualKind.MIGRATION_TRADE_ARC
        cardIndex == 0 && anchorYear < 500 ->
            StoryVisualKind.TIMELINE_SCALE
        cardIndex == 1 && (card.primarySourceQuote != null || combinedText.contains("tablet") || combinedText.contains("seal") || combinedText.contains("stele") || combinedText.contains("edict") || combinedText.contains("press") || combinedText.contains("bone") || combinedText.contains("inscrip")) ->
            StoryVisualKind.PRIMARY_ARTIFACT
        cardIndex == 1 && (combinedText.contains("versus") || combinedText.contains("forager") || combinedText.contains("drain") || combinedText.contains("compare") || combinedText.contains("contrast") || combinedText.contains("surplus")) ->
            StoryVisualKind.CIVILIZATION_COMPARISON
        cardIndex == 2 ->
            StoryVisualKind.CAUSAL_RIPPLE
        combinedText.contains("route") || combinedText.contains("caravan") || combinedText.contains("port") || combinedText.contains("monsoon") ->
            StoryVisualKind.MIGRATION_TRADE_ARC
        cardIndex % 2 == 1 ->
            StoryVisualKind.CIVILIZATION_COMPARISON
        else ->
            StoryVisualKind.PRIMARY_ARTIFACT
    }

    val routeNodes = resolveRouteNodes(combinedText, lesson.region)
    val causalNodes = resolveCausalNodes(card, enrichment)
    val balancePillars = resolveInstitutionalPillars(combinedText, lesson.id)
    val comparison = resolveComparisonMetrics(combinedText, lesson.title)
    val artifact = resolveArtifactMotif(combinedText, lesson.region, card.heading)

    return StoryVisualSpec(
        kind = resolvedKind,
        badgeLabel = when (resolvedKind) {
            StoryVisualKind.MIGRATION_TRADE_ARC -> "CORRIDOR MAP"
            StoryVisualKind.CAUSAL_RIPPLE -> "CAUSE → EFFECT"
            StoryVisualKind.TIMELINE_SCALE -> "TIME SCALE"
            StoryVisualKind.CIVILIZATION_COMPARISON -> "COMPARATIVE LENS"
            StoryVisualKind.PRIMARY_ARTIFACT -> "ARTIFACT SPOTLIGHT"
            StoryVisualKind.INSTITUTIONAL_BALANCE -> "POWER ARCHITECTURE"
        },
        nodes = when (resolvedKind) {
            StoryVisualKind.MIGRATION_TRADE_ARC -> routeNodes
            StoryVisualKind.CAUSAL_RIPPLE -> causalNodes
            StoryVisualKind.INSTITUTIONAL_BALANCE -> balancePillars
            StoryVisualKind.PRIMARY_ARTIFACT -> listOf(artifact.second, lesson.region)
            else -> listOf(card.heading)
        },
        anchorYear = anchorYear,
        comparisonLeft = comparison.first,
        comparisonRight = comparison.second,
        artifactMotif = artifact.first,
        originCoordinate = lesson.region
    )
}

private fun resolveInstitutionalPillars(text: String, lessonId: String): List<String> = when {
    lessonId == "pol_m1_assembly" || text.contains("seamless web") ->
        listOf("National Unity", "Democracy", "Social Revolution")
    lessonId == "pol_m1_preamble" || text.contains("fraternity") ->
        listOf("Liberty", "Equality", "Fraternity")
    lessonId == "pol_m1_citizenship_union" || text.contains("union of states") ->
        listOf("Union (Art. 1)", "State Autonomy", "Single Citizenship")
    lessonId == "pol_m2_equality_freedom" || text.contains("reasonable restriction") ->
        listOf("Art. 19 Rights", "Art. 19(2) Limits", "Judicial Review")
    lessonId == "pol_m2_life_liberty" || text.contains("golden triangle") ->
        listOf("Art. 21 Dignity", "Art. 14 Fairness", "Art. 19 Freedom")
    lessonId == "pol_m2_writs_remedies" || text.contains("habeas corpus") ->
        listOf("Citizen Rights", "State Duty", "Art. 32 / 226 Writs")
    lessonId == "pol_m2_dpsp_tension" || text.contains("minerva mills") ->
        listOf("Basic Structure", "Part III Rights", "Part IV Directives")
    else ->
        listOf("Judiciary", "Legislature", "Executive")
}

private fun resolveRouteNodes(text: String, region: String): List<String> = when {
    text.contains("africa") && text.contains("australia") -> listOf("East Africa", "South Asia", "Australia")
    text.contains("meluhha") || text.contains("lothal") || text.contains("harappa") -> listOf("Lothal", "Dilmun", "Akkad")
    text.contains("silk") || text.contains("chang'an") || text.contains("zhang qian") -> listOf("Chang'an", "Samarkand", "Mediterranean")
    text.contains("punt") || text.contains("hatshepsut") -> listOf("Thebes", "Red Sea", "Punt")
    text.contains("timbuktu") || text.contains("mali") -> listOf("Timbuktu", "Sahara", "Cairo")
    text.contains("chola") || text.contains("monsoon") || text.contains("indian ocean") -> listOf("Coromandel", "Malacca", "Canton")
    text.contains("columbian") || text.contains("atlantic") -> listOf("Andes & Mexico", "Atlantic", "Afro-Eurasia")
    text.contains("mongol") -> listOf("Karakorum", "Samarkand", "Baghdad")
    text.contains("bandung") || text.contains("decoloniz") -> listOf("New Delhi", "Bandung", "Accra")
    text.contains("ganga") || text.contains("magadha") || text.contains("pataliputra") -> listOf("Punjab", "Ganga Basin", "Pataliputra")
    text.contains("alexandria") || text.contains("hellenistic") -> listOf("Athens", "Alexandria", "Gandhara")
    else -> listOf(region.substringBefore("&").trim().take(13), "Exchange Hub", "Global Reach")
}

private fun resolveCausalNodes(card: StoryCard, enrichment: LessonEnrichment?): List<String> {
    val domino = enrichment?.causalDomino?.orderedChain
    if (domino != null && domino.size >= 3) {
        return domino.take(3).map { it.title.take(34) }
    }
    val sentences = card.narrative
        .split(Regex("(?<=[.!?])\\s+"))
        .map { it.trim() }
        .filter { it.length > 18 }
    return if (sentences.size >= 3) {
        listOf(
            compactPhrase(sentences[0]),
            compactPhrase(sentences[1]),
            compactPhrase(sentences[2])
        )
    } else {
        listOf(
            card.chapterLabel.substringAfter("·").trim().ifBlank { "Trigger" }.take(24),
            card.heading.take(26),
            "Lasting historical shift"
        )
    }
}

private fun compactPhrase(sentence: String): String {
    val clean = sentence.replace(Regex("^(Around|During|When|After|In|Because)\\s+[^,]+,\\s*", RegexOption.IGNORE_CASE), "")
    return clean.take(34).trimEnd(',', ';', ' ')
}

private fun resolveComparisonMetrics(
    text: String,
    lessonTitle: String
): Pair<Pair<String, Float>, Pair<String, Float>> = when {
    text.contains("article 368") || text.contains("entrenchment") ->
        ("Ordinary Statute (51% vote)" to 0.34f) to ("Entrenched Charter (2/3 + States)" to 0.88f)
    text.contains("single citizenship") ->
        ("Dual Federal-State Citizenship (US)" to 0.56f) to ("Single Unified Citizenship (India)" to 0.90f)
    text.contains("substantive equality") || text.contains("article 14") ->
        ("Formal Sameness Only" to 0.44f) to ("Rule of Law + Substantive Uplift" to 0.92f)
    text.contains("certiorari") || text.contains("prohibition") ->
        ("Prohibition · Preventive (Mid-Trial)" to 0.48f) to ("Certiorari · Curative (Quash Order)" to 0.86f)
    text.contains("directive principles") || text.contains("part iv") ->
        ("Part IV Directives (Governance Guide)" to 0.64f) to ("Part III Rights (Court-Enforceable)" to 0.92f)
    text.contains("forager") || text.contains("granar") || text.contains("neolithic") ->
        ("Forager workday (~4 hrs · mobile)" to 0.42f) to ("Early farmer surplus (dense towns)" to 0.88f)
    text.contains("indus") || text.contains("harappa") || text.contains("mohenjo") ->
        ("Egypt · Royal Tomb Focus" to 0.84f) to ("Harappa · Civic Drainage & Grid" to 0.90f)
    text.contains("gutenberg") || text.contains("paper") || text.contains("print") ->
        ("Hand-copied manuscript speed" to 0.24f) to ("Movable type print circulation" to 0.92f)
    text.contains("athens") || text.contains("sortition") ->
        ("Hereditary oligarchy access" to 0.28f) to ("Citizen Assembly & lottery" to 0.82f)
    text.contains("maya") || text.contains("reservoir") ->
        ("Dry-season natural surface water" to 0.22f) to ("Engineered zeolite reservoir yield" to 0.88f)
    text.contains("roman") && text.contains("concrete") ->
        ("Modern steel-pier marine lifespan" to 0.32f) to ("Pozzolana concrete (2,000+ yrs)" to 0.94f)
    text.contains("ashoka") || text.contains("kalinga") ->
        ("Expansion by military conquest" to 0.36f) to ("Rule via Dhamma & public edicts" to 0.86f)
    text.contains("industrial") || text.contains("rail") ->
        ("Pre-industrial local solar time" to 0.30f) to ("Synchronized rail & factory scale" to 0.90f)
    else ->
        ("Earlier local baseline" to 0.40f) to ("${lessonTitle.take(22)} breakthrough" to 0.86f)
}

private fun resolveArtifactMotif(
    text: String,
    region: String,
    heading: String
): Pair<ArtifactMotifKind, String> = when {
    text.contains("article 32") || text.contains("writ") || text.contains("supreme court") ->
        ArtifactMotifKind.PILLAR to "Supreme Court Writ Seal (Art. 32)"
    text.contains("preamble") || text.contains("395 articles") || text.contains("drafting committee") ->
        ArtifactMotifKind.PRESS to "Calligraphed Constitution Folio"
    text.contains("cuneiform") || text.contains("clay") || text.contains("barley") ->
        ArtifactMotifKind.TABLET to "Clay Ration & Cuneiform Tablet"
    text.contains("seal") || text.contains("steatite") || text.contains("indus") || text.contains("harappa") ->
        ArtifactMotifKind.SEAL to "Carved Steatite Trade Seal"
    text.contains("hammurabi") || text.contains("stele") || text.contains("twelve tables") || text.contains("maya") ->
        ArtifactMotifKind.STELE to "Inscribed Public Stone Stele"
    text.contains("ashoka") || text.contains("pillar") || text.contains("maurya") || text.contains("edict") ->
        ArtifactMotifKind.PILLAR to "Polished Sandstone Edict Pillar"
    text.contains("gutenberg") || text.contains("press") || text.contains("paper") || text.contains("constitution") || text.contains("charter") ->
        ArtifactMotifKind.PRESS to "Printed Folio & Charter Matrix"
    text.contains("astrolabe") || text.contains("compass") || text.contains("seismoscope") || text.contains("alexandria") || text.contains("sky") ->
        ArtifactMotifKind.ASTROLABE to "Celestial & Navigational Instrument"
    region.contains("East Asia", ignoreCase = true) ->
        ArtifactMotifKind.TABLET to "Inscribed Divination & Bronze Record"
    else ->
        ArtifactMotifKind.ASTROLABE to heading.take(32)
}
