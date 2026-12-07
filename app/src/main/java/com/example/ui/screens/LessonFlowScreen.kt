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
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.HistoryChallenge
import com.example.model.StoryCard
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.WaxSealBadge
import com.example.viewmodel.LessonSessionUiState
import com.example.viewmodel.LessonSessionViewModel
import com.example.viewmodel.LessonStage

@Composable
fun LessonFlowScreen(
    viewModel: LessonSessionViewModel,
    onExitLesson: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val bookmarkedIds by viewModel.bookmarkedCardIds.collectAsStateWithLifecycle()

    BackHandler {
        when (state.stage) {
            is LessonStage.Story -> viewModel.previousStoryCard()
            else -> onExitLesson()
        }
    }

    val totalSteps = 1 + state.lesson.storyCards.size + state.lesson.challenges.size
    val currentStep = when (val s = state.stage) {
        LessonStage.Prologue -> 1
        is LessonStage.Story -> 1 + s.cardIndex + 1
        is LessonStage.Checkpoint -> 1 + state.lesson.storyCards.size + s.challengeIndex + 1
        is LessonStage.Celebration -> totalSteps
    }
    val stageTag = when (val s = state.stage) {
        LessonStage.Prologue -> "TOPIC PROLOGUE"
        is LessonStage.Story -> "STORY · ${s.cardIndex + 1} OF ${state.lesson.storyCards.size}"
        is LessonStage.Checkpoint -> "CHECKPOINT · ${s.challengeIndex + 1} OF ${state.lesson.challenges.size}"
        is LessonStage.Celebration -> "STORY COMPLETE"
    }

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
            // Top bar with close + linear progress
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
                    Text(
                        text = stageTag,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = { currentStep.toFloat() / totalSteps.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(5.dp),
                        color = if (state.stage is LessonStage.Checkpoint) {
                            MaterialTheme.colorScheme.secondary
                        } else {
                            MaterialTheme.colorScheme.primary
                        },
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))
            }

            Spacer(modifier = Modifier.height(12.dp))

            AnimatedContent(
                targetState = state.stage,
                transitionSpec = {
                    fadeIn(spring(stiffness = Spring.StiffnessMediumLow)) togetherWith
                        fadeOut(spring(stiffness = Spring.StiffnessMediumLow))
                },
                label = "lesson_stage_transition",
                modifier = Modifier.weight(1f)
            ) { stage ->
                when (stage) {
                    LessonStage.Prologue -> PrologueStageView(
                        state = state,
                        onBeginStory = viewModel::startStory
                    )
                    is LessonStage.Story -> {
                        val card = state.lesson.storyCards[stage.cardIndex]
                        val isLastCard = stage.cardIndex == state.lesson.storyCards.lastIndex
                        StoryCardStageView(
                            card = card,
                            isBookmarked = card.id in bookmarkedIds,
                            isLastStoryCard = isLastCard,
                            onToggleBookmark = viewModel::toggleBookmarkForCurrentCard,
                            onPrevious = viewModel::previousStoryCard,
                            onNext = viewModel::nextStoryCard
                        )
                    }
                    is LessonStage.Checkpoint -> {
                        val challenge = state.lesson.challenges[stage.challengeIndex]
                        CheckpointStageView(
                            state = state,
                            challenge = challenge,
                            onToggleChronology = viewModel::toggleChronologyItem,
                            onSubmitChronology = viewModel::submitChronologyOrder,
                            onSelectMatchLeft = viewModel::selectMatchLeft,
                            onSelectMatchRight = viewModel::selectMatchRight,
                            onSelectOption = viewModel::selectOption,
                            onSubmitOption = viewModel::submitSourceQuestion,
                            onRetry = viewModel::retryCurrentChallenge,
                            onContinue = viewModel::advanceToNextChallenge
                        )
                    }
                    is LessonStage.Celebration -> CelebrationStageView(
                        stage = stage,
                        lessonTitle = state.lesson.title,
                        onReturnToMap = onExitLesson
                    )
                }
            }
        }
    }
}

@Composable
private fun PrologueStageView(
    state: LessonSessionUiState,
    onBeginStory: () -> Unit
) {
    var showSources by remember { mutableStateOf(false) }
    val lesson = state.lesson

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = "ERA ${state.era.romanNumeral} · ${lesson.region.uppercase()}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = lesson.dateLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = lesson.title,
                    style = MaterialTheme.typography.displayMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = lesson.subtitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "CENTRAL HISTORICAL QUESTION",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = lesson.hookQuestion,
                    style = MaterialTheme.typography.headlineSmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = lesson.overviewSummary,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "${lesson.storyCards.size} narrative cards",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "· ${lesson.readMinutes} min read",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "· +${lesson.xpReward} XP",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }

        // Collapsible Verified Historian Sources card
        InkHairlineCard(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(role = Role.Button) { showSources = !showSources }
                .testTag("verified_sources_toggle")
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.School,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Verified Sources & Historians (${lesson.sources.size})",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Icon(
                        imageVector = if (showSources) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (showSources) "Collapse sources" else "Expand sources",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                AnimatedVisibility(visible = showSources) {
                    Column(
                        modifier = Modifier.padding(top = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        lesson.sources.forEach { src ->
                            Column {
                                Text(
                                    text = src.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = src.authorOrInstitution,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = src.note,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Button(
            onClick = onBeginStory,
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("begin_story_button")
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.MenuBook,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Begin Narrative Story",
                style = MaterialTheme.typography.labelLarge
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun StoryCardStageView(
    card: StoryCard,
    isBookmarked: Boolean,
    isLastStoryCard: Boolean,
    onToggleBookmark: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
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
                            color = MaterialTheme.colorScheme.primary
                        )
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = card.dateStamp,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = card.heading,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = card.narrative,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            if (card.primarySourceQuote != null) {
                InkHairlineCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.42f),
                    borderColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.FormatQuote,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "PRIMARY SOURCE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            IconButton(
                                onClick = onToggleBookmark,
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("bookmark_source_button")
                            ) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                    contentDescription = if (isBookmarked) "Remove bookmark" else "Save primary source",
                                    tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Text(
                            text = "\"${card.primarySourceQuote}\"",
                            style = MaterialTheme.typography.titleLarge,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        if (card.primarySourceAuthor != null) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "— ${card.primarySourceAuthor}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Global context marginalia
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Default.Public,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "HISTORIAN'S MARGINALIA",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.tertiary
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

            Spacer(modifier = Modifier.height(8.dp))
        }

        // Story navigation controls
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = onPrevious,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .height(50.dp)
                    .weight(0.4f)
                    .testTag("story_prev_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("Back")
            }

            Button(
                onClick = onNext,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .height(50.dp)
                    .weight(0.6f)
                    .testTag("story_next_button")
            ) {
                Text(if (isLastStoryCard) "Start Checkpoint" else "Next Card")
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
private fun CheckpointStageView(
    state: LessonSessionUiState,
    challenge: HistoryChallenge,
    onToggleChronology: (String) -> Unit,
    onSubmitChronology: () -> Unit,
    onSelectMatchLeft: (String) -> Unit,
    onSelectMatchRight: (String) -> Unit,
    onSelectOption: (Int) -> Unit,
    onSubmitOption: () -> Unit,
    onRetry: () -> Unit,
    onContinue: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            val challengeTypeLabel = when (challenge) {
                is HistoryChallenge.ChronologyOrder -> "TIMELINE BUILDER · TAP IN ORDER"
                is HistoryChallenge.ConceptMatch -> "HISTORICAL CONNECTIONS · MATCH PAIRS"
                is HistoryChallenge.SourceQuestion -> "PRIMARY SOURCE REFLECTION"
            }

            Text(
                text = challengeTypeLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary
            )

            Text(
                text = challenge.prompt,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )

            when (challenge) {
                is HistoryChallenge.ChronologyOrder -> {
                    val itemsById = challenge.eventsInCorrectOrder.associateBy { it.id }
                    val displayIds = state.shuffledOrderItems.ifEmpty {
                        challenge.eventsInCorrectOrder.map { it.id }
                    }
                    displayIds.forEach { id ->
                        val item = itemsById[id] ?: return@forEach
                        val orderPosition = state.selectedOrderIds.indexOf(id)
                        val isSelected = orderPosition >= 0

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(role = Role.Button) { onToggleChronology(id) }
                                .testTag("chronology_item_$id"),
                            shape = RoundedCornerShape(10.dp),
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = if (isSelected) "${orderPosition + 1}" else "·",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = item.label,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (state.isCurrentEvaluated && state.isCurrentCorrect) {
                                        Text(
                                            text = item.dateHint,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.tertiary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                is HistoryChallenge.ConceptMatch -> {
                    val pairsById = challenge.pairs.associateBy { it.id }
                    val rightOrder = state.shuffledRightMatchIds.ifEmpty { challenge.pairs.map { it.id } }

                    if (state.wrongMatchFlash) {
                        Text(
                            text = "Not quite a pair — try matching that concept with another description.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            challenge.pairs.forEach { pair ->
                                val isMatched = pair.id in state.matchedPairIds
                                val isSelected = state.selectedLeftId == pair.id
                                MatchChipCard(
                                    text = pair.leftLabel,
                                    isMatched = isMatched,
                                    isSelected = isSelected,
                                    onClick = { onSelectMatchLeft(pair.id) },
                                    modifier = Modifier.testTag("match_left_${pair.id}")
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rightOrder.forEach { id ->
                                val pair = pairsById[id] ?: return@forEach
                                val isMatched = pair.id in state.matchedPairIds
                                MatchChipCard(
                                    text = pair.rightLabel,
                                    isMatched = isMatched,
                                    isSelected = false,
                                    onClick = { onSelectMatchRight(pair.id) },
                                    modifier = Modifier.testTag("match_right_${pair.id}")
                                )
                            }
                        }
                    }
                }

                is HistoryChallenge.SourceQuestion -> {
                    if (challenge.excerpt != null) {
                        InkHairlineCard(
                            modifier = Modifier.fillMaxWidth(),
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f),
                            borderColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)
                        ) {
                            Text(
                                text = challenge.excerpt,
                                style = MaterialTheme.typography.titleMedium,
                                fontStyle = FontStyle.Italic,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }

                    challenge.options.forEachIndexed { idx, option ->
                        val isSelected = state.selectedOptionIndex == idx
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(role = Role.RadioButton) { onSelectOption(idx) }
                                .testTag("source_option_$idx"),
                            shape = RoundedCornerShape(10.dp),
                            color = when {
                                state.isCurrentEvaluated && isSelected && state.isCurrentCorrect ->
                                    MaterialTheme.colorScheme.tertiaryContainer
                                state.isCurrentEvaluated && isSelected && !state.isCurrentCorrect ->
                                    MaterialTheme.colorScheme.primaryContainer
                                isSelected -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f)
                                else -> MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = when {
                                    state.isCurrentEvaluated && isSelected && state.isCurrentCorrect ->
                                        MaterialTheme.colorScheme.tertiary
                                    isSelected -> MaterialTheme.colorScheme.primary
                                    else -> MaterialTheme.colorScheme.outline
                                }
                            )
                        ) {
                            Text(
                                text = option,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }
                }
            }

            // Historian Feedback Banner
            AnimatedVisibility(visible = state.isCurrentEvaluated) {
                InkHairlineCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = if (state.isCurrentCorrect) {
                        MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
                    } else {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                    },
                    borderColor = if (state.isCurrentCorrect) {
                        MaterialTheme.colorScheme.tertiary
                    } else {
                        MaterialTheme.colorScheme.primary
                    }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (state.isCurrentCorrect) "HISTORIAN'S NOTE · VERIFIED" else "LET'S REVISIT THAT",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (state.isCurrentCorrect) {
                                MaterialTheme.colorScheme.onTertiaryContainer
                            } else {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            }
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (state.isCurrentCorrect) {
                                challenge.historianExplanation
                            } else {
                                "Take another look at the historical sequence or evidence—there is no penalty for retrying."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }

        // Action footer
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp)
        ) {
            when {
                state.isCurrentEvaluated && state.isCurrentCorrect -> {
                    Button(
                        onClick = onContinue,
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.tertiary,
                            contentColor = MaterialTheme.colorScheme.onTertiary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("checkpoint_continue_button")
                    ) {
                        Text("Continue", style = MaterialTheme.typography.labelLarge)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                state.isCurrentEvaluated && !state.isCurrentCorrect -> {
                    OutlinedButton(
                        onClick = onRetry,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("checkpoint_retry_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Try Again", style = MaterialTheme.typography.labelLarge)
                    }
                }

                challenge is HistoryChallenge.ChronologyOrder -> {
                    val ready = state.selectedOrderIds.size == challenge.eventsInCorrectOrder.size
                    Button(
                        onClick = onSubmitChronology,
                        enabled = ready,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("submit_chronology_button")
                    ) {
                        Text(
                            text = if (ready) "Verify Chronology" else "Select all ${challenge.eventsInCorrectOrder.size} events in order",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                challenge is HistoryChallenge.SourceQuestion -> {
                    val ready = state.selectedOptionIndex != null
                    Button(
                        onClick = onSubmitOption,
                        enabled = ready,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("submit_source_button")
                    ) {
                        Text("Check Reflection", style = MaterialTheme.typography.labelLarge)
                    }
                }

                challenge is HistoryChallenge.ConceptMatch -> {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Tap an item on the left, then its matching significance on the right (${state.matchedPairIds.size}/${challenge.pairs.size} matched).",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MatchChipCard(
    text: String,
    isMatched: Boolean,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(enabled = !isMatched, role = Role.Button, onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        color = when {
            isMatched -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
            isSelected -> MaterialTheme.colorScheme.primaryContainer
            else -> MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(
            width = if (isSelected || isMatched) 1.5.dp else 1.dp,
            color = when {
                isMatched -> MaterialTheme.colorScheme.tertiary
                isSelected -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.outline
            }
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isMatched) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Matched",
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun CelebrationStageView(
    stage: LessonStage.Celebration,
    lessonTitle: String,
    onReturnToMap: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        WaxSealBadge(
            icon = Icons.Default.Check,
            contentDescription = "Story mastered",
            backgroundColor = MaterialTheme.colorScheme.tertiary,
            contentColor = MaterialTheme.colorScheme.onTertiary,
            ringColor = MaterialTheme.colorScheme.secondary,
            size = 84.dp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "CHRONICLE RECORDED",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = lessonTitle,
            style = MaterialTheme.typography.headlineLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            InkHairlineCard(modifier = Modifier.weight(1f)) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Stars,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "+${stage.xpAwarded} XP",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Scholar XP",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            InkHairlineCard(modifier = Modifier.weight(1f)) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.School,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "${stage.accuracyPercent}%",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "First-Try Recall",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        if (stage.earnedArtifactEra != null) {
            Spacer(modifier = Modifier.height(16.dp))
            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                borderColor = MaterialTheme.colorScheme.secondary
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.WorkspacePremium,
                        contentDescription = "Unlocked Artifact",
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "ERA ${stage.earnedArtifactEra.romanNumeral} MASTERED · ARTIFACT UNLOCKED",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = stage.earnedArtifactEra.artifactName,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (stage.unlockedEra != null) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "New Era Unlocked on Map: Era ${stage.unlockedEra.romanNumeral} — ${stage.unlockedEra.title}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.tertiary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onReturnToMap,
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("celebration_return_map_button")
        ) {
            Text("Return to Journey Map", style = MaterialTheme.typography.labelLarge)
        }
    }
}
