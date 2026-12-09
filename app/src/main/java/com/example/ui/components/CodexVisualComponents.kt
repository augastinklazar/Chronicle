package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.CourseRegistry
import com.example.data.curriculum.LoadedContentPack
import com.example.data.local.CausalLinkEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.MasteryTelemetryEntity
import com.example.model.MasteryTier
import com.example.ui.theme.ChronicleMotion
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.LocalReducedMotion
import com.example.ui.theme.eraAccentFor
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

val ConstellationThemes = listOf(
    "All Threads",
    "Trade & Networks",
    "Science & Print",
    "Law & Empire",
    "Rights & Revolutions"
)

@Composable
fun MasteryPentagonRadarCard(
    telemetry: MasteryTelemetryEntity,
    activeTier: MasteryTier,
    modifier: Modifier = Modifier
) {
    val reducedMotion = LocalReducedMotion.current
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val outline = MaterialTheme.colorScheme.outline
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant

    val axes = listOf(
        "Chronology" to telemetry.chronologyScore,
        "Causality" to telemetry.causalityScore,
        "Geography" to telemetry.geographyScore,
        "Forensics" to telemetry.sourceAnalysisScore,
        "Synthesis" to telemetry.synthesisScore
    )
    val normalized = axes.map { (_, score) -> (score / 100f).coerceIn(0.12f, 1f) }
    var mounted by remember { mutableStateOf(reducedMotion) }
    LaunchedEffect(Unit) {
        mounted = true
    }
    val radarSpec = if (reducedMotion) tween<Float>(0) else ChronicleMotion.expressiveSpring()
    val r0 by animateFloatAsState(if (mounted) normalized[0] else 0.15f, radarSpec, label = "radar_0")
    val r1 by animateFloatAsState(if (mounted) normalized[1] else 0.15f, radarSpec, label = "radar_1")
    val r2 by animateFloatAsState(if (mounted) normalized[2] else 0.15f, radarSpec, label = "radar_2")
    val r3 by animateFloatAsState(if (mounted) normalized[3] else 0.15f, radarSpec, label = "radar_3")
    val r4 by animateFloatAsState(if (mounted) normalized[4] else 0.15f, radarSpec, label = "radar_4")
    val animatedRadii = listOf(r0, r1, r2, r3, r4)

    InkHairlineCard(
        modifier = modifier
            .fillMaxWidth()
            .testTag("mastery_radar_card"),
        borderColor = primary.copy(alpha = 0.45f)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "FIVE-AXIS HISTORICAL INTELLIGENCE",
                        style = MaterialTheme.typography.labelSmall,
                        color = primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${activeTier.title} · ${activeTier.identity}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "T${activeTier.level}/5",
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = JetBrainsMonoFamily,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Canvas(
                    modifier = Modifier
                        .size(144.dp)
                        .padding(6.dp)
                ) {
                    val cx = size.width / 2f
                    val cy = size.height / 2f
                    val maxR = size.minDimension * 0.46f

                    listOf(0.33f, 0.66f, 1f).forEach { ring ->
                        val webPath = Path()
                        for (i in 0 until 5) {
                            val angle = (-PI / 2.0) + (2.0 * PI * i / 5.0)
                            val x = cx + (maxR * ring * cos(angle)).toFloat()
                            val y = cy + (maxR * ring * sin(angle)).toFloat()
                            if (i == 0) webPath.moveTo(x, y) else webPath.lineTo(x, y)
                        }
                        webPath.close()
                        drawPath(
                            path = webPath,
                            color = outline.copy(alpha = 0.55f),
                            style = Stroke(width = 1.2f)
                        )
                    }

                    for (i in 0 until 5) {
                        val angle = (-PI / 2.0) + (2.0 * PI * i / 5.0)
                        drawLine(
                            color = surfaceVariant,
                            start = Offset(cx, cy),
                            end = Offset(
                                cx + (maxR * cos(angle)).toFloat(),
                                cy + (maxR * sin(angle)).toFloat()
                            ),
                            strokeWidth = 1.2f
                        )
                    }

                    val dataPath = Path()
                    val points = mutableListOf<Offset>()
                    for (i in 0 until 5) {
                        val angle = (-PI / 2.0) + (2.0 * PI * i / 5.0)
                        val r = maxR * animatedRadii[i]
                        val pt = Offset(cx + (r * cos(angle)).toFloat(), cy + (r * sin(angle)).toFloat())
                        points.add(pt)
                        if (i == 0) dataPath.moveTo(pt.x, pt.y) else dataPath.lineTo(pt.x, pt.y)
                    }
                    dataPath.close()
                    drawPath(path = dataPath, color = primary.copy(alpha = 0.24f))
                    drawPath(path = dataPath, color = primary, style = Stroke(width = 2.4f))

                    points.forEach { pt ->
                        drawCircle(color = secondary, radius = 4.dp.toPx(), center = pt)
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    axes.forEachIndexed { index, (axisName, score) ->
                        val barFraction = animatedRadii[index].coerceIn(0.08f, 1f)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(surfaceVariant.copy(alpha = 0.24f))
                        ) {
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(barFraction)
                                        .fillMaxHeight()
                                        .background(primary.copy(alpha = 0.16f))
                                )
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = axisName,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = "$score pts",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontFamily = JetBrainsMonoFamily,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = activeTier.focusSummary,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KnowledgeConstellationView(
    selectedTheme: String,
    contentPack: LoadedContentPack,
    progressMap: Map<String, LessonProgressEntity>,
    causalLinks: List<CausalLinkEntity>,
    recommendedLessonId: String?,
    onSelectTheme: (String) -> Unit,
    onOpenLesson: (String) -> Unit,
    modifier: Modifier = Modifier,
    activeCourseId: String = CourseRegistry.COURSE_WORLD_HISTORY
) {
    val isDark = LocalChronicleDarkMode.current
    val primaryColor = MaterialTheme.colorScheme.primary
    val outlineColor = MaterialTheme.colorScheme.outline
    val completedColor = MaterialTheme.colorScheme.tertiary
    val catalog = CourseRegistry.catalogById(activeCourseId)

    val matchingLessons = catalog.allLessons.filter { lesson ->
        if (selectedTheme == "All Threads") true
        else {
            val tags = contentPack.enrichmentsByLessonId[lesson.id]?.themeTags.orEmpty()
            tags.any { tag ->
                when (selectedTheme) {
                    "Trade & Networks" -> tag.contains("Trade", true) || tag.contains("Silk", true) || tag.contains("Silver", true) || tag.contains("Global", true) || tag.contains("Maritime", true) || tag.contains("Ocean", true) || tag.contains("Monsoon", true) || tag.contains("Guild", true) || tag.contains("Economy", true)
                    "Science & Print" -> tag.contains("Science", true) || tag.contains("Print", true) || tag.contains("Engineering", true) || tag.contains("Writing", true) || tag.contains("Digital", true) || tag.contains("Innovation", true) || tag.contains("Astronomy", true) || tag.contains("Mathematics", true) || tag.contains("Metallurgy", true) || tag.contains("Urban", true) || tag.contains("Space", true)
                    "Law & Empire" -> tag.contains("Law", true) || tag.contains("Empire", true) || tag.contains("Governance", true) || tag.contains("State", true) || tag.contains("Bureaucracy", true) || tag.contains("Constitution", true) || tag.contains("Administration", true) || tag.contains("Dharma", true) || tag.contains("Polity", true)
                    "Rights & Revolutions" -> tag.contains("Rights", true) || tag.contains("Revolution", true) || tag.contains("Decolonization", true) || tag.contains("Democracy", true) || tag.contains("Reform", true) || tag.contains("Independence", true) || tag.contains("Satyagraha", true) || tag.contains("Bhakti", true) || tag.contains("Freedom", true) || tag.contains("Social", true)
                    else -> true
                }
            }
        }
    }

    val matchingLessonIds = matchingLessons.map { it.id }.toSet()
    val causalByLessonId = causalLinks.groupBy { it.fromLessonId }
    val activeCausalCount = causalLinks.count { it.fromLessonId in matchingLessonIds }
    val isThematicFilterActive = selectedTheme != "All Threads"

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            ConstellationThemes.forEach { theme ->
                FilterChip(
                    selected = selectedTheme == theme,
                    onClick = { onSelectTheme(theme) },
                    label = { Text(theme, style = MaterialTheme.typography.labelSmall) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier.testTag("constellation_theme_${theme.hashCode()}")
                )
            }
        }

        // Interactive Canvas Star-Map across Eras I..V with Thematic & Causal Edges
        InkHairlineCard(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("knowledge_constellation_canvas")
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "CONSTELLATION · ${matchingLessons.size} NODES",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = "$activeCausalCount causal edges",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (activeCausalCount > 0) completedColor else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (isThematicFilterActive) {
                        "Non-linear theme thread active — tap any connected story below to jump directly across eras."
                    } else {
                        "Select a thematic thread to trace cross-era lineages and unlock direct jumps across all ${catalog.eras.size} eras."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                ) {
                    val nodes = matchingLessons.take(18)
                    if (nodes.isEmpty()) return@Canvas

                    val maxEraSpan = (catalog.eras.size - 1).coerceAtLeast(1).toFloat()
                    val coords = nodes.mapIndexed { idx, lesson ->
                        val eraIdx = (catalog.eraById(lesson.eraId)?.orderIndex ?: 1) - 1
                        val x = size.width * (0.09f + 0.82f * (eraIdx / maxEraSpan))
                        val withinEraIndex = nodes.take(idx).count { it.eraId == lesson.eraId }
                        val yBand = (0.18f + (withinEraIndex % 4) * 0.21f).coerceIn(0.15f, 0.85f)
                        Offset(x, size.height * yBand)
                    }

                    // 1. Subtle thematic connecting edges between related nodes (cross-era lineage)
                    for (i in 0 until coords.lastIndex) {
                        val a = nodes[i]
                        val b = nodes[i + 1]
                        val bothUnlockedCausal = causalByLessonId.containsKey(a.id) && causalByLessonId.containsKey(b.id)
                        val edgeColor = when {
                            bothUnlockedCausal -> completedColor.copy(alpha = 0.82f)
                            isThematicFilterActive -> primaryColor.copy(alpha = 0.52f)
                            else -> outlineColor.copy(alpha = 0.42f)
                        }
                        val stroke = if (bothUnlockedCausal) 2.6f else if (isThematicFilterActive) 2.0f else 1.4f
                        drawLine(
                            color = edgeColor,
                            start = coords[i],
                            end = coords[i + 1],
                            strokeWidth = stroke,
                            pathEffect = if (bothUnlockedCausal || isThematicFilterActive) null else PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
                        )
                    }

                    // 2. Additional thematic cross-links sharing an exact tag when a theme filter is active
                    if (isThematicFilterActive) {
                        for (i in nodes.indices) {
                            val tagsA = contentPack.enrichmentsByLessonId[nodes[i].id]?.themeTags.orEmpty().toSet()
                            for (j in i + 2 until nodes.size) {
                                val tagsB = contentPack.enrichmentsByLessonId[nodes[j].id]?.themeTags.orEmpty().toSet()
                                if (tagsA.intersect(tagsB).isNotEmpty()) {
                                    drawLine(
                                        color = primaryColor.copy(alpha = 0.25f),
                                        start = coords[i],
                                        end = coords[j],
                                        strokeWidth = 1.2f
                                    )
                                }
                            }
                        }
                    }

                    // 3. Star nodes colored by Era Accent or Completed Sage, with outer causal halo
                    nodes.forEachIndexed { idx, lesson ->
                        val accent = eraAccentFor(lesson.eraId, isDark)
                        val isDone = progressMap[lesson.id]?.completed == true
                        val hasCausal = causalByLessonId.containsKey(lesson.id)
                        val color: Color = if (isDone) completedColor else accent.primary
                        if (hasCausal) {
                            drawCircle(
                                color = completedColor.copy(alpha = 0.35f),
                                radius = 14.dp.toPx(),
                                center = coords[idx],
                                style = Stroke(width = 1.5.dp.toPx())
                            )
                        }
                        drawCircle(color = color.copy(alpha = 0.22f), radius = 10.dp.toPx(), center = coords[idx])
                        drawCircle(color = color, radius = 5.dp.toPx(), center = coords[idx])
                    }
                }
            }
        }

        // Connected Lesson Cards — Non-linearly playable directly from the Constellation!
        matchingLessons.forEach { lesson ->
            val enrichment = contentPack.enrichmentsByLessonId[lesson.id]
            val era = catalog.eraById(lesson.eraId)
            val accent = eraAccentFor(lesson.eraId, isDark)
            val isCompleted = progressMap[lesson.id]?.completed == true
            val isRecommended = lesson.id == recommendedLessonId
            val nodeCausalCount = causalByLessonId[lesson.id]?.size ?: 0

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(role = Role.Button) { onOpenLesson(lesson.id) }
                    .testTag("constellation_node_${lesson.id}"),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(
                    width = if (isRecommended) 1.5.dp else 1.dp,
                    color = when {
                        isCompleted -> completedColor
                        isRecommended -> accent.primary
                        else -> accent.primary.copy(alpha = 0.42f)
                    }
                )
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "ERA ${era?.romanNumeral ?: ""} · ${lesson.dateLabel} · TIER ${enrichment?.masteryTier ?: 1}",
                                style = MaterialTheme.typography.labelSmall,
                                color = accent.primary,
                                fontWeight = FontWeight.SemiBold
                            )
                            if (isRecommended) {
                                Surface(
                                    shape = RoundedCornerShape(4.dp),
                                    color = accent.container
                                ) {
                                    Text(
                                        text = "RECOMMENDED",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = accent.primary,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                    )
                                }
                            }
                        }
                        Text(
                            text = lesson.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (enrichment != null) {
                            Text(
                                text = enrichment.modernBridge.headline,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (nodeCausalCount > 0) {
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "$nodeCausalCount unlocked causal link${if (nodeCausalCount == 1) "" else "s"} in Codex",
                                style = MaterialTheme.typography.labelSmall,
                                color = completedColor
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = when {
                            isCompleted -> Icons.Default.Check
                            isRecommended -> Icons.Default.Explore
                            else -> Icons.AutoMirrored.Filled.ArrowForward
                        },
                        contentDescription = if (isCompleted) "Completed story" else "Open story",
                        tint = if (isCompleted) completedColor else accent.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
