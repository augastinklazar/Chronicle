package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ViewColumn
import androidx.compose.material.icons.filled.ViewStream
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ChronoRegionTrack
import com.example.model.GlobalTimeSlice
import com.example.model.TimelineMilestone
import com.example.ui.components.EditorialSpecRuleRow
import com.example.ui.components.HairlineCenterDotDivider
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.KineticHeadline
import com.example.ui.components.multiColorGradientBorder
import com.example.ui.components.premiumGradientTemplate
import com.example.ui.theme.CormorantDisplayFamily
import com.example.ui.theme.GradientTemplateStyle
import com.example.ui.theme.LocalAtmosphereChoice
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.eraAccentFor
import com.example.viewmodel.TimelineUiState
import kotlin.math.abs

/**
 * Deterministically assigns each [TimelineMilestone] to the single [GlobalTimeSlice]
 * with the smallest chronological distance `abs(milestone.yearNumeric - slice.yearNumeric)`.
 * Guarantees 0 orphaned milestones and 0 cross-slice duplicates.
 */
fun assignMilestonesToNearestSlices(
    milestones: List<TimelineMilestone>,
    slices: List<GlobalTimeSlice>
): Map<String, List<TimelineMilestone>> {
    if (slices.isEmpty()) return emptyMap()
    val grouped = linkedMapOf<String, MutableList<TimelineMilestone>>()
    slices.forEach { grouped[it.id] = mutableListOf() }
    milestones.forEach { milestone ->
        val nearest = slices.minByOrNull { slice ->
            abs(milestone.yearNumeric - slice.yearNumeric)
        } ?: return@forEach
        grouped.getOrPut(nearest.id) { mutableListOf() }.add(milestone)
    }
    return grouped
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimelineScreen(
    state: TimelineUiState,
    unlockedEraIds: Set<String>,
    onToggleAtlasMode: (Boolean) -> Unit,
    onTogglePinnedTrack: (ChronoRegionTrack) -> Unit,
    onTimeSliceExplored: () -> Unit,
    onSelectEra: (String?) -> Unit,
    onSelectRegion: (String) -> Unit,
    onSearchChange: (String) -> Unit,
    onOpenLesson: (String) -> Unit,
    onLockedLessonClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val atmosphere = LocalAtmosphereChoice.current
    var inspectedMilestone by remember { mutableStateOf<TimelineMilestone?>(null) }
    var inspectedSlice by remember { mutableStateOf<GlobalTimeSlice?>(null) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .premiumGradientTemplate(
                style = atmosphere.resolve(GradientTemplateStyle.COBALT_STIPPLE),
                intensity = 0.45f,
                scrimOverlay = false
            ),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (state.isMultiTrackAtlas) {
                                "SYNCHRONIZED CHRONO-ATLAS · ${state.activeCourseTitle.uppercase()}"
                            } else {
                                "CHRONOLOGICAL SPINE · ${state.activeCourseSpanLabel}"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                        KineticHeadline(
                            text = if (state.isMultiTrackAtlas) "Chrono-Atlas" else "${state.activeCourseTitle} Timeline",
                            style = MaterialTheme.typography.displayMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            staggerDelayMs = 40L
                        )
                    }

                    // Mode Toggle: Chrono-Atlas vs Spine
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(
                            selected = state.isMultiTrackAtlas,
                            onClick = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onToggleAtlasMode(true)
                            },
                            label = { Text("Atlas") },
                            leadingIcon = { Icon(Icons.Default.ViewColumn, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier.testTag("timeline_mode_atlas")
                        )
                        FilterChip(
                            selected = !state.isMultiTrackAtlas,
                            onClick = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onToggleAtlasMode(false)
                            },
                            label = { Text("Spine") },
                            leadingIcon = { Icon(Icons.Default.ViewStream, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier.testTag("timeline_mode_spine")
                        )
                    }
                }

                HairlineCenterDotDivider(
                    lineColor = MaterialTheme.colorScheme.outline,
                    dotColor = MaterialTheme.colorScheme.primary
                )

                if (state.isMultiTrackAtlas) {
                    // Regional Track Pinning Row
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(state.availableTracks, key = { it.id }) { track ->
                            val pinned = track in state.pinnedTracks
                            FilterChip(
                                selected = pinned,
                                onClick = {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onTogglePinnedTrack(track)
                                },
                                label = { Text(track.shortLabel, style = MaterialTheme.typography.labelSmall) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                ),
                                modifier = Modifier.testTag("atlas_pin_${track.id}")
                            )
                        }
                    }
                } else {
                    OutlinedTextField(
                        value = state.searchQuery,
                        onValueChange = onSearchChange,
                        placeholder = { Text("Search civilizations, inventions, years...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search timeline") },
                        trailingIcon = {
                            if (state.searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(Icons.Default.Close, contentDescription = "Clear search")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("timeline_search_input")
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        item(key = "era_all") {
                            FilterChip(
                                selected = state.selectedEraId == null,
                                onClick = { onSelectEra(null) },
                                label = { Text("All Ages") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("timeline_era_all")
                            )
                        }
                        items(state.catalogEras, key = { it.id }) { era ->
                            FilterChip(
                                selected = state.selectedEraId == era.id,
                                onClick = {
                                    onSelectEra(if (state.selectedEraId == era.id) null else era.id)
                                },
                                label = { Text("Era ${era.romanNumeral}") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("timeline_era_${era.id}")
                            )
                        }
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(state.distinctRegions, key = { it }) { region ->
                            FilterChip(
                                selected = state.selectedRegion == region,
                                onClick = { onSelectRegion(region) },
                                label = { Text(region, style = MaterialTheme.typography.bodySmall) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            )
                        }
                    }
                }
            }

            if (state.isMultiTrackAtlas) {
                MultiTrackChronoAtlasList(
                    slices = state.globalTimeSlices,
                    milestones = state.allCatalogMilestones,
                    pinnedTracks = state.availableTracks.filter { it in state.pinnedTracks },
                    onInspectSlice = { slice ->
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        onTimeSliceExplored()
                        inspectedSlice = slice
                    },
                    onInspectMilestone = { m ->
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        inspectedMilestone = m
                    },
                    modifier = Modifier.weight(1f)
                )
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .testTag("timeline_milestone_list"),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp)
                ) {
                    items(items = state.milestones, key = { it.id }) { milestone ->
                        TimelineSpineItem(
                            milestone = milestone,
                            isEraUnlocked = milestone.eraId in unlockedEraIds,
                            onClick = { inspectedMilestone = milestone }
                        )
                    }
                }
            }
        }
    }

    // Global Time Slice Snapshot Sheet
    val activeSlice = inspectedSlice
    if (activeSlice != null) {
        ModalBottomSheet(
            onDismissRequest = { inspectedSlice = null },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.primary
                    ) {
                        Text(
                            text = activeSlice.yearLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = "TIME SLICE SNAPSHOT",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = activeSlice.sliceTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                SnapshotMetaBox(label = "POPULATION CENTERS", body = activeSlice.populationCenters)
                SnapshotMetaBox(label = "DOMINANT TECHNOLOGIES", body = activeSlice.dominantTechnologies)
                SnapshotMetaBox(label = "ACTIVE TRADE CORRIDORS", body = activeSlice.activeTradeCorridors)

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Text(
                    text = "SIMULTANEOUS DEVELOPMENTS ACROSS TRACKS",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                state.availableTracks.forEach { track ->
                    val summary = activeSlice.trackEvents[track.id] ?: return@forEach
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = track.shortLabel.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = summary,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }

    // Individual Milestone Sheet
    val activeMilestone = inspectedMilestone
    if (activeMilestone != null) {
        val isUnlocked = activeMilestone.eraId in unlockedEraIds
        ModalBottomSheet(
            onDismissRequest = { inspectedMilestone = null },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(shape = RoundedCornerShape(6.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                        Text(
                            text = activeMilestone.yearLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = activeMilestone.region.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Text(activeMilestone.title, style = MaterialTheme.typography.headlineMedium)
                EditorialSpecRuleRow(label = "Chronology", value = activeMilestone.yearLabel)
                EditorialSpecRuleRow(label = "Region", value = activeMilestone.region)
                Text(activeMilestone.summary, style = MaterialTheme.typography.bodyLarge)
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "MEANWHILE ACROSS THE WORLD",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(activeMilestone.parallelContext, style = MaterialTheme.typography.bodyMedium)
                    }
                }
                Button(
                    onClick = {
                        val lessonId = activeMilestone.linkedLessonId
                        val eraTitle = activeMilestone.eraTitle
                        inspectedMilestone = null
                        if (isUnlocked) {
                            onOpenLesson(lessonId)
                        } else {
                            onLockedLessonClicked("Unlock $eraTitle on the Journey Map to open this story.")
                        }
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("timeline_open_story_button")
                ) {
                    Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (isUnlocked) "Read Full Narrative Story" else "Story Locked (${activeMilestone.eraTitle})")
                    if (isUnlocked) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun MultiTrackChronoAtlasList(
    slices: List<GlobalTimeSlice>,
    milestones: List<TimelineMilestone>,
    pinnedTracks: List<ChronoRegionTrack>,
    onInspectSlice: (GlobalTimeSlice) -> Unit,
    onInspectMilestone: (TimelineMilestone) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalChronicleDarkMode.current
    val milestonesBySliceId = remember(slices, milestones) {
        assignMilestonesToNearestSlices(milestones, slices)
    }
    LazyColumn(
        modifier = modifier
            .fillMaxWidth()
            .testTag("chrono_atlas_list"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item(key = "atlas_intro") {
            Text(
                text = "Tap any Time Slice bar to compare population centers, technologies, and trade corridors side-by-side.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(slices, key = { it.id }) { slice ->
            val sliceMilestones = milestonesBySliceId[slice.id].orEmpty()
            val primarySliceEraId = sliceMilestones.firstOrNull()?.eraId ?: "era_1"
            val sliceAccent = eraAccentFor(primarySliceEraId, isDark)

            InkHairlineCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .multiColorGradientBorder(
                        colors = sliceAccent.gradientColors,
                        width = 1.25.dp,
                        shape = RoundedCornerShape(24.dp),
                        alpha = 0.50f
                    )
                    .testTag("time_slice_${slice.id}"),
                borderColor = androidx.compose.ui.graphics.Color.Transparent
            ) {
                // Tappable Time Slice Header Bar with Multi-Color Era Gradient Pill
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(sliceAccent.softWashBrush(alphaStart = 0.20f, alphaMid = 0.12f, alphaEnd = 0.05f))
                        .clickable(role = Role.Button) { onInspectSlice(slice) }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(sliceAccent.horizontalBrush())
                        ) {
                            Text(
                                text = slice.yearLabel,
                                fontFamily = CormorantDisplayFamily,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 15.sp,
                                lineHeight = 18.sp,
                                color = androidx.compose.ui.graphics.Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = slice.sliceTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "TAP FOR TIME SLICE SNAPSHOT",
                                style = MaterialTheme.typography.labelSmall,
                                color = sliceAccent.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Icon(
                            imageVector = Icons.Default.Layers,
                            contentDescription = "Inspect time slice",
                            tint = sliceAccent.primary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                // Parallel Side-by-Side Regional Track Columns
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    pinnedTracks.forEach { track ->
                        val summaryText = slice.trackEvents[track.id] ?: "Regional developments underway."
                        val trackMilestones = sliceMilestones.filter { it.region in track.regions }
                        val trackEraId = trackMilestones.firstOrNull()?.eraId ?: "era_1"
                        val accent = eraAccentFor(trackEraId, isDark)

                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.background.copy(alpha = 0.7f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = track.shortLabel.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent.primary,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = summaryText,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                trackMilestones.forEach { m ->
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable(role = Role.Button) { onInspectMilestone(m) },
                                        shape = RoundedCornerShape(6.dp),
                                        color = accent.container.copy(alpha = 0.55f)
                                    ) {
                                        Text(
                                            text = "${m.yearLabel} · ${m.title}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = accent.onContainer,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SnapshotMetaBox(label: String, body: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = body,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun TimelineSpineItem(
    milestone: TimelineMilestone,
    isEraUnlocked: Boolean,
    onClick: () -> Unit
) {
    val accent = eraAccentFor(milestone.eraId, LocalChronicleDarkMode.current)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .clickable(role = Role.Button, onClick = onClick)
            .testTag("timeline_card_${milestone.id}")
    ) {
        Column(
            modifier = Modifier
                .width(28.dp)
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .height(16.dp)
                    .background(MaterialTheme.colorScheme.outline)
            )
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(if (isEraUnlocked) accent.primary else MaterialTheme.colorScheme.outline)
            )
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .weight(1f)
                    .background(MaterialTheme.colorScheme.outline)
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        InkHairlineCard(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = 12.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = milestone.yearLabel,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = accent.primary
                    )
                    Text(
                        text = milestone.region,
                        style = MaterialTheme.typography.labelSmall,
                        color = accent.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = milestone.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = milestone.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Meanwhile: ${milestone.parallelContext}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.tertiary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
