package com.focuspulse.domain.usecase

import com.focuspulse.data.model.WeeklySummary
import com.focuspulse.data.repository.CategoryRepository
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.LocalDate
import kotlinx.datetime.plus

class GetWeeklySummaryUseCase(
    private val getDailySummary: GetDailySummaryUseCase,
    private val categoryRepository: CategoryRepository,
) {
    fun execute(weekStart: LocalDate): WeeklySummary {
        val categories = categoryRepository.categories.value
        val weekEnd = weekStart.plus(DatePeriod(days = 6))

        val dailySummaries = (0 until 7).map { dayOffset ->
            val date = weekStart.plus(DatePeriod(days = dayOffset))
            getDailySummary.execute(date)
        }

        val totalMinutes = dailySummaries.sumOf { it.totalPlannedMinutes }
        val totalFocusHours = totalMinutes / 60f

        val categoryDistribution = categories.associateWith { category ->
            val categoryMinutes = dailySummaries.sumOf { daily ->
                daily.categoryBreakdown[category] ?: 0
            }
            if (totalMinutes > 0) (categoryMinutes.toFloat() / totalMinutes) * 100f else 0f
        }

        val targetVsActual = categories.associateWith { category ->
            val actual = categoryDistribution[category] ?: 0f
            category.targetPercentage to actual
        }

        val avgCompletionRate = if (dailySummaries.isNotEmpty()) {
            dailySummaries.map { it.completionRate }.average().toFloat()
        } else 0f

        return WeeklySummary(
            weekStart = weekStart,
            weekEnd = weekEnd,
            dailySummaries = dailySummaries,
            categoryDistribution = categoryDistribution,
            targetVsActual = targetVsActual,
            totalFocusHours = totalFocusHours,
            avgCompletionRate = avgCompletionRate,
        )
    }
}
