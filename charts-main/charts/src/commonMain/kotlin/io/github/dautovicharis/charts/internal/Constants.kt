package io.github.dautovicharis.charts.internal

internal const val NO_SELECTION = -1
internal const val ANIMATION_TARGET = 1.0f

internal const val DEFAULT_SCALE = 1f
internal const val MAX_SCALE = 1.05f

// Animation Cycle (10 seconds)
internal const val ANIMATION_CYCLE = 10000

// Animation duration (Active time within the cycle)
internal const val ANIMATION_DURATION = 1000
internal const val ANIMATION_DURATION_BAR = 1500
internal const val ANIMATION_DURATION_LINE = 2000

// Animation duration offset
internal const val ANIMATION_OFFSET = 100

// Donut chart
internal const val DONUT_MIN_PERCENTAGE = 0f
internal const val DONUT_MAX_PERCENTAGE = 70f

internal object TestTags {
    const val CHART_ERROR = "ChartError"
    const val CHART_TITLE = "ChartTitle"
    const val PIE_CHART = "PieChart"
    const val BAR_CHART = "BarChart"
    const val STACKED_BAR_CHART = "StackedBarChart"
    const val LINE_CHART = "LineChart"
}
