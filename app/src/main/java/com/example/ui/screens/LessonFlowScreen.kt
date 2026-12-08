package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.HistoryChallenge
import com.example.model.StoryCard
import com.example.ui.components.AudioBriefingPlayer
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.WaxSealBadge
import com.example.ui.theme.EraAccentPalette
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.eraAccentFor
import com.example.viewmodel.LessonBlock
import com.example.viewmodel.LessonSessionUiState
import com.example.viewmodel.LessonSessionViewModel

@Composable
fun LessonFlowScreen(
    viewModel: LessonSessionViewModel,
    onExitLesson: () -> Unit,
    onOpenThesisDefense: (eraId: String, isPreview: Boolean) -> Unit = { _, _ -> },
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val bookmarkedIds by viewModel.bookmarkedCardIds.collectAsStateWithLifecycle()
    val eraAccent = eraAccentFor(state.era.id, LocalChronicleDarkMode.current)

    BackHandler {
        if (!viewModel.previousBlock()) {
            onExitLesson()
        }
    }

    val totalSteps = state.blocks.size.coerceAtLeast(1)
    val currentStep = if (state.celebrationBlock != null) totalSteps else (state.currentBlockIndex + 1)
    val activeBlock = state.activeBlock

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onExitLesson,
                    modifier = Modifier.testTag("lesson_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Exit lesson",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = activeBlock.blockTag,
                            style = MaterialTheme.typography.labelSmall,
                            color = eraAccent.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = state.masteryTier.title.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = { currentStep.toFloat() / totalSteps.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp),
                        color = eraAccent.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
            }

            Spacer(modifier = Modifier.height(12.dp))

            AnimatedContent(
                targetState = activeBlock,
                transitionSpec = {
                    fadeIn(spring(stiffness = Spring.StiffnessMediumLow)) togetherWith
                        fadeOut(spring(stiffness = Spring.StiffnessMediumLow))
                },
                label = "polymorphic_lesson_block",
                modifier = Modifier.weight(1f)
            ) { block ->
                when (block) {
                    LessonBlock.Prologue -> PrologueBlockView(
                        state = state,
                        eraAccent = eraAccent,
                        onBeginStory = viewModel::advanceBlock
                    )
                    is LessonBlock.Narrative -> NarrativeBlockView(
                        card = block.card,
                        isBookmarked = block.card.id in bookmarkedIds,
                        annotationSavedBanner = state.annotationSavedBanner,
                        eraAccent = eraAccent,
                        onToggleBookmark = viewModel::toggleBookmarkForCurrentCard,
                        onSaveScholarNote = viewModel::saveScholarNoteForCurrentCard,
                        onPrevious = { viewModel.previousBlock() },
                        onNext = viewModel::advanceBlock
                    )
                    is LessonBlock.Rashomon -> RashomonBriefingBlockView(
                        data = block.data,
                        state = state,
                        eraAccent = eraAccent,
                        onSelectAccount = viewModel::selectRashomonAccount,
                        onSelectOption = viewModel::selectOption,
                        onSubmit = viewModel::submitRashomonDivergence,
                        onRetry = viewModel::retryCurrentBlock,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.LivingLegacy -> LivingLegacyBlockView(
                        bridge = block.bridge,
                        eraAccent = eraAccent,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.CausalDomino -> CausalDominoBlockView(
                        data = block.data,
                        state = state,
                        eraAccent = eraAccent,
                        onToggleItem = viewModel::toggleOrderItem,
                        onSubmit = viewModel::submitCausalDomino,
                        onRetry = viewModel::retryCurrentBlock,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.ForensicLab -> ForensicLabBlockView(
                        data = block.data,
                        state = state,
                        eraAccent = eraAccent,
                        onSelectPhrase = viewModel::selectForensicPhrase,
                        onApplyTag = viewModel::applyForensicTag,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.ConstraintDilemma -> ConstraintDilemmaBlockView(
                        data = block.data,
                        state = state,
                        eraAccent = eraAccent,
                        onSelectOption = viewModel::selectDilemmaOption,
                        onCommit = viewModel::commitDilemmaChoice,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.ClassicCheckpoint -> ClassicCheckpointBlockView(
                        challenge = block.challenge,
                        state = state,
                        eraAccent = eraAccent,
                        onToggleChrono = viewModel::toggleOrderItem,
                        onSubmitChrono = viewModel::submitChronologyOrder,
                        onSelectLeft = viewModel::selectMatchLeft,
                        onSelectRight = viewModel::selectMatchRight,
                        onSelectOption = viewModel::selectOption,
                        onSubmitSource = viewModel::submitSourceQuestion,
                        onRetry = viewModel::retryCurrentBlock,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.Celebration -> CelebrationBlockView(
                        celebration = block,
                        state = state,
                        eraAccent = eraAccent,
                        onReturnToMap = onExitLesson,
                        onLaunchThesisDefense = {
                            onOpenThesisDefense(state.era.id, block.earnedArtifactEra == null)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PrologueBlockView(
    state: LessonSessionUiState,
    eraAccent: EraAccentPalette,
    onBeginStory: () -> Unit
) {
    var sourcesExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        InkHairlineCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = eraAccent.primary.copy(alpha = 0.45f)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ERA ${state.era.romanNumeral} · ${state.lesson.region.uppercase()}",
                        style = MaterialTheme.typography.labelMedium,
                        color = eraAccent.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = eraAccent.container
                    ) {
                        Text(
                            text = state.masteryTier.identity,
                            style = MaterialTheme.typography.labelSmall,
                            color = eraAccent.onContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = state.lesson.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${state.lesson.dateLabel}  •  ${state.lesson.readMinutes} min story  •  +${state.lesson.xpReward} XP",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                val tags = state.enrichment?.themeTags.orEmpty()
                if (tags.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        tags.forEach { tag ->
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Text(
                                    text = tag,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = state.lesson.hookQuestion,
                    style = MaterialTheme.typography.titleMedium.copy(fontStyle = FontStyle.Italic),
                    color = eraAccent.secondary
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = state.lesson.overviewSummary,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Offline 60s Commute Audio Briefing
        val script = state.enrichment?.audioBriefingScript.orEmpty()
        if (script.isNotBlank()) {
            AudioBriefingPlayer(
                title = state.lesson.title,
                script = script,
                accentColor = eraAccent.primary,
                accentContainer = eraAccent.container
            )
        }

        // Verified Historian Sources accordion
        InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { sourcesExpanded = !sourcesExpanded }
                        .testTag("prologue_sources_toggle"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.School, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Verified Historian Sources (${state.lesson.sources.size})",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = if (sourcesExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                AnimatedVisibility(visible = sourcesExpanded) {
                    Column(
                        modifier = Modifier.padding(top = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        state.lesson.sources.forEach { src ->
                            Column {
                                Text(src.title, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                Text(
                                    text = "${src.authorOrInstitution} — ${src.note}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onBeginStory,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("begin_story_button"),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
        ) {
            Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Begin the Story", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
private fun NarrativeBlockView(
    card: StoryCard,
    isBookmarked: Boolean,
    annotationSavedBanner: String?,
    eraAccent: EraAccentPalette,
    onToggleBookmark: () -> Unit,
    onSaveScholarNote: (String) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    var showNoteDialog by remember { mutableStateOf(false) }
    var draftNote by remember { mutableStateOf("") }

    if (showNoteDialog) {
        AlertDialog(
            onDismissRequest = { showNoteDialog = false },
            title = { Text("Add Scholar Notebook Entry") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = card.heading,
                        style = MaterialTheme.typography.labelMedium,
                        color = eraAccent.primary
                    )
                    OutlinedTextField(
                        value = draftNote,
                        onValueChange = { draftNote = it },
                        label = { Text("Your analytical note or synthesis") },
                        minLines = 3,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("scholar_note_input")
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onSaveScholarNote(draftNote)
                        draftNote = ""
                        showNoteDialog = false
                    },
                    enabled = draftNote.isNotBlank(),
                    modifier = Modifier.testTag("scholar_note_save_button")
                ) {
                    Text("Save to Codex")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNoteDialog = false }) { Text("Cancel") }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = card.chapterLabel.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = eraAccent.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = card.dateStamp,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = card.heading,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = card.narrative,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                val quote = card.primarySourceQuote
                if (quote != null) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = eraAccent.container.copy(alpha = 0.55f),
                        border = BorderStroke(1.dp, eraAccent.primary.copy(alpha = 0.35f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.FormatQuote, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "PRIMARY SOURCE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = eraAccent.primary,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onToggleBookmark()
                                    },
                                    modifier = Modifier.testTag("bookmark_source_button")
                                ) {
                                    Icon(
                                        imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                        contentDescription = if (isBookmarked) "Remove quote bookmark" else "Save quote to Codex",
                                        tint = eraAccent.primary
                                    )
                                }
                            }
                            Text(
                                text = "“$quote”",
                                style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (card.primarySourceAuthor != null) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "— ${card.primarySourceAuthor}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(Icons.Default.Public, contentDescription = null, tint = eraAccent.secondary, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "MEANWHILE AROUND THE WORLD",
                                style = MaterialTheme.typography.labelSmall,
                                color = eraAccent.secondary,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = card.globalContextNote,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = { showNoteDialog = true },
                        modifier = Modifier.testTag("add_scholar_note_button")
                    ) {
                        Icon(Icons.Default.EditNote, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Annotate to Notebook", color = eraAccent.primary)
                    }
                    if (annotationSavedBanner != null) {
                        Text(
                            text = "Saved ✓",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.tertiary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = onPrevious,
                modifier = Modifier
                    .height(52.dp)
                    .testTag("story_prev_button"),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous", modifier = Modifier.size(18.dp))
            }
            Button(
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onNext()
                },
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("story_next_button"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
            ) {
                Text("Continue Story", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
private fun ClassicCheckpointBlockView(
    challenge: HistoryChallenge,
    state: LessonSessionUiState,
    eraAccent: EraAccentPalette,
    onToggleChrono: (String) -> Unit,
    onSubmitChrono: () -> Unit,
    onSelectLeft: (String) -> Unit,
    onSelectRight: (String) -> Unit,
    onSelectOption: (Int) -> Unit,
    onSubmitSource: () -> Unit,
    onRetry: () -> Unit,
    onContinue: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = when (challenge) {
                        is HistoryChallenge.ChronologyOrder -> "TIMELINE SEQUENCE"
                        is HistoryChallenge.ConceptMatch -> "HISTORICAL CONNECTIONS"
                        is HistoryChallenge.SourceQuestion -> "HISTORICAL ANALYSIS"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = eraAccent.primary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = challenge.prompt,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        when (challenge) {
            is HistoryChallenge.ChronologyOrder -> {
                val itemsById = challenge.eventsInCorrectOrder.associateBy { it.id }
                state.shuffledOrderIds.forEach { itemId ->
                    val item = itemsById[itemId] ?: return@forEach
                    val rank = state.selectedOrderIds.indexOf(itemId)
                    val isSelected = rank >= 0
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(role = Role.Button) {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onToggleChrono(itemId)
                            }
                            .testTag("chrono_item_$itemId"),
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) eraAccent.container.copy(alpha = 0.65f) else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = if (isSelected) eraAccent.primary else MaterialTheme.colorScheme.outline
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = if (isSelected) eraAccent.primary else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.size(32.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = if (isSelected) "${rank + 1}" else "·",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.label, style = MaterialTheme.typography.bodyMedium)
                                if (state.isCurrentEvaluated && state.isCurrentCorrect) {
                                    Text(item.dateHint, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                                }
                            }
                        }
                    }
                }
            }
            is HistoryChallenge.ConceptMatch -> {
                if (state.wrongMatchFlash) {
                    Text(
                        text = "Not quite that pair — try another connection.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        challenge.pairs.forEach { pair ->
                            val matched = pair.id in state.matchedPairIds
                            val selected = state.selectedLeftId == pair.id
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !matched) {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onSelectLeft(pair.id)
                                    }
                                    .testTag("match_left_${pair.id}"),
                                shape = RoundedCornerShape(8.dp),
                                color = when {
                                    matched -> MaterialTheme.colorScheme.tertiaryContainer
                                    selected -> eraAccent.container
                                    else -> MaterialTheme.colorScheme.surface
                                },
                                border = BorderStroke(1.dp, if (selected) eraAccent.primary else MaterialTheme.colorScheme.outline)
                            ) {
                                Text(
                                    text = pair.leftLabel,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        val rightById = challenge.pairs.associateBy { it.id }
                        state.shuffledRightMatchIds.forEach { pid ->
                            val pair = rightById[pid] ?: return@forEach
                            val matched = pid in state.matchedPairIds
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !matched && state.selectedLeftId != null) {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onSelectRight(pid)
                                    }
                                    .testTag("match_right_$pid"),
                                shape = RoundedCornerShape(8.dp),
                                color = if (matched) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Text(
                                    text = pair.rightLabel,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }
            }
            is HistoryChallenge.SourceQuestion -> {
                if (!challenge.excerpt.isNullOrBlank()) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Text(
                            text = "“${challenge.excerpt}”",
                            style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
                challenge.options.forEachIndexed { idx, opt ->
                    val selected = state.selectedOptionIndex == idx
                    val revealRight = state.isCurrentEvaluated && idx == challenge.correctIndex
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(role = Role.RadioButton) {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onSelectOption(idx)
                            }
                            .testTag("source_opt_$idx"),
                        shape = RoundedCornerShape(10.dp),
                        color = when {
                            revealRight -> MaterialTheme.colorScheme.tertiaryContainer
                            selected -> eraAccent.container.copy(alpha = 0.65f)
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(
                            width = if (selected || revealRight) 1.5.dp else 1.dp,
                            color = if (revealRight) MaterialTheme.colorScheme.tertiary else if (selected) eraAccent.primary else MaterialTheme.colorScheme.outline
                        )
                    ) {
                        Text(
                            text = opt,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }
        }

        AnimatedVisibility(visible = state.isCurrentEvaluated) {
            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = if (state.isCurrentCorrect) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.primaryContainer
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = if (state.isCurrentCorrect) "HISTORIAN'S NOTE" else "LOOK CLOSER",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (state.isCurrentCorrect) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = challenge.historianExplanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (state.isCurrentCorrect) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        when {
            !state.isCurrentEvaluated && challenge is HistoryChallenge.ChronologyOrder -> {
                Button(
                    onClick = onSubmitChrono,
                    enabled = state.selectedOrderIds.size == challenge.eventsInCorrectOrder.size,
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("checkpoint_submit"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
                ) { Text("Verify Sequence") }
            }
            !state.isCurrentEvaluated && challenge is HistoryChallenge.SourceQuestion -> {
                Button(
                    onClick = onSubmitSource,
                    enabled = state.selectedOptionIndex != null,
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("checkpoint_submit"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
                ) { Text("Check Analysis") }
            }
            state.isCurrentEvaluated && !state.isCurrentCorrect -> {
                OutlinedButton(
                    onClick = onRetry,
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("checkpoint_retry"),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Try Again")
                }
            }
            state.isCurrentEvaluated && state.isCurrentCorrect -> {
                Button(
                    onClick = onContinue,
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("checkpoint_continue"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                ) {
                    Text("Continue")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
private fun CelebrationBlockView(
    celebration: LessonBlock.Celebration,
    state: LessonSessionUiState,
    eraAccent: EraAccentPalette,
    onReturnToMap: () -> Unit,
    onLaunchThesisDefense: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        WaxSealBadge(
            icon = Icons.Default.WorkspacePremium,
            contentDescription = "Lesson sealed",
            backgroundColor = eraAccent.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            ringColor = eraAccent.secondary,
            size = 76.dp
        )
        Text(
            text = "Chronicle Entry Sealed",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )
        Text(
            text = state.lesson.title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            InkHairlineCard(modifier = Modifier.weight(1f)) {
                Column(
                    modifier = Modifier.padding(14.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.Stars, contentDescription = null, tint = eraAccent.primary)
                    Text("+${celebration.xpAwarded} XP", style = MaterialTheme.typography.titleLarge)
                    Text("Scholar XP", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            InkHairlineCard(modifier = Modifier.weight(1f)) {
                Column(
                    modifier = Modifier.padding(14.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                    Text("${celebration.accuracyPercent}%", style = MaterialTheme.typography.titleLarge)
                    Text("First-Try Rigor", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        InkHairlineCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = eraAccent.container.copy(alpha = 0.45f),
            borderColor = eraAccent.primary.copy(alpha = 0.45f)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "ADDED TO FSRS PERSONAL CODEX",
                    style = MaterialTheme.typography.labelSmall,
                    color = eraAccent.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = celebration.codexConceptTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (celebration.completedProLabs.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Labs completed: ${celebration.completedProLabs.joinToString(" · ")}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        if (celebration.earnedArtifactEra != null) {
            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.tertiaryContainer
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "ERA ARTIFACT UNLOCKED",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = celebration.earnedArtifactEra.artifactName,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = celebration.earnedArtifactEra.artifactDescription,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }
        }

        OutlinedButton(
            onClick = onLaunchThesisDefense,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("celebration_launch_thesis"),
            shape = RoundedCornerShape(10.dp),
            border = BorderStroke(1.dp, eraAccent.primary)
        ) {
            Icon(Icons.Default.Gavel, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (celebration.earnedArtifactEra != null) {
                    "Launch Tier 5 Socratic Thesis Defense"
                } else {
                    "Preview Tier 5 Thesis Defense (No XP)"
                },
                color = eraAccent.primary
            )
        }

        Button(
            onClick = onReturnToMap,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .testTag("celebration_return_map"),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
        ) {
            Text("Return to Journey Map", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}
