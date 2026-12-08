package com.example.data.local

import kotlin.math.exp
import kotlin.math.max
import kotlin.math.min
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
 * Standard FSRS-4.5 (17-weight) spaced-repetition scheduler powering Chronicle 10x's
 * offline-first Personal Codex retention loop.
 */
object FsrsScheduler {
    const val DECAY = -0.5
    const val FACTOR = 19.0 / 81.0 // Ensures R(S, S) = 0.90 desired retention
    const val DESIRED_RETENTION = 0.90

    // Canonical FSRS-4.5 17 default weights w[0..16]
    val WEIGHTS: DoubleArray = doubleArrayOf(
        0.4872,  // w0: Initial stability for Again
        1.4003,  // w1: Initial stability for Hard
        3.7145,  // w2: Initial stability for Good
        13.8206, // w3: Initial stability for Easy
        5.1618,  // w4: Initial difficulty base D0(Good)
        1.2298,  // w5: Initial difficulty grade slope
        0.8975,  // w6: Difficulty delta multiplier
        0.0310,  // w7: Mean reversion weight toward D0(Good)
        1.6474,  // w8: Recall stability exponent base
        0.1367,  // w9: Stability decay exponent on S
        1.0461,  // w10: Retrievability gain exponent
        2.1072,  // w11: Lapse stability base
        0.0793,  // w12: Lapse difficulty exponent
        0.3246,  // w13: Lapse prior-stability exponent
        1.5870,  // w14: Lapse retrievability exponent
        0.2272,  // w15: Hard rating penalty
        2.8755   // w16: Easy rating bonus
    )

    fun initialStability(rating: FsrsRating): Double =
        WEIGHTS[rating.grade - 1].coerceIn(0.1, 365.0)

    fun initialDifficulty(rating: FsrsRating): Double =
        (WEIGHTS[4] - (rating.grade - 3) * WEIGHTS[5]).coerceIn(1.0, 10.0)

    fun retrievability(elapsedDays: Double, stability: Double): Double {
        if (stability <= 0.0) return 0.0
        if (elapsedDays <= 0.0) return 1.0
        return (1.0 + FACTOR * elapsedDays / stability).pow(DECAY).coerceIn(0.0, 1.0)
    }

    fun nextIntervalDays(stability: Double, desiredRetention: Double = DESIRED_RETENTION): Int {
        val rawInterval = stability * (desiredRetention.pow(1.0 / DECAY) - 1.0) / FACTOR
        return max(1, rawInterval.roundToInt())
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

        val (nextS, nextD, nextLapses) = if (currentReps == 0) {
            val s0 = initialStability(rating)
            val d0 = initialDifficulty(rating)
            val lapses0 = if (rating == FsrsRating.AGAIN) currentLapses + 1 else currentLapses
            Triple(s0, d0, lapses0)
        } else {
            val safeS = max(0.1, currentStability)
            val safeD = currentDifficulty.coerceIn(1.0, 10.0)
            // Use at least 0.5 day effective elapsed during same-day review so rating differentiation holds
            val effectiveElapsed = if (safeElapsed == 0.0) 0.5 else safeElapsed
            val r = retrievability(effectiveElapsed, safeS)

            // Standard FSRS-4.5 mean-reverting difficulty update
            val d0Good = WEIGHTS[4].coerceIn(1.0, 10.0)
            val rawNextD = safeD - WEIGHTS[6] * (rating.grade - 3)
            val updatedD = (WEIGHTS[7] * d0Good + (1.0 - WEIGHTS[7]) * rawNextD).coerceIn(1.0, 10.0)

            if (rating == FsrsRating.AGAIN) {
                // Post-lapse stability S'_f(D, S, R)
                val lapseS = WEIGHTS[11] *
                    updatedD.pow(-WEIGHTS[12]) *
                    ((safeS + 1.0).pow(WEIGHTS[13]) - 1.0) *
                    exp(WEIGHTS[14] * (1.0 - r))
                val clampedLapseS = min(safeS, lapseS).coerceIn(0.1, 365.0)
                Triple(clampedLapseS, updatedD, currentLapses + 1)
            } else {
                // Post-recall stability S'_r(D, S, R, G)
                val hardPenalty = if (rating == FsrsRating.HARD) WEIGHTS[15] else 1.0
                val easyBonus = if (rating == FsrsRating.EASY) WEIGHTS[16] else 1.0
                val stabilityGain = exp(WEIGHTS[8]) *
                    (11.0 - updatedD) *
                    safeS.pow(-WEIGHTS[9]) *
                    (exp(WEIGHTS[10] * (1.0 - r)) - 1.0) *
                    hardPenalty *
                    easyBonus
                val recalledS = (safeS * (1.0 + stabilityGain)).coerceIn(0.1, 365.0)
                Triple(recalledS, updatedD, currentLapses)
            }
        }

        val interval = when (rating) {
            FsrsRating.AGAIN -> 1
            else -> nextIntervalDays(nextS, DESIRED_RETENTION)
        }

        return FsrsScheduleResult(
            newStability = nextS,
            newDifficulty = nextD,
            intervalDays = interval,
            nextReviewEpochDay = todayEpochDay + interval,
            lapses = nextLapses,
            reps = currentReps + 1
        )
    }
}
