package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.LoadedContentPack
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.data.local.LessonProgressEntity
import com.example.data.local.MasteryTelemetryEntity
import com.example.model.MasteryTier
import com.example.ui.theme.LocalChronicleDarkMode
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
    // Scale gracefully up to 100 per axis for radar fill
    val normalized = axes.map { (_, score) -> (score / 100f).coerceIn(0.12f, 1f) }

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

                    // Concentric pentagon webs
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

                    // Spokes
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

                    // Learner mastery polygon
                    val dataPath = Path()
                    val points = mutableListOf<Offset>()
                    for (i in 0 until 5) {
                        val angle = (-PI / 2.0) + (2.0 * PI * i / 5.0)
                        val r = maxR * normalized[i]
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
                    axes.forEach { (axisName, score) ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = axisName,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "$score pts",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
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
    unlockedEraIds: Set<String>,
    onSelectTheme: (String) -> Unit,
    onOpenLesson: (String) -> Unit,
    onLockedClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalChronicleDarkMode.current
    val outlineColor = MaterialTheme.colorScheme.outline
    val completedColor = MaterialTheme.colorScheme.tertiary

    val matchingLessons = WorldHistoryCatalog.allLessons.filter { lesson ->
        if (selectedTheme == "All Threads") true
        else {
            val tags = contentPack.enrichmentsByLessonId[lesson.id]?.themeTags.orEmpty()
            tags.any { tag ->
                when (selectedTheme) {
                    "Trade & Networks" -> tag.contains("Trade", true) || tag.contains("Silk", true) || tag.contains("Silver", true) || tag.contains("Global", true)
                    "Science & Print" -> tag.contains("Science", true) || tag.contains("Print", true) || tag.contains("Engineering", true) || tag.contains("Writing", true) || tag.contains("Digital", true)
                    "Law & Empire" -> tag.contains("Law", true) || tag.contains("Empire", true) || tag.contains("Governance", true) || tag.contains("State", true)
                    "Rights & Revolutions" -> tag.contains("Rights", true) || tag.contains("Revolution", true) || tag.contains("Decolonization", true) || tag.contains("Democracy", true)
                    else -> true
                }
            }
        }
    }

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

        // Interactive Canvas Star-Map across Eras I..V
        InkHairlineCard(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("knowledge_constellation_canvas")
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "CROSS-ERA CONSTELLATION · ${matchingLessons.size} CONNECTED NODES",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                ) {
                    val nodes = matchingLessons.take(12)
                    if (nodes.isEmpty()) return@Canvas
                    val coords = nodes.mapIndexed { idx, lesson ->
                        val eraIdx = (WorldHistoryCatalog.findEra(lesson.eraId)?.orderIndex ?: 1) - 1
                        val x = size.width * (0.10f + 0.80f * (eraIdx / 4f))
                        val yBand = ((idx % 3) * 0.28f) + 0.22f
                        Offset(x, size.height * yBand)
                    }
                    // Thematic connecting threads
                    for (i in 0 until coords.lastIndex) {
                        drawLine(
                            color = outlineColor.copy(alpha = 0.55f),
                            start = coords[i],
                            end = coords[i + 1],
                            strokeWidth = 1.8f
                        )
                    }
                    // Star nodes colored by Era Accent or Completed Sage
                    nodes.forEachIndexed { idx, lesson ->
                        val accent = eraAccentFor(lesson.eraId, isDark)
                        val isDone = progressMap[lesson.id]?.completed == true
                        val isOpen = lesson.eraId in unlockedEraIds
                        val color: Color = when {
                            isDone -> completedColor
                            isOpen -> accent.primary
                            else -> outlineColor
                        }
                        drawCircle(color = color.copy(alpha = 0.22f), radius = 12.dp.toPx(), center = coords[idx])
                        drawCircle(color = color, radius = 5.5.dp.toPx(), center = coords[idx])
                    }
                }
            }
        }

        // Connected Lesson Cards for the active constellation thread
        matchingLessons.forEach { lesson ->
            val enrichment = contentPack.enrichmentsByLessonId[lesson.id]
            val era = WorldHistoryCatalog.findEra(lesson.eraId)
            val accent = eraAccentFor(lesson.eraId, isDark)
            val isCompleted = progressMap[lesson.id]?.completed == true
            val isUnlocked = lesson.eraId in unlockedEraIds

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(role = Role.Button) {
                        if (isUnlocked) onOpenLesson(lesson.id)
                        else onLockedClick("Complete prior era to unlock Era ${era?.romanNumeral ?: ""} stories.")
                    }
                    .testTag("constellation_node_${lesson.id}"),
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, if (isCompleted) completedColor else accent.primary.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "ERA ${era?.romanNumeral ?: ""} · ${lesson.dateLabel} · TIER ${enrichment?.masteryTier ?: 1}",
                            style = MaterialTheme.typography.labelSmall,
                            color = accent.primary,
                            fontWeight = FontWeight.SemiBold
                        )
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
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = when {
                            isCompleted -> Icons.Default.Check
                            isUnlocked -> Icons.AutoMirrored.Filled.ArrowForward
                            else -> Icons.Default.Lock
                        },
                        contentDescription = null,
                        tint = if (isCompleted) completedColor else accent.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
