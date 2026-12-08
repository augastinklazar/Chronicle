package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val completed: Boolean = false,
    val bestAccuracyPercent: Int = 0,
    val xpEarned: Int = 0,
    val completedAtEpochMs: Long = 0L,
    val needsCloudSync: Boolean = true
)

@Entity(tableName = "user_stats")
data class UserStatsEntity(
    @PrimaryKey val id: Int = 1,
    val totalXp: Int = 0,
    val currentStreakDays: Int = 0,
    val longestStreakDays: Int = 0,
    val lastActivityEpochDay: Int = 0,
    val themePolarity: String = "SYSTEM",
    val lastSyncedEpochMs: Long = 0L
)

@Entity(tableName = "bookmarked_sources")
data class BookmarkedSourceEntity(
    @PrimaryKey val sourceCardId: String,
    val lessonId: String,
    val lessonTitle: String,
    val dateStamp: String,
    val quote: String,
    val attribution: String,
    val savedAtEpochMs: Long = System.currentTimeMillis()
)

@Entity(tableName = "codex_memory")
data class CodexMemoryEntity(
    @PrimaryKey val conceptId: String,
    val lessonId: String,
    val eraId: String,
    val title: String,
    val summary: String,
    val stability: Double = 2.0,
    val difficulty: Double = 5.0,
    val elapsedDays: Int = 0,
    val lastReviewEpochDay: Int = 0,
    val nextReviewEpochDay: Int = 0,
    val lapses: Int = 0,
    val reps: Int = 0,
    val updatedAtEpochMs: Long = 0L
)

@Entity(tableName = "causal_links")
data class CausalLinkEntity(
    @PrimaryKey val linkId: String,
    val eraId: String,
    val fromLessonId: String,
    val fromTitle: String,
    val toTitle: String,
    val roleLabel: String,
    val explanation: String,
    val unlockedAtEpochMs: Long = 0L
)

@Entity(tableName = "source_annotations")
data class SourceAnnotationEntity(
    @PrimaryKey val annotationId: String,
    val lessonId: String,
    val lessonTitle: String,
    val sourceTitle: String,
    val excerpt: String,
    val tagType: String,
    val note: String,
    val createdAtEpochMs: Long = 0L,
    val updatedAtEpochMs: Long = 0L
)

@Entity(tableName = "mastery_telemetry")
data class MasteryTelemetryEntity(
    @PrimaryKey val id: Int = 1,
    val chronologyScore: Int = 0,
    val causalityScore: Int = 0,
    val geographyScore: Int = 0,
    val sourceAnalysisScore: Int = 0,
    val synthesisScore: Int = 0,
    val activeTier: Int = 1,
    val thesesDefendedCount: Int = 0,
    val updatedAtEpochMs: Long = 0L
)

@Entity(tableName = "thesis_defenses")
data class ThesisDefenseEntity(
    @PrimaryKey val eraId: String,
    val bestRigorScore: Int = 0,
    val attempts: Int = 0,
    val completedAtEpochMs: Long = 0L,
    val selectedClaimId: String = "",
    val selectedEvidenceId: String = "",
    val selectedRebuttalId: String = ""
)
