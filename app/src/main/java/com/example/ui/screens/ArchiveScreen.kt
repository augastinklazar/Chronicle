package com.example.ui.screens

import android.app.Activity
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Link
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import com.example.data.cloud.signInWithGoogleInteractive
import com.example.data.cloud.signOutGoogle
import com.example.data.curriculum.CourseRegistry
import com.example.data.curriculum.LoadedContentPack
import com.example.data.local.CausalLinkEntity
import com.example.data.local.FsrsRating
import com.example.model.LessonEnrichment
import com.example.model.ThemePolarity
import com.example.ui.components.AnimatedLivingPrismHero
import com.example.ui.components.CircularArchivalStamp
import com.example.ui.components.GoogleFourColorDots
import com.example.ui.components.HairlineCenterDotDivider
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.KineticHeadline
import com.example.ui.components.ManilaFolderTabItem
import com.example.ui.components.MasteryPentagonRadarCard
import com.example.ui.components.StackedManilaFolderTabs
import com.example.ui.components.TopographicContourCanvas
import com.example.ui.components.contextualMultiColorBackdrop
import com.example.ui.components.staggeredMotionReveal
import com.example.ui.theme.FolderStockApricot
import com.example.ui.theme.FolderStockApricotDark
import com.example.ui.theme.FolderStockRose
import com.example.ui.theme.FolderStockRoseDark
import com.example.ui.theme.FolderStockSage
import com.example.ui.theme.FolderStockSageDark
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.eraAccentFor
import com.example.ui.theme.pagePaletteFor
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudAccountUiState
import com.example.viewmodel.CloudSyncStatus
import com.example.viewmodel.CodexReviewItem
import java.util.Locale

private enum class CodexTab(val label: String) {
    REVIEW_QUEUE("Review Queue"),
    CAUSAL_WEB("Causal Web"),
    NOTEBOOK("Scholar Notebook")
}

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
    modifier: Modifier = Modifier,
    enrichmentLookup: (String) -> LessonEnrichment? = { contentPack.enrichmentsByLessonId[it] }
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    var isAuthLoading by remember { mutableStateOf(false) }

    var activeTab by remember { mutableStateOf(CodexTab.REVIEW_QUEUE) }
    var inspectedCausalLink by remember { mutableStateOf<CausalLinkEntity?>(null) }

    // Daily 2-Minute FSRS Chronicle Briefing modal state
    var briefingActive by remember { mutableStateOf(false) }
    var briefingQueue by remember { mutableStateOf<List<CodexReviewItem>>(emptyList()) }
    var briefingIndex by remember { mutableStateOf(0) }
    var showBriefingAnswer by remember { mutableStateOf(false) }

    val isDark = LocalChronicleDarkMode.current
    val codexPalette = remember(isDark) { pagePaletteFor("codex", isDark) }
    val causalLinksByEra = remember(uiState.causalLinks) {
        uiState.causalLinks.groupBy { it.eraId }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .contextualMultiColorBackdrop(colors = codexPalette.colors),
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
                AnimatedLivingPrismHero(
                    shape = RoundedCornerShape(28.dp),
                    overrideColors = codexPalette.colors,
                    modifier = Modifier
                        .fillMaxWidth()
                        .staggeredMotionReveal(index = 0, key = "codex_hero")
                ) {
                    TopographicContourCanvas(
                        lineColor = androidx.compose.ui.graphics.Color.White,
                        ridgeCount = 4,
                        alphaBase = 0.18f,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(105.dp)
                            .align(Alignment.BottomCenter)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                GoogleFourColorDots(dotSize = 5.dp)
                                Text(
                                    text = "FSRS-4.5 PERSONAL CODEX",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.90f),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            KineticHeadline(
                                text = "Personal Codex",
                                style = MaterialTheme.typography.displayMedium,
                                color = androidx.compose.ui.graphics.Color.White,
                                staggerDelayMs = 40L
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "${uiState.activeTier.title} · Spaced memory, causal threads & annotations",
                                style = MaterialTheme.typography.bodySmall,
                                color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.85f)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        CircularArchivalStamp(
                            topLabel = "FSRS",
                            bottomLabel = "4.5",
                            inkColor = androidx.compose.ui.graphics.Color.White,
                            accentColor = androidx.compose.ui.graphics.Color.White,
                            size = 62.dp
                        )
                    }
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

            // Personal Codex Physical Manila Folder Switcher: Review Queue | Causal Web | Scholar Notebook
            item(key = "codex_tab_bar") {
                val codexFolderTabs = remember(
                    uiState.codexItems.size,
                    uiState.causalLinks.size,
                    uiState.sourceAnnotations.size,
                    isDark
                ) {
                    listOf(
                        ManilaFolderTabItem(
                            id = CodexTab.REVIEW_QUEUE.name.lowercase(),
                            label = "Review",
                            badge = "${uiState.codexItems.size}",
                            stockColor = if (isDark) FolderStockApricotDark else FolderStockApricot,
                            gradientColors = eraAccentFor("era_3", isDark).gradientColors
                        ),
                        ManilaFolderTabItem(
                            id = CodexTab.CAUSAL_WEB.name.lowercase(),
                            label = "Causal Web",
                            badge = "${uiState.causalLinks.size}",
                            stockColor = if (isDark) FolderStockSageDark else FolderStockSage,
                            gradientColors = eraAccentFor("era_2", isDark).gradientColors
                        ),
                        ManilaFolderTabItem(
                            id = CodexTab.NOTEBOOK.name.lowercase(),
                            label = "Notebook",
                            badge = "${uiState.sourceAnnotations.size}",
                            stockColor = if (isDark) FolderStockRoseDark else FolderStockRose,
                            gradientColors = codexPalette.colors
                        )
                    )
                }
                StackedManilaFolderTabs(
                    tabs = codexFolderTabs,
                    selectedId = activeTab.name.lowercase(),
                    onSelect = { selectedId ->
                        activeTab = CodexTab.entries.firstOrNull {
                            it.name.lowercase() == selectedId
                        } ?: CodexTab.REVIEW_QUEUE
                    },
                    testTagPrefix = "codex_tab"
                )
            }

            when (activeTab) {
                CodexTab.REVIEW_QUEUE -> {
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
                                        text = "DAILY 2-MINUTE CHRONICLE BRIEFING · FSRS-4.5",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                if (reviewable.isEmpty()) {
                                    Text(
                                        text = "Complete your first story on the Journey Map to seed your Personal Codex. FSRS-4.5 will track memory stability and resurface fading concepts.",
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

                    if (uiState.codexItems.isNotEmpty()) {
                        item(key = "codex_index_header") {
                            Text(
                                text = "CODEX MEMORY STABILITY (${uiState.codexItems.size})",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        items(uiState.codexItems, key = { it.entity.conceptId }) { item ->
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
                                            text = "${item.retrievabilityPercent}% · ${String.format(Locale.US, "%.1fd", item.entity.stability)} · ${item.entity.reps}r",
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
                }

                CodexTab.CAUSAL_WEB -> {
                    item(key = "causal_web_header") {
                        Text(
                            text = "UNLOCKED CAUSAL WEB (${uiState.causalLinks.size} DIRECTED EDGES)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }

                    if (uiState.causalLinks.isEmpty()) {
                        item(key = "causal_web_empty") {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("causal_web_empty_state")
                            ) {
                                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Link, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = "Complete stories and Causal Domino labs to map directed Cause -> Effect chains across world history here.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    } else {
                        CourseRegistry.allCatalogs.flatMap { it.eras }.forEach { era ->
                            val eraLinks = causalLinksByEra[era.id].orEmpty()
                            if (eraLinks.isNotEmpty()) {
                                val accent = eraAccentFor(era.id, isDark)
                                item(key = "causal_era_hdr_${era.id}") {
                                    Text(
                                        text = "ERA ${era.romanNumeral} · ${era.title.uppercase()} (${eraLinks.size})",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = accent.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                items(eraLinks, key = { it.linkId }) { link ->
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable(role = Role.Button) {
                                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                                inspectedCausalLink = link
                                            }
                                            .testTag("causal_link_card_${link.linkId}"),
                                        shape = RoundedCornerShape(10.dp),
                                        color = MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(1.dp, accent.primary.copy(alpha = 0.4f))
                                    ) {
                                        Column(modifier = Modifier.padding(14.dp)) {
                                            Surface(
                                                shape = RoundedCornerShape(4.dp),
                                                color = accent.container
                                            ) {
                                                Text(
                                                    text = link.roleLabel.uppercase(),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = accent.primary,
                                                    fontWeight = FontWeight.SemiBold,
                                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                                )
                                            }
                                            Spacer(modifier = Modifier.height(8.dp))
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Text(
                                                    text = link.fromTitle,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = MaterialTheme.colorScheme.onSurface,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                                    contentDescription = "causes",
                                                    tint = accent.primary,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                                Text(
                                                    text = link.toTitle,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = accent.primary,
                                                    modifier = Modifier.weight(1f)
                                                )
                                            }
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = "Tap to inspect causal mechanism & linked Codex concept",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                CodexTab.NOTEBOOK -> {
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
                val masteredInActiveCourse = uiState.eras.count { it.isMastered }
                Text(
                    text = "${uiState.activeCourseTitle.uppercase()} ARTIFACTS ($masteredInActiveCourse/${uiState.eras.size})",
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

            // Obsidian Dark Theme Card
            item(key = "polarity_card") {
                InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "APPEARANCE",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "Obsidian Dark · Material 3",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Adaptive dark jewel-tone gradients tuned for clear contrast.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        GoogleFourColorDots(dotSize = 6.dp)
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
                                text = "Free, offline-first world history grounded in primary sources, causal systems thinking, and FSRS-4.5 retention—zero paywalls, zero countdown timers, zero punitive hearts.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }

    // Causal Link Inspector Sheet — Links back to Personal Codex concept
    val selectedLink = inspectedCausalLink
    if (selectedLink != null) {
        val lesson = CourseRegistry.findLesson(selectedLink.fromLessonId)
        val codexEntry = uiState.codexItems.firstOrNull { it.entity.lessonId == selectedLink.fromLessonId }
        val accent = eraAccentFor(selectedLink.eraId, isDark)
        ModalBottomSheet(
            onDismissRequest = { inspectedCausalLink = null },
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
                Text(
                    text = "CAUSAL EDGE · ${selectedLink.roleLabel.uppercase()}",
                    style = MaterialTheme.typography.labelSmall,
                    color = accent.primary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${selectedLink.fromTitle} -> ${selectedLink.toTitle}",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (selectedLink.explanation.isNotBlank()) {
                    Text(
                        text = selectedLink.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                if (lesson != null) {
                    Text(
                        text = "Origin Story: ${lesson.title} (${lesson.dateLabel})",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (codexEntry != null) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = accent.container.copy(alpha = 0.5f),
                        border = BorderStroke(1.dp, accent.primary.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "LINKED CODEX CONCEPT",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${codexEntry.retrievabilityPercent}% recall · ${String.format(Locale.US, "%.1fd", codexEntry.entity.stability)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                            }
                            Text(
                                text = codexEntry.entity.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = codexEntry.entity.summary,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                Button(
                    onClick = { inspectedCausalLink = null },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Close Causal Inspector")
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
                        text = "FSRS-4.5 memory stability intervals have been updated in your offline Codex.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = { briefingActive = false },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) { Text("Done") }
                } else {
                    val enrichment = enrichmentLookup(currentItem.entity.lessonId)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "FSRS-4.5 BRIEFING · ${briefingIndex + 1} OF ${briefingQueue.size}",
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
                    text = "Sign in with Google anytime to back up your stories, Codex FSRS memory, forensic annotations, and Thesis Defenses across devices.",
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
