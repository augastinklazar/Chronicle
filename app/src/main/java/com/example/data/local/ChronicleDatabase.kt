package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        LessonProgressEntity::class,
        UserStatsEntity::class,
        BookmarkedSourceEntity::class,
        CodexMemoryEntity::class,
        CausalLinkEntity::class,
        SourceAnnotationEntity::class,
        MasteryTelemetryEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class ChronicleDatabase : RoomDatabase() {
    abstract fun chronicleDao(): ChronicleDao

    companion object {
        @Volatile
        private var INSTANCE: ChronicleDatabase? = null

        val MIGRATION_1_2: Migration = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `codex_memory` (
                        `conceptId` TEXT NOT NULL,
                        `lessonId` TEXT NOT NULL,
                        `eraId` TEXT NOT NULL,
                        `title` TEXT NOT NULL,
                        `summary` TEXT NOT NULL,
                        `stability` REAL NOT NULL,
                        `difficulty` REAL NOT NULL,
                        `elapsedDays` INTEGER NOT NULL,
                        `lastReviewEpochDay` INTEGER NOT NULL,
                        `nextReviewEpochDay` INTEGER NOT NULL,
                        `lapses` INTEGER NOT NULL,
                        `reps` INTEGER NOT NULL,
                        PRIMARY KEY(`conceptId`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `causal_links` (
                        `linkId` TEXT NOT NULL,
                        `eraId` TEXT NOT NULL,
                        `fromLessonId` TEXT NOT NULL,
                        `fromTitle` TEXT NOT NULL,
                        `toTitle` TEXT NOT NULL,
                        `roleLabel` TEXT NOT NULL,
                        `explanation` TEXT NOT NULL,
                        `unlockedAtEpochMs` INTEGER NOT NULL,
                        PRIMARY KEY(`linkId`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `source_annotations` (
                        `annotationId` TEXT NOT NULL,
                        `lessonId` TEXT NOT NULL,
                        `lessonTitle` TEXT NOT NULL,
                        `sourceTitle` TEXT NOT NULL,
                        `excerpt` TEXT NOT NULL,
                        `tagType` TEXT NOT NULL,
                        `note` TEXT NOT NULL,
                        `createdAtEpochMs` INTEGER NOT NULL,
                        PRIMARY KEY(`annotationId`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `mastery_telemetry` (
                        `id` INTEGER NOT NULL,
                        `chronologyScore` INTEGER NOT NULL,
                        `causalityScore` INTEGER NOT NULL,
                        `geographyScore` INTEGER NOT NULL,
                        `sourceAnalysisScore` INTEGER NOT NULL,
                        `synthesisScore` INTEGER NOT NULL,
                        `activeTier` INTEGER NOT NULL,
                        `thesesDefendedCount` INTEGER NOT NULL,
                        `updatedAtEpochMs` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): ChronicleDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    ChronicleDatabase::class.java,
                    "chronicle_world_history.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
