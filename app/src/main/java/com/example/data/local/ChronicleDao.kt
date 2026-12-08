package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ChronicleDao {
    @Query("SELECT * FROM lesson_progress")
    fun observeAllProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress")
    suspend fun getAllProgressOnce(): List<LessonProgressEntity>

    @Query("SELECT * FROM lesson_progress WHERE lessonId = :lessonId LIMIT 1")
    suspend fun getProgressById(lessonId: String): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(progress: LessonProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllProgress(progressList: List<LessonProgressEntity>)

    @Query("UPDATE lesson_progress SET needsCloudSync = 0")
    suspend fun markAllSynced()

    @Query("SELECT * FROM user_stats WHERE id = 1")
    fun observeUserStats(): Flow<UserStatsEntity?>

    @Query("SELECT * FROM user_stats WHERE id = 1")
    suspend fun getUserStatsOnce(): UserStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserStats(stats: UserStatsEntity)

    @Query("SELECT * FROM bookmarked_sources ORDER BY savedAtEpochMs DESC")
    fun observeBookmarkedSources(): Flow<List<BookmarkedSourceEntity>>

    @Query("SELECT * FROM bookmarked_sources")
    suspend fun getBookmarkedSourcesOnce(): List<BookmarkedSourceEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBookmark(bookmark: BookmarkedSourceEntity)

    @Query("DELETE FROM bookmarked_sources WHERE sourceCardId = :sourceCardId")
    suspend fun deleteBookmark(sourceCardId: String)

    // --- Chronicle 10x: FSRS Personal Codex ---
    @Query("SELECT * FROM codex_memory ORDER BY nextReviewEpochDay ASC, stability ASC")
    fun observeCodexMemories(): Flow<List<CodexMemoryEntity>>

    @Query("SELECT * FROM codex_memory")
    suspend fun getAllCodexMemoriesOnce(): List<CodexMemoryEntity>

    @Query("SELECT * FROM codex_memory WHERE conceptId = :conceptId LIMIT 1")
    suspend fun getCodexMemoryById(conceptId: String): CodexMemoryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCodexMemory(memory: CodexMemoryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllCodexMemories(memories: List<CodexMemoryEntity>)

    // --- Chronicle 10x: Causal Links ---
    @Query("SELECT * FROM causal_links ORDER BY unlockedAtEpochMs DESC")
    fun observeCausalLinks(): Flow<List<CausalLinkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCausalLinks(links: List<CausalLinkEntity>)

    // --- Chronicle 10x: Primary Source Forensic Notebook ---
    @Query("SELECT * FROM source_annotations ORDER BY createdAtEpochMs DESC")
    fun observeSourceAnnotations(): Flow<List<SourceAnnotationEntity>>

    @Query("SELECT * FROM source_annotations")
    suspend fun getAllSourceAnnotationsOnce(): List<SourceAnnotationEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSourceAnnotation(annotation: SourceAnnotationEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllSourceAnnotations(annotations: List<SourceAnnotationEntity>)

    @Query("DELETE FROM source_annotations WHERE annotationId = :annotationId")
    suspend fun deleteSourceAnnotation(annotationId: String)

    // --- Chronicle 10x: 5-Axis Mastery Telemetry ---
    @Query("SELECT * FROM mastery_telemetry WHERE id = 1")
    fun observeMasteryTelemetry(): Flow<MasteryTelemetryEntity?>

    @Query("SELECT * FROM mastery_telemetry WHERE id = 1")
    suspend fun getMasteryTelemetryOnce(): MasteryTelemetryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMasteryTelemetry(telemetry: MasteryTelemetryEntity)

    // --- Chronicle 10x: Thesis Defenses (Anti-Farm & Best Rigor Tracking) ---
    @Query("SELECT * FROM thesis_defenses")
    fun observeAllThesisDefenses(): Flow<List<ThesisDefenseEntity>>

    @Query("SELECT * FROM thesis_defenses")
    suspend fun getAllThesisDefensesOnce(): List<ThesisDefenseEntity>

    @Query("SELECT * FROM thesis_defenses WHERE eraId = :eraId LIMIT 1")
    suspend fun getThesisDefenseByEra(eraId: String): ThesisDefenseEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertThesisDefense(defense: ThesisDefenseEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllThesisDefenses(defenses: List<ThesisDefenseEntity>)
}
