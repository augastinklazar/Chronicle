package com.example.ui.theme

import android.content.Context
import android.provider.Settings
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.runtime.compositionLocalOf

/**
 * CompositionLocal propagating system reduced-motion preference across all animated surfaces,
 * AGSL shaders, spring presses, and transitions.
 */
val LocalReducedMotion = compositionLocalOf { false }

/**
 * Reads Android's global animator duration scale safely.
 * Returns `true` when system animations are disabled (`scale == 0f`), and safely returns `false`
 * on error (including Robolectric unit-test environments).
 */
fun Context.isSystemReducedMotion(): Boolean = try {
    Settings.Global.getFloat(
        contentResolver,
        Settings.Global.ANIMATOR_DURATION_SCALE,
        1f
    ) == 0f
} catch (_: Throwable) {
    false
}

/**
 * Unified kinetic token system for Chronicle's Obsidian Dark editorial exhibition UI.
 */
object ChronicleMotion {
    fun <T> spatialSpring(): SpringSpec<T> = spring(
        dampingRatio = 0.88f,
        stiffness = 380f
    )

    fun <T> expressiveSpring(): SpringSpec<T> = spring(
        dampingRatio = Spring.DampingRatioLowBouncy,
        stiffness = Spring.StiffnessMediumLow
    )

    fun <T> snappySpring(): SpringSpec<T> = spring(
        dampingRatio = 0.72f,
        stiffness = 620f
    )

    fun <T> effectFast(): TweenSpec<T> = tween(
        durationMillis = 180,
        easing = FastOutSlowInEasing
    )

    fun <T> effectStandard(): TweenSpec<T> = tween(
        durationMillis = 280,
        easing = FastOutSlowInEasing
    )

    fun <T> effectSlow(): TweenSpec<T> = tween(
        durationMillis = 560,
        easing = FastOutSlowInEasing
    )

    const val PRESS_SCALE_CARD = 0.98f
    const val PRESS_SCALE_BUTTON = 0.965f
    const val PRESS_SCALE_CHIP = 0.95f
    const val STAGGER_ITEM_MS = 42L
    const val STAGGER_CAP_INDEX = 6
}
