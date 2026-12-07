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
