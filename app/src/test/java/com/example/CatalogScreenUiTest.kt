package com.example

import android.content.Context
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToKey
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.CourseRegistry
import com.example.ui.screens.CatalogScreen
import com.example.ui.screens.curriculumUnitLabel
import com.example.ui.theme.AtmosphereChoice
import com.example.ui.theme.ChronicleTheme
import com.example.ui.theme.LocalReducedMotion
import com.example.ui.theme.isSystemReducedMotion
import com.example.ui.theme.selectCatalogSessionPalettes
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudSyncStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class CatalogScreenUiTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun `selectCatalogSessionPalettes assigns dedicated history topic palette and unit labels are accurate`() {
        listOf(0, 3, 17, 42, 99).forEach { seed ->
            val plan = selectCatalogSessionPalettes(seed)
            assertEquals(
                "History topic slot must use dedicated World History palette for seed=$seed",
                plan.forCourse(CourseRegistry.COURSE_WORLD_HISTORY).palette,
                plan.forTopic("history").palette
            )
            assertEquals(
                "History topic slot must be explicitly present in topicAppearances",
                true,
                plan.topicAppearances.containsKey("history")
            )
        }

        assertEquals("eras", curriculumUnitLabel("history"))
        assertEquals("modules", curriculumUnitLabel("polity"))
        assertEquals("modules", curriculumUnitLabel("philosophy"))

        val context = ApplicationProvider.getApplicationContext<Context>()
        assertFalse("Robolectric default animator scale should not crash or report reduced motion", context.isSystemReducedMotion())
    }

    @Test
    fun `CatalogScreen defaults atmosphere collapsed and toggles picker cleanly`() {
        var pickedAtmosphere: AtmosphereChoice? = null
        val uiState = ChronicleUiState(
            courseProgressByCourseId = CourseRegistry.liveCourses.associate { it.id to (0 to it.lessonCount) }
        )

        composeRule.setContent {
            ChronicleTheme {
                CompositionLocalProvider(LocalReducedMotion provides true) {
                    CatalogScreen(
                        uiState = uiState,
                        cloudStatus = CloudSyncStatus.OFFLINE_LOCAL,
                        onSelectCourse = {},
                        onComingSoonClicked = {},
                        onSelectAtmosphere = { pickedAtmosphere = it }
                    )
                }
            }
        }
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("catalog_library_list").assertIsDisplayed()
        composeRule.onNodeWithTag("catalog_masthead").assertIsDisplayed()
        composeRule.onNodeWithTag("catalog_quick_resume_dock").assertIsDisplayed()
        composeRule.onNodeWithTag("atmosphere_toggle_button").assertIsDisplayed()
        // Atmosphere picker is collapsed by default
        composeRule.onNodeWithTag("atmosphere_picker_row").assertDoesNotExist()

        // Toggle open and select Aurora Silk
        composeRule.onNodeWithTag("atmosphere_toggle_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("atmosphere_picker_row").assertIsDisplayed()
        composeRule.onNodeWithTag("atmosphere_chip_aurora_silk").performClick()
        composeRule.waitForIdle()
        assertEquals(AtmosphereChoice.AURORA_SILK, pickedAtmosphere)
    }

    @Test
    fun `CatalogScreen switches from All shelves to Focused Polity pager and 2-column quick index`() {
        var selectedCourseId: String? = null
        val uiState = ChronicleUiState(
            courseProgressByCourseId = CourseRegistry.liveCourses.associate { it.id to (2 to it.lessonCount) }
        )

        composeRule.setContent {
            ChronicleTheme {
                CompositionLocalProvider(LocalReducedMotion provides true) {
                    CatalogScreen(
                        uiState = uiState,
                        cloudStatus = CloudSyncStatus.SYNCED,
                        onSelectCourse = { selectedCourseId = it },
                        onComingSoonClicked = {}
                    )
                }
            }
        }
        composeRule.waitForIdle()

        // All mode shows History shelf and World History poster card
        composeRule.onNodeWithTag("catalog_filter_all").assertIsDisplayed()
        composeRule.onNodeWithTag("catalog_filter_live").assertIsDisplayed()
        composeRule.onNodeWithTag("catalog_filter_upcoming").assertIsDisplayed()
        composeRule.onNodeWithTag("catalog_topic_history").assertIsDisplayed()
        composeRule.onNodeWithTag("catalog_course_${CourseRegistry.COURSE_WORLD_HISTORY}").assertIsDisplayed()

        // Switch to Focused Mode for Polity (4 courses -> HorizontalPager + 2-column Quick Index)
        composeRule.onNodeWithTag("catalog_discipline_pill_polity").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("catalog_library_list").performScrollToKey("focused_discipline_stage")
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("catalog_topic_polity").assertIsDisplayed()
        composeRule.onNodeWithTag("catalog_course_${CourseRegistry.COURSE_INDIAN_POLITY}").assertIsDisplayed()
        composeRule.onNodeWithTag("catalog_index_tile_${CourseRegistry.COURSE_INDIAN_POLITY}").assertExists()

        // Tapping the focused course poster opens the course
        composeRule.onNodeWithTag("catalog_course_${CourseRegistry.COURSE_INDIAN_POLITY}").performClick()
        composeRule.waitForIdle()
        assertEquals(CourseRegistry.COURSE_INDIAN_POLITY, selectedCourseId)
    }

    @Test
    fun `CatalogScreen Upcoming filter shows sleek teaser strip and syllabus preview sheet`() {
        var comingSoonTitle: String? = null
        val uiState = ChronicleUiState(
            courseProgressByCourseId = CourseRegistry.liveCourses.associate { it.id to (0 to it.lessonCount) }
        )

        composeRule.setContent {
            ChronicleTheme {
                CompositionLocalProvider(LocalReducedMotion provides true) {
                    CatalogScreen(
                        uiState = uiState,
                        cloudStatus = CloudSyncStatus.OFFLINE_LOCAL,
                        onSelectCourse = {},
                        onComingSoonClicked = { comingSoonTitle = it }
                    )
                }
            }
        }
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("catalog_filter_upcoming").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("catalog_upcoming_shelf").assertIsDisplayed()
        composeRule.onNodeWithTag("catalog_topic_economics").performClick()
        composeRule.waitForIdle()

        assertEquals("Economics & Geopolitics", comingSoonTitle)
        composeRule.onNodeWithTag("upcoming_syllabus_sheet_economics").assertIsDisplayed()
        composeRule.onNodeWithTag("upcoming_syllabus_close_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("upcoming_syllabus_sheet_economics").assertDoesNotExist()
    }
}
