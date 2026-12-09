package com.example

import android.content.Context
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToKey
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.ContentPackLoader
import com.example.data.local.CodexMemoryEntity
import com.example.data.local.FsrsRating
import com.example.ui.screens.ArchiveScreen
import com.example.ui.theme.AtmosphereChoice
import com.example.ui.theme.ChronicleTheme
import com.example.ui.theme.LocalReducedMotion
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudAccountUiState
import com.example.viewmodel.CodexReviewItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ArchiveAndShellUiTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `ExhibitionNavigationDock renders library shortcut and top-level routes`() {
        var catalogOpened = false
        var navigatedRoute: String? = null

        composeRule.setContent {
            ChronicleTheme {
                CompositionLocalProvider(LocalReducedMotion provides true) {
                    ExhibitionNavigationDock(
                        currentRoute = "journey",
                        dueCodexCount = 3,
                        onOpenCatalog = { catalogOpened = true },
                        onNavigate = { navigatedRoute = it }
                    )
                }
            }
        }
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("nav_catalog").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_journey").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_timeline").assertIsDisplayed()
        composeRule.onNodeWithTag("nav_archive").assertIsDisplayed()

        composeRule.onNodeWithTag("nav_catalog").performClick()
        composeRule.waitForIdle()
        assertTrue("Expected nav_catalog to invoke onOpenCatalog", catalogOpened)

        composeRule.onNodeWithTag("nav_archive").performClick()
        composeRule.waitForIdle()
        assertEquals("archive", navigatedRoute)
    }

    @Test
    fun `ArchiveScreen 4-tab switcher, Glossary instant search, and expand drawer work cleanly`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val pack = ContentPackLoader.getPack(context)
        val uiState = ChronicleUiState(
            selectedAtmosphere = AtmosphereChoice.AURORA_SILK
        )

        composeRule.setContent {
            ChronicleTheme(atmosphere = AtmosphereChoice.AURORA_SILK) {
                CompositionLocalProvider(LocalReducedMotion provides true) {
                    ArchiveScreen(
                        uiState = uiState,
                        contentPack = pack,
                        cloudState = CloudAccountUiState(),
                        onReviewCodex = { _, _ -> },
                        onDeleteAnnotation = {},
                        onRemoveBookmark = {},
                        onManualSync = {},
                        onAuthError = {}
                    )
                }
            }
        }
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("archive_screen_list").assertIsDisplayed()
        composeRule.onNodeWithTag("mastery_radar_card").assertIsDisplayed()

        composeRule.onNodeWithTag("archive_screen_list").performScrollToKey("codex_tab_bar")
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("codex_tab_review_queue").assertIsDisplayed()
        composeRule.onNodeWithTag("codex_tab_causal_web").assertIsDisplayed()
        composeRule.onNodeWithTag("codex_tab_notebook").assertIsDisplayed()
        composeRule.onNodeWithTag("codex_tab_glossary").assertIsDisplayed()

        // Switch to Causal Web and verify empty state tag
        composeRule.onNodeWithTag("codex_tab_causal_web").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("archive_screen_list").performScrollToKey("codex_tab_stage")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("causal_web_empty_state").assertIsDisplayed()

        // Switch to Glossary, search for Holocene, and expand Why It Matters
        composeRule.onNodeWithTag("archive_screen_list").performScrollToKey("codex_tab_bar")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("codex_tab_glossary").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("archive_screen_list").performScrollToKey("codex_tab_stage")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("codex_glossary_search").assertIsDisplayed()
        composeRule.onNodeWithTag("codex_glossary_search").performTextInput("Holocene")
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("archive_screen_list").performScrollToKey("gloss_Holocene")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("glossary_card_holocene").assertIsDisplayed()
        composeRule.onNodeWithTag("glossary_card_holocene").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("WHY IT MATTERS").assertIsDisplayed()

        // Scroll to Cloud Sync & Display/Motion cards
        composeRule.onNodeWithTag("archive_screen_list").performScrollToKey("cloud_sync_card")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("cloud_sync_card").assertIsDisplayed()

        composeRule.onNodeWithTag("archive_screen_list").performScrollToKey("polarity_card")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("display_motion_card").assertIsDisplayed()
        composeRule.onNodeWithText("Atmosphere · Aurora Silk").assertIsDisplayed()
    }

    @Test
    fun `ArchiveScreen FSRS filter chips and Briefing modal reveal and rate concept`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val pack = ContentPackLoader.getPack(context)
        var reviewedPair: Pair<String, FsrsRating>? = null

        val fadingItem = CodexReviewItem(
            entity = CodexMemoryEntity(
                conceptId = "concept_fading",
                lessonId = "era1_neolithic",
                eraId = "era_1",
                title = "Neolithic Surplus",
                summary = "Domesticated grains unlocked settled urban craft specialization.",
                stability = 4.2,
                reps = 2
            ),
            retrievabilityPercent = 72,
            isDue = true
        )
        val strongItem = CodexReviewItem(
            entity = CodexMemoryEntity(
                conceptId = "concept_strong",
                lessonId = "era1_bronze",
                eraId = "era_1",
                title = "Bronze Trade Corridors",
                summary = "Tin and copper scarcity bound distant kingdoms into long-range diplomacy.",
                stability = 18.5,
                reps = 5
            ),
            retrievabilityPercent = 94,
            isDue = false
        )

        val uiState = ChronicleUiState(
            codexItems = listOf(fadingItem, strongItem),
            dueCodexCount = 1
        )

        composeRule.setContent {
            ChronicleTheme {
                CompositionLocalProvider(LocalReducedMotion provides true) {
                    ArchiveScreen(
                        uiState = uiState,
                        contentPack = pack,
                        cloudState = CloudAccountUiState(),
                        onReviewCodex = { id, rating -> reviewedPair = id to rating },
                        onDeleteAnnotation = {},
                        onRemoveBookmark = {},
                        onManualSync = {},
                        onAuthError = {}
                    )
                }
            }
        }
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("archive_screen_list").performScrollToKey("codex_tab_stage")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("fsrs_briefing_card").assertIsDisplayed()
        composeRule.onNodeWithTag("launch_fsrs_briefing_button").assertIsDisplayed()

        // Filter to Strong >= 85%
        composeRule.onNodeWithTag("fsrs_filter_strong").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("archive_screen_list").performScrollToKey("concept_strong")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("codex_concept_card_concept_strong").assertIsDisplayed()

        // Launch 2-Minute FSRS Briefing modal, reveal answer, and rate Good
        composeRule.onNodeWithTag("archive_screen_list").performScrollToKey("codex_tab_stage")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("launch_fsrs_briefing_button").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("fsrs_reveal_button").assertIsDisplayed()
        composeRule.onNodeWithTag("fsrs_reveal_button").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("fsrs_rate_again").assertIsDisplayed()
        composeRule.onNodeWithTag("fsrs_rate_hard").assertIsDisplayed()
        composeRule.onNodeWithTag("fsrs_rate_good").assertIsDisplayed()
        composeRule.onNodeWithTag("fsrs_rate_easy").assertIsDisplayed()

        composeRule.onNodeWithTag("fsrs_rate_good").performClick()
        composeRule.waitForIdle()
        assertEquals("concept_fading" to FsrsRating.GOOD, reviewedPair)
    }
}
