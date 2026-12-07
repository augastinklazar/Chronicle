package com.example.ui.screens

import android.app.Activity
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import com.example.data.cloud.signInWithGoogleInteractive
import com.example.data.cloud.signOutGoogle
import com.example.data.curriculum.LoadedContentPack
import com.example.data.local.FsrsRating
import com.example.model.ThemePolarity
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.MasteryPentagonRadarCard
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudAccountUiState
import com.example.viewmodel.CloudSyncStatus
import com.example.viewmodel.CodexReviewItem
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArchiveScreen(
    uiState: ChronicleUiState,
    contentPack: LoadedContentPack,
    cloudState: CloudAccountUiState,
    onReviewCodex: (conceptId: String, rating: FsrsRating) -> Unit,
    onDeleteAnnotation: (String) -> Unit,
    onSetThemePolarity: (ThemePolarity) -> Unit,
    onRemoveBookmark: (String) -> Unit,
    onManualSync: () -> Unit,
    onAuthError: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    var isAuthLoading by remember { mutableStateOf(false) }

    // Daily 2-Minute FSRS Chronicle Briefing modal state
    var briefingActive by remember { mutableStateOf(false) }
    var briefingQueue by remember { mutableStateOf<List<CodexReviewItem>>(emptyList()) }
    var briefingIndex by remember { mutableStateOf(0) }
    var showBriefingAnswer by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .testTag("archive_screen_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "archive_header") {
                Column {
                    Text(
                        text = "FSRS PERSONAL CODEX & SCHOLAR FOLIO",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Personal Codex",
                        style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // 5-Axis Mastery Radar Card
            item(key = "mastery_radar") {
                MasteryPentagonRadarCard(
                    telemetry = uiState.masteryTelemetry,
                    activeTier = uiState.activeTier
                )
            }

            // Stats Strip
            item(key = "stats_row") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatTile(
                        icon = Icons.Default.Stars,
                        value = "${uiState.stats.totalXp}",
                        label = "Scholar XP",
                        modifier = Modifier.weight(1f)
                    )
                    StatTile(
                        icon = Icons.Default.LocalFireDepartment,
                        value = "${uiState.stats.currentStreakDays}d",
                        label = "Streak (Best ${uiState.stats.longestStreakDays}d)",
                        modifier = Modifier.weight(1f)
                    )
                    StatTile(
                        icon = Icons.Default.School,
                        value = "${uiState.totalCompletedLessons}/${uiState.totalLessonsCount}",
                        label = "Stories Sealed",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Daily 2-Minute Chronicle Briefing (FSRS Engine)
            item(key = "fsrs_briefing_card") {
                val reviewable = uiState.codexItems.sortedBy { it.retrievabilityPercent }
                InkHairlineCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("fsrs_briefing_card"),
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                    borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Psychology, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "DAILY 2-MINUTE CHRONICLE BRIEFING · FSRS",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        if (reviewable.isEmpty()) {
                            Text(
                                text = "Complete your first story on the Journey Map to seed your Personal Codex. FSRS will automatically track memory stability and resurface fading concepts.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        } else {
                            Text(
                                text = "${uiState.dueCodexCount} of ${reviewable.size} unlocked concepts ready for active recall reinforcement.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Button(
                                onClick = {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    briefingQueue = reviewable.take(5)
                                    briefingIndex = 0
                                    showBriefingAnswer = false
                                    briefingActive = true
                                },
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("launch_fsrs_briefing_button")
                            ) {
                                Text("Start 2-Minute FSRS Briefing (${reviewable.take(5).size} concepts)")
                            }
                        }
                    }
                }
            }

            // Unlocked Personal Codex Memory Stability Index
            if (uiState.codexItems.isNotEmpty()) {
                item(key = "codex_index_header") {
                    Text(
                        text = "CODEX MEMORY STABILITY (${uiState.codexItems.size})",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                items(uiState.codexItems.take(8), key = { it.entity.conceptId }) { item ->
                    InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = item.entity.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = "${item.retrievabilityPercent}% recall · ${String.format(Locale.US, "%.1fd", item.entity.stability)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (item.retrievabilityPercent >= 85) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { item.retrievabilityPercent / 100f },
                                modifier = Modifier.fillMaxWidth().height(4.dp),
                                color = if (item.retrievabilityPercent >= 85) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary,
                                trackColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = item.entity.summary,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Forensic Scholar Notebook (SourceAnnotationEntity)
            item(key = "annotations_header") {
                Text(
                    text = "FORENSIC SCHOLAR NOTEBOOK (${uiState.sourceAnnotations.size})",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
            if (uiState.sourceAnnotations.isEmpty()) {
                item(key = "annotations_empty") {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.EditNote, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "Corroborated Forensic Lab tags and your own story annotations automatically appear in this scholarly notebook.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(uiState.sourceAnnotations, key = { it.annotationId }) { ann ->
                    InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = MaterialTheme.colorScheme.secondaryContainer
                                ) {
                                    Text(
                                        text = ann.tagType.uppercase(),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                IconButton(
                                    onClick = { onDeleteAnnotation(ann.annotationId) },
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(Icons.Default.DeleteOutline, contentDescription = "Delete note", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            Text(
                                text = "“${ann.excerpt}”",
                                style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = ann.note,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${ann.lessonTitle} · ${ann.sourceTitle}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            // Optional Google Sign-In & Cloud Sync Card
            item(key = "cloud_sync_card") {
                CloudSyncCardSection(
                    cloudState = cloudState,
                    isAuthLoading = isAuthLoading,
                    onSignInClick = {
                        val activity = context as? Activity
                        if (activity == null) {
                            onAuthError("Unable to open sign-in from current context.")
                            return@CloudSyncCardSection
                        }
                        isAuthLoading = true
                        signInWithGoogleInteractive(
                            activity = activity,
                            credentialManager = credentialManager,
                            scope = scope,
                            onAuthSuccess = { isAuthLoading = false },
                            onAuthCancelled = { isAuthLoading = false },
                            onAuthError = { msg ->
                                isAuthLoading = false
                                onAuthError(msg)
                            }
                        )
                    },
                    onManualSync = onManualSync,
                    onSignOut = { signOutGoogle(credentialManager, scope) }
                )
            }

            // Era Artifacts Collection
            item(key = "artifacts_section_header") {
                Text(
                    text = "COLLECTED ERA ARTIFACTS (${uiState.unlockedArtifacts.size}/${uiState.eras.size})",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            items(uiState.eras, key = { "art_${it.era.id}" }) { eraState ->
                InkHairlineCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = if (eraState.isMastered) MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f) else MaterialTheme.colorScheme.surface
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (eraState.isMastered) Icons.Default.WorkspacePremium else Icons.Default.Lock,
                            contentDescription = if (eraState.isMastered) "Unlocked artifact" else "Locked artifact",
                            tint = if (eraState.isMastered) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(eraState.era.artifactName, style = MaterialTheme.typography.titleSmall)
                            Text(eraState.era.artifactOrigin, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                            Text(
                                text = if (eraState.isMastered) eraState.era.artifactDescription else "Master Era ${eraState.era.romanNumeral} to place this artifact in your folio.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Saved Primary Sources
            if (uiState.bookmarks.isNotEmpty()) {
                item(key = "bookmarks_header") {
                    Text(
                        text = "SAVED PRIMARY SOURCES (${uiState.bookmarks.size})",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                items(uiState.bookmarks, key = { it.sourceCardId }) { bookmark ->
                    InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("${bookmark.lessonTitle} · ${bookmark.dateStamp}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                IconButton(onClick = { onRemoveBookmark(bookmark.sourceCardId) }, modifier = Modifier.size(48.dp)) {
                                    Icon(Icons.Default.DeleteOutline, contentDescription = "Remove saved source", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            Text("\"${bookmark.quote}\"", style = MaterialTheme.typography.bodyMedium, fontStyle = FontStyle.Italic)
                            Text("— ${bookmark.attribution}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            // Reading Polarity Switcher
            item(key = "polarity_card") {
                InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("PAPER POLARITY", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(
                                ThemePolarity.LIGHT to "Parchment",
                                ThemePolarity.DARK to "Nocturne",
                                ThemePolarity.SYSTEM to "System"
                            ).forEach { (polarity, label) ->
                                FilterChip(
                                    selected = uiState.themePolarity == polarity,
                                    onClick = { onSetThemePolarity(polarity) },
                                    label = { Text(label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier.testTag("theme_${polarity.name.lowercase()}")
                                )
                            }
                        }
                    }
                }
            }

            item(key = "open_mission_card") {
                InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                        Icon(Icons.Default.Public, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(22.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Chronicle Core Pack v${uiState.contentPackVersion} · Open Knowledge", style = MaterialTheme.typography.titleSmall)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Free, offline-first world history grounded in primary sources, causal systems thinking, and FSRS retention—zero paywalls, zero countdown timers, zero punitive hearts.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }

    // FSRS Daily Briefing ModalBottomSheet
    if (briefingActive && briefingQueue.isNotEmpty()) {
        val currentItem = briefingQueue.getOrNull(briefingIndex)
        ModalBottomSheet(
            onDismissRequest = { briefingActive = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (currentItem == null) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AutoStories, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Briefing Complete!", style = MaterialTheme.typography.headlineSmall)
                    }
                    Text(
                        text = "Memory stability intervals have been updated in your offline FSRS Codex.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = { briefingActive = false },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) { Text("Done") }
                } else {
                    val enrichment = contentPack.enrichmentsByLessonId[currentItem.entity.lessonId]
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "FSRS BRIEFING · ${briefingIndex + 1} OF ${briefingQueue.size}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Stability ${String.format(Locale.US, "%.1fd", currentItem.entity.stability)} · ${currentItem.retrievabilityPercent}% recall",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "Recall the significance & modern legacy of:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = currentItem.entity.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (!showBriefingAnswer) {
                        Button(
                            onClick = { showBriefingAnswer = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("fsrs_reveal_button"),
                            shape = RoundedCornerShape(10.dp)
                        ) { Text("Reveal Codex Synthesis") }
                    } else {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(currentItem.entity.summary, style = MaterialTheme.typography.bodyMedium)
                                if (enrichment != null) {
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                    Text(
                                        text = "BRIDGE TO TODAY: ${enrichment.modernBridge.modernConnection}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }

                        Text(
                            text = "How effortlessly did you recall this connection?",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FsrsRating.entries.forEach { rating ->
                                val isPrimary = rating == FsrsRating.GOOD || rating == FsrsRating.EASY
                                Button(
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onReviewCodex(currentItem.entity.conceptId, rating)
                                        showBriefingAnswer = false
                                        briefingIndex += 1
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isPrimary) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                        contentColor = if (isPrimary) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                                    ),
                                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 10.dp),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("fsrs_rate_${rating.name.lowercase()}")
                                ) {
                                    Text(rating.label, style = MaterialTheme.typography.labelSmall)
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
private fun CloudSyncCardSection(
    cloudState: CloudAccountUiState,
    isAuthLoading: Boolean,
    onSignInClick: () -> Unit,
    onManualSync: () -> Unit,
    onSignOut: () -> Unit
) {
    InkHairlineCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cloud_sync_card"),
        borderColor = if (cloudState.signedInUid != null) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outline
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val icon = when (cloudState.syncStatus) {
                    CloudSyncStatus.SYNCED -> Icons.Default.CloudDone
                    CloudSyncStatus.SYNCING -> Icons.Default.CloudSync
                    else -> Icons.Default.CloudOff
                }
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (cloudState.signedInUid != null) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = if (cloudState.signedInUid != null) "Cloud Backup Connected" else "Offline-First · Optional Cloud Sync",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            if (cloudState.signedInUid == null) {
                Text(
                    text = "Sign in with Google anytime to back up your stories, bookmarks, and 5-axis Mastery Telemetry across devices.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (cloudState.syncMessage != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(cloudState.syncMessage, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                }
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = onSignInClick,
                    enabled = !isAuthLoading,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("google_sign_in_button")
                ) {
                    if (isAuthLoading) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp), color = MaterialTheme.colorScheme.onPrimary, strokeWidth = 2.dp)
                    } else {
                        Icon(Icons.Default.AccountCircle, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Sign in with Google")
                    }
                }
            } else {
                Text(cloudState.displayName ?: cloudState.email ?: "Signed-in Scholar", style = MaterialTheme.typography.titleSmall)
                if (cloudState.syncMessage != null) {
                    Text(
                        text = cloudState.syncMessage,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (cloudState.syncStatus == CloudSyncStatus.ERROR) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onManualSync,
                        enabled = cloudState.syncStatus != CloudSyncStatus.SYNCING,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).height(48.dp).testTag("sync_now_button")
                    ) {
                        Icon(Icons.Default.Sync, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Sync Now")
                    }
                    OutlinedButton(
                        onClick = onSignOut,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).height(48.dp).testTag("google_sign_out_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Sign Out")
                    }
                }
            }
        }
    }
}

@Composable
private fun StatTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    InkHairlineCard(modifier = modifier) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(6.dp))
            Text(value, style = MaterialTheme.typography.headlineSmall)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
