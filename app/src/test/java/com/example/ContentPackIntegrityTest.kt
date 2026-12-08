package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.ContentPackLoader
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.model.ChronoRegionTrack
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ContentPackIntegrityTest {

    private fun loadPack() = ContentPackLoader.parseFromJsonString(
        ApplicationProvider.getApplicationContext<Context>()
            .assets
            .open("packs/core_pack_v2.json")
            .bufferedReader()
            .use { it.readText() }
    )

    @Test
    fun `all 20 catalog lessons exist in core pack with Pro Labs living legacy and 150 plus word audio scripts`() {
        val pack = loadPack()
        val catalogIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet()

        assertEquals("Expected 20 curriculum lessons in catalog", 20, catalogIds.size)
        assertEquals(
            "Every catalog lesson must have a matching enrichment in core_pack_v2.json",
            catalogIds,
            pack.enrichmentsByLessonId.keys
        )

        WorldHistoryCatalog.allLessons.forEach { lesson ->
            val enrichment = pack.enrichmentsByLessonId[lesson.id]
            assertNotNull("Missing enrichment for ${lesson.id}", enrichment)
            enrichment!!

            // Non-empty Living Legacy (Bridge to Today)
            assertTrue("Empty modernBridge.headline for ${lesson.id}", enrichment.modernBridge.headline.isNotBlank())
            assertTrue("Empty modernBridge.modernConnection for ${lesson.id}", enrichment.modernBridge.modernConnection.isNotBlank())
            assertTrue("Empty modernBridge.everydayExample for ${lesson.id}", enrichment.modernBridge.everydayExample.isNotBlank())

            // At least 1 Pro Reasoning Lab per lesson (20/20 coverage)
            val hasProLab = enrichment.causalDomino != null ||
                enrichment.forensicLab != null ||
                enrichment.dilemma != null ||
                enrichment.rashomon != null
            assertTrue("Lesson ${lesson.id} is missing a Pro Reasoning Lab", hasProLab)

            // 90-second audio briefing script >= 150 words
            val wordCount = enrichment.audioBriefingScript
                .trim()
                .split(Regex("\\s+"))
                .count { it.isNotBlank() }
            assertTrue(
                "Lesson ${lesson.id} audioBriefingScript has only $wordCount words (expected >= 150)",
                wordCount >= 150
            )
        }
    }

    @Test
    fun `every era contains all four Pro Lab archetypes`() {
        val pack = loadPack()
        WorldHistoryCatalog.eras.forEach { era ->
            val enrichments = era.lessons.mapNotNull { pack.enrichmentsByLessonId[it.id] }
            assertTrue("Era ${era.id} missing Causal Domino lab", enrichments.any { it.causalDomino != null })
            assertTrue("Era ${era.id} missing Forensic Lab", enrichments.any { it.forensicLab != null })
            assertTrue("Era ${era.id} missing Constraint Dilemma", enrichments.any { it.dilemma != null })
            assertTrue("Era ${era.id} missing Rashomon Briefing", enrichments.any { it.rashomon != null })
        }
    }

    @Test
    fun `every forensic lab phrase is an exact case-sensitive substring of fullExcerpt`() {
        val pack = loadPack()
        val labs = pack.enrichmentsByLessonId.values.mapNotNull { it.forensicLab }
        assertTrue("Expected at least 5 Forensic Labs across eras", labs.size >= 5)

        labs.forEach { lab ->
            assertTrue("Forensic lab ${lab.id} must have >= 3 phrases", lab.phrases.size >= 3)
            lab.phrases.forEach { phrase ->
                assertTrue(
                    "Forensic phrase '${phrase.id}' ('${phrase.phrase}') is NOT an exact substring of fullExcerpt in '${lab.id}'",
                    lab.fullExcerpt.contains(phrase.phrase, ignoreCase = false)
                )
            }
        }
    }

    @Test
    fun `chrono atlas has at least 12 chronological global time slices covering all three tracks`() {
        val pack = loadPack()
        val slices = pack.globalTimeSlices
        assertTrue("Expected >= 12 globalTimeSlices, got ${slices.size}", slices.size >= 12)

        slices.zipWithNext().forEach { (earlier, later) ->
            assertTrue(
                "Time slices not strictly chronological: ${earlier.yearNumeric} >= ${later.yearNumeric}",
                earlier.yearNumeric < later.yearNumeric
            )
        }

        slices.forEach { slice ->
            ChronoRegionTrack.entries.forEach { track ->
                assertTrue(
                    "Slice ${slice.id} missing track ${track.id}",
                    !slice.trackEvents[track.id].isNullOrBlank()
                )
            }
        }
    }

    @Test
    fun `every era thesis defense has at least 3 nuanced options per slot and valid Codex links`() {
        val pack = loadPack()
        val validLessonIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet()

        WorldHistoryCatalog.eras.forEach { era ->
            val thesis = pack.thesisByEraId[era.id]
            assertNotNull("Missing Socratic Thesis Defense for ${era.id}", thesis)
            thesis!!

            assertTrue("Era ${era.id} claims has < 3 options", thesis.claims.size >= 3)
            assertTrue("Era ${era.id} evidenceOptions has < 3 options", thesis.evidenceOptions.size >= 3)
            assertTrue("Era ${era.id} rebuttalOptions has < 3 options", thesis.rebuttalOptions.size >= 3)

            thesis.evidenceOptions.forEach { evidence ->
                val linked = evidence.linkedLessonId
                assertNotNull("Evidence ${evidence.id} should specify linkedLessonId for Codex badge", linked)
                assertTrue(
                    "Evidence ${evidence.id} linkedLessonId '$linked' does not exist in catalog",
                    linked in validLessonIds
                )
            }
        }
    }
}
