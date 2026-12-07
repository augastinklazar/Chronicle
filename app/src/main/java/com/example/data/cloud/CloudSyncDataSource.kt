package com.example.data.cloud

import android.content.Context
import androidx.annotation.Keep
import com.example.R
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.tasks.await

@Keep
@IgnoreExtraProperties
data class UserProgressCloud(
    val userId: String = "",
    val completedLessonIds: List<String> = emptyList(),
    val bookmarkedSourceIds: List<String> = emptyList(),
    val totalXp: Long = 0L,
    val currentStreakDays: Long = 0L,
    val longestStreakDays: Long = 0L,
    val lastActivityEpochDay: Long = 0L,
    val chronologyScore: Long = 0L,
    val causalityScore: Long = 0L,
    val geographyScore: Long = 0L,
    val sourceAnalysisScore: Long = 0L,
    val synthesisScore: Long = 0L,
    val activeTier: Long = 1L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

class CloudSyncDataSource(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    suspend fun fetchUserProgress(userId: String): Result<UserProgressCloud?> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user changed; refusing cross-user read." }
            val snapshot = db.collection("users").document(uid).get().await()
            if (!snapshot.exists()) {
                Result.success(null)
            } else {
                val parsed = snapshot.toObject(
                    UserProgressCloud::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                )
                Result.success(parsed)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveUserProgress(
        userId: String,
        completedLessonIds: List<String>,
        bookmarkedSourceIds: List<String>,
        totalXp: Int,
        currentStreakDays: Int,
        longestStreakDays: Int,
        lastActivityEpochDay: Int,
        chronologyScore: Int = 0,
        causalityScore: Int = 0,
        geographyScore: Int = 0,
        sourceAnalysisScore: Int = 0,
        synthesisScore: Int = 0,
        activeTier: Int = 1
    ): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user changed; refusing cross-user write." }

            val boundedLessons = completedLessonIds.distinct().take(100)
            val boundedBookmarks = bookmarkedSourceIds.distinct().take(200)
            val safeXp = totalXp.coerceIn(0, 1_000_000)
            val safeStreak = currentStreakDays.coerceIn(0, 10_000)
            val safeLongest = longestStreakDays.coerceIn(0, 10_000)
            val safeEpochDay = lastActivityEpochDay.coerceIn(0, 100_000)
            val safeChrono = chronologyScore.coerceIn(0, 10_000)
            val safeCausal = causalityScore.coerceIn(0, 10_000)
            val safeGeo = geographyScore.coerceIn(0, 10_000)
            val safeForensic = sourceAnalysisScore.coerceIn(0, 10_000)
            val safeSynth = synthesisScore.coerceIn(0, 10_000)
            val safeTier = activeTier.coerceIn(1, 5)

            val docRef = db.collection("users").document(uid)
            val existing = docRef.get().await()

            if (!existing.exists()) {
                val createPayload = mapOf(
                    "userId" to uid,
                    "completedLessonIds" to boundedLessons,
                    "bookmarkedSourceIds" to boundedBookmarks,
                    "totalXp" to safeXp,
                    "currentStreakDays" to safeStreak,
                    "longestStreakDays" to safeLongest,
                    "lastActivityEpochDay" to safeEpochDay,
                    "chronologyScore" to safeChrono,
                    "causalityScore" to safeCausal,
                    "geographyScore" to safeGeo,
                    "sourceAnalysisScore" to safeForensic,
                    "synthesisScore" to safeSynth,
                    "activeTier" to safeTier,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(createPayload).await()
            } else {
                val updatePayload = mapOf(
                    "completedLessonIds" to boundedLessons,
                    "bookmarkedSourceIds" to boundedBookmarks,
                    "totalXp" to safeXp,
                    "currentStreakDays" to safeStreak,
                    "longestStreakDays" to safeLongest,
                    "lastActivityEpochDay" to safeEpochDay,
                    "chronologyScore" to safeChrono,
                    "causalityScore" to safeCausal,
                    "geographyScore" to safeGeo,
                    "sourceAnalysisScore" to safeForensic,
                    "synthesisScore" to safeSynth,
                    "activeTier" to safeTier,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.update(updatePayload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }
}
