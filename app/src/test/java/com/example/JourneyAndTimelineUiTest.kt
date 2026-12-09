package com.example

import android.content.Context
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToKey
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.ContentPackLoader
import com.example.data.curriculum.CourseRegistry
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.data.local.CodexMemoryEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.ThesisDefenseEntity
import com.example.model.EraProgressState
import com.example.ui.screens.JourneyMapScreen
import com.example.ui.screens.TimelineScreen
import com.example.ui.screens.assignMilestonesToNearestSlices
import com.example.ui.theme.ChronicleTheme
import com.example.ui.theme.LocalReducedMotion
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudSyncStatus
import com.example.viewmodel.CodexReviewItem
import com.example.viewmodel.TimelineUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class JourneyAndTimelineUiTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `JourneyMapScreen renders masthead due pill, FSRS chapter cue, flattened All Eras mode, and dynamic colophon`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val pack = ContentPackLoader.getPack(context)
        val catalog = CourseRegistry.catalogById(CourseRegistry.COURSE_WORLD_HISTORY)
        val era1 = catalog.eras[0]
        val era2 = catalog.eras[1]
        val firstLesson = era1.lessons.first()
        val secondLesson = era1.lessons[1]

        val progressMap = era1.lessons.associate { lesson ->
            lesson.id to LessonProgressEntity(
                lessonId = lesson.id,
                completed = true,
                bestAccuracyPercent = 92,
                xpEarned = 120
            )
        }
        val eraStates = catalog.eras.mapIndexed { idx, era ->
            EraProgressState(
                era = era,
                isUnlocked = idx <= 1,
                completedLessons = if (idx == 0) era.lessons.size else 0,
                totalLessons = era.lessons.size,
                isMastered = idx == 0,
                unlockRequirementText = if (idx > 1) "Complete Era ${catalog.eras[idx - 1].romanNumeral}" else null
            )
        }
        val dueCodex = CodexReviewItem(
            entity = CodexMemoryEntity(
                conceptId = "concept_due_1",
                lessonId = firstLesson.id,
                eraId = era1.id,
                title = "Agricultural Surplus",
                summary = "Surplus grain enabled specialized crafts and centralized temples.",
                stability = 3.5,
                reps = 2
            ),
            retrievabilityPercent = 45,
            isDue = true
        )

        val uiState = ChronicleUiState(
            activeCourseId = CourseRegistry.COURSE_WORLD_HISTORY,
            activeCourseTitle = catalog.title,
            activeCourseSpanLabel = catalog.spanLabel,
            eras = eraStates,
            progressByLessonId = progressMap,
            nextRecommendedLessonId = secondLesson.id,
            totalCompletedLessons = era1.lessons.size,
            totalLessonsCount = catalog.allLessons.size,
            codexItems = listOf(dueCodex),
            dueCodexCount = 1,
            thesisDefensesByEra = mapOf(
                era1.id to ThesisDefenseEntity(eraId = era1.id, bestRigorScore = 94, attempts = 1)
            )
        )

        var openedLessonId: String? = null
        var openedCatalog = false
        var openedThesis: Pair<String, Boolean>? = null

        composeRule.setContent {
            ChronicleTheme {
                CompositionLocalProvider(LocalReducedMotion provides true) {
                    JourneyMapScreen(
                        uiState = uiState,
                        contentPack = pack,
                        cloudStatus = CloudSyncStatus.SYNCED,
                        onOpenLesson = { openedLessonId = it },
                        onOpenThesisDefense = { eraId, preview -> openedThesis = eraId to preview },
                        onLockedEraClicked = {},
                        onOpenCatalog = { openedCatalog = true }
                    )
                }
            }
        }
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("journey_map_list").assertIsDisplayed()
        composeRule.onNodeWithTag("switch_course_library_button").assertIsDisplayed()
        composeRule.onNodeWithTag("open_beginner_primer_button").assertIsDisplayed()
        composeRule.onNodeWithTag("masthead_due_codex_pill").assertIsDisplayed()
        composeRule.onNodeWithTag("continue_story_card").assertIsDisplayed()
        composeRule.onNodeWithTag("open_next_story_button").assertIsDisplayed()

        // Scroll to map switcher and folder tabs
        composeRule.onNodeWithTag("journey_map_list").performScrollToKey("map_mode_switcher")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("map_mode_path").assertIsDisplayed()
        composeRule.onNodeWithTag("map_mode_constellation").assertIsDisplayed()
        composeRule.onNodeWithTag("toggle_all_eras_view").assertIsDisplayed()

        composeRule.onNodeWithTag("journey_map_list").performScrollToKey("era_folder_tabs_strip")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("era_folder_tab_${era1.id}").assertIsDisplayed()

        // Scroll to active era dossier and verify FSRS Review due pill
        composeRule.onNodeWithTag("journey_map_list").performScrollToKey("journey_view_mode_stage")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("era_card_${era1.id}").assertIsDisplayed()
        composeRule.onNodeWithTag("lesson_node_${firstLesson.id}").assertIsDisplayed()
        composeRule.onNodeWithText("Review due").assertIsDisplayed()

        // Toggle flattened "All Eras" mode and verify sibling LazyColumn Era headers, thesis capstone & dynamic colophon
        composeRule.onNodeWithTag("journey_map_list").performScrollToKey("map_mode_switcher")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("toggle_all_eras_view").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("journey_map_list").performScrollToKey("all_era_header_${era1.id}")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("era_card_${era1.id}").assertIsDisplayed()

        composeRule.onNodeWithTag("journey_map_list").performScrollToKey("all_era_footer_${era1.id}")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("thesis_capstone_${era1.id}").assertIsDisplayed()
        composeRule.onNodeWithTag("thesis_capstone_${era1.id}").performClick()
        composeRule.waitForIdle()
        assertEquals(era1.id to false, openedThesis)

        composeRule.onNodeWithTag("journey_map_list").performScrollToKey("all_era_header_${era2.id}")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("era_card_${era2.id}").assertIsDisplayed()

        composeRule.onNodeWithTag("journey_map_list").performScrollToKey("footer_colophon")
        composeRule.waitForIdle()
        composeRule.onNodeWithText("${catalog.allLessons.size} curated chapters", substring = true).assertIsDisplayed()

        // Verify library switch callback
        composeRule.onNodeWithTag("journey_map_list").performScrollToKey("masthead")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("switch_course_library_button").performClick()
        composeRule.waitForIdle()
        assertTrue("Expected switch_course_library_button to call onOpenCatalog", openedCatalog)

        // Verify lesson open from continue card
        composeRule.onNodeWithTag("journey_map_list").performScrollToKey("continue_card")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("open_next_story_button").performClick()
        composeRule.waitForIdle()
        assertEquals(secondLesson.id, openedLessonId)
    }

    @Test
    fun `TimelineScreen supports live HUD badge, shared-scroll sticky headers, Spine mode, and milestone sheet`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val pack = ContentPackLoader.getPack(context)
        val slices = pack.globalTimeSlices
        val tracks = WorldHistoryCatalog.regionTracks
        val firstSlice = slices.first()
        val firstMilestone = WorldHistoryCatalog.timelineMilestones.first()

        var timelineState by mutableStateOf(
            TimelineUiState(
                isMultiTrackAtlas = true,
                availableTracks = tracks,
                pinnedTracks = tracks.toSet(),
                globalTimeSlices = slices,
                catalogEras = WorldHistoryCatalog.eras,
                distinctRegions = WorldHistoryCatalog.distinctRegions,
                allCatalogMilestones = WorldHistoryCatalog.timelineMilestones,
                milestones = WorldHistoryCatalog.timelineMilestones
            )
        )
        var openedLessonId: String? = null

        composeRule.setContent {
            ChronicleTheme {
                CompositionLocalProvider(LocalReducedMotion provides true) {
                    TimelineScreen(
                        state = timelineState,
                        unlockedEraIds = setOf(firstMilestone.eraId),
                        onToggleAtlasMode = { isAtlas ->
                            timelineState = timelineState.copy(isMultiTrackAtlas = isAtlas)
                        },
                        onTogglePinnedTrack = {},
                        onTimeSliceExplored = {},
                        onSelectEra = {},
                        onSelectRegion = {},
                        onSearchChange = {},
                        onOpenLesson = { openedLessonId = it },
                        onLockedLessonClicked = {}
                    )
                }
            }
        }
        composeRule.waitForIdle()

        // Atlas mode checks
        composeRule.onNodeWithTag("timeline_active_hud_badge").assertIsDisplayed()
        composeRule.onNodeWithTag("timeline_mode_atlas").assertIsDisplayed()
        composeRule.onNodeWithTag("timeline_mode_spine").assertIsDisplayed()
        composeRule.onNodeWithTag("atlas_pin_${tracks.first().id}").assertIsDisplayed()
        composeRule.onNodeWithTag("atlas_sticky_column_headers").assertIsDisplayed()
        composeRule.onNodeWithTag("chrono_atlas_list").assertIsDisplayed()
        composeRule.onNodeWithTag("time_slice_${firstSlice.id}").assertIsDisplayed()

        // Switch to Spine mode
        composeRule.onNodeWithTag("timeline_mode_spine").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("timeline_search_input").assertIsDisplayed()
        composeRule.onNodeWithTag("timeline_era_all").assertIsDisplayed()
        composeRule.onNodeWithTag("timeline_era_${WorldHistoryCatalog.eras.first().id}").assertIsDisplayed()
        composeRule.onNodeWithTag("timeline_milestone_list").assertIsDisplayed()
        composeRule.onNodeWithTag("timeline_card_${firstMilestone.id}").assertIsDisplayed()

        // Tap milestone card to open sheet and click Read Full Narrative Story
        composeRule.onNodeWithTag("timeline_card_${firstMilestone.id}").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("timeline_open_story_button").assertIsDisplayed()
        composeRule.onNodeWithTag("timeline_open_story_button").performClick()
        composeRule.waitForIdle()
        assertEquals(firstMilestone.linkedLessonId, openedLessonId)
    }

    @Test
    fun `assignMilestonesToNearestSlices assigns every milestone to exactly one slice`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val pack = ContentPackLoader.getPack(context)
        val milestones = WorldHistoryCatalog.timelineMilestones
        val slices = pack.globalTimeSlices

        val assigned = assignMilestonesToNearestSlices(milestones, slices)
        val flattened = assigned.values.flatten()

        assertEquals(milestones.size, flattened.size)
        assertEquals(milestones.map { it.id }.toSet(), flattened.map { it.id }.toSet())
    }
}
