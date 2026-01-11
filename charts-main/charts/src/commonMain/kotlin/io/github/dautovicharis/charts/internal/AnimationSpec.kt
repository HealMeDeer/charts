package io.github.dautovicharis.charts.internal

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes

internal object AnimationSpec {

    private fun duration(
        index: Int,
        duration: Int = ANIMATION_DURATION,
        offset: Int = ANIMATION_OFFSET
    ): Int {
        return duration + offset * index
    }

    fun lineChart() = infiniteRepeatable<Float>(
        animation = keyframes {
            durationMillis = ANIMATION_CYCLE
            0f at 0 with LinearEasing
            ANIMATION_TARGET at ANIMATION_DURATION_LINE with LinearEasing
            ANIMATION_TARGET at ANIMATION_CYCLE
        },
        repeatMode = RepeatMode.Restart
    )

    fun barChart(index: Int) = infiniteRepeatable<Float>(
        animation = keyframes {
            durationMillis = ANIMATION_CYCLE
            0f at 0 with LinearEasing
            val activeDuration = duration(index = index)
            ANIMATION_TARGET at activeDuration with LinearEasing
            ANIMATION_TARGET at ANIMATION_CYCLE
        },
        repeatMode = RepeatMode.Restart
    )

    fun stackedBar(index: Int) = infiniteRepeatable<Float>(
        animation = keyframes {
            durationMillis = ANIMATION_CYCLE
            0f at 0 with LinearEasing
            val activeDuration = duration(
                index = index,
                duration = ANIMATION_DURATION_BAR
            )
            ANIMATION_TARGET at activeDuration with LinearEasing
            ANIMATION_TARGET at ANIMATION_CYCLE
        },
        repeatMode = RepeatMode.Restart
    )

    fun pieChart(index: Int) = infiniteRepeatable<Float>(
        animation = keyframes {
            durationMillis = ANIMATION_CYCLE
            val delay = index * ANIMATION_OFFSET
            val activeDuration = duration(index = index)
            0f at 0
            0f at delay with LinearEasing
            ANIMATION_TARGET at (delay + activeDuration) with LinearEasing
            ANIMATION_TARGET at ANIMATION_CYCLE
        },
        repeatMode = RepeatMode.Restart
    )

    fun pieChartDonut() = infiniteRepeatable<Float>(
        animation = keyframes {
            durationMillis = ANIMATION_CYCLE
            0f at 0 with LinearEasing
            ANIMATION_TARGET at 900 with LinearEasing
            ANIMATION_TARGET at ANIMATION_CYCLE
        },
        repeatMode = RepeatMode.Restart
    )
}
