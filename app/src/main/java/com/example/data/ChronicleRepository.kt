package com.example.data

import com.example.data.cloud.CloudSyncDataSource
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.data.local.BookmarkedSourceEntity
import com.example.data.local.ChronicleDao
import com.example.data.local.LessonProgressEntity
import com.example.data.local.UserStatsEntity
import com.example.model.ThemePolarity
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.math.max

data class SyncSummary(
    val syncedLessonCount: Int,
    val totalXp: Int,
    val syncedAtEpochMs: Long
)

class ChronicleRepository(
    private val dao: ChronicleDao,
    private val cloudSync: CloudSyncDataSource,
    private val auth: FirebaseAuth = Firebase.auth
) {
    val allProgressFlow: Flow<Map<String, LessonProgressEntity>> =
        dao.observeAllProgress().map { list -> list.associateBy { it.lessonId } }

    val userStatsFlow: Flow<UserStatsEntity> =
        dao.observeUserStats().map { it ?: UserStatsEntity() }

    val bookmarksFlow: Flow<List<BookmarkedSourceEntity>> =
        dao.observeBookmarkedSources()

    suspend fun recordLessonCompletion(
        lessonId: String,
        accuracyPercent: Int,
        baseXpReward: Int
    ): Int {
        val nowMs = System.currentTimeMillis()
        val todayEpochDay = (nowMs / 86_400_000L).toInt()
        val existingProgress = dao.getProgressById(lessonId)
        val isFirstCompletion = existingProgress == null || !existingProgress.completed

        val bonusXp = if (accuracyPercent >= 100) 20 else if (accuracyPercent >= 66) 10 else 0
        val awardedXp = if (isFirstCompletion) baseXpReward + bonusXp else 25

        dao.upsertProgress(
            LessonProgressEntity(
                lessonId = lessonId,
                completed = true,
                bestAccuracyPercent = max(existingProgress?.bestAccuracyPercent ?: 0, accuracyPercent),
                xpEarned = max(existingProgress?.xpEarned ?: 0, awardedXp),
                completedAtEpochMs = nowMs,
                needsCloudSync = true
            )
        )

        val currentStats = dao.getUserStatsOnce() ?: UserStatsEntity()
        val nextStreak = when {
            currentStats.lastActivityEpochDay == 0 -> 1
            currentStats.lastActivityEpochDay == todayEpochDay -> max(1, currentStats.currentStreakDays)
            currentStats.lastActivityEpochDay == todayEpochDay - 1 -> currentStats.currentStreakDays + 1
            else -> 1
        }
        val nextLongest = max(currentStats.longestStreakDays, nextStreak)

        dao.upsertUserStats(
            currentStats.copy(
                totalXp = currentStats.totalXp + awardedXp,
                currentStreakDays = nextStreak,
                longestStreakDays = nextLongest,
                lastActivityEpochDay = todayEpochDay
            )
        )

        // Opportunistic cloud push ONLY if the user has opted into Google Sign-In
        val signedInUid = auth.currentUser?.uid
        if (!signedInUid.isNullOrBlank()) {
            syncWithCloud(signedInUid)
        }

        return awardedXp
    }

    suspend fun toggleBookmark(
        sourceCardId: String,
        lessonId: String,
        lessonTitle: String,
        dateStamp: String,
        quote: String,
        attribution: String
    ): Boolean {
        val existing = dao.getBookmarkedSourcesOnce().any { it.sourceCardId == sourceCardId }
        if (existing) {
            dao.deleteBookmark(sourceCardId)
        } else {
            dao.upsertBookmark(
                BookmarkedSourceEntity(
                    sourceCardId = sourceCardId,
                    lessonId = lessonId,
                    lessonTitle = lessonTitle,
                    dateStamp = dateStamp,
                    quote = quote,
                    attribution = attribution,
                    savedAtEpochMs = System.currentTimeMillis()
                )
            )
        }
        val signedInUid = auth.currentUser?.uid
        if (!signedInUid.isNullOrBlank()) {
            syncWithCloud(signedInUid)
        }
        return !existing
    }

    suspend fun removeBookmark(sourceCardId: String) {
        dao.deleteBookmark(sourceCardId)
        val signedInUid = auth.currentUser?.uid
        if (!signedInUid.isNullOrBlank()) {
            syncWithCloud(signedInUid)
        }
    }

    suspend fun setThemePolarity(polarity: ThemePolarity) {
        val current = dao.getUserStatsOnce() ?: UserStatsEntity()
        dao.upsertUserStats(current.copy(themePolarity = polarity.name))
    }

    suspend fun syncWithCloud(userId: String): Result<SyncSummary> {
        val localProgress = dao.getAllProgressOnce()
        val localStats = dao.getUserStatsOnce() ?: UserStatsEntity()
        val localBookmarks = dao.getBookmarkedSourcesOnce()

        val cloudResult = cloudSync.fetchUserProgress(userId)
        if (cloudResult.isFailure) {
            return Result.failure(cloudResult.exceptionOrNull() ?: Exception("Cloud sync unavailable"))
        }
        val cloud = cloudResult.getOrNull()

        val localCompletedIds = localProgress.filter { it.completed }.map { it.lessonId }.toSet()
        val cloudCompletedIds = cloud?.completedLessonIds?.toSet().orEmpty()
        val mergedCompletedIds = (localCompletedIds + cloudCompletedIds).sorted()

        // Ensure every cloud-completed lesson is hydrated into local Room
        val missingLocally = (cloudCompletedIds - localCompletedIds).mapNotNull { lessonId ->
            val lesson = WorldHistoryCatalog.findLesson(lessonId) ?: return@mapNotNull null
            LessonProgressEntity(
                lessonId = lessonId,
                completed = true,
                bestAccuracyPercent = 100,
                xpEarned = lesson.xpReward,
                completedAtEpochMs = System.currentTimeMillis(),
                needsCloudSync = false
            )
        }
        if (missingLocally.isNotEmpty()) {
            dao.upsertAllProgress(missingLocally)
        }

        // Hydrate any bookmarked primary sources from cloud into Room
        val localBookmarkIds = localBookmarks.map { it.sourceCardId }.toSet()
        val cloudBookmarkIds = cloud?.bookmarkedSourceIds?.toSet().orEmpty()
        val mergedBookmarkIds = (localBookmarkIds + cloudBookmarkIds).sorted()

        (cloudBookmarkIds - localBookmarkIds).forEach { cardId ->
            val found = WorldHistoryCatalog.findStoryCardWithLesson(cardId) ?: return@forEach
            val (lesson, card) = found
            val quote = card.primarySourceQuote ?: return@forEach
            dao.upsertBookmark(
                BookmarkedSourceEntity(
                    sourceCardId = card.id,
                    lessonId = lesson.id,
                    lessonTitle = lesson.title,
                    dateStamp = card.dateStamp,
                    quote = quote,
                    attribution = card.primarySourceAuthor ?: lesson.region,
                    savedAtEpochMs = System.currentTimeMillis()
                )
            )
        }

        val mergedTotalXp = max(localStats.totalXp, (cloud?.totalXp ?: 0L).toInt())
        val mergedLongestStreak = max(localStats.longestStreakDays, (cloud?.longestStreakDays ?: 0L).toInt())
        val cloudDay = (cloud?.lastActivityEpochDay ?: 0L).toInt()
        val mergedLastDay = max(localStats.lastActivityEpochDay, cloudDay)
        val mergedCurrentStreak = when {
            cloudDay > localStats.lastActivityEpochDay -> (cloud?.currentStreakDays ?: 0L).toInt()
            cloudDay == localStats.lastActivityEpochDay -> max(
                localStats.currentStreakDays,
                (cloud?.currentStreakDays ?: 0L).toInt()
            )
            else -> localStats.currentStreakDays
        }

        val saveResult = cloudSync.saveUserProgress(
            userId = userId,
            completedLessonIds = mergedCompletedIds,
            bookmarkedSourceIds = mergedBookmarkIds,
            totalXp = mergedTotalXp,
            currentStreakDays = mergedCurrentStreak,
            longestStreakDays = mergedLongestStreak,
            lastActivityEpochDay = mergedLastDay
        )
        if (saveResult.isFailure) {
            return Result.failure(saveResult.exceptionOrNull() ?: Exception("Failed to upload progress"))
        }

        val syncedAt = System.currentTimeMillis()
        dao.markAllSynced()
        dao.upsertUserStats(
            localStats.copy(
                totalXp = mergedTotalXp,
                currentStreakDays = mergedCurrentStreak,
                longestStreakDays = mergedLongestStreak,
                lastActivityEpochDay = mergedLastDay,
                lastSyncedEpochMs = syncedAt
            )
        )

        return Result.success(
            SyncSummary(
                syncedLessonCount = mergedCompletedIds.size,
                totalXp = mergedTotalXp,
                syncedAtEpochMs = syncedAt
            )
        )
    }
}
