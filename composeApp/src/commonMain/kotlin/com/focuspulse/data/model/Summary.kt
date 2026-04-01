package com.focuspulse.data.model

import kotlinx.datetime.LocalDate

data class DailySummary(
    val date: LocalDate,
    val totalPlannedMinutes: Int,
    val totalCompletedMinutes: Int,
    val categoryBreakdown: Map<Category, Int>,
    val completionRate: Float,
    val events: List<CalendarEvent>,
)

data class WeeklySummary(
    val weekStart: LocalDate,
    val weekEnd: LocalDate,
    val dailySummaries: List<DailySummary>,
    val categoryDistribution: Map<Category, Float>,
    val targetVsActual: Map<Category, Pair<Int, Float>>,
    val totalFocusHours: Float,
    val avgCompletionRate: Float,
) {
    fun toEmailBody(): String {
        val sb = StringBuilder()
        sb.appendLine("Weekly Productivity Summary")
        sb.appendLine("$weekStart to $weekEnd")
        sb.appendLine("━━━━━━━━━━━━━━━━━━━━━━━━━━")
        sb.appendLine()
        sb.appendLine("Total Focus Hours: %.1f".format(totalFocusHours))
        sb.appendLine("Avg Completion Rate: %.0f%%".format(avgCompletionRate * 100))
        sb.appendLine()
        sb.appendLine("Category Breakdown:")
        targetVsActual.forEach { (category, pair) ->
            val (target, actual) = pair
            val indicator = if (actual >= target) "✓" else "△"
            sb.appendLine("  $indicator ${category.name}: %.0f%% (target: $target%)".format(actual))
        }
        sb.appendLine()
        sb.appendLine("Daily Breakdown:")
        dailySummaries.forEach { daily ->
            val hours = daily.totalPlannedMinutes / 60f
            val rate = daily.completionRate * 100
            sb.appendLine("  ${daily.date}: %.1fh planned, %.0f%% completed".format(hours, rate))
        }
        return sb.toString()
    }
}
