package com.example.data.cloud

import android.content.Context
import androidx.annotation.Keep
import com.example.R
import com.example.data.local.CodexMemoryEntity
import com.example.data.local.SourceAnnotationEntity
import com.example.data.local.ThesisDefenseEntity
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
    val thesesDefendedCount: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CodexMemoryCloud(
    val conceptId: String = "",
    val lessonId: String = "",
    val eraId: String = "",
    val title: String = "",
    val summary: String = "",
    val stability: Double = 2.0,
    val difficulty: Double = 5.0,
    val elapsedDays: Long = 0L,
    val lastReviewEpochDay: Long = 0L,
    val nextReviewEpochDay: Long = 0L,
    val lapses: Long = 0L,
    val reps: Long = 0L,
    val updatedAtEpochMs: Long = 0L
) {
    fun toEntity(): CodexMemoryEntity = CodexMemoryEntity(
        conceptId = conceptId,
        lessonId = lessonId,
        eraId = eraId,
        title = title,
        summary = summary,
        stability = stability.coerceIn(0.1, 365.0),
        difficulty = difficulty.coerceIn(1.0, 10.0),
        elapsedDays = elapsedDays.toInt().coerceAtLeast(0),
        lastReviewEpochDay = lastReviewEpochDay.toInt().coerceAtLeast(0),
        nextReviewEpochDay = nextReviewEpochDay.toInt().coerceAtLeast(0),
        lapses = lapses.toInt().coerceAtLeast(0),
        reps = reps.toInt().coerceAtLeast(0),
        updatedAtEpochMs = updatedAtEpochMs.coerceAtLeast(0L)
    )
}

@Keep
@IgnoreExtraProperties
data class SourceAnnotationCloud(
    val annotationId: String = "",
    val lessonId: String = "",
    val lessonTitle: String = "",
    val sourceTitle: String = "",
    val excerpt: String = "",
    val tagType: String = "",
    val note: String = "",
    val createdAtEpochMs: Long = 0L,
    val updatedAtEpochMs: Long = 0L
) {
    fun toEntity(): SourceAnnotationEntity = SourceAnnotationEntity(
        annotationId = annotationId,
        lessonId = lessonId,
        lessonTitle = lessonTitle,
        sourceTitle = sourceTitle,
        excerpt = excerpt,
        tagType = tagType,
        note = note,
        createdAtEpochMs = createdAtEpochMs.coerceAtLeast(0L),
        updatedAtEpochMs = updatedAtEpochMs.coerceAtLeast(0L)
    )
}

@Keep
@IgnoreExtraProperties
data class ThesisDefenseCloud(
    val eraId: String = "",
    val bestRigorScore: Long = 0L,
    val attempts: Long = 1L,
    val completedAtEpochMs: Long = 0L,
    val selectedClaimId: String = "",
    val selectedEvidenceId: String = "",
    val selectedRebuttalId: String = "",
    val updatedAtEpochMs: Long = 0L
) {
    fun toEntity(): ThesisDefenseEntity = ThesisDefenseEntity(
        eraId = eraId,
        bestRigorScore = bestRigorScore.toInt().coerceIn(0, 100),
        attempts = attempts.toInt().coerceAtLeast(1),
        completedAtEpochMs = completedAtEpochMs.coerceAtLeast(0L),
        selectedClaimId = selectedClaimId,
        selectedEvidenceId = selectedEvidenceId,
        selectedRebuttalId = selectedRebuttalId
    )
}

class CloudSyncDataSource(
    dbProvider: () -> FirebaseFirestore,
    authProvider: () -> FirebaseAuth = { Firebase.auth }
) {
    private val db: FirebaseFirestore by lazy(dbProvider)
    private val auth: FirebaseAuth by lazy(authProvider)

    constructor(db: FirebaseFirestore, auth: FirebaseAuth = Firebase.auth) : this(
        dbProvider = { db },
        authProvider = { auth }
    )

    constructor(context: Context) : this(
        dbProvider = {
            FirebaseFirestore.getInstance(
                context.applicationContext.getString(R.string.firestore_database_id)
            )
        }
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
        activeTier: Int = 1,
        thesesDefendedCount: Int = 0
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
            val safeTheses = thesesDefendedCount.coerceIn(0, 100)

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
                    "thesesDefendedCount" to safeTheses,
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
                    "thesesDefendedCount" to safeTheses,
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

    suspend fun fetchCodexMemories(userId: String): Result<List<CodexMemoryCloud>> {
        val path = "users/$userId/codex"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val snap = db.collection("users").document(uid).collection("codex").get().await()
            Result.success(snap.documents.mapNotNull { it.toObject(CodexMemoryCloud::class.java) })
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, path)
            Result.failure(e)
        }
    }

    suspend fun upsertCodexMemories(userId: String, items: List<CodexMemoryEntity>): Result<Unit> {
        val path = "users/$userId/codex"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val col = db.collection("users").document(uid).collection("codex")
            items.forEach { entity ->
                val payload = mapOf(
                    "conceptId" to entity.conceptId,
                    "lessonId" to entity.lessonId,
                    "eraId" to entity.eraId,
                    "title" to entity.title.take(200),
                    "summary" to entity.summary.take(1000),
                    "stability" to entity.stability.coerceIn(0.0, 500.0),
                    "difficulty" to entity.difficulty.coerceIn(1.0, 10.0),
                    "elapsedDays" to entity.elapsedDays.coerceIn(0, 100_000),
                    "lastReviewEpochDay" to entity.lastReviewEpochDay.coerceIn(0, 100_000),
                    "nextReviewEpochDay" to entity.nextReviewEpochDay.coerceIn(0, 200_000),
                    "lapses" to entity.lapses.coerceIn(0, 10_000),
                    "reps" to entity.reps.coerceIn(0, 10_000),
                    "updatedAtEpochMs" to entity.updatedAtEpochMs.coerceAtLeast(0L)
                )
                col.document(entity.conceptId).set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun fetchAnnotations(userId: String): Result<List<SourceAnnotationCloud>> {
        val path = "users/$userId/annotations"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val snap = db.collection("users").document(uid).collection("annotations").get().await()
            Result.success(snap.documents.mapNotNull { it.toObject(SourceAnnotationCloud::class.java) })
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, path)
            Result.failure(e)
        }
    }

    suspend fun upsertAnnotations(userId: String, items: List<SourceAnnotationEntity>): Result<Unit> {
        val path = "users/$userId/annotations"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val col = db.collection("users").document(uid).collection("annotations")
            items.forEach { entity ->
                val payload = mapOf(
                    "annotationId" to entity.annotationId,
                    "lessonId" to entity.lessonId,
                    "lessonTitle" to entity.lessonTitle.take(200),
                    "sourceTitle" to entity.sourceTitle.take(200),
                    "excerpt" to entity.excerpt.take(1000),
                    "tagType" to entity.tagType.take(64),
                    "note" to entity.note.take(2000),
                    "createdAtEpochMs" to entity.createdAtEpochMs.coerceAtLeast(0L),
                    "updatedAtEpochMs" to entity.updatedAtEpochMs.coerceAtLeast(entity.createdAtEpochMs)
                )
                col.document(entity.annotationId).set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun deleteAnnotation(userId: String, annotationId: String): Result<Unit> {
        val path = "users/$userId/annotations/$annotationId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user changed; refusing cross-user delete." }
            db.collection("users")
                .document(uid)
                .collection("annotations")
                .document(annotationId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    suspend fun fetchThesisDefenses(userId: String): Result<List<ThesisDefenseCloud>> {
        val path = "users/$userId/thesisDefenses"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val snap = db.collection("users").document(uid).collection("thesisDefenses").get().await()
            Result.success(snap.documents.mapNotNull { it.toObject(ThesisDefenseCloud::class.java) })
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, path)
            Result.failure(e)
        }
    }

    suspend fun upsertThesisDefenses(userId: String, items: List<ThesisDefenseEntity>): Result<Unit> {
        val path = "users/$userId/thesisDefenses"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val col = db.collection("users").document(uid).collection("thesisDefenses")
            items.forEach { entity ->
                val payload = mapOf(
                    "eraId" to entity.eraId,
                    "bestRigorScore" to entity.bestRigorScore.coerceIn(0, 100),
                    "attempts" to entity.attempts.coerceIn(1, 1000),
                    "completedAtEpochMs" to entity.completedAtEpochMs.coerceAtLeast(0L),
                    "selectedClaimId" to entity.selectedClaimId.take(128),
                    "selectedEvidenceId" to entity.selectedEvidenceId.take(128),
                    "selectedRebuttalId" to entity.selectedRebuttalId.take(128),
                    "updatedAtEpochMs" to entity.completedAtEpochMs.coerceAtLeast(0L)
                )
                col.document(entity.eraId).set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }
}
