package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.model.SocraticThesisData
import com.example.model.ThesisArgumentPiece
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.WaxSealBadge
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.eraAccentFor

@Composable
fun ThesisDefenseScreen(
    eraId: String,
    thesis: SocraticThesisData?,
    onBack: () -> Unit,
    onDefenseSubmitted: (eraId: String, rigorScore: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val haptic = LocalHapticFeedback.current
    val era = WorldHistoryCatalog.findEra(eraId) ?: WorldHistoryCatalog.eras.first()
    val eraAccent = eraAccentFor(era.id, LocalChronicleDarkMode.current)

    var selectedClaim by remember { mutableStateOf<ThesisArgumentPiece?>(null) }
    var selectedEvidence by remember { mutableStateOf<ThesisArgumentPiece?>(null) }
    var selectedRebuttal by remember { mutableStateOf<ThesisArgumentPiece?>(null) }
    var evaluatedScore by remember { mutableStateOf<Int?>(null) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("thesis_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "TIER 5 CAPSTONE · ERA ${era.romanNumeral}",
                        style = MaterialTheme.typography.labelSmall,
                        color = eraAccent.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Socratic Thesis Defense",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

            if (thesis == null) {
                InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Thesis prompt unavailable for this era.",
                        modifier = Modifier.padding(16.dp)
                    )
                }
                return@Column
            }

            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = eraAccent.container.copy(alpha = 0.5f),
                borderColor = eraAccent.primary.copy(alpha = 0.5f)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Gavel, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "HISTORIOGRAPHICAL DEBATE",
                            style = MaterialTheme.typography.labelSmall,
                            color = eraAccent.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = thesis.debatePrompt,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = thesis.schoolsContext,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            ThesisSlotSection(
                stepNumber = "1",
                title = "Core Claim",
                subtitle = "Select the most defensible structural thesis:",
                options = thesis.claims,
                selected = selectedClaim,
                accentColor = eraAccent.primary,
                accentContainer = eraAccent.container,
                locked = evaluatedScore != null,
                onSelect = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    selectedClaim = it
                }
            )

            ThesisSlotSection(
                stepNumber = "2",
                title = "Primary-Source & Comparative Evidence",
                subtitle = "Anchor your claim with concrete historical records:",
                options = thesis.evidenceOptions,
                selected = selectedEvidence,
                accentColor = eraAccent.primary,
                accentContainer = eraAccent.container,
                locked = evaluatedScore != null,
                onSelect = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    selectedEvidence = it
                }
            )

            ThesisSlotSection(
                stepNumber = "3",
                title = "Counter-Argument Rebuttal",
                subtitle = "Anticipate and dismantle the strongest objection:",
                options = thesis.rebuttalOptions,
                selected = selectedRebuttal,
                accentColor = eraAccent.primary,
                accentContainer = eraAccent.container,
                locked = evaluatedScore != null,
                onSelect = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    selectedRebuttal = it
                }
            )

            val score = evaluatedScore
            AnimatedVisibility(visible = score != null) {
                if (score != null) {
                    InkHairlineCard(
                        modifier = Modifier.fillMaxWidth(),
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                        borderColor = MaterialTheme.colorScheme.tertiary
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                WaxSealBadge(
                                    icon = Icons.Default.WorkspacePremium,
                                    contentDescription = "Thesis rubric seal",
                                    backgroundColor = eraAccent.primary,
                                    contentColor = MaterialTheme.colorScheme.onPrimary,
                                    ringColor = eraAccent.secondary,
                                    size = 52.dp
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Text(
                                        text = "HISTORIOGRAPHICAL RIGOR: $score / 100",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = when {
                                            score >= 90 -> "Publication-grade synthesis — Synthesis mastery surged."
                                            score >= 70 -> "Strong argument — refine evidence breadth for higher rigor."
                                            else -> "Good opening draft — beware mono-causal claims."
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f))
                            listOfNotNull(selectedClaim, selectedEvidence, selectedRebuttal).forEach { piece ->
                                Column {
                                    Text(
                                        text = "${piece.slot} (${piece.rigorPoints} pts)",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                    Text(
                                        text = piece.feedback,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (evaluatedScore == null) {
                Button(
                    onClick = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        val total = (selectedClaim?.rigorPoints ?: 0) +
                            (selectedEvidence?.rigorPoints ?: 0) +
                            (selectedRebuttal?.rigorPoints ?: 0)
                        val clamped = total.coerceIn(0, 100)
                        evaluatedScore = clamped
                        onDefenseSubmitted(era.id, clamped)
                    },
                    enabled = selectedClaim != null && selectedEvidence != null && selectedRebuttal != null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("thesis_defend_submit"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
                ) {
                    Text("Defend Thesis Before Seminar", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                }
            } else {
                Button(
                    onClick = onBack,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("thesis_return_button"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
                ) {
                    Text("Return to Chronicle")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ThesisSlotSection(
    stepNumber: String,
    title: String,
    subtitle: String,
    options: List<ThesisArgumentPiece>,
    selected: ThesisArgumentPiece?,
    accentColor: androidx.compose.ui.graphics.Color,
    accentContainer: androidx.compose.ui.graphics.Color,
    locked: Boolean,
    onSelect: (ThesisArgumentPiece) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "$stepNumber. $title",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        options.forEach { piece ->
            val isChosen = selected?.id == piece.id
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = !locked, role = Role.RadioButton) { onSelect(piece) }
                    .testTag("thesis_piece_${piece.id}"),
                shape = RoundedCornerShape(10.dp),
                color = if (isChosen) accentContainer.copy(alpha = 0.7f) else MaterialTheme.colorScheme.surface,
                border = BorderStroke(
                    width = if (isChosen) 1.5.dp else 1.dp,
                    color = if (isChosen) accentColor else MaterialTheme.colorScheme.outline
                )
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = piece.label,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    if (isChosen) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Selected",
                            tint = accentColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}
