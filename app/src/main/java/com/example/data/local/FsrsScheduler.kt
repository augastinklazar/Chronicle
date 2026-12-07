package com.example.data.local

import kotlin.math.max
import kotlin.math.pow
import kotlin.math.roundToInt

enum class FsrsRating(val grade: Int, val label: String) {
    AGAIN(1, "Again"),
    HARD(2, "Hard"),
    GOOD(3, "Good"),
    EASY(4, "Easy")
}

data class FsrsScheduleResult(
    val newStability: Double,
    val newDifficulty: Double,
    val intervalDays: Int,
    val nextReviewEpochDay: Int,
    val lapses: Int,
    val reps: Int
)

/**
 * Lightweight, faithful FSRS-4.5 power-law forgetting curve & stability update engine
 * powering Chronicle 10x's Personal Codex spaced-repetition retention loop offline.
 */
object FsrsScheduler {
    private const val DECAY = -0.5
    private const val FACTOR = 19.0 / 81.0 // R(S, S) = 0.90 desired retention
    private const val TARGET_RETENTION = 0.90

    fun retrievability(elapsedDays: Double, stability: Double): Double {
        if (stability <= 0.0) return 0.0
        if (elapsedDays <= 0.0) return 1.0
        return (1.0 + FACTOR * elapsedDays / stability).pow(DECAY).coerceIn(0.0, 1.0)
    }

    fun review(
        currentStability: Double,
        currentDifficulty: Double,
        elapsedDays: Int,
        currentLapses: Int,
        currentReps: Int,
        rating: FsrsRating,
        todayEpochDay: Int
    ): FsrsScheduleResult {
        val safeElapsed = max(0, elapsedDays).toDouble()
        val r = retrievability(safeElapsed, max(0.5, currentStability))

        // Update Difficulty D in [1.0, 10.0] with mean reversion toward 5.0
        val deltaD = -(rating.grade - 3) * 0.65
        val rawD = currentDifficulty + deltaD
        val nextD = (0.85 * rawD + 0.15 * 5.0).coerceIn(1.0, 10.0)

        val (nextS, nextLapses) = if (rating == FsrsRating.AGAIN) {
            val postLapseS = max(0.6, currentStability * 0.35)
            postLapseS to (currentLapses + 1)
        } else {
            val baseGrowth = if (currentReps == 0) {
                when (rating) {
                    FsrsRating.HARD -> 1.5
                    FsrsRating.GOOD -> 3.0
                    FsrsRating.EASY -> 6.0
                    FsrsRating.AGAIN -> 0.5
                }
            } else {
                val difficultyFactor = (11.0 - nextD) * 0.22
                val retrievabilityBonus = (1.0 - r) * 1.45 + 1.0
                val ratingMult = when (rating) {
                    FsrsRating.HARD -> 0.80
                    FsrsRating.GOOD -> 1.00
                    FsrsRating.EASY -> 1.35
                    FsrsRating.AGAIN -> 0.35
                }
                currentStability * (1.0 + difficultyFactor * retrievabilityBonus * ratingMult)
            }
            baseGrowth.coerceIn(0.6, 365.0) to currentLapses
        }

        // Solve R(t, S) = TARGET_RETENTION -> t = S * (R^(1/DECAY) - 1) / FACTOR
        val rawInterval = nextS * (TARGET_RETENTION.pow(1.0 / DECAY) - 1.0) / FACTOR
        val intervalDays = when (rating) {
            FsrsRating.AGAIN -> 1
            else -> max(1, rawInterval.roundToInt())
        }

        return FsrsScheduleResult(
            newStability = nextS,
            newDifficulty = nextD,
            intervalDays = intervalDays,
            nextReviewEpochDay = todayEpochDay + intervalDays,
            lapses = nextLapses,
            reps = currentReps + 1
        )
    }
}
