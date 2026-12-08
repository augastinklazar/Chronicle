package com.example

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.ChronicleRepository
import com.example.data.cloud.CloudSyncDataSource
import com.example.data.curriculum.ContentPackLoader
import com.example.data.local.ChronicleDatabase
import com.example.data.local.ThesisDefenseEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ChronicleMigrationTest {

    @Test
    fun `migrating from v1 through MIGRATION_1_2 and MIGRATION_2_3 preserves user progress and initializes thesis_defenses`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val dbName = "chronicle_migration_test_${System.nanoTime()}.db"
        val dbFile = context.getDatabasePath(dbName)
        dbFile.parentFile?.mkdirs()

        // 1. Seed a genuine v1 SQLite schema + pre-existing learner progress
        val v1Db = SQLiteDatabase.openOrCreateDatabase(dbFile, null)
        v1Db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `lesson_progress` (
                `lessonId` TEXT NOT NULL,
                `completed` INTEGER NOT NULL,
                `bestAccuracyPercent` INTEGER NOT NULL,
                `xpEarned` INTEGER NOT NULL,
                `completedAtEpochMs` INTEGER NOT NULL,
                `needsCloudSync` INTEGER NOT NULL DEFAULT 1,
                PRIMARY KEY(`lessonId`)
            )
            """.trimIndent()
        )
        v1Db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `user_stats` (
                `id` INTEGER NOT NULL,
                `totalXp` INTEGER NOT NULL,
                `currentStreakDays` INTEGER NOT NULL,
                `longestStreakDays` INTEGER NOT NULL,
                `lastActivityEpochDay` INTEGER NOT NULL,
                `themePolarity` TEXT NOT NULL,
                `lastSyncedEpochMs` INTEGER NOT NULL DEFAULT 0,
                PRIMARY KEY(`id`)
            )
            """.trimIndent()
        )
        v1Db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `bookmarked_sources` (
                `sourceCardId` TEXT NOT NULL,
                `lessonId` TEXT NOT NULL,
                `lessonTitle` TEXT NOT NULL,
                `dateStamp` TEXT NOT NULL,
                `quote` TEXT NOT NULL,
                `attribution` TEXT NOT NULL,
                `savedAtEpochMs` INTEGER NOT NULL,
                PRIMARY KEY(`sourceCardId`)
            )
            """.trimIndent()
        )
        v1Db.execSQL(
            """
            INSERT INTO lesson_progress (lessonId, completed, bestAccuracyPercent, xpEarned, completedAtEpochMs, needsCloudSync)
            VALUES ('era1_sumer', 1, 95, 110, 1700000000000, 1)
            """.trimIndent()
        )
        v1Db.execSQL(
            """
            INSERT INTO user_stats (id, totalXp, currentStreakDays, longestStreakDays, lastActivityEpochDay, themePolarity, lastSyncedEpochMs)
            VALUES (1, 110, 3, 5, 19675, 'LIGHT', 0)
            """.trimIndent()
        )
        v1Db.version = 1
        v1Db.close()

        // 2. Open with Room v3 applying MIGRATION_1_2 and MIGRATION_2_3 (no destructive fallback!)
        val migratedDb = Room.databaseBuilder(context, ChronicleDatabase::class.java, dbName)
            .addMigrations(ChronicleDatabase.MIGRATION_1_2, ChronicleDatabase.MIGRATION_2_3)
            .allowMainThreadQueries()
            .build()

        try {
            val dao = migratedDb.chronicleDao()

            // Verify v1 rows survived migration intact
            val sumerProgress = dao.getProgressById("era1_sumer")
            assertNotNull("v1 lesson_progress row must survive migration", sumerProgress)
            assertTrue(sumerProgress!!.completed)
            assertEquals(95, sumerProgress.bestAccuracyPercent)

            val stats = dao.getUserStatsOnce()
            assertNotNull("v1 user_stats row must survive migration", stats)
            assertEquals(110, stats!!.totalXp)
            assertEquals("LIGHT", stats.themePolarity)

            // Verify thesis_defenses table created cleanly by MIGRATION_2_3
            dao.upsertThesisDefense(
                ThesisDefenseEntity(
                    eraId = "era_1",
                    bestRigorScore = 92,
                    attempts = 1,
                    completedAtEpochMs = 1710000000000L,
                    selectedClaimId = "e1_c1",
                    selectedEvidenceId = "e1_e1",
                    selectedRebuttalId = "e1_r1"
                )
            )
            val savedDefense = dao.getThesisDefenseByEra("era_1")
            assertNotNull(savedDefense)
            assertEquals(92, savedDefense!!.bestRigorScore)
            assertEquals(1, savedDefense.attempts)
        } finally {
            migratedDb.close()
            context.deleteDatabase(dbName)
        }
    }

    @Test
    fun `completing a lesson seeds Codex with reps zero and causal links, and thesis replays do not farm XP`() = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, ChronicleDatabase::class.java)
            .allowMainThreadQueries()
            .build()

        try {
            val pack = ContentPackLoader.parseFromJsonString(
                context.assets.open("packs/core_pack_v2.json").bufferedReader().use { it.readText() }
            )
            val repository = ChronicleRepository(
                dao = db.chronicleDao(),
                cloudSync = CloudSyncDataSource(context),
                contentPack = pack,
                auth = null
            )

            // 1. Completing a lesson seeds Codex with reps == 0 and populates causal_links
            repository.recordLessonCompletion(
                lessonId = "era1_sumer",
                accuracyPercent = 100,
                baseXpReward = 90,
                completedCausalLab = true,
                completedForensicLab = true
            )
            val codex = db.chronicleDao().getAllCodexMemoriesOnce()
            assertTrue("Expected codex entry for era1_sumer", codex.isNotEmpty())
            assertEquals("Initial seeded Codex concept must start with reps = 0", 0, codex.first().reps)

            val causalLinks = db.chronicleDao().observeCausalLinks().first()
            assertTrue("Completing era1_sumer must populate causal_links", causalLinks.isNotEmpty())

            val xpBeforeThesis = db.chronicleDao().getUserStatsOnce()!!.totalXp

            // 2. Preview Mode awards 0 XP and persists nothing
            val previewResult = repository.recordThesisDefense(
                eraId = "era_1",
                rigorScore = 100,
                selectedClaimId = "e1_c1",
                selectedEvidenceId = "e1_e1",
                selectedRebuttalId = "e1_r1",
                isPreviewMode = true
            )
            assertTrue(previewResult.isPreviewMode)
            assertEquals(0, previewResult.xpAwarded)
            assertNull(db.chronicleDao().getThesisDefenseByEra("era_1"))
            assertEquals(xpBeforeThesis, db.chronicleDao().getUserStatsOnce()!!.totalXp)

            // 3. First graded defense (score 70) awards full 100 XP and increments thesesDefendedCount to 1
            val firstResult = repository.recordThesisDefense(
                eraId = "era_1",
                rigorScore = 70,
                selectedClaimId = "e1_c2",
                selectedEvidenceId = "e1_e2",
                selectedRebuttalId = "e1_r2",
                isPreviewMode = false
            )
            assertTrue(firstResult.isFirstDefense)
            assertEquals(100, firstResult.xpAwarded)
            assertEquals(1, db.chronicleDao().getMasteryTelemetryOnce()!!.thesesDefendedCount)
            val xpAfterFirst = db.chronicleDao().getUserStatsOnce()!!.totalXp
            assertEquals(xpBeforeThesis + 100, xpAfterFirst)

            // 4. Replaying with same or lower score awards 0 XP and does NOT increment thesesDefendedCount
            val sameReplay = repository.recordThesisDefense(
                eraId = "era_1",
                rigorScore = 70,
                selectedClaimId = "e1_c2",
                selectedEvidenceId = "e1_e2",
                selectedRebuttalId = "e1_r2",
                isPreviewMode = false
            )
            assertFalse(sameReplay.isFirstDefense)
            assertEquals(0, sameReplay.xpAwarded)
            assertEquals(xpAfterFirst, db.chronicleDao().getUserStatsOnce()!!.totalXp)
            assertEquals(1, db.chronicleDao().getMasteryTelemetryOnce()!!.thesesDefendedCount)
            assertEquals(2, db.chronicleDao().getThesisDefenseByEra("era_1")!!.attempts)

            // 5. Replaying with strictly higher score (+25 improvement) awards proportional delta XP (35) and keeps thesesDefendedCount == 1
            val improvedReplay = repository.recordThesisDefense(
                eraId = "era_1",
                rigorScore = 95,
                selectedClaimId = "e1_c1",
                selectedEvidenceId = "e1_e1",
                selectedRebuttalId = "e1_r1",
                isPreviewMode = false
            )
            assertFalse(improvedReplay.isFirstDefense)
            assertEquals(35, improvedReplay.xpAwarded)
            assertEquals(xpAfterFirst + 35, db.chronicleDao().getUserStatsOnce()!!.totalXp)
            assertEquals(1, db.chronicleDao().getMasteryTelemetryOnce()!!.thesesDefendedCount)
            assertEquals(95, db.chronicleDao().getThesisDefenseByEra("era_1")!!.bestRigorScore)
        } finally {
            db.close()
        }
    }
}
