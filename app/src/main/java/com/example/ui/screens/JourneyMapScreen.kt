package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.data.local.LessonProgressEntity
import com.example.model.EraProgressState
import com.example.model.HistoryLesson
import com.example.ui.components.EraIllustrationBanner
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.TelemetryPill
import com.example.ui.components.WaxSealBadge
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudSyncStatus

@Composable
fun JourneyMapScreen(
    uiState: ChronicleUiState,
    cloudStatus: CloudSyncStatus,
    onOpenLesson: (String) -> Unit,
    onLockedEraClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val nextLesson = uiState.nextRecommendedLessonId?.let { WorldHistoryCatalog.findLesson(it) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .testTag("journey_map_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item(key = "masthead") {
                EditorialMasthead(
                    streakDays = uiState.stats.currentStreakDays,
                    totalXp = uiState.stats.totalXp,
                    completedLessons = uiState.totalCompletedLessons,
                    totalLessons = uiState.totalLessonsCount,
                    cloudStatus = cloudStatus
                )
            }

            if (nextLesson != null) {
                item(key = "continue_card") {
                    ContinueReadingHeroCard(
                        lesson = nextLesson,
                        isFirstLaunch = uiState.totalCompletedLessons == 0,
                        onOpenLesson = { onOpenLesson(nextLesson.id) }
                    )
                }
            }

            items(
                items = uiState.eras,
                key = { it.era.id }
            ) { eraState ->
                EraMapSection(
                    eraState = eraState,
                    progressMap = uiState.progressByLessonId,
                    recommendedLessonId = uiState.nextRecommendedLessonId,
                    onOpenLesson = onOpenLesson,
                    onLockedEraClicked = onLockedEraClicked
                )
            }

            item(key = "footer_colophon") {
                OpenScholarshipColophon()
            }
        }
    }
}

@Composable
private fun EditorialMasthead(
    streakDays: Int,
    totalXp: Int,
    completedLessons: Int,
    totalLessons: Int,
    cloudStatus: CloudSyncStatus
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "WORLD HISTORY FOLIO",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Chronicle",
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TelemetryPill(
                    icon = Icons.Default.LocalFireDepartment,
                    label = "${streakDays}d",
                    tint = MaterialTheme.colorScheme.primary,
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
                TelemetryPill(
                    icon = Icons.Default.Stars,
                    label = "$totalXp XP",
                    tint = MaterialTheme.colorScheme.secondary,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                val syncIcon = if (cloudStatus == CloudSyncStatus.SYNCED) {
                    Icons.Default.CloudDone
                } else {
                    Icons.Default.OfflinePin
                }
                val syncLabel = if (cloudStatus == CloudSyncStatus.SYNCED) {
                    "Offline Ready · Cloud Synced"
                } else {
                    "100% Offline Archive Ready"
                }
                Icon(
                    imageVector = syncIcon,
                    contentDescription = syncLabel,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = syncLabel,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = "$completedLessons / $totalLessons stories",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ContinueReadingHeroCard(
    lesson: HistoryLesson,
    isFirstLaunch: Boolean,
    onOpenLesson: () -> Unit
) {
    InkHairlineCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("continue_story_card"),
        borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isFirstLaunch) "BEGIN YOUR JOURNEY" else "UP NEXT ON THE MAP",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "${lesson.dateLabel} · ${lesson.readMinutes} min read",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = lesson.title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = lesson.hookQuestion,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(14.dp))

            Button(
                onClick = onOpenLesson,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("open_next_story_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isFirstLaunch) "Read First Story" else "Continue Story",
                    style = MaterialTheme.typography.labelLarge
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun EraMapSection(
    eraState: EraProgressState,
    progressMap: Map<String, LessonProgressEntity>,
    recommendedLessonId: String?,
    onOpenLesson: (String) -> Unit,
    onLockedEraClicked: (String) -> Unit
) {
    val era = eraState.era
    val progressFraction = if (eraState.totalLessons > 0) {
        eraState.completedLessons.toFloat() / eraState.totalLessons.toFloat()
    } else 0f

    InkHairlineCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("era_card_${era.id}"),
        borderColor = if (eraState.isMastered) {
            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.55f)
        } else {
            MaterialTheme.colorScheme.outline
        }
    ) {
        EraIllustrationBanner(
            era = era,
            isUnlocked = eraState.isUnlocked,
            isMastered = eraState.isMastered
        )

        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = era.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = if (eraState.isUnlocked) {
                            MaterialTheme.colorScheme.onSurface
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = era.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (eraState.isMastered) {
                        MaterialTheme.colorScheme.tertiaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant
                    }
                ) {
                    Text(
                        text = "${eraState.completedLessons}/${eraState.totalLessons}",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (eraState.isMastered) {
                            MaterialTheme.colorScheme.onTertiaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            LinearProgressIndicator(
                progress = { progressFraction },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp),
                color = if (eraState.isMastered) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )

            if (!eraState.isUnlocked && eraState.unlockRequirementText != null) {
                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(role = Role.Button) {
                            onLockedEraClicked(eraState.unlockRequirementText)
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Era locked",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = eraState.unlockRequirementText,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Winding Cartographic Lesson Path
            era.lessons.forEachIndexed { index, lesson ->
                val isCompleted = progressMap[lesson.id]?.completed == true
                val isRecommended = lesson.id == recommendedLessonId && eraState.isUnlocked
                val alignRight = index % 2 == 1

                LessonPathNodeRow(
                    lesson = lesson,
                    isUnlocked = eraState.isUnlocked,
                    isCompleted = isCompleted,
                    isRecommended = isRecommended,
                    alignRight = alignRight,
                    onClick = {
                        if (eraState.isUnlocked) {
                            onOpenLesson(lesson.id)
                        } else {
                            onLockedEraClicked(
                                eraState.unlockRequirementText ?: "Complete the prior era to unlock."
                            )
                        }
                    }
                )

                if (index < era.lessons.lastIndex) {
                    CartographicPathConnector(
                        fromRightToLeft = alignRight,
                        isCompletedTrail = isCompleted && eraState.isUnlocked
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Era Artifact Milestone Footer
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (eraState.isMastered) {
                    MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)
                } else {
                    MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                },
                border = BorderStroke(
                    1.dp,
                    if (eraState.isMastered) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)
                    else MaterialTheme.colorScheme.outlineVariant
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.WorkspacePremium,
                        contentDescription = "Era Artifact",
                        tint = if (eraState.isMastered) {
                            MaterialTheme.colorScheme.tertiary
                        } else {
                            MaterialTheme.colorScheme.secondary
                        },
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (eraState.isMastered) {
                                "ARTIFACT COLLECTED · ${era.artifactName}"
                            } else {
                                "ERA REWARD · ${era.artifactName}"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = if (eraState.isMastered) {
                                MaterialTheme.colorScheme.onTertiaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                        Text(
                            text = era.artifactOrigin,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LessonPathNodeRow(
    lesson: HistoryLesson,
    isUnlocked: Boolean,
    isCompleted: Boolean,
    isRecommended: Boolean,
    alignRight: Boolean,
    onClick: () -> Unit
) {
    val sealBg = when {
        isCompleted -> MaterialTheme.colorScheme.tertiary
        isRecommended -> MaterialTheme.colorScheme.primary
        isUnlocked -> MaterialTheme.colorScheme.surface
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val sealFg = when {
        isCompleted -> MaterialTheme.colorScheme.onTertiary
        isRecommended -> MaterialTheme.colorScheme.onPrimary
        isUnlocked -> MaterialTheme.colorScheme.onSurface
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    val sealRing = when {
        isCompleted -> MaterialTheme.colorScheme.tertiary
        isRecommended -> MaterialTheme.colorScheme.primary
        isUnlocked -> MaterialTheme.colorScheme.outline
        else -> MaterialTheme.colorScheme.outlineVariant
    }
    val sealIcon = when {
        isCompleted -> Icons.Default.Check
        isUnlocked -> Icons.Default.Explore
        else -> Icons.Default.Lock
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(role = Role.Button, onClick = onClick)
            .testTag("lesson_node_${lesson.id}"),
        shape = RoundedCornerShape(10.dp),
        color = when {
            isRecommended -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
            isCompleted -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.28f)
            else -> MaterialTheme.colorScheme.background.copy(alpha = 0.55f)
        },
        border = BorderStroke(
            width = if (isRecommended) 1.5.dp else 1.dp,
            color = when {
                isRecommended -> MaterialTheme.colorScheme.primary
                isCompleted -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)
                else -> MaterialTheme.colorScheme.outlineVariant
            }
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (!alignRight) {
                WaxSealBadge(
                    icon = sealIcon,
                    contentDescription = if (isCompleted) "Completed story" else if (isUnlocked) "Open story" else "Locked story",
                    backgroundColor = sealBg,
                    contentColor = sealFg,
                    ringColor = sealRing,
                    size = 48.dp
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = lesson.region.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isRecommended) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "· ${lesson.dateLabel}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = lesson.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = lesson.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            if (alignRight) {
                WaxSealBadge(
                    icon = sealIcon,
                    contentDescription = if (isCompleted) "Completed story" else if (isUnlocked) "Open story" else "Locked story",
                    backgroundColor = sealBg,
                    contentColor = sealFg,
                    ringColor = sealRing,
                    size = 48.dp
                )
            }
        }
    }
}

@Composable
private fun CartographicPathConnector(
    fromRightToLeft: Boolean,
    isCompletedTrail: Boolean
) {
    val trailColor = if (isCompletedTrail) {
        MaterialTheme.colorScheme.tertiary
    } else {
        MaterialTheme.colorScheme.outline
    }
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(22.dp)
    ) {
        val startX = if (fromRightToLeft) size.width * 0.84f else size.width * 0.16f
        val endX = if (fromRightToLeft) size.width * 0.16f else size.width * 0.84f
        val path = Path().apply {
            moveTo(startX, 0f)
            cubicTo(
                startX, size.height * 0.55f,
                endX, size.height * 0.45f,
                endX, size.height
            )
        }
        drawPath(
            path = path,
            color = trailColor,
            style = Stroke(
                width = if (isCompletedTrail) 3.dp.toPx() else 2.dp.toPx(),
                pathEffect = if (isCompletedTrail) null else PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)
            )
        )
        drawCircle(
            color = trailColor,
            radius = 3.dp.toPx(),
            center = Offset(size.width * 0.5f, size.height * 0.5f)
        )
    }
}

@Composable
private fun OpenScholarshipColophon() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "FREE · OPEN KNOWLEDGE · OFFLINE FIRST",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "All five global eras are pre-bundled for classrooms and learners everywhere.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
