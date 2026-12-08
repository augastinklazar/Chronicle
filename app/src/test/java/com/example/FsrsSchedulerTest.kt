package com.example

import com.example.data.local.FsrsRating
import com.example.data.local.FsrsScheduler
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FsrsSchedulerTest {

    @Test
    fun `initial review when reps is zero uses canonical FSRS-4_5 w0 through w5`() {
        val today = 20_000
        val again = FsrsScheduler.review(
            currentStability = 1.0,
            currentDifficulty = 5.0,
            elapsedDays = 0,
            currentLapses = 0,
            currentReps = 0,
            rating = FsrsRating.AGAIN,
            todayEpochDay = today
        )
        val hard = FsrsScheduler.review(1.0, 5.0, 0, 0, 0, FsrsRating.HARD, today)
        val good = FsrsScheduler.review(1.0, 5.0, 0, 0, 0, FsrsRating.GOOD, today)
        val easy = FsrsScheduler.review(1.0, 5.0, 0, 0, 0, FsrsRating.EASY, today)

        assertEquals(FsrsScheduler.WEIGHTS[0], again.newStability, 1e-4)
        assertEquals(FsrsScheduler.WEIGHTS[1], hard.newStability, 1e-4)
        assertEquals(FsrsScheduler.WEIGHTS[2], good.newStability, 1e-4)
        assertEquals(FsrsScheduler.WEIGHTS[3], easy.newStability, 1e-4)

        assertTrue("Expected S0(Again) < S0(Hard)", again.newStability < hard.newStability)
        assertTrue("Expected S0(Hard) < S0(Good)", hard.newStability < good.newStability)
        assertTrue("Expected S0(Good) < S0(Easy)", good.newStability < easy.newStability)

        assertEquals(1, again.lapses)
        assertEquals(0, good.lapses)
        assertEquals(1, good.reps)
        assertEquals(FsrsScheduler.initialDifficulty(FsrsRating.GOOD), good.newDifficulty, 1e-4)
        assertTrue(again.intervalDays <= hard.intervalDays)
        assertTrue(hard.intervalDays <= good.intervalDays)
        assertTrue(good.intervalDays < easy.intervalDays)
    }

    @Test
    fun `retrievability follows power-law decay with 90 percent retention at t equals S`() {
        val stability = 10.0
        assertEquals(1.0, FsrsScheduler.retrievability(0.0, stability), 1e-6)
        assertEquals(0.90, FsrsScheduler.retrievability(stability, stability), 1e-4)
        assertTrue(
            "Retrievability must decrease as elapsed days increase",
            FsrsScheduler.retrievability(20.0, stability) < FsrsScheduler.retrievability(10.0, stability)
        )
    }

    @Test
    fun `subsequent review grows stability across Hard Good Easy and resets on lapse`() {
        val today = 20_050
        val priorS = 6.0
        val priorD = 5.2

        val lapse = FsrsScheduler.review(priorS, priorD, 6, 0, 2, FsrsRating.AGAIN, today)
        val hard = FsrsScheduler.review(priorS, priorD, 6, 0, 2, FsrsRating.HARD, today)
        val good = FsrsScheduler.review(priorS, priorD, 6, 0, 2, FsrsRating.GOOD, today)
        val easy = FsrsScheduler.review(priorS, priorD, 6, 0, 2, FsrsRating.EASY, today)

        assertEquals(1, lapse.lapses)
        assertEquals(1, lapse.intervalDays)
        assertTrue("Lapse must reduce stability", lapse.newStability < priorS)

        assertEquals(0, hard.lapses)
        assertEquals(0, good.lapses)
        assertEquals(0, easy.lapses)

        assertTrue("Hard recall should grow stability", hard.newStability > priorS)
        assertTrue("Good should grow faster than Hard", good.newStability > hard.newStability)
        assertTrue("Easy should grow faster than Good", easy.newStability > good.newStability)

        assertTrue(hard.intervalDays < good.intervalDays)
        assertTrue(good.intervalDays < easy.intervalDays)
        assertEquals(today + good.intervalDays, good.nextReviewEpochDay)
    }

    @Test
    fun `difficulty stays strictly clamped within 1_0 to 10_0 across repeated extreme ratings`() {
        var dHigh = 9.5
        var sHigh = 4.0
        var dLow = 1.5
        var sLow = 4.0
        val today = 20_100

        repeat(15) { step ->
            val resAgain = FsrsScheduler.review(sHigh, dHigh, 2, step, step + 1, FsrsRating.AGAIN, today + step)
            dHigh = resAgain.newDifficulty
            sHigh = resAgain.newStability
            assertTrue("Difficulty exceeded upper bound 10.0: $dHigh", dHigh in 1.0..10.0)

            val resEasy = FsrsScheduler.review(sLow, dLow, 5, 0, step + 1, FsrsRating.EASY, today + step)
            dLow = resEasy.newDifficulty
            sLow = resEasy.newStability
            assertTrue("Difficulty dropped below lower bound 1.0: $dLow", dLow in 1.0..10.0)
        }
    }
}
