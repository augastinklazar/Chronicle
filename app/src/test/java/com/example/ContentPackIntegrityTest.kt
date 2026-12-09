package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.ComparativePolityCatalog
import com.example.data.curriculum.ConstitutionalTheoryCatalog
import com.example.data.curriculum.ContentPackLoader
import com.example.data.curriculum.CourseRegistry
import com.example.data.curriculum.EthicsMoralCatalog
import com.example.data.curriculum.GlobalPhilosophyCatalog
import com.example.data.curriculum.GovernanceGlobalCatalog
import com.example.data.curriculum.HistoricalGlossary
import com.example.data.curriculum.IndianHistoryCatalog
import com.example.data.curriculum.IndianPolityCatalog
import com.example.data.curriculum.LogicEpistemologyCatalog
import com.example.data.curriculum.MetaphysicsMindCatalog
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.model.ChronoRegionTrack
import com.example.ui.screens.assignMilestonesToNearestSlices
import com.example.ui.theme.eraAccentFor
import com.example.ui.theme.selectCatalogSessionPalettes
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
    fun `all 24 catalog lessons exist in core pack with Pro Labs living legacy and 150 plus word audio scripts`() {
        val pack = loadPack()
        val catalogIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet()

        assertEquals("Expected 24 curriculum lessons in catalog", 24, catalogIds.size)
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

            // At least 1 Pro Reasoning Lab per lesson (24/24 coverage)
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

    @Test
    fun `every timeline milestone and lesson region maps to a ChronoRegionTrack`() {
        val milestones = WorldHistoryCatalog.timelineMilestones
        assertEquals("Expected 35 timeline milestones in catalog", 35, milestones.size)

        val allTrackRegions = ChronoRegionTrack.entries.flatMap { it.regions }.toSet()
        milestones.forEach { milestone ->
            assertTrue(
                "Milestone '${milestone.id}' region '${milestone.region}' is not mapped to any ChronoRegionTrack",
                milestone.region in allTrackRegions
            )
            val matchingTracks = ChronoRegionTrack.entries.count { milestone.region in it.regions }
            assertEquals(
                "Milestone '${milestone.id}' region '${milestone.region}' should belong to exactly 1 track",
                1,
                matchingTracks
            )
        }

        WorldHistoryCatalog.allLessons.forEach { lesson ->
            assertTrue(
                "Lesson '${lesson.id}' region '${lesson.region}' is not mapped to any ChronoRegionTrack",
                lesson.region in allTrackRegions
            )
        }
    }

    @Test
    fun `assignMilestonesToNearestSlices covers all 35 milestones once with zero orphans or duplicates`() {
        val pack = loadPack()
        val milestones = WorldHistoryCatalog.timelineMilestones
        assertEquals("Expected 35 timeline milestones in catalog", 35, milestones.size)

        val assignedBySlice = assignMilestonesToNearestSlices(milestones, pack.globalTimeSlices)
        val flattened = assignedBySlice.values.flatten()
        val distinctIds = flattened.map { it.id }.toSet()

        assertEquals("Every milestone must be assigned to exactly 1 slice (no orphans/duplicates)", 35, flattened.size)
        assertEquals("All 35 assigned milestones must have distinct IDs", 35, distinctIds.size)

        val requiredSpotChecks = listOf(
            "tm_giza",
            "tm_mohenjo",
            "tm_hammurabi",
            "tm_neolithic",
            "tm_maya_zero",
            "tm_mongols",
            "tm_world_wars"
        )
        requiredSpotChecks.forEach { id ->
            assertTrue("Expected milestone '$id' to be assigned to a Chrono-Atlas slice", id in distinctIds)
        }
    }

    private fun loadIndianPack() = ContentPackLoader.parseFromJsonString(
        ApplicationProvider.getApplicationContext<Context>()
            .assets
            .open("packs/indian_history_pack_v1.json")
            .bufferedReader()
            .use { it.readText() }
    )

    @Test
    fun `course registry exposes all 10 live courses with zero ID collisions`() {
        assertEquals(5, CourseRegistry.mainTopics.size)
        assertEquals(10, CourseRegistry.liveCourses.size)
        assertEquals(
            setOf(
                CourseRegistry.COURSE_WORLD_HISTORY,
                CourseRegistry.COURSE_INDIAN_HISTORY,
                CourseRegistry.COURSE_INDIAN_POLITY,
                CourseRegistry.COURSE_COMPARATIVE_POLITY,
                CourseRegistry.COURSE_CONSTITUTIONAL_THEORY,
                CourseRegistry.COURSE_GOVERNANCE_GLOBAL,
                CourseRegistry.COURSE_LOGIC_EPISTEMOLOGY,
                CourseRegistry.COURSE_ETHICS_MORAL,
                CourseRegistry.COURSE_METAPHYSICS_MIND,
                CourseRegistry.COURSE_GLOBAL_PHILOSOPHY
            ),
            CourseRegistry.liveCourses.map { it.id }.toSet()
        )

        val worldLessonIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet()
        val indianLessonIds = IndianHistoryCatalog.allLessons.map { it.id }.toSet()
        assertTrue(
            "World and Indian lesson IDs must not collide",
            worldLessonIds.intersect(indianLessonIds).isEmpty()
        )

        val worldEraIds = WorldHistoryCatalog.eras.map { it.id }.toSet()
        val indianEraIds = IndianHistoryCatalog.eras.map { it.id }.toSet()
        assertTrue(
            "World and Indian era IDs must not collide",
            worldEraIds.intersect(indianEraIds).isEmpty()
        )

        val worldMilestoneIds = WorldHistoryCatalog.timelineMilestones.map { it.id }.toSet()
        val indianMilestoneIds = IndianHistoryCatalog.timelineMilestones.map { it.id }.toSet()
        assertTrue(
            "World and Indian milestone IDs must not collide",
            worldMilestoneIds.intersect(indianMilestoneIds).isEmpty()
        )

        // Verify Indian History era and lesson structure
        assertEquals(6, IndianHistoryCatalog.eras.size)
        assertEquals(30, IndianHistoryCatalog.allLessons.size)
        IndianHistoryCatalog.eras.forEach { era ->
            assertEquals("Era ${era.id} should have 5 lessons", 5, era.lessons.size)
            assertEquals(
                "Era ${era.id} lesson orderInEra must be sequential 1..5",
                listOf(1, 2, 3, 4, 5),
                era.lessons.map { it.orderInEra }
            )
            era.lessons.forEach { lesson ->
                assertTrue("Lesson ${lesson.id} must have 3 story cards", lesson.storyCards.size == 3)
                assertTrue("Lesson ${lesson.id} must have 3 checkpoints", lesson.challenges.size == 3)
                lesson.storyCards.forEach { card ->
                    assertTrue(
                        "Indian History story card ${card.id} should provide a proScholarNote",
                        !card.proScholarNote.isNullOrBlank()
                    )
                }
            }
        }
    }

    @Test
    fun `all 30 Indian History catalog lessons exist in pack with Pro Labs living legacy and 150 plus word audio scripts`() {
        val pack = loadIndianPack()
        val catalogIds = IndianHistoryCatalog.allLessons.map { it.id }.toSet()

        assertEquals("Expected 30 Indian History lessons in catalog", 30, catalogIds.size)
        assertEquals(
            "Every Indian History lesson must have a matching enrichment in indian_history_pack_v1.json",
            catalogIds,
            pack.enrichmentsByLessonId.keys
        )

        IndianHistoryCatalog.allLessons.forEach { lesson ->
            val enrichment = pack.enrichmentsByLessonId[lesson.id]
            assertNotNull("Missing enrichment for ${lesson.id}", enrichment)
            enrichment!!

            assertTrue("Empty modernBridge.headline for ${lesson.id}", enrichment.modernBridge.headline.isNotBlank())
            assertTrue("Empty modernBridge.modernConnection for ${lesson.id}", enrichment.modernBridge.modernConnection.isNotBlank())
            assertTrue("Empty modernBridge.everydayExample for ${lesson.id}", enrichment.modernBridge.everydayExample.isNotBlank())

            val hasProLab = enrichment.causalDomino != null ||
                enrichment.forensicLab != null ||
                enrichment.dilemma != null ||
                enrichment.rashomon != null
            assertTrue("Indian lesson ${lesson.id} is missing a Pro Reasoning Lab", hasProLab)

            val wordCount = enrichment.audioBriefingScript
                .trim()
                .split(Regex("\\s+"))
                .count { it.isNotBlank() }
            assertTrue(
                "Indian lesson ${lesson.id} audioBriefingScript has only $wordCount words (expected >= 150)",
                wordCount >= 150
            )
        }
    }

    @Test
    fun `every Indian History era contains all four Pro Lab archetypes`() {
        val pack = loadIndianPack()
        IndianHistoryCatalog.eras.forEach { era ->
            val enrichments = era.lessons.mapNotNull { pack.enrichmentsByLessonId[it.id] }
            assertTrue("Era ${era.id} missing Causal Domino lab", enrichments.any { it.causalDomino != null })
            assertTrue("Era ${era.id} missing Forensic Lab", enrichments.any { it.forensicLab != null })
            assertTrue("Era ${era.id} missing Constraint Dilemma", enrichments.any { it.dilemma != null })
            assertTrue("Era ${era.id} missing Rashomon Briefing", enrichments.any { it.rashomon != null })
        }
    }

    @Test
    fun `every Indian History forensic lab phrase is an exact case-sensitive substring of fullExcerpt`() {
        val pack = loadIndianPack()
        val labs = pack.enrichmentsByLessonId.values.mapNotNull { it.forensicLab }
        assertTrue("Expected at least 6 Forensic Labs across Indian eras", labs.size >= 6)

        labs.forEach { lab ->
            assertTrue("Forensic lab ${lab.id} must have >= 3 phrases", lab.phrases.size >= 3)
            lab.phrases.forEach { phrase ->
                assertTrue(
                    "Indian forensic phrase '${phrase.id}' ('${phrase.phrase}') is NOT an exact substring of fullExcerpt in '${lab.id}'",
                    lab.fullExcerpt.contains(phrase.phrase, ignoreCase = false)
                )
            }
        }
    }

    @Test
    fun `Indian History chrono atlas has 15 chronological slices covering all three subcontinental tracks`() {
        val pack = loadIndianPack()
        val slices = pack.globalTimeSlices
        assertEquals("Expected 15 Indian History globalTimeSlices", 15, slices.size)

        slices.zipWithNext().forEach { (earlier, later) ->
            assertTrue(
                "Indian time slices not strictly chronological: ${earlier.yearNumeric} >= ${later.yearNumeric}",
                earlier.yearNumeric < later.yearNumeric
            )
        }

        slices.forEach { slice ->
            ChronoRegionTrack.indianTracks.forEach { track ->
                assertTrue(
                    "Indian slice ${slice.id} missing track ${track.id}",
                    !slice.trackEvents[track.id].isNullOrBlank()
                )
            }
        }
    }

    @Test
    fun `every Indian History era thesis defense has 4 nuanced options per slot and valid Codex links`() {
        val pack = loadIndianPack()
        val validLessonIds = IndianHistoryCatalog.allLessons.map { it.id }.toSet()

        IndianHistoryCatalog.eras.forEach { era ->
            val thesis = pack.thesisByEraId[era.id]
            assertNotNull("Missing Socratic Thesis Defense for ${era.id}", thesis)
            thesis!!

            assertTrue("Era ${era.id} claims has < 4 options", thesis.claims.size >= 4)
            assertTrue("Era ${era.id} evidenceOptions has < 4 options", thesis.evidenceOptions.size >= 4)
            assertTrue("Era ${era.id} rebuttalOptions has < 4 options", thesis.rebuttalOptions.size >= 4)

            thesis.evidenceOptions.forEach { evidence ->
                val linked = evidence.linkedLessonId
                assertNotNull("Evidence ${evidence.id} should specify linkedLessonId for Codex badge", linked)
                assertTrue(
                    "Evidence ${evidence.id} linkedLessonId '$linked' does not exist in IndianHistoryCatalog",
                    linked in validLessonIds
                )
            }
        }
    }

    @Test
    fun `every Indian History milestone and lesson region maps to exactly one Indian ChronoRegionTrack`() {
        val milestones = IndianHistoryCatalog.timelineMilestones
        assertEquals("Expected 36 Indian History timeline milestones", 36, milestones.size)

        val allTrackRegions = ChronoRegionTrack.indianTracks.flatMap { it.regions }.toSet()
        milestones.forEach { milestone ->
            assertTrue(
                "Indian milestone '${milestone.id}' region '${milestone.region}' is not mapped to any Indian ChronoRegionTrack",
                milestone.region in allTrackRegions
            )
            val matchingTracks = ChronoRegionTrack.indianTracks.count { milestone.region in it.regions }
            assertEquals(
                "Indian milestone '${milestone.id}' region '${milestone.region}' should belong to exactly 1 track",
                1,
                matchingTracks
            )
        }

        IndianHistoryCatalog.allLessons.forEach { lesson ->
            assertTrue(
                "Indian lesson '${lesson.id}' region '${lesson.region}' is not mapped to any Indian ChronoRegionTrack",
                lesson.region in allTrackRegions
            )
        }
    }

    @Test
    fun `assignMilestonesToNearestSlices covers all 36 Indian milestones once with zero orphans or duplicates`() {
        val pack = loadIndianPack()
        val milestones = IndianHistoryCatalog.timelineMilestones
        assertEquals("Expected 36 Indian timeline milestones", 36, milestones.size)

        val assignedBySlice = assignMilestonesToNearestSlices(milestones, pack.globalTimeSlices)
        val flattened = assignedBySlice.values.flatten()
        val distinctIds = flattened.map { it.id }.toSet()

        assertEquals("Every Indian milestone must be assigned to exactly 1 slice", 36, flattened.size)
        assertEquals("All 36 assigned Indian milestones must have distinct IDs", 36, distinctIds.size)
    }

    private fun loadPolityPack() = ContentPackLoader.parseFromJsonString(
        ApplicationProvider.getApplicationContext<Context>()
            .assets
            .open(ContentPackLoader.INDIAN_POLITY_PACK_ASSET)
            .bufferedReader()
            .use { it.readText() }
    )

    @Test
    fun `Indian Polity catalog and pack have 6 modules 24 lessons zero ID collisions and complete Pro Labs`() {
        val pack = loadPolityPack()
        val polityLessonIds = IndianPolityCatalog.allLessons.map { it.id }.toSet()
        val polityEraIds = IndianPolityCatalog.eras.map { it.id }.toSet()
        val polityMilestoneIds = IndianPolityCatalog.timelineMilestones.map { it.id }.toSet()

        val existingLessonIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianHistoryCatalog.allLessons.map { it.id }.toSet()
        val existingEraIds = WorldHistoryCatalog.eras.map { it.id }.toSet() +
            IndianHistoryCatalog.eras.map { it.id }.toSet()
        val existingMilestoneIds = WorldHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianHistoryCatalog.timelineMilestones.map { it.id }.toSet()

        assertTrue("Polity lesson IDs must not collide with History", polityLessonIds.intersect(existingLessonIds).isEmpty())
        assertTrue("Polity era IDs must not collide with History", polityEraIds.intersect(existingEraIds).isEmpty())
        assertTrue("Polity milestone IDs must not collide with History", polityMilestoneIds.intersect(existingMilestoneIds).isEmpty())

        assertEquals(6, IndianPolityCatalog.eras.size)
        assertEquals(24, IndianPolityCatalog.allLessons.size)
        assertEquals(72, IndianPolityCatalog.allLessons.sumOf { it.storyCards.size })
        assertEquals(polityLessonIds, pack.enrichmentsByLessonId.keys)

        // CourseRegistry reflects updated dynamic era & lesson counts automatically
        val politySubtopic = CourseRegistry.subtopicById(CourseRegistry.COURSE_INDIAN_POLITY)
        assertNotNull("Expected indian_polity in CourseRegistry", politySubtopic)
        assertEquals(6, politySubtopic!!.eraCount)
        assertEquals(24, politySubtopic.lessonCount)

        IndianPolityCatalog.eras.forEach { module ->
            assertEquals("Module ${module.id} should have 4 lessons", 4, module.lessons.size)
            assertEquals(
                "Module ${module.id} lesson orderInEra must be sequential 1..4",
                listOf(1, 2, 3, 4),
                module.lessons.map { it.orderInEra }
            )
            val enrichments = module.lessons.mapNotNull { pack.enrichmentsByLessonId[it.id] }
            assertTrue("Module ${module.id} missing Causal Domino", enrichments.any { it.causalDomino != null })
            assertTrue("Module ${module.id} missing Forensic Lab", enrichments.any { it.forensicLab != null })
            assertTrue("Module ${module.id} missing Constraint Dilemma", enrichments.any { it.dilemma != null })
            assertTrue("Module ${module.id} missing Rashomon Briefing", enrichments.any { it.rashomon != null })

            module.lessons.forEach { lesson ->
                assertEquals("Polity lesson ${lesson.id} must have 3 story cards", 3, lesson.storyCards.size)
                assertEquals("Polity lesson ${lesson.id} must have 3 challenges", 3, lesson.challenges.size)
                assertTrue("Polity lesson ${lesson.id} must have at least 1 mythBust", lesson.storyCards.any { it.mythBust != null })
                assertTrue(
                    "Polity lesson ${lesson.id} must have >= 2 primarySourceQuotes",
                    lesson.storyCards.count { !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank() } >= 2
                )
                lesson.storyCards.forEach { card ->
                    assertTrue("Polity card ${card.id} missing proScholarNote", !card.proScholarNote.isNullOrBlank())
                    assertTrue("Polity card ${card.id} missing globalContextNote", card.globalContextNote.isNotBlank())
                }

                val enrichment = pack.enrichmentsByLessonId[lesson.id]!!
                assertTrue("Empty modernBridge.headline for ${lesson.id}", enrichment.modernBridge.headline.isNotBlank())
                assertTrue("Empty codexConceptTitle for ${lesson.id}", enrichment.codexConceptTitle.isNotBlank())
                val wordCount = enrichment.audioBriefingScript.trim().split(Regex("\\s+")).count { it.isNotBlank() }
                assertTrue("Polity lesson ${lesson.id} audio script has $wordCount words (expected >= 150)", wordCount >= 150)
            }

            // Thesis defense per module (all 6 modules)
            val thesis = pack.thesisByEraId[module.id]
            assertNotNull("Missing thesis defense for ${module.id}", thesis)
            thesis!!
            assertTrue(thesis.claims.size >= 4)
            assertTrue(thesis.evidenceOptions.size >= 4)
            assertTrue(thesis.rebuttalOptions.size >= 4)
            thesis.evidenceOptions.forEach { ev ->
                assertTrue("Invalid linkedLessonId ${ev.linkedLessonId}", ev.linkedLessonId in polityLessonIds)
            }
        }

        // Exact forensic substrings across all 6 Forensic Labs
        val forensicLabs = pack.enrichmentsByLessonId.values.mapNotNull { it.forensicLab }
        assertEquals(6, forensicLabs.size)
        forensicLabs.forEach { lab ->
            assertTrue(lab.phrases.size >= 3)
            lab.phrases.forEach { phrase ->
                assertTrue(
                    "Polity forensic phrase '${phrase.phrase}' is not an exact substring of fullExcerpt in '${lab.id}'",
                    lab.fullExcerpt.contains(phrase.phrase, ignoreCase = false)
                )
            }
        }

        // 15 chronological time slices covering all 3 Polity tracks
        assertEquals(15, pack.globalTimeSlices.size)
        pack.globalTimeSlices.zipWithNext().forEach { (a, b) ->
            assertTrue("Polity slices not strictly chronological: ${a.yearNumeric} >= ${b.yearNumeric}", a.yearNumeric < b.yearNumeric)
        }
        pack.globalTimeSlices.forEach { slice ->
            ChronoRegionTrack.polityTracks.forEach { track ->
                assertTrue("Polity slice ${slice.id} missing track ${track.id}", !slice.trackEvents[track.id].isNullOrBlank())
            }
        }

        // Every Polity milestone & lesson region maps to exactly one Polity track, with zero orphan slice assignments
        assertEquals(27, IndianPolityCatalog.timelineMilestones.size)
        val allPolityRegions = ChronoRegionTrack.polityTracks.flatMap { it.regions }.toSet()
        IndianPolityCatalog.timelineMilestones.forEach { m ->
            assertTrue("Polity milestone ${m.id} region ${m.region} unmapped", m.region in allPolityRegions)
            assertEquals(1, ChronoRegionTrack.polityTracks.count { m.region in it.regions })
        }
        IndianPolityCatalog.allLessons.forEach { l ->
            assertTrue("Polity lesson ${l.id} region ${l.region} unmapped", l.region in allPolityRegions)
        }
        val assignedPolityMilestones = assignMilestonesToNearestSlices(
            IndianPolityCatalog.timelineMilestones,
            pack.globalTimeSlices
        ).values.flatten()
        assertEquals(27, assignedPolityMilestones.size)
        assertEquals(27, assignedPolityMilestones.map { it.id }.toSet().size)

        // Polity glossary terms from Modules I–VI are discoverable inline
        val sampleMatches = HistoricalGlossary.findMatches(
            "Constitutionalism, Entrenchment, Habeas Corpus, Mandamus, and Basic Structure protect Fundamental Rights.",
            maxMatches = 6
        )
        assertTrue("Expected Module I–II Polity glossary terms to match inline", sampleMatches.size >= 5)

        val module3And4Matches = HistoricalGlossary.findMatches(
            "Collective Responsibility, Money Bill, Tenth Schedule, Collegium, NJAC, and Locus Standi govern modern Indian courts.",
            maxMatches = 6
        )
        assertTrue("Expected Module III–IV Polity glossary terms to match inline", module3And4Matches.size >= 6)

        val module5And6Matches = HistoricalGlossary.findMatches(
            "Seventh Schedule, S. R. Bommai, GST Council, Article 324, CAG, and Gram Sabha anchor India's federalism and watchdogs.",
            maxMatches = 6
        )
        assertTrue("Expected Module V–VI Polity glossary terms to match inline", module5And6Matches.size >= 6)
    }

    private fun loadComparativePolityPack() = ContentPackLoader.parseFromJsonString(
        ApplicationProvider.getApplicationContext<Context>()
            .assets
            .open(ContentPackLoader.COMPARATIVE_POLITY_PACK_ASSET)
            .bufferedReader()
            .use { it.readText() }
    )

    @Test
    fun `Comparative Political Systems catalog and pack have 4 modules 16 lessons zero ID collisions and complete Pro Labs`() {
        val pack = loadComparativePolityPack()
        val compLessonIds = ComparativePolityCatalog.allLessons.map { it.id }.toSet()
        val compEraIds = ComparativePolityCatalog.eras.map { it.id }.toSet()
        val compMilestoneIds = ComparativePolityCatalog.timelineMilestones.map { it.id }.toSet()

        val otherLessonIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianPolityCatalog.allLessons.map { it.id }.toSet()
        val otherEraIds = WorldHistoryCatalog.eras.map { it.id }.toSet() +
            IndianHistoryCatalog.eras.map { it.id }.toSet() +
            IndianPolityCatalog.eras.map { it.id }.toSet()
        val otherMilestoneIds = WorldHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianPolityCatalog.timelineMilestones.map { it.id }.toSet()

        assertTrue("Comparative Polity lesson IDs must not collide with other courses", compLessonIds.intersect(otherLessonIds).isEmpty())
        assertTrue("Comparative Polity era IDs must not collide with other courses", compEraIds.intersect(otherEraIds).isEmpty())
        assertTrue("Comparative Polity milestone IDs must not collide with other courses", compMilestoneIds.intersect(otherMilestoneIds).isEmpty())

        assertEquals(4, ComparativePolityCatalog.eras.size)
        assertEquals(16, ComparativePolityCatalog.allLessons.size)
        assertEquals(48, ComparativePolityCatalog.allLessons.sumOf { it.storyCards.size })
        assertEquals(compLessonIds, pack.enrichmentsByLessonId.keys)

        // CourseRegistry exposes Polity with all 4 live courses (0 upcoming) and Comparative Polity dynamic 4 modules / 16 lessons counts
        val polityTopic = CourseRegistry.mainTopics.first { it.id == "polity" }
        assertEquals(4, polityTopic.subtopics.count { it.isAvailable })
        assertEquals(0, polityTopic.subtopics.count { !it.isAvailable })
        val compSubtopic = CourseRegistry.subtopicById(CourseRegistry.COURSE_COMPARATIVE_POLITY)
        assertNotNull("Expected comparative_political_systems in CourseRegistry", compSubtopic)
        assertTrue(compSubtopic!!.isAvailable)
        assertEquals(4, compSubtopic.eraCount)
        assertEquals(16, compSubtopic.lessonCount)

        // ContentPackLoader.loadAllLivePacks loads all 10 live packs cleanly
        val allLoaded = ContentPackLoader.loadAllLivePacks(ApplicationProvider.getApplicationContext())
        assertEquals(10, allLoaded.size)
        assertEquals(16, allLoaded[CourseRegistry.COURSE_COMPARATIVE_POLITY]?.enrichmentsByLessonId?.size)

        ComparativePolityCatalog.eras.forEach { module ->
            assertEquals("Module ${module.id} should have 4 lessons", 4, module.lessons.size)
            assertEquals(
                "Module ${module.id} lesson orderInEra must be sequential 1..4",
                listOf(1, 2, 3, 4),
                module.lessons.map { it.orderInEra }
            )
            val enrichments = module.lessons.mapNotNull { pack.enrichmentsByLessonId[it.id] }
            assertTrue("Module ${module.id} missing Causal Domino", enrichments.any { it.causalDomino != null })
            assertTrue("Module ${module.id} missing Forensic Lab", enrichments.any { it.forensicLab != null })
            assertTrue("Module ${module.id} missing Constraint Dilemma", enrichments.any { it.dilemma != null })
            assertTrue("Module ${module.id} missing Rashomon Briefing", enrichments.any { it.rashomon != null })

            module.lessons.forEach { lesson ->
                assertEquals("Comparative lesson ${lesson.id} must have 3 story cards", 3, lesson.storyCards.size)
                assertEquals("Comparative lesson ${lesson.id} must have 3 challenges", 3, lesson.challenges.size)
                assertTrue("Comparative lesson ${lesson.id} must have at least 1 mythBust", lesson.storyCards.any { it.mythBust != null })
                assertTrue(
                    "Comparative lesson ${lesson.id} must have >= 2 primarySourceQuotes",
                    lesson.storyCards.count { !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank() } >= 2
                )
                lesson.storyCards.forEach { card ->
                    assertTrue("Comparative card ${card.id} missing proScholarNote", !card.proScholarNote.isNullOrBlank())
                    assertTrue("Comparative card ${card.id} missing globalContextNote", card.globalContextNote.isNotBlank())
                }

                val enrichment = pack.enrichmentsByLessonId[lesson.id]!!
                assertTrue("Empty modernBridge.headline for ${lesson.id}", enrichment.modernBridge.headline.isNotBlank())
                assertTrue("Empty codexConceptTitle for ${lesson.id}", enrichment.codexConceptTitle.isNotBlank())
                val wordCount = enrichment.audioBriefingScript.trim().split(Regex("\\s+")).count { it.isNotBlank() }
                assertTrue("Comparative lesson ${lesson.id} audio script has $wordCount words (expected >= 150)", wordCount >= 150)
            }

            val thesis = pack.thesisByEraId[module.id]
            assertNotNull("Missing thesis defense for ${module.id}", thesis)
            thesis!!
            assertTrue(thesis.claims.size >= 4)
            assertTrue(thesis.evidenceOptions.size >= 4)
            assertTrue(thesis.rebuttalOptions.size >= 4)
            thesis.evidenceOptions.forEach { ev ->
                assertTrue("Invalid linkedLessonId ${ev.linkedLessonId}", ev.linkedLessonId in compLessonIds)
            }
        }

        // Exact forensic substrings across all 4 Forensic Labs
        val forensicLabs = pack.enrichmentsByLessonId.values.mapNotNull { it.forensicLab }
        assertEquals(4, forensicLabs.size)
        forensicLabs.forEach { lab ->
            assertTrue(lab.phrases.size >= 3)
            lab.phrases.forEach { phrase ->
                assertTrue(
                    "Comparative forensic phrase '${phrase.phrase}' is not an exact substring of fullExcerpt in '${lab.id}'",
                    lab.fullExcerpt.contains(phrase.phrase, ignoreCase = false)
                )
            }
        }

        // 12 chronological time slices covering all 3 Comparative tracks
        assertEquals(12, pack.globalTimeSlices.size)
        pack.globalTimeSlices.zipWithNext().forEach { (a, b) ->
            assertTrue("Comparative slices not strictly chronological: ${a.yearNumeric} >= ${b.yearNumeric}", a.yearNumeric < b.yearNumeric)
        }
        pack.globalTimeSlices.forEach { slice ->
            ChronoRegionTrack.comparativePolityTracks.forEach { track ->
                assertTrue("Comparative slice ${slice.id} missing track ${track.id}", !slice.trackEvents[track.id].isNullOrBlank())
            }
        }

        // All 16 comparative milestones & 16 lesson regions map to exactly one Comparative track with zero orphans
        assertEquals(16, ComparativePolityCatalog.timelineMilestones.size)
        val allCompRegions = ChronoRegionTrack.comparativePolityTracks.flatMap { it.regions }.toSet()
        ComparativePolityCatalog.timelineMilestones.forEach { m ->
            assertTrue("Comparative milestone ${m.id} region ${m.region} unmapped", m.region in allCompRegions)
            assertEquals(1, ChronoRegionTrack.comparativePolityTracks.count { m.region in it.regions })
        }
        ComparativePolityCatalog.allLessons.forEach { l ->
            assertTrue("Comparative lesson ${l.id} region ${l.region} unmapped", l.region in allCompRegions)
        }
        val assignedCompMilestones = assignMilestonesToNearestSlices(
            ComparativePolityCatalog.timelineMilestones,
            pack.globalTimeSlices
        ).values.flatten()
        assertEquals(16, assignedCompMilestones.size)
        assertEquals(16, assignedCompMilestones.map { it.id }.toSet().size)

        // Comparative politics glossary terms from Modules I–IV are discoverable inline
        val compMatches = HistoricalGlossary.findMatches(
            "State Capacity, Polyarchy, Consensus Democracy, Duverger's Law, Mixed-Member Proportional, and Veto Players explain global governance.",
            maxMatches = 6
        )
        assertTrue("Expected Module I–II Comparative Politics glossary terms to match inline", compMatches.size >= 6)

        val compMod3And4Matches = HistoricalGlossary.findMatches(
            "Holding-Together Federalism, Concentrated Judicial Review, Credible Commitment, Executive Aggrandizement, Institutional Forbearance, and Eternity Clause guard modern republics.",
            maxMatches = 6
        )
        assertTrue("Expected Module III–IV Comparative Politics glossary terms to match inline", compMod3And4Matches.size >= 6)
    }

    private fun loadConstitutionalTheoryPack() = ContentPackLoader.parseFromJsonString(
        ApplicationProvider.getApplicationContext<Context>()
            .assets
            .open(ContentPackLoader.CONSTITUTIONAL_THEORY_PACK_ASSET)
            .bufferedReader()
            .use { it.readText() }
    )

    @Test
    fun `Constitutionalism and Rule of Law catalog and pack have 4 modules 16 lessons zero ID collisions and complete Pro Labs`() {
        val pack = loadConstitutionalTheoryPack()
        val cthLessonIds = ConstitutionalTheoryCatalog.allLessons.map { it.id }.toSet()
        val cthEraIds = ConstitutionalTheoryCatalog.eras.map { it.id }.toSet()
        val cthMilestoneIds = ConstitutionalTheoryCatalog.timelineMilestones.map { it.id }.toSet()

        val otherLessonIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianPolityCatalog.allLessons.map { it.id }.toSet() +
            ComparativePolityCatalog.allLessons.map { it.id }.toSet()
        val otherEraIds = WorldHistoryCatalog.eras.map { it.id }.toSet() +
            IndianHistoryCatalog.eras.map { it.id }.toSet() +
            IndianPolityCatalog.eras.map { it.id }.toSet() +
            ComparativePolityCatalog.eras.map { it.id }.toSet()
        val otherMilestoneIds = WorldHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianPolityCatalog.timelineMilestones.map { it.id }.toSet() +
            ComparativePolityCatalog.timelineMilestones.map { it.id }.toSet()

        assertTrue("Constitutional Theory lesson IDs must not collide with other courses", cthLessonIds.intersect(otherLessonIds).isEmpty())
        assertTrue("Constitutional Theory era IDs must not collide with other courses", cthEraIds.intersect(otherEraIds).isEmpty())
        assertTrue("Constitutional Theory milestone IDs must not collide with other courses", cthMilestoneIds.intersect(otherMilestoneIds).isEmpty())

        assertEquals(4, ConstitutionalTheoryCatalog.eras.size)
        assertEquals(16, ConstitutionalTheoryCatalog.allLessons.size)
        assertEquals(48, ConstitutionalTheoryCatalog.allLessons.sumOf { it.storyCards.size })
        assertEquals(cthLessonIds, pack.enrichmentsByLessonId.keys)

        // CourseRegistry exposes Constitutionalism & Rule of Law live under Polity with dynamic 4 modules / 16 lessons counts
        val cthSubtopic = CourseRegistry.subtopicById(CourseRegistry.COURSE_CONSTITUTIONAL_THEORY)
        assertNotNull("Expected constitutional_theory in CourseRegistry", cthSubtopic)
        assertTrue(cthSubtopic!!.isAvailable)
        assertEquals(4, cthSubtopic.eraCount)
        assertEquals(16, cthSubtopic.lessonCount)

        // ContentPackLoader.loadAllLivePacks loads all 10 live packs cleanly
        val allLoaded = ContentPackLoader.loadAllLivePacks(ApplicationProvider.getApplicationContext())
        assertEquals(10, allLoaded.size)
        assertEquals(16, allLoaded[CourseRegistry.COURSE_CONSTITUTIONAL_THEORY]?.enrichmentsByLessonId?.size)

        // Distinct shader palettes across all 4 live Polity courses (and all 10 live courses) on CatalogScreen across multiple session seeds
        listOf(0, 1, 7, 42, 99).forEach { seed ->
            val plan = selectCatalogSessionPalettes(seed)
            val polityPalettes = listOf(
                plan.forCourse(CourseRegistry.COURSE_INDIAN_POLITY).palette,
                plan.forCourse(CourseRegistry.COURSE_COMPARATIVE_POLITY).palette,
                plan.forCourse(CourseRegistry.COURSE_CONSTITUTIONAL_THEORY).palette,
                plan.forCourse(CourseRegistry.COURSE_GOVERNANCE_GLOBAL).palette
            )
            assertEquals(
                "All 4 live Polity courses must have visually distinct shader palettes for seed=$seed",
                4,
                polityPalettes.toSet().size
            )
            val allLivePalettes = CourseRegistry.liveCourses.map { plan.forCourse(it.id).palette }
            assertEquals(
                "All 10 live courses must have visually distinct shader palettes for seed=$seed",
                10,
                allLivePalettes.toSet().size
            )
        }

        ConstitutionalTheoryCatalog.eras.forEach { module ->
            assertEquals("Module ${module.id} should have 4 lessons", 4, module.lessons.size)
            assertEquals(
                "Module ${module.id} lesson orderInEra must be sequential 1..4",
                listOf(1, 2, 3, 4),
                module.lessons.map { it.orderInEra }
            )
            val enrichments = module.lessons.mapNotNull { pack.enrichmentsByLessonId[it.id] }
            assertTrue("Module ${module.id} missing Causal Domino", enrichments.any { it.causalDomino != null })
            assertTrue("Module ${module.id} missing Forensic Lab", enrichments.any { it.forensicLab != null })
            assertTrue("Module ${module.id} missing Constraint Dilemma", enrichments.any { it.dilemma != null })
            assertTrue("Module ${module.id} missing Rashomon Briefing", enrichments.any { it.rashomon != null })

            module.lessons.forEach { lesson ->
                assertEquals("Constitutional Theory lesson ${lesson.id} must have 3 story cards", 3, lesson.storyCards.size)
                assertEquals("Constitutional Theory lesson ${lesson.id} must have 3 challenges", 3, lesson.challenges.size)
                assertTrue("Constitutional Theory lesson ${lesson.id} must have at least 1 mythBust", lesson.storyCards.any { it.mythBust != null })
                assertTrue(
                    "Constitutional Theory lesson ${lesson.id} must have >= 2 primarySourceQuotes",
                    lesson.storyCards.count { !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank() } >= 2
                )
                lesson.storyCards.forEach { card ->
                    assertTrue("Constitutional Theory card ${card.id} missing proScholarNote", !card.proScholarNote.isNullOrBlank())
                    assertTrue("Constitutional Theory card ${card.id} missing globalContextNote", card.globalContextNote.isNotBlank())
                }

                val enrichment = pack.enrichmentsByLessonId[lesson.id]!!
                assertTrue("Empty modernBridge.headline for ${lesson.id}", enrichment.modernBridge.headline.isNotBlank())
                assertTrue("Empty codexConceptTitle for ${lesson.id}", enrichment.codexConceptTitle.isNotBlank())
                val wordCount = enrichment.audioBriefingScript.trim().split(Regex("\\s+")).count { it.isNotBlank() }
                assertTrue("Constitutional Theory lesson ${lesson.id} audio script has $wordCount words (expected >= 150)", wordCount >= 150)
            }

            val thesis = pack.thesisByEraId[module.id]
            assertNotNull("Missing thesis defense for ${module.id}", thesis)
            thesis!!
            assertTrue(thesis.claims.size >= 4)
            assertTrue(thesis.evidenceOptions.size >= 4)
            assertTrue(thesis.rebuttalOptions.size >= 4)
            thesis.evidenceOptions.forEach { ev ->
                assertTrue("Invalid linkedLessonId ${ev.linkedLessonId}", ev.linkedLessonId in cthLessonIds)
            }
        }

        // Exact forensic substrings across all 4 Forensic Labs
        val forensicLabs = pack.enrichmentsByLessonId.values.mapNotNull { it.forensicLab }
        assertEquals(4, forensicLabs.size)
        forensicLabs.forEach { lab ->
            assertTrue(lab.phrases.size >= 3)
            lab.phrases.forEach { phrase ->
                assertTrue(
                    "Constitutional Theory forensic phrase '${phrase.phrase}' is not an exact substring of fullExcerpt in '${lab.id}'",
                    lab.fullExcerpt.contains(phrase.phrase, ignoreCase = false)
                )
            }
        }

        // 12 chronological time slices covering all 3 Constitutional Theory tracks
        assertEquals(12, pack.globalTimeSlices.size)
        pack.globalTimeSlices.zipWithNext().forEach { (a, b) ->
            assertTrue("Constitutional Theory slices not strictly chronological: ${a.yearNumeric} >= ${b.yearNumeric}", a.yearNumeric < b.yearNumeric)
        }
        pack.globalTimeSlices.forEach { slice ->
            ChronoRegionTrack.constitutionalTheoryTracks.forEach { track ->
                assertTrue("Constitutional Theory slice ${slice.id} missing track ${track.id}", !slice.trackEvents[track.id].isNullOrBlank())
            }
        }

        // All 19 doctrinal milestones & 16 lesson regions map to exactly one Constitutional Theory track with zero orphans
        assertEquals(19, ConstitutionalTheoryCatalog.timelineMilestones.size)
        val allCthRegions = ChronoRegionTrack.constitutionalTheoryTracks.flatMap { it.regions }.toSet()
        ConstitutionalTheoryCatalog.timelineMilestones.forEach { m ->
            assertTrue("Constitutional Theory milestone ${m.id} region ${m.region} unmapped", m.region in allCthRegions)
            assertEquals(1, ChronoRegionTrack.constitutionalTheoryTracks.count { m.region in it.regions })
        }
        ConstitutionalTheoryCatalog.allLessons.forEach { l ->
            assertTrue("Constitutional Theory lesson ${l.id} region ${l.region} unmapped", l.region in allCthRegions)
        }
        val assignedCthMilestones = assignMilestonesToNearestSlices(
            ConstitutionalTheoryCatalog.timelineMilestones,
            pack.globalTimeSlices
        ).values.flatten()
        assertEquals(19, assignedCthMilestones.size)
        assertEquals(19, assignedCthMilestones.map { it.id }.toSet().size)

        // Constitutional Theory glossary terms from Modules I–IV are discoverable inline
        val cthMod1Matches = HistoricalGlossary.findMatches(
            "Rule by Law, Thick Rule of Law, Inner Morality of Law, Fiduciary Trust, Counter-Majoritarian Difficulty, and Precommitment shape restraint.",
            maxMatches = 6
        )
        assertTrue("Expected Module I Constitutional Theory glossary terms to match inline", cthMod1Matches.size >= 6)

        val cthMod2Matches = HistoricalGlossary.findMatches(
            "Originalism, Living Tree Doctrine, Rights as Trumps, Least Restrictive Means, Rule of Recognition, and Radbruch Formula anchor adjudication.",
            maxMatches = 6
        )
        assertTrue("Expected Module II Constitutional Theory glossary terms to match inline", cthMod2Matches.size >= 6)

        val cthMod3Matches = HistoricalGlossary.findMatches(
            "State of Exception, Supermajoritarian Escalator, Harm Principle, Imminent Lawless Action, Audi Alteram Partem, and Veil of Ignorance test liberty.",
            maxMatches = 6
        )
        assertTrue("Expected Module III Constitutional Theory glossary terms to match inline", cthMod3Matches.size >= 6)

        val cthMod4Matches = HistoricalGlossary.findMatches(
            "Transformative Constitutionalism, Horizontal Rights, Legal Transplant, Digital Constitutionalism, Algorithmic Due Process, and Constitutional Patriotism define modern law.",
            maxMatches = 6
        )
        assertTrue("Expected Module IV Constitutional Theory glossary terms to match inline", cthMod4Matches.size >= 6)
    }

    private fun loadGovernanceGlobalPack() = ContentPackLoader.parseFromJsonString(
        ApplicationProvider.getApplicationContext<Context>()
            .assets
            .open(ContentPackLoader.GOVERNANCE_GLOBAL_PACK_ASSET)
            .bufferedReader()
            .use { it.readText() }
    )

    @Test
    fun `Governance and Global Institutions catalog and pack have 4 modules 16 lessons zero ID collisions and complete Pro Labs`() {
        val pack = loadGovernanceGlobalPack()
        val govLessonIds = GovernanceGlobalCatalog.allLessons.map { it.id }.toSet()
        val govEraIds = GovernanceGlobalCatalog.eras.map { it.id }.toSet()
        val govMilestoneIds = GovernanceGlobalCatalog.timelineMilestones.map { it.id }.toSet()

        val otherLessonIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianPolityCatalog.allLessons.map { it.id }.toSet() +
            ComparativePolityCatalog.allLessons.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.allLessons.map { it.id }.toSet()
        val otherEraIds = WorldHistoryCatalog.eras.map { it.id }.toSet() +
            IndianHistoryCatalog.eras.map { it.id }.toSet() +
            IndianPolityCatalog.eras.map { it.id }.toSet() +
            ComparativePolityCatalog.eras.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.eras.map { it.id }.toSet()
        val otherMilestoneIds = WorldHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianPolityCatalog.timelineMilestones.map { it.id }.toSet() +
            ComparativePolityCatalog.timelineMilestones.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.timelineMilestones.map { it.id }.toSet()

        assertTrue("Governance lesson IDs must not collide with other courses", govLessonIds.intersect(otherLessonIds).isEmpty())
        assertTrue("Governance era IDs must not collide with other courses", govEraIds.intersect(otherEraIds).isEmpty())
        assertTrue("Governance milestone IDs must not collide with other courses", govMilestoneIds.intersect(otherMilestoneIds).isEmpty())

        assertEquals(4, GovernanceGlobalCatalog.eras.size)
        assertEquals(listOf("gov_mod1", "gov_mod2", "gov_mod3", "gov_mod4"), GovernanceGlobalCatalog.eras.map { it.id })
        assertEquals(16, GovernanceGlobalCatalog.allLessons.size)
        assertEquals(48, GovernanceGlobalCatalog.allLessons.sumOf { it.storyCards.size })
        assertEquals(
            "All 48 Governance StoryCards must have proScholarNote",
            48,
            GovernanceGlobalCatalog.allLessons.flatMap { it.storyCards }.count { !it.proScholarNote.isNullOrBlank() }
        )
        assertEquals(
            "All 16 Governance lessons must have exactly 1 mythBust",
            16,
            GovernanceGlobalCatalog.allLessons.flatMap { it.storyCards }.count { it.mythBust != null }
        )
        assertTrue(
            "Governance course must have >= 32 primarySourceQuotes",
            GovernanceGlobalCatalog.allLessons.flatMap { it.storyCards }.count {
                !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank()
            } >= 32
        )
        assertEquals(govLessonIds, pack.enrichmentsByLessonId.keys)

        // All 4 Governance modules resolve cleanly to distinct, non-fallback palettes in Theme.kt
        val modulePalettes = listOf("gov_mod1", "gov_mod2", "gov_mod3", "gov_mod4").map { eraAccentFor(it) }
        val defaultPaletteLabel = eraAccentFor("unknown_fallback_era").paletteLabel
        modulePalettes.forEach { palette ->
            assertTrue("Expected dedicated palette rather than default fallback", palette.paletteLabel != defaultPaletteLabel)
        }
        assertEquals(4, modulePalettes.map { it.paletteLabel }.toSet().size)

        val govSubtopic = CourseRegistry.subtopicById(CourseRegistry.COURSE_GOVERNANCE_GLOBAL)
        assertNotNull("Expected governance_global_order in CourseRegistry", govSubtopic)
        assertTrue(govSubtopic!!.isAvailable)
        assertEquals(4, govSubtopic.eraCount)
        assertEquals(16, govSubtopic.lessonCount)

        val allLoaded = ContentPackLoader.loadAllLivePacks(ApplicationProvider.getApplicationContext())
        assertEquals(10, allLoaded.size)
        assertEquals(16, allLoaded[CourseRegistry.COURSE_GOVERNANCE_GLOBAL]?.enrichmentsByLessonId?.size)

        GovernanceGlobalCatalog.eras.forEach { module ->
            assertEquals("Module ${module.id} should have 4 lessons", 4, module.lessons.size)
            assertEquals(
                "Module ${module.id} lesson orderInEra must be sequential 1..4",
                listOf(1, 2, 3, 4),
                module.lessons.map { it.orderInEra }
            )
            val enrichments = module.lessons.mapNotNull { pack.enrichmentsByLessonId[it.id] }
            assertTrue("Module ${module.id} missing Causal Domino", enrichments.any { it.causalDomino != null })
            assertTrue("Module ${module.id} missing Forensic Lab", enrichments.any { it.forensicLab != null })
            assertTrue("Module ${module.id} missing Constraint Dilemma", enrichments.any { it.dilemma != null })
            assertTrue("Module ${module.id} missing Rashomon Briefing", enrichments.any { it.rashomon != null })

            module.lessons.forEach { lesson ->
                assertEquals("Governance lesson ${lesson.id} must have 3 story cards", 3, lesson.storyCards.size)
                assertEquals("Governance lesson ${lesson.id} must have 3 challenges", 3, lesson.challenges.size)
                assertEquals("Governance lesson ${lesson.id} must have exactly 1 mythBust", 1, lesson.storyCards.count { it.mythBust != null })
                assertTrue(
                    "Governance lesson ${lesson.id} must have >= 2 primarySourceQuotes",
                    lesson.storyCards.count { !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank() } >= 2
                )
                lesson.storyCards.forEach { card ->
                    assertTrue("Governance card ${card.id} missing proScholarNote", !card.proScholarNote.isNullOrBlank())
                    assertTrue("Governance card ${card.id} missing globalContextNote", card.globalContextNote.isNotBlank())
                }

                val enrichment = pack.enrichmentsByLessonId[lesson.id]!!
                assertTrue("Empty modernBridge.headline for ${lesson.id}", enrichment.modernBridge.headline.isNotBlank())
                assertTrue("Empty codexConceptTitle for ${lesson.id}", enrichment.codexConceptTitle.isNotBlank())
                val wordCount = enrichment.audioBriefingScript.trim().split(Regex("\\s+")).count { it.isNotBlank() }
                assertTrue("Governance lesson ${lesson.id} audio script has $wordCount words (expected >= 150)", wordCount >= 150)
            }

            val thesis = pack.thesisByEraId[module.id]
            assertNotNull("Missing thesis defense for ${module.id}", thesis)
            thesis!!
            assertTrue(thesis.claims.size >= 4)
            assertTrue(thesis.evidenceOptions.size >= 4)
            assertTrue(thesis.rebuttalOptions.size >= 4)
            thesis.evidenceOptions.forEach { ev ->
                assertTrue("Invalid linkedLessonId ${ev.linkedLessonId}", ev.linkedLessonId in govLessonIds)
            }
        }
        assertEquals(4, pack.thesisByEraId.size)

        // Exact forensic substrings across all 4 Module I–IV Forensic Labs
        val forensicLabs = pack.enrichmentsByLessonId.values.mapNotNull { it.forensicLab }
        assertEquals(4, forensicLabs.size)
        forensicLabs.forEach { lab ->
            assertTrue(lab.phrases.size >= 3)
            lab.phrases.forEach { phrase ->
                assertTrue(
                    "Governance forensic phrase '${phrase.phrase}' is not an exact substring of fullExcerpt in '${lab.id}'",
                    lab.fullExcerpt.contains(phrase.phrase, ignoreCase = false)
                )
            }
        }

        // 12 strictly chronological time slices covering all 3 Governance tracks
        assertEquals(12, pack.globalTimeSlices.size)
        pack.globalTimeSlices.zipWithNext().forEach { (a, b) ->
            assertTrue("Governance slices not strictly chronological: ${a.yearNumeric} >= ${b.yearNumeric}", a.yearNumeric < b.yearNumeric)
        }
        pack.globalTimeSlices.forEach { slice ->
            ChronoRegionTrack.governanceGlobalTracks.forEach { track ->
                assertTrue("Governance slice ${slice.id} missing track ${track.id}", !slice.trackEvents[track.id].isNullOrBlank())
            }
        }

        // All 19 governance milestones & 16 lesson regions map to exactly one Governance track with zero orphans
        assertEquals(19, GovernanceGlobalCatalog.timelineMilestones.size)
        val allGovRegions = ChronoRegionTrack.governanceGlobalTracks.flatMap { it.regions }.toSet()
        GovernanceGlobalCatalog.timelineMilestones.forEach { m ->
            assertTrue("Governance milestone ${m.id} region ${m.region} unmapped", m.region in allGovRegions)
            assertEquals(1, ChronoRegionTrack.governanceGlobalTracks.count { m.region in it.regions })
        }
        GovernanceGlobalCatalog.allLessons.forEach { l ->
            assertTrue("Governance lesson ${l.id} region ${l.region} unmapped", l.region in allGovRegions)
        }
        val assignedGovMilestones = assignMilestonesToNearestSlices(
            GovernanceGlobalCatalog.timelineMilestones,
            pack.globalTimeSlices
        ).values.flatten()
        assertEquals(19, assignedGovMilestones.size)
        assertEquals(19, assignedGovMilestones.map { it.id }.toSet().size)

        // Governance glossary terms from Modules I–IV are discoverable inline
        val govMod1Matches = HistoricalGlossary.findMatches(
            "Street-Level Bureaucrat, Flailing State, Cobra Effect, Randomized Controlled Trial (RCT), Regulatory Capture, and Digital Public Infrastructure (DPI) transform delivery.",
            maxMatches = 6
        )
        assertTrue("Expected Module I Governance glossary terms to match inline", govMod1Matches.size >= 6)

        val govMod2Matches = HistoricalGlossary.findMatches(
            "Capital Expenditure, Fiscal Deficit, Consolidated Fund, Rent-Seeking, Jan Sunwai, and Fourth Estate strengthen public accountability.",
            maxMatches = 6
        )
        assertTrue("Expected Module II Governance glossary terms to match inline", govMod2Matches.size >= 6)

        val govMod3Matches = HistoricalGlossary.findMatches(
            "Westphalian Sovereignty, Responsibility to Protect (R2P), Chapter VII, Jus Cogens, Pacta Sunt Servanda, and Supranationalism frame global law.",
            maxMatches = 6
        )
        assertTrue("Expected Module III Governance glossary terms to match inline", govMod3Matches.size >= 6)

        val govMod4Matches = HistoricalGlossary.findMatches(
            "Special Drawing Rights (SDRs), Most-Favoured-Nation (MFN), Polycentric Governance, Nationally Determined Contributions (NDCs), Outer Space Treaty, and Sovereign Compute define global commons.",
            maxMatches = 6
        )
        assertTrue("Expected Module IV Governance glossary terms to match inline", govMod4Matches.size >= 6)
    }

    private fun loadLogicEpistemologyPack() = ContentPackLoader.parseFromJsonString(
        ApplicationProvider.getApplicationContext<Context>()
            .assets
            .open(ContentPackLoader.LOGIC_EPISTEMOLOGY_PACK_ASSET)
            .bufferedReader()
            .use { it.readText() }
    )

    @Test
    fun `Logic Reason and Epistemology catalog and pack have 4 modules 16 lessons zero ID collisions and complete Pro Labs`() {
        val pack = loadLogicEpistemologyPack()
        val philLessonIds = LogicEpistemologyCatalog.allLessons.map { it.id }.toSet()
        val philEraIds = LogicEpistemologyCatalog.eras.map { it.id }.toSet()
        val philMilestoneIds = LogicEpistemologyCatalog.timelineMilestones.map { it.id }.toSet()

        val otherLessonIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianPolityCatalog.allLessons.map { it.id }.toSet() +
            ComparativePolityCatalog.allLessons.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.allLessons.map { it.id }.toSet() +
            GovernanceGlobalCatalog.allLessons.map { it.id }.toSet()
        val otherEraIds = WorldHistoryCatalog.eras.map { it.id }.toSet() +
            IndianHistoryCatalog.eras.map { it.id }.toSet() +
            IndianPolityCatalog.eras.map { it.id }.toSet() +
            ComparativePolityCatalog.eras.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.eras.map { it.id }.toSet() +
            GovernanceGlobalCatalog.eras.map { it.id }.toSet()
        val otherMilestoneIds = WorldHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianPolityCatalog.timelineMilestones.map { it.id }.toSet() +
            ComparativePolityCatalog.timelineMilestones.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.timelineMilestones.map { it.id }.toSet() +
            GovernanceGlobalCatalog.timelineMilestones.map { it.id }.toSet()

        assertTrue("Logic & Epistemology lesson IDs must not collide with other courses", philLessonIds.intersect(otherLessonIds).isEmpty())
        assertTrue("Logic & Epistemology era IDs must not collide with other courses", philEraIds.intersect(otherEraIds).isEmpty())
        assertTrue("Logic & Epistemology milestone IDs must not collide with other courses", philMilestoneIds.intersect(otherMilestoneIds).isEmpty())

        // Philosophy MainTopic is LIVE with all 4 subtopics active
        val philosophyTopic = CourseRegistry.mainTopics.first { it.id == "philosophy" }
        assertTrue("Expected Philosophy MainTopic to be available", philosophyTopic.isAvailable)
        assertEquals("Philosophy", philosophyTopic.title)
        assertEquals(4, philosophyTopic.subtopics.size)
        assertEquals(4, philosophyTopic.subtopics.count { it.isAvailable })
        assertEquals(0, philosophyTopic.subtopics.count { !it.isAvailable })

        val philSubtopic = CourseRegistry.subtopicById(CourseRegistry.COURSE_LOGIC_EPISTEMOLOGY)
        assertNotNull("Expected logic_epistemology in CourseRegistry", philSubtopic)
        assertTrue(philSubtopic!!.isAvailable)
        assertEquals(4, philSubtopic.eraCount)
        assertEquals(16, philSubtopic.lessonCount)

        // All 10 live packs load cleanly
        val allLoaded = ContentPackLoader.loadAllLivePacks(ApplicationProvider.getApplicationContext())
        assertEquals(10, allLoaded.size)
        assertEquals(16, allLoaded[CourseRegistry.COURSE_LOGIC_EPISTEMOLOGY]?.enrichmentsByLessonId?.size)

        // Full 4 Modules · 16 Lessons · 48 StoryCards · 48 proScholarNotes · 16 mythBusts · >= 32 primarySourceQuotes
        assertEquals(4, LogicEpistemologyCatalog.eras.size)
        assertEquals(listOf("phil_le_mod1", "phil_le_mod2", "phil_le_mod3", "phil_le_mod4"), LogicEpistemologyCatalog.eras.map { it.id })
        assertEquals(listOf(1, 2, 3, 4), LogicEpistemologyCatalog.eras.map { it.orderIndex })
        assertEquals(16, LogicEpistemologyCatalog.allLessons.size)
        assertEquals(48, LogicEpistemologyCatalog.allLessons.sumOf { it.storyCards.size })
        assertEquals(
            "All 48 Logic & Epistemology StoryCards must have proScholarNote",
            48,
            LogicEpistemologyCatalog.allLessons.flatMap { it.storyCards }.count { !it.proScholarNote.isNullOrBlank() }
        )
        assertEquals(
            "All 16 Logic & Epistemology lessons must have exactly 1 mythBust",
            16,
            LogicEpistemologyCatalog.allLessons.flatMap { it.storyCards }.count { it.mythBust != null }
        )
        assertTrue(
            "Logic & Epistemology course must have >= 32 primarySourceQuotes",
            LogicEpistemologyCatalog.allLessons.flatMap { it.storyCards }.count {
                !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank()
            } >= 32
        )
        assertEquals(philLessonIds, pack.enrichmentsByLessonId.keys)

        // Dedicated distinct non-fallback palettes in Theme.kt for all 4 modules
        val modulePalettes = listOf("phil_le_mod1", "phil_le_mod2", "phil_le_mod3", "phil_le_mod4").map { eraAccentFor(it) }
        val defaultPaletteLabel = eraAccentFor("unknown_fallback_era").paletteLabel
        modulePalettes.forEach { palette ->
            assertTrue("Expected dedicated palette rather than default fallback", palette.paletteLabel != defaultPaletteLabel)
        }
        assertEquals(4, modulePalettes.map { it.paletteLabel }.toSet().size)

        LogicEpistemologyCatalog.eras.forEach { module ->
            assertEquals("Module ${module.id} should have 4 lessons", 4, module.lessons.size)
            assertEquals(
                "Module ${module.id} lesson orderInEra must be sequential 1..4",
                listOf(1, 2, 3, 4),
                module.lessons.map { it.orderInEra }
            )
            val enrichments = module.lessons.mapNotNull { pack.enrichmentsByLessonId[it.id] }
            assertTrue("Module ${module.id} missing Causal Domino", enrichments.any { it.causalDomino != null })
            assertTrue("Module ${module.id} missing Forensic Lab", enrichments.any { it.forensicLab != null })
            assertTrue("Module ${module.id} missing Constraint Dilemma", enrichments.any { it.dilemma != null })
            assertTrue("Module ${module.id} missing Rashomon Briefing", enrichments.any { it.rashomon != null })

            module.lessons.forEach { lesson ->
                assertEquals("Philosophy lesson ${lesson.id} must have 3 story cards", 3, lesson.storyCards.size)
                assertEquals("Philosophy lesson ${lesson.id} must have 3 challenges", 3, lesson.challenges.size)
                assertEquals("Philosophy lesson ${lesson.id} must have exactly 1 mythBust", 1, lesson.storyCards.count { it.mythBust != null })
                assertTrue(
                    "Philosophy lesson ${lesson.id} must have >= 2 primarySourceQuotes",
                    lesson.storyCards.count { !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank() } >= 2
                )
                lesson.storyCards.forEach { card ->
                    assertTrue("Philosophy card ${card.id} missing proScholarNote", !card.proScholarNote.isNullOrBlank())
                    assertTrue("Philosophy card ${card.id} missing globalContextNote", card.globalContextNote.isNotBlank())
                }

                val enrichment = pack.enrichmentsByLessonId[lesson.id]!!
                assertTrue("Empty modernBridge.headline for ${lesson.id}", enrichment.modernBridge.headline.isNotBlank())
                assertTrue("Empty codexConceptTitle for ${lesson.id}", enrichment.codexConceptTitle.isNotBlank())
                val wordCount = enrichment.audioBriefingScript.trim().split(Regex("\\s+")).count { it.isNotBlank() }
                assertTrue("Philosophy lesson ${lesson.id} audio script has $wordCount words (expected >= 150)", wordCount >= 150)
            }

            val thesis = pack.thesisByEraId[module.id]
            assertNotNull("Missing thesis defense for ${module.id}", thesis)
            thesis!!
            assertTrue(thesis.claims.size >= 4)
            assertTrue(thesis.evidenceOptions.size >= 4)
            assertTrue(thesis.rebuttalOptions.size >= 4)
            thesis.evidenceOptions.forEach { ev ->
                assertTrue("Invalid linkedLessonId ${ev.linkedLessonId}", ev.linkedLessonId in philLessonIds)
            }
        }
        assertEquals(4, pack.thesisByEraId.size)

        // Balanced 4/4/4/4 Pro Labs across the full 16-lesson course & exact case-sensitive forensic substrings
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.causalDomino != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.forensicLab != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.rashomon != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.dilemma != null })

        val forensicLabs = pack.enrichmentsByLessonId.values.mapNotNull { it.forensicLab }
        assertEquals(4, forensicLabs.size)
        forensicLabs.forEach { lab ->
            assertTrue(lab.phrases.size >= 3)
            lab.phrases.forEach { phrase ->
                assertTrue(
                    "Philosophy forensic phrase '${phrase.phrase}' is not an exact substring of fullExcerpt in '${lab.id}'",
                    lab.fullExcerpt.contains(phrase.phrase, ignoreCase = false)
                )
            }
        }

        // 12 strictly chronological time slices covering all 3 Logic & Epistemology tracks
        assertEquals(12, pack.globalTimeSlices.size)
        pack.globalTimeSlices.zipWithNext().forEach { (a, b) ->
            assertTrue("Philosophy slices not strictly chronological: ${a.yearNumeric} >= ${b.yearNumeric}", a.yearNumeric < b.yearNumeric)
        }
        pack.globalTimeSlices.forEach { slice ->
            ChronoRegionTrack.logicEpistemologyTracks.forEach { track ->
                assertTrue("Philosophy slice ${slice.id} missing track ${track.id}", !slice.trackEvents[track.id].isNullOrBlank())
            }
        }

        // All 19 milestones & 16 lesson regions map to exactly one Logic & Epistemology track with zero orphans
        assertEquals(19, LogicEpistemologyCatalog.timelineMilestones.size)
        val allPhilRegions = ChronoRegionTrack.logicEpistemologyTracks.flatMap { it.regions }.toSet()
        LogicEpistemologyCatalog.timelineMilestones.forEach { m ->
            assertTrue("Philosophy milestone ${m.id} region ${m.region} unmapped", m.region in allPhilRegions)
            assertEquals(1, ChronoRegionTrack.logicEpistemologyTracks.count { m.region in it.regions })
        }
        LogicEpistemologyCatalog.allLessons.forEach { l ->
            assertTrue("Philosophy lesson ${l.id} region ${l.region} unmapped", l.region in allPhilRegions)
        }
        val assignedPhilMilestones = assignMilestonesToNearestSlices(
            LogicEpistemologyCatalog.timelineMilestones,
            pack.globalTimeSlices
        ).values.flatten()
        assertEquals(19, assignedPhilMilestones.size)
        assertEquals(19, assignedPhilMilestones.map { it.id }.toSet().size)

        // Philosophy glossary terms from Modules I–IV are discoverable inline
        val philMod1Matches = HistoricalGlossary.findMatches(
            "Validity, Soundness, Modus Ponens, Problem of Induction, Motte-and-Bailey, and Steel-Manning sharpen reasoning.",
            maxMatches = 6
        )
        assertTrue("Expected Module I Logic glossary terms to match inline", philMod1Matches.size >= 6)

        val philMod2Matches = HistoricalGlossary.findMatches(
            "Justified True Belief (JTB), Gettier Problem, Pyrrhonism, Cogito Ergo Sum, Agrippa's Trilemma, and Reliabilism frame epistemology.",
            maxMatches = 6
        )
        assertTrue("Expected Module II Epistemology glossary terms to match inline", philMod2Matches.size >= 6)

        val philMod3Matches = HistoricalGlossary.findMatches(
            "Demarcation Problem, Falsifiability, Duhem-Quine Thesis, Paradigm Shift, Pramāṇa, and Bayesian Credence anchor inquiry.",
            maxMatches = 6
        )
        assertTrue("Expected Module III Philosophy of Science & Indian Pramāṇa glossary terms to match inline", philMod3Matches.size >= 6)

        val philMod4Matches = HistoricalGlossary.findMatches(
            "Sense vs. Reference, Language Game, Testimonial Injustice, Hermeneutical Injustice, Symbol Grounding Problem, and Virtue Epistemology guide modern thought.",
            maxMatches = 6
        )
        assertTrue("Expected Module IV Language, Social & AI Epistemology glossary terms to match inline", philMod4Matches.size >= 6)
    }

    private fun loadEthicsMoralPack() = ContentPackLoader.parseFromJsonString(
        ApplicationProvider.getApplicationContext<Context>()
            .assets
            .open(ContentPackLoader.ETHICS_MORAL_PACK_ASSET)
            .bufferedReader()
            .use { it.readText() }
    )

    @Test
    fun `Ethics and Moral Philosophy catalog and pack have 4 modules 16 lessons zero ID collisions and complete Pro Labs`() {
        val pack = loadEthicsMoralPack()
        val ethLessonIds = EthicsMoralCatalog.allLessons.map { it.id }.toSet()
        val ethEraIds = EthicsMoralCatalog.eras.map { it.id }.toSet()
        val ethMilestoneIds = EthicsMoralCatalog.timelineMilestones.map { it.id }.toSet()

        val otherLessonIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianPolityCatalog.allLessons.map { it.id }.toSet() +
            ComparativePolityCatalog.allLessons.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.allLessons.map { it.id }.toSet() +
            GovernanceGlobalCatalog.allLessons.map { it.id }.toSet() +
            LogicEpistemologyCatalog.allLessons.map { it.id }.toSet()
        val otherEraIds = WorldHistoryCatalog.eras.map { it.id }.toSet() +
            IndianHistoryCatalog.eras.map { it.id }.toSet() +
            IndianPolityCatalog.eras.map { it.id }.toSet() +
            ComparativePolityCatalog.eras.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.eras.map { it.id }.toSet() +
            GovernanceGlobalCatalog.eras.map { it.id }.toSet() +
            LogicEpistemologyCatalog.eras.map { it.id }.toSet()
        val otherMilestoneIds = WorldHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianPolityCatalog.timelineMilestones.map { it.id }.toSet() +
            ComparativePolityCatalog.timelineMilestones.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.timelineMilestones.map { it.id }.toSet() +
            GovernanceGlobalCatalog.timelineMilestones.map { it.id }.toSet() +
            LogicEpistemologyCatalog.timelineMilestones.map { it.id }.toSet()

        assertTrue("Ethics lesson IDs must not collide with other courses", ethLessonIds.intersect(otherLessonIds).isEmpty())
        assertTrue("Ethics era IDs must not collide with other courses", ethEraIds.intersect(otherEraIds).isEmpty())
        assertTrue("Ethics milestone IDs must not collide with other courses", ethMilestoneIds.intersect(otherMilestoneIds).isEmpty())

        // CourseRegistry exposes Ethics & Moral Philosophy live under Philosophy with dynamic 4 modules / 16 lessons
        val ethSubtopic = CourseRegistry.subtopicById(CourseRegistry.COURSE_ETHICS_MORAL)
        assertNotNull("Expected ethics_moral_philosophy in CourseRegistry", ethSubtopic)
        assertTrue(ethSubtopic!!.isAvailable)
        assertEquals(4, ethSubtopic.eraCount)
        assertEquals(16, ethSubtopic.lessonCount)

        // All 10 live packs load cleanly
        val allLoaded = ContentPackLoader.loadAllLivePacks(ApplicationProvider.getApplicationContext())
        assertEquals(10, allLoaded.size)
        assertEquals(16, allLoaded[CourseRegistry.COURSE_ETHICS_MORAL]?.enrichmentsByLessonId?.size)

        // Full 4 Modules · 16 Lessons · 48 StoryCards · 48 proScholarNotes · 16 mythBusts · >= 32 primarySourceQuotes
        assertEquals(4, EthicsMoralCatalog.eras.size)
        assertEquals(listOf("phil_eth_mod1", "phil_eth_mod2", "phil_eth_mod3", "phil_eth_mod4"), EthicsMoralCatalog.eras.map { it.id })
        assertEquals(listOf(1, 2, 3, 4), EthicsMoralCatalog.eras.map { it.orderIndex })
        assertEquals(16, EthicsMoralCatalog.allLessons.size)
        assertEquals(48, EthicsMoralCatalog.allLessons.sumOf { it.storyCards.size })
        assertEquals(
            "All 48 Ethics StoryCards must have proScholarNote",
            48,
            EthicsMoralCatalog.allLessons.flatMap { it.storyCards }.count { !it.proScholarNote.isNullOrBlank() }
        )
        assertEquals(
            "All 16 Ethics lessons must have exactly 1 mythBust",
            16,
            EthicsMoralCatalog.allLessons.flatMap { it.storyCards }.count { it.mythBust != null }
        )
        assertTrue(
            "Ethics course must have >= 32 primarySourceQuotes",
            EthicsMoralCatalog.allLessons.flatMap { it.storyCards }.count {
                !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank()
            } >= 32
        )
        assertEquals(ethLessonIds, pack.enrichmentsByLessonId.keys)

        // Dedicated distinct non-fallback palettes in Theme.kt for all 4 modules (phil_eth_mod1–phil_eth_mod4)
        val modulePalettes = listOf("phil_eth_mod1", "phil_eth_mod2", "phil_eth_mod3", "phil_eth_mod4").map { eraAccentFor(it) }
        val defaultPaletteLabel = eraAccentFor("unknown_fallback_era").paletteLabel
        modulePalettes.forEach { palette ->
            assertTrue("Expected dedicated palette rather than default fallback", palette.paletteLabel != defaultPaletteLabel)
        }
        assertEquals(4, modulePalettes.map { it.paletteLabel }.toSet().size)

        EthicsMoralCatalog.eras.forEach { module ->
            assertEquals("Module ${module.id} should have 4 lessons", 4, module.lessons.size)
            assertEquals(
                "Module ${module.id} lesson orderInEra must be sequential 1..4",
                listOf(1, 2, 3, 4),
                module.lessons.map { it.orderInEra }
            )
            val enrichments = module.lessons.mapNotNull { pack.enrichmentsByLessonId[it.id] }
            assertTrue("Module ${module.id} missing Causal Domino", enrichments.any { it.causalDomino != null })
            assertTrue("Module ${module.id} missing Forensic Lab", enrichments.any { it.forensicLab != null })
            assertTrue("Module ${module.id} missing Constraint Dilemma", enrichments.any { it.dilemma != null })
            assertTrue("Module ${module.id} missing Rashomon Briefing", enrichments.any { it.rashomon != null })

            module.lessons.forEach { lesson ->
                assertEquals("Ethics lesson ${lesson.id} must have 3 story cards", 3, lesson.storyCards.size)
                assertEquals("Ethics lesson ${lesson.id} must have 3 challenges", 3, lesson.challenges.size)
                assertEquals("Ethics lesson ${lesson.id} must have exactly 1 mythBust", 1, lesson.storyCards.count { it.mythBust != null })
                assertTrue(
                    "Ethics lesson ${lesson.id} must have >= 2 primarySourceQuotes",
                    lesson.storyCards.count { !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank() } >= 2
                )
                lesson.storyCards.forEach { card ->
                    assertTrue("Ethics card ${card.id} missing proScholarNote", !card.proScholarNote.isNullOrBlank())
                    assertTrue("Ethics card ${card.id} missing globalContextNote", card.globalContextNote.isNotBlank())
                }

                val enrichment = pack.enrichmentsByLessonId[lesson.id]!!
                assertTrue("Empty modernBridge.headline for ${lesson.id}", enrichment.modernBridge.headline.isNotBlank())
                assertTrue("Empty codexConceptTitle for ${lesson.id}", enrichment.codexConceptTitle.isNotBlank())
                val wordCount = enrichment.audioBriefingScript.trim().split(Regex("\\s+")).count { it.isNotBlank() }
                assertTrue("Ethics lesson ${lesson.id} audio script has $wordCount words (expected >= 150)", wordCount >= 150)
            }

            val thesis = pack.thesisByEraId[module.id]
            assertNotNull("Missing thesis defense for ${module.id}", thesis)
            thesis!!
            assertTrue(thesis.claims.size >= 4)
            assertTrue(thesis.evidenceOptions.size >= 4)
            assertTrue(thesis.rebuttalOptions.size >= 4)
            thesis.evidenceOptions.forEach { ev ->
                assertTrue("Invalid linkedLessonId ${ev.linkedLessonId}", ev.linkedLessonId in ethLessonIds)
            }
        }
        assertEquals(4, pack.thesisByEraId.size)

        // Balanced 4/4/4/4 Pro Labs across the full 16-lesson course & exact case-sensitive forensic substrings
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.causalDomino != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.forensicLab != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.rashomon != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.dilemma != null })

        val forensicLabs = pack.enrichmentsByLessonId.values.mapNotNull { it.forensicLab }
        assertEquals(4, forensicLabs.size)
        forensicLabs.forEach { lab ->
            assertTrue(lab.phrases.size >= 3)
            lab.phrases.forEach { phrase ->
                assertTrue(
                    "Ethics forensic phrase '${phrase.phrase}' is not an exact substring of fullExcerpt in '${lab.id}'",
                    lab.fullExcerpt.contains(phrase.phrase, ignoreCase = false)
                )
            }
        }

        // 12 strictly chronological time slices covering all 3 Ethics tracks
        assertEquals(12, pack.globalTimeSlices.size)
        pack.globalTimeSlices.zipWithNext().forEach { (a, b) ->
            assertTrue("Ethics slices not strictly chronological: ${a.yearNumeric} >= ${b.yearNumeric}", a.yearNumeric < b.yearNumeric)
        }
        pack.globalTimeSlices.forEach { slice ->
            ChronoRegionTrack.ethicsMoralTracks.forEach { track ->
                assertTrue("Ethics slice ${slice.id} missing track ${track.id}", !slice.trackEvents[track.id].isNullOrBlank())
            }
        }

        // All 19 milestones & 16 lesson regions map to exactly one Ethics track with zero orphans
        assertEquals(19, EthicsMoralCatalog.timelineMilestones.size)
        val allEthRegions = ChronoRegionTrack.ethicsMoralTracks.flatMap { it.regions }.toSet()
        EthicsMoralCatalog.timelineMilestones.forEach { m ->
            assertTrue("Ethics milestone ${m.id} region ${m.region} unmapped", m.region in allEthRegions)
            assertEquals(1, ChronoRegionTrack.ethicsMoralTracks.count { m.region in it.regions })
        }
        EthicsMoralCatalog.allLessons.forEach { l ->
            assertTrue("Ethics lesson ${l.id} region ${l.region} unmapped", l.region in allEthRegions)
        }
        val assignedEthMilestones = assignMilestonesToNearestSlices(
            EthicsMoralCatalog.timelineMilestones,
            pack.globalTimeSlices
        ).values.flatten()
        assertEquals(19, assignedEthMilestones.size)
        assertEquals(19, assignedEthMilestones.map { it.id }.toSet().size)

        // Ethics glossary terms from Modules I–IV are discoverable inline
        val ethMod1Matches = HistoricalGlossary.findMatches(
            "Eudaimonia, Phronēsis, Categorical Imperative, Prima Facie Duty, Experience Machine, and Ethics of Care anchor normative ethics.",
            maxMatches = 6
        )
        assertTrue("Expected Module I Ethics glossary terms to match inline", ethMod1Matches.size >= 6)

        val ethMod2Matches = HistoricalGlossary.findMatches(
            "Euthyphro Dilemma, Is–Ought Gap, Open Question Argument, Error Theory, Value Pluralism, and Moral Luck define metaethics and moral psychology.",
            maxMatches = 6
        )
        assertTrue("Expected Module II Ethics glossary terms to match inline", ethMod2Matches.size >= 6)

        val ethMod3Matches = HistoricalGlossary.findMatches(
            "Svadharma, Niṣkāma Karma, Lokasaṃgraha, Karuṇā, Ahiṃsā, and Ubuntu illuminate global moral traditions.",
            maxMatches = 6
        )
        assertTrue("Expected Module III Global Moral Traditions glossary terms to match inline", ethMod3Matches.size >= 6)

        val ethMod4Matches = HistoricalGlossary.findMatches(
            "Principlism, Informed Consent, Germline Editing, Non-Identity Problem, Responsibility Gap, and Moral Uncertainty frame frontier ethics.",
            maxMatches = 6
        )
        assertTrue("Expected Module IV Applied & Frontier Ethics glossary terms to match inline", ethMod4Matches.size >= 6)
    }

    @Test
    fun `Metaphysics and Mind catalog and pack have 4 modules 16 lessons zero ID collisions and complete Pro Labs`() {
        val pack = ContentPackLoader.parseFromJsonString(
            ApplicationProvider.getApplicationContext<Context>()
                .assets
                .open(ContentPackLoader.METAPHYSICS_MIND_PACK_ASSET)
                .bufferedReader()
                .use { it.readText() }
        )

        val mmLessonIds = MetaphysicsMindCatalog.allLessons.map { it.id }.toSet()
        val mmEraIds = MetaphysicsMindCatalog.eras.map { it.id }.toSet()
        val mmMilestoneIds = MetaphysicsMindCatalog.timelineMilestones.map { it.id }.toSet()

        val otherLessonIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianPolityCatalog.allLessons.map { it.id }.toSet() +
            ComparativePolityCatalog.allLessons.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.allLessons.map { it.id }.toSet() +
            GovernanceGlobalCatalog.allLessons.map { it.id }.toSet() +
            LogicEpistemologyCatalog.allLessons.map { it.id }.toSet() +
            EthicsMoralCatalog.allLessons.map { it.id }.toSet()

        val otherEraIds = WorldHistoryCatalog.eras.map { it.id }.toSet() +
            IndianHistoryCatalog.eras.map { it.id }.toSet() +
            IndianPolityCatalog.eras.map { it.id }.toSet() +
            ComparativePolityCatalog.eras.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.eras.map { it.id }.toSet() +
            GovernanceGlobalCatalog.eras.map { it.id }.toSet() +
            LogicEpistemologyCatalog.eras.map { it.id }.toSet() +
            EthicsMoralCatalog.eras.map { it.id }.toSet()

        val otherMilestoneIds = WorldHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianPolityCatalog.timelineMilestones.map { it.id }.toSet() +
            ComparativePolityCatalog.timelineMilestones.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.timelineMilestones.map { it.id }.toSet() +
            GovernanceGlobalCatalog.timelineMilestones.map { it.id }.toSet() +
            LogicEpistemologyCatalog.timelineMilestones.map { it.id }.toSet() +
            EthicsMoralCatalog.timelineMilestones.map { it.id }.toSet()

        assertTrue("Metaphysics & Mind lesson IDs must not collide with other courses", mmLessonIds.intersect(otherLessonIds).isEmpty())
        assertTrue("Metaphysics & Mind era IDs must not collide with other courses", mmEraIds.intersect(otherEraIds).isEmpty())
        assertTrue("Metaphysics & Mind milestone IDs must not collide with other courses", mmMilestoneIds.intersect(otherMilestoneIds).isEmpty())

        // CourseRegistry exposes Metaphysics, Mind & Reality live under Philosophy at full 4-module / 16-lesson scale
        val mmSubtopic = CourseRegistry.subtopicById(CourseRegistry.COURSE_METAPHYSICS_MIND)
        assertNotNull("Expected metaphysics_mind in CourseRegistry", mmSubtopic)
        assertTrue(mmSubtopic!!.isAvailable)
        assertEquals(4, mmSubtopic.eraCount)
        assertEquals(16, mmSubtopic.lessonCount)

        val allLoaded = ContentPackLoader.loadAllLivePacks(ApplicationProvider.getApplicationContext())
        assertEquals(10, allLoaded.size)
        assertEquals(16, allLoaded[CourseRegistry.COURSE_METAPHYSICS_MIND]?.enrichmentsByLessonId?.size)

        // Full course: 4 Modules · 16 Lessons · 48 StoryCards · 48 proScholarNotes · 16 mythBusts · >= 32 primarySourceQuotes
        assertEquals(4, MetaphysicsMindCatalog.eras.size)
        assertEquals(
            listOf("phil_mm_mod1", "phil_mm_mod2", "phil_mm_mod3", "phil_mm_mod4"),
            MetaphysicsMindCatalog.eras.map { it.id }
        )
        assertEquals(listOf(1, 2, 3, 4), MetaphysicsMindCatalog.eras.map { it.orderIndex })
        assertEquals(16, MetaphysicsMindCatalog.allLessons.size)
        assertEquals(48, MetaphysicsMindCatalog.allLessons.sumOf { it.storyCards.size })
        assertEquals(
            "All 48 Metaphysics & Mind StoryCards must have proScholarNote",
            48,
            MetaphysicsMindCatalog.allLessons.flatMap { it.storyCards }.count { !it.proScholarNote.isNullOrBlank() }
        )
        assertEquals(
            "All 48 Metaphysics & Mind StoryCards must have globalContextNote",
            48,
            MetaphysicsMindCatalog.allLessons.flatMap { it.storyCards }.count { !it.globalContextNote.isNullOrBlank() }
        )
        assertEquals(
            "All 16 Metaphysics & Mind lessons must have exactly 1 mythBust",
            16,
            MetaphysicsMindCatalog.allLessons.flatMap { it.storyCards }.count { it.mythBust != null }
        )
        assertTrue(
            "Metaphysics & Mind must have >= 32 primarySourceQuotes",
            MetaphysicsMindCatalog.allLessons.flatMap { it.storyCards }.count {
                !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank()
            } >= 32
        )
        assertEquals(mmLessonIds, pack.enrichmentsByLessonId.keys)

        // Distinct obsidian-dark Theme.kt shader palettes for all 4 Modules
        val p1 = eraAccentFor("phil_mm_mod1")
        val p2 = eraAccentFor("phil_mm_mod2")
        val p3 = eraAccentFor("phil_mm_mod3")
        val p4 = eraAccentFor("phil_mm_mod4")
        val defaultFallback = eraAccentFor("unknown_fallback_era")
        val paletteLabels = listOf(p1, p2, p3, p4).map { it.paletteLabel }
        paletteLabels.forEach { label ->
            assertTrue("Expected non-fallback palette label, got $label", label != defaultFallback.paletteLabel)
        }
        assertEquals("Expected 4 distinct palette labels across phil_mm_mod1..4", 4, paletteLabels.toSet().size)

        for (module in MetaphysicsMindCatalog.eras) {
            assertEquals("Expected 4 lessons in ${module.id}", 4, module.lessons.size)
            for (lesson in module.lessons) {
                assertEquals("Expected 3 StoryCards in ${lesson.id}", 3, lesson.storyCards.size)
                assertEquals("Expected 1 mythBust in ${lesson.id}", 1, lesson.storyCards.count { it.mythBust != null })
                assertTrue(
                    "Expected >= 2 primarySourceQuotes in ${lesson.id}",
                    lesson.storyCards.count { !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank() } >= 2
                )
                assertEquals("Expected 3 challenges in ${lesson.id}", 3, lesson.challenges.size)

                val enrichment = pack.enrichmentsByLessonId[lesson.id]
                assertNotNull("Missing enrichment for ${lesson.id}", enrichment)
                enrichment!!
                assertTrue("Empty modernBridge for ${lesson.id}", enrichment.modernBridge.headline.isNotBlank())
                assertTrue("Empty codexConceptTitle for ${lesson.id}", enrichment.codexConceptTitle.isNotBlank())
                assertTrue("Empty codexConceptSummary for ${lesson.id}", enrichment.codexConceptSummary.isNotBlank())
                val words = enrichment.audioBriefingScript.trim().split(Regex("\\s+")).size
                assertTrue("Metaphysics audio script for ${lesson.id} too short ($words words)", words >= 150)

                val widgetCount = listOfNotNull(
                    enrichment.causalDomino,
                    enrichment.forensicLab,
                    enrichment.rashomon,
                    enrichment.dilemma
                ).size
                assertEquals("Expected exactly 1 Pro Lab widget in ${lesson.id}", 1, widgetCount)
            }

            val thesis = pack.thesisByEraId[module.id]
            assertNotNull("Missing thesis defense for ${module.id}", thesis)
            thesis!!
            assertTrue(thesis.claims.size >= 4)
            assertTrue(thesis.evidenceOptions.size >= 4)
            assertTrue(thesis.rebuttalOptions.size >= 4)
            thesis.evidenceOptions.forEach { ev ->
                assertTrue("Invalid linkedLessonId ${ev.linkedLessonId}", ev.linkedLessonId in mmLessonIds)
            }
        }
        assertEquals(4, pack.thesisByEraId.size)

        // Balanced 4/4/4/4 Pro Labs & exact case-sensitive forensic substrings
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.causalDomino != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.forensicLab != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.rashomon != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.dilemma != null })

        val forensicLabs = pack.enrichmentsByLessonId.values.mapNotNull { it.forensicLab }
        assertEquals(4, forensicLabs.size)
        forensicLabs.forEach { lab ->
            assertTrue(lab.phrases.size >= 3)
            lab.phrases.forEach { phrase ->
                assertTrue(
                    "Metaphysics forensic phrase '${phrase.phrase}' is not an exact substring of fullExcerpt in '${lab.id}'",
                    lab.fullExcerpt.contains(phrase.phrase, ignoreCase = false)
                )
            }
        }

        // 12 strictly chronological time slices covering all 3 Metaphysics & Mind tracks
        assertEquals(12, pack.globalTimeSlices.size)
        pack.globalTimeSlices.zipWithNext().forEach { (a, b) ->
            assertTrue("Metaphysics slices not strictly chronological: ${a.yearNumeric} >= ${b.yearNumeric}", a.yearNumeric < b.yearNumeric)
        }
        pack.globalTimeSlices.forEach { slice ->
            ChronoRegionTrack.metaphysicsMindTracks.forEach { track ->
                assertTrue("Metaphysics slice ${slice.id} missing track ${track.id}", !slice.trackEvents[track.id].isNullOrBlank())
            }
        }

        // All 19 milestones & 16 lesson regions map to exactly one Metaphysics & Mind track with zero orphans
        assertEquals(19, MetaphysicsMindCatalog.timelineMilestones.size)
        val allMmRegions = ChronoRegionTrack.metaphysicsMindTracks.flatMap { it.regions }.toSet()
        MetaphysicsMindCatalog.timelineMilestones.forEach { m ->
            assertTrue("Metaphysics milestone ${m.id} region ${m.region} unmapped", m.region in allMmRegions)
            assertEquals(1, ChronoRegionTrack.metaphysicsMindTracks.count { m.region in it.regions })
        }
        MetaphysicsMindCatalog.allLessons.forEach { l ->
            assertTrue("Metaphysics lesson ${l.id} region ${l.region} unmapped", l.region in allMmRegions)
        }
        val assignedMmMilestones = assignMilestonesToNearestSlices(
            MetaphysicsMindCatalog.timelineMilestones,
            pack.globalTimeSlices
        ).values.flatten()
        assertEquals(19, assignedMmMilestones.size)
        assertEquals(19, assignedMmMilestones.map { it.id }.toSet().size)

        // Metaphysics & Mind glossary terms from Modules I-IV are discoverable inline
        val mmMod1Matches = HistoricalGlossary.findMatches(
            "Ontology, Hylomorphism, Ship of Theseus, Anattā, Modal Realism, and Principle of Sufficient Reason anchor metaphysics.",
            maxMatches = 6
        )
        assertTrue("Expected Module I Metaphysics glossary terms to match inline", mmMod1Matches.size >= 6)

        val mmMod2Matches = HistoricalGlossary.findMatches(
            "Substance Dualism, Interaction Problem, Floating Man, Functionalism, Chinese Room, and Extended Mind Thesis frame mind.",
            maxMatches = 6
        )
        assertTrue("Expected Module II Philosophy of Mind glossary terms to match inline", mmMod2Matches.size >= 6)

        val mmMod3Matches = HistoricalGlossary.findMatches(
            "Causal Determinism, Consequence Argument, Compatibilism, Frankfurt Cases, Readiness Potential, and Reactive Attitudes anchor free will.",
            maxMatches = 6
        )
        assertTrue("Expected Module III Free Will & Agency glossary terms to match inline", mmMod3Matches.size >= 6)

        val mmMod4Matches = HistoricalGlossary.findMatches(
            "Intentionality, Dasein, Thrownness, Amor Fati, Bad Faith, and The Absurd illuminate phenomenology and existentialism.",
            maxMatches = 6
        )
        assertTrue("Expected Module IV Phenomenology & Existentialism glossary terms to match inline", mmMod4Matches.size >= 6)
    }

    @Test
    fun `Global Philosophy catalog and pack have 4 modules 16 lessons zero ID collisions and complete Pro Labs`() {
        val pack = ContentPackLoader.parseFromJsonString(
            ApplicationProvider.getApplicationContext<Context>()
                .assets
                .open(ContentPackLoader.GLOBAL_PHILOSOPHY_PACK_ASSET)
                .bufferedReader()
                .use { it.readText() }
        )

        val gpLessonIds = GlobalPhilosophyCatalog.allLessons.map { it.id }.toSet()
        val gpEraIds = GlobalPhilosophyCatalog.eras.map { it.id }.toSet()
        val gpMilestoneIds = GlobalPhilosophyCatalog.timelineMilestones.map { it.id }.toSet()

        val otherLessonIds = WorldHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianHistoryCatalog.allLessons.map { it.id }.toSet() +
            IndianPolityCatalog.allLessons.map { it.id }.toSet() +
            ComparativePolityCatalog.allLessons.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.allLessons.map { it.id }.toSet() +
            GovernanceGlobalCatalog.allLessons.map { it.id }.toSet() +
            LogicEpistemologyCatalog.allLessons.map { it.id }.toSet() +
            EthicsMoralCatalog.allLessons.map { it.id }.toSet() +
            MetaphysicsMindCatalog.allLessons.map { it.id }.toSet()

        val otherEraIds = WorldHistoryCatalog.eras.map { it.id }.toSet() +
            IndianHistoryCatalog.eras.map { it.id }.toSet() +
            IndianPolityCatalog.eras.map { it.id }.toSet() +
            ComparativePolityCatalog.eras.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.eras.map { it.id }.toSet() +
            GovernanceGlobalCatalog.eras.map { it.id }.toSet() +
            LogicEpistemologyCatalog.eras.map { it.id }.toSet() +
            EthicsMoralCatalog.eras.map { it.id }.toSet() +
            MetaphysicsMindCatalog.eras.map { it.id }.toSet()

        val otherMilestoneIds = WorldHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianHistoryCatalog.timelineMilestones.map { it.id }.toSet() +
            IndianPolityCatalog.timelineMilestones.map { it.id }.toSet() +
            ComparativePolityCatalog.timelineMilestones.map { it.id }.toSet() +
            ConstitutionalTheoryCatalog.timelineMilestones.map { it.id }.toSet() +
            GovernanceGlobalCatalog.timelineMilestones.map { it.id }.toSet() +
            LogicEpistemologyCatalog.timelineMilestones.map { it.id }.toSet() +
            EthicsMoralCatalog.timelineMilestones.map { it.id }.toSet() +
            MetaphysicsMindCatalog.timelineMilestones.map { it.id }.toSet()

        assertTrue("Global Philosophy lesson IDs must not collide with other courses", gpLessonIds.intersect(otherLessonIds).isEmpty())
        assertTrue("Global Philosophy era IDs must not collide with other courses", gpEraIds.intersect(otherEraIds).isEmpty())
        assertTrue("Global Philosophy milestone IDs must not collide with other courses", gpMilestoneIds.intersect(otherMilestoneIds).isEmpty())

        // CourseRegistry exposes all 4 Philosophy subtopics live (16 Modules · 64 PRO lessons total)
        val philosophyTopic = CourseRegistry.mainTopics.first { it.id == "philosophy" }
        assertEquals(4, philosophyTopic.subtopics.count { it.isAvailable })
        assertEquals(0, philosophyTopic.subtopics.count { !it.isAvailable })
        assertEquals(16, philosophyTopic.subtopics.sumOf { it.eraCount })
        assertEquals(64, philosophyTopic.subtopics.sumOf { it.lessonCount })
        val gpSubtopic = CourseRegistry.subtopicById(CourseRegistry.COURSE_GLOBAL_PHILOSOPHY)
        assertNotNull("Expected global_philosophy in CourseRegistry", gpSubtopic)
        assertTrue(gpSubtopic!!.isAvailable)
        assertEquals(4, gpSubtopic.eraCount)
        assertEquals(16, gpSubtopic.lessonCount)

        val allLoaded = ContentPackLoader.loadAllLivePacks(ApplicationProvider.getApplicationContext())
        assertEquals(10, allLoaded.size)
        assertEquals(16, allLoaded[CourseRegistry.COURSE_GLOBAL_PHILOSOPHY]?.enrichmentsByLessonId?.size)

        // Full course: 4 Modules · 16 Lessons · 48 StoryCards · 48 proScholarNotes · 16 mythBusts · >= 32 primarySourceQuotes
        assertEquals(4, GlobalPhilosophyCatalog.eras.size)
        assertEquals(
            listOf("phil_gp_mod1", "phil_gp_mod2", "phil_gp_mod3", "phil_gp_mod4"),
            GlobalPhilosophyCatalog.eras.map { it.id }
        )
        assertEquals(listOf(1, 2, 3, 4), GlobalPhilosophyCatalog.eras.map { it.orderIndex })
        assertEquals(16, GlobalPhilosophyCatalog.allLessons.size)
        assertEquals(48, GlobalPhilosophyCatalog.allLessons.sumOf { it.storyCards.size })
        assertEquals(
            "All 48 Global Philosophy StoryCards must have proScholarNote",
            48,
            GlobalPhilosophyCatalog.allLessons.flatMap { it.storyCards }.count { !it.proScholarNote.isNullOrBlank() }
        )
        assertEquals(
            "All 48 Global Philosophy StoryCards must have globalContextNote",
            48,
            GlobalPhilosophyCatalog.allLessons.flatMap { it.storyCards }.count { !it.globalContextNote.isNullOrBlank() }
        )
        assertEquals(
            "All 16 Global Philosophy lessons must have exactly 1 mythBust",
            16,
            GlobalPhilosophyCatalog.allLessons.flatMap { it.storyCards }.count { it.mythBust != null }
        )
        assertTrue(
            "Global Philosophy must have >= 32 primarySourceQuotes",
            GlobalPhilosophyCatalog.allLessons.flatMap { it.storyCards }.count {
                !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank()
            } >= 32
        )
        assertEquals(gpLessonIds, pack.enrichmentsByLessonId.keys)

        // Distinct obsidian-dark Theme.kt shader palettes for Modules I–IV
        val palettes = listOf("phil_gp_mod1", "phil_gp_mod2", "phil_gp_mod3", "phil_gp_mod4").map { eraAccentFor(it) }
        val defaultFallback = eraAccentFor("unknown_fallback_era")
        palettes.forEach { p ->
            assertTrue("Expected distinct non-fallback palette for ${p.paletteLabel}", p.paletteLabel != defaultFallback.paletteLabel)
        }
        assertEquals(
            "Expected 4 distinct palette labels across phil_gp_mod1..phil_gp_mod4",
            4,
            palettes.map { it.paletteLabel }.toSet().size
        )

        for (module in GlobalPhilosophyCatalog.eras) {
            assertEquals("Expected 4 lessons in ${module.id}", 4, module.lessons.size)
            for (lesson in module.lessons) {
                assertEquals("Expected 3 StoryCards in ${lesson.id}", 3, lesson.storyCards.size)
                assertEquals("Expected 1 mythBust in ${lesson.id}", 1, lesson.storyCards.count { it.mythBust != null })
                assertTrue(
                    "Expected >= 2 primarySourceQuotes in ${lesson.id}",
                    lesson.storyCards.count { !it.primarySourceQuote.isNullOrBlank() && !it.primarySourceAuthor.isNullOrBlank() } >= 2
                )
                assertEquals("Expected 3 challenges in ${lesson.id}", 3, lesson.challenges.size)

                val enrichment = pack.enrichmentsByLessonId[lesson.id]
                assertNotNull("Missing enrichment for ${lesson.id}", enrichment)
                enrichment!!
                assertTrue("Empty modernBridge for ${lesson.id}", enrichment.modernBridge.headline.isNotBlank())
                assertTrue("Empty codexConceptTitle for ${lesson.id}", enrichment.codexConceptTitle.isNotBlank())
                assertTrue("Empty codexConceptSummary for ${lesson.id}", enrichment.codexConceptSummary.isNotBlank())
                val words = enrichment.audioBriefingScript.trim().split(Regex("\\s+")).size
                assertTrue("Global Philosophy audio script for ${lesson.id} too short ($words words)", words >= 150)

                val widgetCount = listOfNotNull(
                    enrichment.causalDomino,
                    enrichment.forensicLab,
                    enrichment.rashomon,
                    enrichment.dilemma
                ).size
                assertEquals("Expected exactly 1 Pro Lab widget in ${lesson.id}", 1, widgetCount)
            }

            val thesis = pack.thesisByEraId[module.id]
            assertNotNull("Missing thesis defense for ${module.id}", thesis)
            thesis!!
            assertTrue(thesis.claims.size >= 4)
            assertTrue(thesis.evidenceOptions.size >= 4)
            assertTrue(thesis.rebuttalOptions.size >= 4)
            thesis.evidenceOptions.forEach { ev ->
                assertTrue("Invalid linkedLessonId ${ev.linkedLessonId}", ev.linkedLessonId in gpLessonIds)
            }
        }
        assertEquals(4, pack.thesisByEraId.size)

        // Balanced 4/4/4/4 Pro Labs & exact case-sensitive forensic substrings
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.causalDomino != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.forensicLab != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.rashomon != null })
        assertEquals(4, pack.enrichmentsByLessonId.values.count { it.dilemma != null })

        val forensicLabs = pack.enrichmentsByLessonId.values.mapNotNull { it.forensicLab }
        assertEquals(4, forensicLabs.size)
        forensicLabs.forEach { lab ->
            assertTrue(lab.phrases.size >= 3)
            lab.phrases.forEach { phrase ->
                assertTrue(
                    "Global Philosophy forensic phrase '${phrase.phrase}' is not an exact substring of fullExcerpt in '${lab.id}'",
                    lab.fullExcerpt.contains(phrase.phrase, ignoreCase = false)
                )
            }
        }

        // 12 strictly chronological time slices covering all 3 Global Philosophy tracks
        assertEquals(12, pack.globalTimeSlices.size)
        pack.globalTimeSlices.zipWithNext().forEach { (a, b) ->
            assertTrue("Global Philosophy slices not strictly chronological: ${a.yearNumeric} >= ${b.yearNumeric}", a.yearNumeric < b.yearNumeric)
        }
        pack.globalTimeSlices.forEach { slice ->
            ChronoRegionTrack.globalPhilosophyTracks.forEach { track ->
                assertTrue("Global Philosophy slice ${slice.id} missing track ${track.id}", !slice.trackEvents[track.id].isNullOrBlank())
            }
        }

        // All 19 milestones & 16 lesson regions map to exactly one Global Philosophy track with zero orphans
        assertEquals(19, GlobalPhilosophyCatalog.timelineMilestones.size)
        val allGpRegions = ChronoRegionTrack.globalPhilosophyTracks.flatMap { it.regions }.toSet()
        GlobalPhilosophyCatalog.timelineMilestones.forEach { m ->
            assertTrue("Global Philosophy milestone ${m.id} region ${m.region} unmapped", m.region in allGpRegions)
            assertEquals(1, ChronoRegionTrack.globalPhilosophyTracks.count { m.region in it.regions })
        }
        GlobalPhilosophyCatalog.allLessons.forEach { l ->
            assertTrue("Global Philosophy lesson ${l.id} region ${l.region} unmapped", l.region in allGpRegions)
        }
        val assignedGpMilestones = assignMilestonesToNearestSlices(
            GlobalPhilosophyCatalog.timelineMilestones,
            pack.globalTimeSlices
        ).values.flatten()
        assertEquals(19, assignedGpMilestones.size)
        assertEquals(19, assignedGpMilestones.map { it.id }.toSet().size)

        // Global Philosophy glossary terms from Modules I–IV are discoverable inline
        val gpMod1Matches = HistoricalGlossary.findMatches(
            "Darśana, Brahman, Advaita Vedānta, Guṇas, Śūnyatā, and Cārvāka anchor classical Indian philosophy.",
            maxMatches = 6
        )
        assertTrue("Expected Module I Indian Darśanas glossary terms to match inline", gpMod1Matches.size >= 6)

        val gpMod2Matches = HistoricalGlossary.findMatches(
            "Junzi, Wu Wei, Ziran, Legalism, Uji, and Basho illuminate East Asian philosophical traditions.",
            maxMatches = 6
        )
        assertTrue("Expected Module II East Asian Philosophy glossary terms to match inline", gpMod2Matches.size >= 6)

        val gpMod3Matches = HistoricalGlossary.findMatches(
            "Falsafa, Kalām, Wājib al-Wujūd, Occasionalism, ʿAṣabiyyah, and Substantial Motion anchor Islamic and Persian philosophy.",
            maxMatches = 6
        )
        assertTrue("Expected Module III Islamic & Persian Falsafa glossary terms to match inline", gpMod3Matches.size >= 6)

        val gpMod4Matches = HistoricalGlossary.findMatches(
            "Hatata, Sage Philosophy, Conceptual Decolonization, Philosophy of Liberation, Teotl, and Sumak Kawsay illuminate world philosophy.",
            maxMatches = 6
        )
        assertTrue("Expected Module IV African, Latin American & Indigenous glossary terms to match inline", gpMod4Matches.size >= 6)
    }
}
