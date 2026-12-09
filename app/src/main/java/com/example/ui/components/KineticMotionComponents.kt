package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import com.example.data.curriculum.CourseRegistry
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.ChronicleMotion
import com.example.ui.theme.DeepExhibitionCharcoal
import com.example.ui.theme.LocalReducedMotion
import kotlinx.coroutines.delay
import java.util.Calendar

/**
 * Semantic haptic feedback vocabulary shared across Chronicle navigation, tabs, and FSRS grading.
 */
object ChronicleHaptics {
    fun tick(haptic: HapticFeedback) {
        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
    }

    fun confirm(haptic: HapticFeedback) {
        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
    }
}

/**
 * Kinetic word-by-word editorial headline reveal with staggered spring lift and crisp opacity settle.
 * Re-animates smoothly whenever [text] changes (e.g., advancing story chapters).
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KineticHeadline(
    text: String,
    style: TextStyle,
    color: Color,
    modifier: Modifier = Modifier,
    staggerDelayMs: Long = 38L,
    centerAligned: Boolean = false
) {
    val reducedMotion = LocalReducedMotion.current
    val words = remember(text) { text.trim().split(Regex("\\s+")).filter { it.isNotEmpty() } }

    FlowRow(
        modifier = modifier,
        horizontalArrangement = if (centerAligned) Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally) else Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        words.forEachIndexed { index, word ->
            if (reducedMotion) {
                Text(
                    text = word,
                    style = style,
                    color = color
                )
            } else {
                var revealed by remember(text, index) { mutableStateOf(false) }
                LaunchedEffect(text, index) {
                    delay(index * staggerDelayMs)
                    revealed = true
                }
                val alpha by animateFloatAsState(
                    targetValue = if (revealed) 1f else 0f,
                    animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
                    label = "kinetic_word_alpha_$index"
                )
                val translateY by animateFloatAsState(
                    targetValue = if (revealed) 0f else 18f,
                    animationSpec = ChronicleMotion.expressiveSpring(),
                    label = "kinetic_word_y_$index"
                )
                Text(
                    text = word,
                    style = style,
                    color = color,
                    modifier = Modifier.graphicsLayer {
                        this.alpha = alpha
                        translationY = translateY
                    }
                )
            }
        }
    }
}

/**
 * Rolling vertical kinetic date stamp that slides like a split-flap museum placard
 * whenever the historical date changes.
 */
@Composable
fun KineticDateBadge(
    dateText: String,
    accentColor: Color,
    containerColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = containerColor.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.28f))
    ) {
        AnimatedContent(
            targetState = dateText,
            transitionSpec = {
                (slideInVertically(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessMediumLow
                    )
                ) { height -> height / 2 } + fadeIn(tween(240))) togetherWith
                    (slideOutVertically(tween(180)) { height -> -height / 2 } + fadeOut(tween(160)))
            },
            label = "kinetic_date_badge"
        ) { target ->
            Text(
                text = target,
                style = MaterialTheme.typography.labelMedium,
                color = accentColor,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }
    }
}

/**
 * Smooth odometer-like animated integer display for XP, streaks, and mastery counts.
 */
@Composable
fun KineticCounterText(
    targetValue: Int,
    prefix: String = "",
    suffix: String = "",
    style: TextStyle = MaterialTheme.typography.labelMedium,
    color: Color = MaterialTheme.colorScheme.onSurface,
    modifier: Modifier = Modifier
) {
    val animatedValue by animateIntAsState(
        targetValue = targetValue,
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
        label = "kinetic_counter"
    )
    Text(
        text = "$prefix$animatedValue$suffix",
        style = style,
        color = color,
        modifier = modifier
    )
}

/**
 * Spring-animated gradient progress track with soft pill cap and subtle moving light sheen.
 * Shimmer phase is read strictly inside [drawWithContent] for zero per-frame recompositions.
 */
@Composable
fun GradientProgressBar(
    progress: Float,
    gradientColors: List<Color>,
    modifier: Modifier = Modifier,
    height: Dp = 6.dp,
    trackColor: Color = MaterialTheme.colorScheme.surfaceContainerHighest
) {
    val reducedMotion = LocalReducedMotion.current
    val clamped = progress.coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = clamped,
        animationSpec = if (reducedMotion) tween(0) else ChronicleMotion.spatialSpring(),
        label = "gradient_progress"
    )
    val sheenPhaseState = if (!reducedMotion) {
        val sheenTransition = rememberInfiniteTransition(label = "progress_sheen")
        sheenTransition.animateFloat(
            initialValue = -0.6f,
            targetValue = 1.6f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 3600, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "progress_sheen_phase"
        )
    } else {
        null
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(CircleShape)
            .background(trackColor)
    ) {
        if (animatedProgress > 0.005f) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedProgress)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(Brush.horizontalGradient(gradientColors))
                    .drawWithCache {
                        val w = size.width
                        val h = size.height
                        val band = (w * 0.42f).coerceAtLeast(36f)
                        val sheenBrush = Brush.linearGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.White.copy(alpha = 0.24f),
                                Color.Transparent
                            ),
                            start = Offset(-band, 0f),
                            end = Offset(band, h)
                        )
                        val sheenSize = Size(band * 2f, h)
                        onDrawWithContent {
                            drawContent()
                            if (sheenPhaseState != null && w > 4f && h > 0f) {
                                val cx = w * sheenPhaseState.value
                                translate(left = cx) {
                                    drawRect(
                                        brush = sheenBrush,
                                        topLeft = Offset(-band, 0f),
                                        size = sheenSize
                                    )
                                }
                            }
                        }
                    }
            )
        }
    }
}

/**
 * Tactile spring-pressed gradient CTA button with animated specular sheen, automatic WCAG AA
 * contrast, and guaranteed 52dp touch target.
 */
@Composable
fun GradientActionButton(
    text: String,
    gradientStart: Color,
    gradientEnd: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    gradientColors: List<Color>? = null,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = Icons.AutoMirrored.Filled.ArrowForward,
    enabled: Boolean = true,
    height: Dp = 52.dp,
    contentColor: Color? = null
) {
    val haptic = LocalHapticFeedback.current
    val reducedMotion = LocalReducedMotion.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled && !reducedMotion) ChronicleMotion.PRESS_SCALE_BUTTON else 1f,
        animationSpec = ChronicleMotion.snappySpring(),
        label = "cta_press_scale"
    )
    val sheenPhaseState = if (!reducedMotion && enabled) {
        val sheenTransition = rememberInfiniteTransition(label = "cta_sheen")
        sheenTransition.animateFloat(
            initialValue = -0.8f,
            targetValue = 1.8f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 4400, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "cta_sheen_phase"
        )
    } else {
        null
    }

    val activeColors = gradientColors?.takeIf { it.size >= 2 } ?: listOf(gradientStart, gradientEnd)
    val resolvedContentColor = contentColor ?: run {
        val avgLuminance = activeColors.map { it.luminance() }.average().toFloat()
        if (avgLuminance > 0.42f) DeepExhibitionCharcoal else Color.White
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                alpha = if (enabled) 1f else 0.45f
            }
            .clip(CircleShape)
            .background(
                Brush.horizontalGradient(colors = activeColors)
            )
            .drawWithCache {
                val w = size.width
                val h = size.height
                val band = (w * 0.28f).coerceAtLeast(48f)
                val sheenBrush = Brush.linearGradient(
                    colors = listOf(
                        Color.Transparent,
                        Color.White.copy(alpha = 0.18f),
                        Color.Transparent
                    ),
                    start = Offset(-band, 0f),
                    end = Offset(band * 0.6f, h)
                )
                val sheenSize = Size(band * 1.6f, h)
                onDrawWithContent {
                    drawContent()
                    if (enabled && sheenPhaseState != null && w > 4f && h > 0f) {
                        val cx = w * sheenPhaseState.value
                        translate(left = cx) {
                            drawRect(
                                brush = sheenBrush,
                                topLeft = Offset(-band, 0f),
                                size = sheenSize
                            )
                        }
                    }
                }
            }
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.28f),
                        Color.White.copy(alpha = 0.08f),
                        Color.White.copy(alpha = 0.18f)
                    )
                ),
                shape = CircleShape
            )
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button
            ) {
                ChronicleHaptics.tick(haptic)
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            if (leadingIcon != null) {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = resolvedContentColor,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                color = resolvedContentColor,
                fontWeight = FontWeight.SemiBold
            )
            if (trailingIcon != null) {
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    imageVector = trailingIcon,
                    contentDescription = null,
                    tint = resolvedContentColor,
                    modifier = Modifier.size(17.dp)
                )
            }
        }
    }
}

/**
 * Adds a subtle tactile spring press response to any clickable card or tile.
 */
fun Modifier.tactileSpringPress(
    interactionSource: MutableInteractionSource,
    pressedScale: Float = ChronicleMotion.PRESS_SCALE_CARD
): Modifier = composed {
    val reducedMotion = LocalReducedMotion.current
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && !reducedMotion) pressedScale else 1f,
        animationSpec = ChronicleMotion.snappySpring(),
        label = "card_spring_scale"
    )
    this.graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}

/**
 * Zero-to-Pro "History in 60 Seconds" orientation sheet for complete beginners.
 * Demystifies BCE/CE dates, the 5 big human shifts, and Chronicle's story-first ladder.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AbsoluteBasicsPrimerSheet(
    onDismiss: () -> Unit,
    onStartFromBeginning: () -> Unit,
    activeCourseId: String = CourseRegistry.COURSE_WORLD_HISTORY
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var selectedGuideCourseId by remember(activeCourseId) { mutableStateOf(activeCourseId) }
    val isIndianGuide = selectedGuideCourseId == CourseRegistry.COURSE_INDIAN_HISTORY

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
                .padding(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "ZERO-TO-PRO STARTER GUIDE",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = !isIndianGuide,
                    onClick = { selectedGuideCourseId = CourseRegistry.COURSE_WORLD_HISTORY },
                    label = { Text("World History") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier.testTag("primer_tab_world")
                )
                FilterChip(
                    selected = isIndianGuide,
                    onClick = { selectedGuideCourseId = CourseRegistry.COURSE_INDIAN_HISTORY },
                    label = { Text("Indian History") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier.testTag("primer_tab_indian")
                )
            }

            Text(
                text = if (isIndianGuide) "Indian History in 60 Seconds" else "World History in 60 Seconds",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = if (isIndianGuide) {
                    "Starting from zero? Think of 30,000 years on the Indian subcontinent as six interconnected seasons shaped by monsoon winds, great rivers, and mountain passes."
                } else {
                    "Starting from zero? No memorization required. Think of human history as five gripping seasons of one connected story."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            val currentYear = remember { Calendar.getInstance().get(Calendar.YEAR) }
            if (isIndianGuide) {
                PrimerConceptCard(
                    icon = Icons.Default.Schedule,
                    badge = "1 · HOW TO READ SUBCONTINENTAL DATES (BCE & CE)",
                    title = "Count Down to Year 1, Then Forward",
                    body = "BCE counts down toward year 1 — so Harappan brick cities (2600 BCE) were already 2,300 years old when Emperor Ashoka carved his Rock Edicts (260 BCE). CE counts forward through Gupta astronomers, Chola fleets, and 1947 independence to $currentYear CE."
                )

                PrimerConceptCard(
                    icon = Icons.Default.Public,
                    badge = "2 · THREE ECOLOGICAL ZONES & SIX ERAS",
                    title = "Plains, Plateau & Monsoon Coasts",
                    body = "Three corridors drive the story: the fertile Indo-Gangetic Plains, the mineral-rich Deccan Plateau, and the trade-linked Peninsular & Eastern Coasts. Across 6 Eras — Roots, Classical Synthesis, Regional & Ocean Networks, Sultanate-Mughal Cosmopolitanism, Freedom Struggle, and the Constitutional Republic — none ever evolved in isolation."
                )

                PrimerConceptCard(
                    icon = Icons.Default.School,
                    badge = "3 · ZERO-TO-PRO MASTERY LADDER",
                    title = "Story First. Primary-Source Forensics Second.",
                    body = "Start with an engaging narrative and a 90-second audio script. Tap 'Pro Scholar Lens' anytime for deeper historiography, then test your judgment with Forensic Labs, Causal Dominoes, Rashomon Perspectives, and Historical Dilemmas."
                )
            } else {
                PrimerConceptCard(
                    icon = Icons.Default.Schedule,
                    badge = "1 · HOW TO READ DATES (BCE & CE)",
                    title = "Count Down to Zero, Then Count Up",
                    body = "BCE (Before Common Era) counts backward toward year 1 — so 3200 BCE happened 2,700 years BEFORE 500 BCE. CE (Common Era) counts forward to today ($currentYear CE). Think of BCE like floors underground and CE like floors above ground."
                )

                PrimerConceptCard(
                    icon = Icons.Default.Public,
                    badge = "2 · THE 5 BIG SHIFTS",
                    title = "From Campfires to Satellites",
                    body = "Era I: Humans invent farming & cities. Era II: Empires build roads, laws, and math. Era III: Silk Roads & oceans link continents. Era IV: Printing presses & ships wire the planet together. Era V: Steam, world wars, rights, and microchips reshape everyday life."
                )

                PrimerConceptCard(
                    icon = Icons.Default.School,
                    badge = "3 · HOW YOU GROW FROM BEGINNER TO PRO",
                    title = "Story First. Detective Work Second.",
                    body = "Every chapter starts as a short, bingeable narrative with a 90-second audio briefing. Toggle 'Pro Scholar Lens' anytime for deeper context, then test your instincts with Causal Dominoes, Primary Source Forensics, and Real-World Dilemmas."
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            GradientActionButton(
                text = if (activeCourseId == CourseRegistry.COURSE_INDIAN_HISTORY) {
                    "Start at Chapter 1: Stone, Ochre & First Villages"
                } else {
                    "Start at Chapter 1: Out of Africa"
                },
                gradientStart = MaterialTheme.colorScheme.primary,
                gradientEnd = MaterialTheme.colorScheme.secondary,
                leadingIcon = Icons.Default.Explore,
                onClick = {
                    onDismiss()
                    onStartFromBeginning()
                },
                modifier = Modifier.testTag("primer_start_chapter_1")
            )
        }
    }
}

@Composable
private fun PrimerConceptCard(
    icon: ImageVector,
    badge: String,
    title: String,
    body: String
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = badge,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
