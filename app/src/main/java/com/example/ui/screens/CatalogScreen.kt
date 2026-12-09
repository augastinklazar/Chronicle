package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.CourseRegistry
import com.example.model.MainTopic
import com.example.model.SubtopicCourse
import com.example.ui.components.CircularArchivalStamp
import com.example.ui.components.GoogleFourColorDots
import com.example.ui.components.GradientProgressBar
import com.example.ui.components.HairlineCenterDotDivider
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.KineticCounterText
import com.example.ui.components.KineticHeadline
import com.example.ui.components.PremiumTemplateHeroCard
import com.example.ui.components.everChangingHomeAuroraBackdrop
import com.example.ui.components.multiColorGradientBorder
import com.example.ui.components.premiumGradientTemplate
import com.example.ui.components.staggeredMotionReveal
import com.example.ui.components.tactileSpringPress
import com.example.ui.theme.AtmosphereChoice
import com.example.ui.theme.GoogleDisplayFamily
import com.example.ui.theme.GradientTemplateStyle
import com.example.ui.theme.LocalAtmosphereChoice
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.coursePaletteFor
import com.example.ui.theme.topicPaletteFor
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudSyncStatus

@Composable
fun CatalogScreen(
    uiState: ChronicleUiState,
    cloudStatus: CloudSyncStatus,
    onSelectCourse: (courseId: String) -> Unit,
    onComingSoonClicked: (topicTitle: String) -> Unit,
    onSelectAtmosphere: (AtmosphereChoice) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val isDark = LocalChronicleDarkMode.current
    val activeAtmosphere = LocalAtmosphereChoice.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .everChangingHomeAuroraBackdrop(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .testTag("catalog_library_list"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "catalog_masthead") {
                CatalogGoogleHeroHeader(
                    uiState = uiState,
                    cloudStatus = cloudStatus,
                    atmosphere = activeAtmosphere,
                    modifier = Modifier.staggeredMotionReveal(index = 0, key = "catalog_hero")
                )
            }

            item(key = "atmosphere_picker") {
                AtmospherePickerStrip(
                    selected = activeAtmosphere,
                    onSelect = { choice ->
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectAtmosphere(choice)
                    },
                    modifier = Modifier.staggeredMotionReveal(index = 1, key = "atmosphere_picker")
                )
            }

            item(key = "catalog_section_label") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp)
                        .staggeredMotionReveal(index = 2, key = "catalog_section"),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Explore subjects",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.SemiBold
                    )
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(
                                Brush.horizontalGradient(
                                    topicPaletteFor("history", isDark).colors
                                )
                            )
                    ) {
                        Text(
                            text = "${CourseRegistry.liveCourses.size} live courses",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            itemsIndexed(
                items = CourseRegistry.mainTopics,
                key = { _, topic -> topic.id }
            ) { index, topic ->
                val folioNumeral = (index + 1).toString().padStart(2, '0')
                MainTopicExhibitionCard(
                    folioNumeral = folioNumeral,
                    topic = topic,
                    activeCourseId = uiState.activeCourseId,
                    courseProgressByCourseId = uiState.courseProgressByCourseId,
                    isDark = isDark,
                    onSelectCourse = { courseId ->
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectCourse(courseId)
                    },
                    onComingSoonClicked = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onComingSoonClicked(topic.title)
                    },
                    modifier = Modifier.staggeredMotionReveal(index = index + 2, key = topic.id)
                )
            }

            item(key = "catalog_colophon") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    GoogleFourColorDots(dotSize = 6.dp)
                    Text(
                        text = "Chronicle · Free, offline-first knowledge with FSRS-4.5 retention",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun AtmospherePickerStrip(
    selected: AtmosphereChoice,
    onSelect: (AtmosphereChoice) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "ATMOSPHERE",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (selected == AtmosphereChoice.AUTO) "Adaptive per era" else selected.label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
        }

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("atmosphere_picker_row"),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(AtmosphereChoice.entries, key = { it.name }) { choice ->
                val isSelected = choice == selected
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.92f)
                    } else {
                        MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.82f)
                    },
                    border = BorderStroke(
                        width = if (isSelected) 1.25.dp else 1.dp,
                        brush = if (isSelected) {
                            Brush.linearGradient(
                                listOf(
                                    Color.White.copy(alpha = 0.28f),
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.65f)
                                )
                            )
                        } else {
                            Brush.linearGradient(
                                listOf(
                                    Color.White.copy(alpha = 0.14f),
                                    Color.White.copy(alpha = 0.05f)
                                )
                            )
                        }
                    ),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable(role = Role.Tab) { onSelect(choice) }
                        .testTag("atmosphere_chip_${choice.name.lowercase()}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(Brush.linearGradient(choice.swatchColors))
                        )
                        Text(
                            text = choice.label,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CatalogGoogleHeroHeader(
    uiState: ChronicleUiState,
    cloudStatus: CloudSyncStatus,
    atmosphere: AtmosphereChoice,
    modifier: Modifier = Modifier
) {
    val totalSealedAcrossCourses = remember(uiState.courseProgressByCourseId) {
        uiState.courseProgressByCourseId.values.sumOf { it.first }
    }
    val totalAvailableAcrossCourses = remember(uiState.courseProgressByCourseId) {
        uiState.courseProgressByCourseId.values.sumOf { it.second }.coerceAtLeast(1)
    }
    val overallProgress = (totalSealedAcrossCourses.toFloat() / totalAvailableAcrossCourses.toFloat())
        .coerceIn(0f, 1f)

    PremiumTemplateHeroCard(
        style = atmosphere.resolve(GradientTemplateStyle.AURORA_SILK),
        shape = RoundedCornerShape(30.dp),
        intensity = 1.0f,
        scrimOverlay = true,
        accentGlowColor = Color(0xFF86FFF6),
        showContours = true,
        modifier = modifier
            .fillMaxWidth()
            .testTag("catalog_masthead")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 22.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            GoogleFourColorDots(dotSize = 5.dp)
                            Text(
                                text = "CHRONICLE LIBRARY",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    KineticHeadline(
                        text = "Chronicle",
                        style = MaterialTheme.typography.displayLarge,
                        color = Color.White,
                        staggerDelayMs = 45L
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Choose a subject to explore interactive stories, chrono-atlases & your personal codex.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.88f)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                CircularArchivalStamp(
                    topLabel = "LIB",
                    bottomLabel = "${CourseRegistry.liveCourses.size} LIVE",
                    inkColor = Color.White,
                    accentColor = Color.White,
                    size = 64.dp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.20f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.26f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = "Streak",
                            tint = Color(0xFFFFD54F),
                            modifier = Modifier.size(15.dp)
                        )
                        KineticCounterText(
                            targetValue = uiState.stats.currentStreakDays,
                            suffix = "d streak",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = Color.White
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.20f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.26f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Stars,
                            contentDescription = "Scholar XP",
                            tint = Color(0xFF80CBC4),
                            modifier = Modifier.size(15.dp)
                        )
                        KineticCounterText(
                            targetValue = uiState.stats.totalXp,
                            suffix = " XP",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                if (uiState.dueCodexCount > 0) {
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFF0B0E16).copy(alpha = 0.88f),
                        border = BorderStroke(1.dp, Color(0xFF8AB4F8).copy(alpha = 0.55f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Psychology,
                                contentDescription = "FSRS reviews due",
                                tint = Color(0xFF8AB4F8),
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "${uiState.dueCodexCount} due",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val syncIcon = if (cloudStatus == CloudSyncStatus.SYNCED) Icons.Default.CloudDone else Icons.Default.OfflinePin
                    Icon(
                        imageVector = syncIcon,
                        contentDescription = null,
                        tint = Color(0xFF6DD58C),
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${uiState.activeTier.title} · ${uiState.activeTier.identity}",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White.copy(alpha = 0.90f)
                    )
                }
                Text(
                    text = "$totalSealedAcrossCourses / $totalAvailableAcrossCourses sealed",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            GradientProgressBar(
                progress = overallProgress,
                gradientColors = listOf(Color(0xFF8AB4F8), Color(0xFF5EEAD4), Color(0xFFFCD34D)),
                trackColor = Color.White.copy(alpha = 0.16f),
                height = 5.dp
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MainTopicExhibitionCard(
    folioNumeral: String,
    topic: MainTopic,
    activeCourseId: String,
    courseProgressByCourseId: Map<String, Pair<Int, Int>>,
    isDark: Boolean,
    onSelectCourse: (String) -> Unit,
    onComingSoonClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val topicIcon = iconForTopic(topic.iconKey)
    val palette = remember(topic.id, isDark) { topicPaletteFor(topic.id, isDark) }
    val cardShape = RoundedCornerShape(26.dp)

    InkHairlineCard(
        modifier = modifier
            .fillMaxWidth()
            .multiColorGradientBorder(
                colors = palette.colors,
                width = if (topic.isAvailable) 1.35.dp else 1.dp,
                shape = cardShape,
                alpha = if (topic.isAvailable) 0.55f else 0.28f
            )
            .then(
                if (!topic.isAvailable) {
                    Modifier.clickable(role = Role.Button, onClick = onComingSoonClicked)
                } else {
                    Modifier
                }
            )
            .testTag("catalog_topic_${topic.id}"),
        containerColor = if (topic.isAvailable) {
            MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.84f)
        } else {
            MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.78f)
        },
        borderColor = Color.Transparent,
        gradientOverlay = palette.softWash(alpha = if (topic.isAvailable) 0.14f else 0.09f),
        cornerRadius = 26.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(palette.linearBrush()),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = topicIcon,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(23.dp)
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (topic.isAvailable) "DISCIPLINE $folioNumeral · LIVE" else "DISCIPLINE $folioNumeral · COMING SOON",
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = topic.title,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                if (!topic.isAvailable) {
                    Surface(
                        shape = CircleShape,
                        color = palette.container.copy(alpha = 0.85f)
                    ) {
                        Text(
                            text = "Soon",
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.onContainer,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Text(
                text = topic.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (topic.isAvailable) {
                HairlineCenterDotDivider(
                    lineColor = palette.primary.copy(alpha = 0.35f),
                    dotColor = palette.primary
                )

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    topic.subtopics.forEach { course ->
                        val progressPair = courseProgressByCourseId[course.id] ?: (0 to course.lessonCount)
                        SubtopicCourseShelfCard(
                            course = course,
                            completedLessons = progressPair.first,
                            totalLessons = progressPair.second.coerceAtLeast(1),
                            isCurrentlyActive = course.id == activeCourseId,
                            isDark = isDark,
                            onClick = { onSelectCourse(course.id) }
                        )
                    }
                }
            } else {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    topic.subtopics.forEach { preview ->
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                            border = BorderStroke(1.dp, palette.primary.copy(alpha = 0.25f))
                        ) {
                            Text(
                                text = "${preview.title} · ${preview.eraCount} Eras",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SubtopicCourseShelfCard(
    course: SubtopicCourse,
    completedLessons: Int,
    totalLessons: Int,
    isCurrentlyActive: Boolean,
    isDark: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val coursePalette = remember(course.id, isDark) { coursePaletteFor(course.id, isDark) }
    val progressFraction = (completedLessons.toFloat() / totalLessons.toFloat()).coerceIn(0f, 1f)
    val cardShape = RoundedCornerShape(22.dp)

    Surface(
        shape = cardShape,
        color = if (isCurrentlyActive) {
            MaterialTheme.colorScheme.surface
        } else {
            MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.94f)
        },
        tonalElevation = if (isCurrentlyActive) 2.dp else 0.dp,
        modifier = Modifier
            .fillMaxWidth()
            .tactileSpringPress(interactionSource)
            .multiColorGradientBorder(
                colors = coursePalette.colors,
                width = if (isCurrentlyActive) 1.75.dp else 1.dp,
                shape = cardShape,
                alpha = if (isCurrentlyActive) 0.85f else 0.35f
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick
            )
            .testTag("catalog_course_${course.id}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Live animated mini gradient template ribbon along the top edge (Aurora Silk / Ember Ribbon)
            val resolvedCourseStyle = LocalAtmosphereChoice.current.resolve(coursePalette.preferredTemplate)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .premiumGradientTemplate(
                        style = resolvedCourseStyle,
                        intensity = 0.96f,
                        scrimOverlay = false
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(coursePalette.softWash(alpha = if (isCurrentlyActive) 0.14f else 0.08f))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(coursePalette.linearBrush())
                        )
                        Text(
                            text = "${course.eraCount} Eras · ${course.lessonCount} Lessons",
                            style = MaterialTheme.typography.labelMedium,
                            color = coursePalette.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (isCurrentlyActive) {
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(coursePalette.horizontalBrush())
                        ) {
                            Text(
                                text = "Active",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = course.title,
                            fontFamily = GoogleDisplayFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 21.sp,
                            lineHeight = 26.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = course.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(coursePalette.linearBrush()),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Open ${course.title}",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (completedLessons == 0) "Start from Chapter 1" else "$completedLessons of $totalLessons chapters completed",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${(progressFraction * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall,
                            color = coursePalette.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    GradientProgressBar(
                        progress = progressFraction,
                        gradientColors = listOf(coursePalette.primary, coursePalette.ambientOrbs[1], coursePalette.ambientOrbs[2]),
                        height = 6.dp
                    )
                }
            }
        }
    }
}

private fun iconForTopic(iconKey: String): ImageVector = when (iconKey) {
    "history" -> Icons.Default.Public
    "philosophy" -> Icons.Default.AccountBalance
    "economics" -> Icons.Default.TrendingUp
    "science" -> Icons.Default.Science
    else -> Icons.Default.AutoStories
}
