package com.focuspulse.domain.usecase

import com.focuspulse.data.model.DailySummary
import com.focuspulse.data.repository.CalendarRepository
import com.focuspulse.data.repository.CategoryRepository
import kotlinx.datetime.LocalDate

class GetDailySummaryUseCase(
    private val calendarRepository: CalendarRepository,
    private val categoryRepository: CategoryRepository,
) {
    fun execute(date: LocalDate): DailySummary {
        val events = calendarRepository.getEventsForDate(date)
        val categories = categoryRepository.categories.value

        val totalPlanned = events.sumOf { it.durationMinutes }
        val completedEvents = events.filter { it.isCompleted }
        val totalCompleted = completedEvents.sumOf {
            it.actualMinutesSpent ?: it.durationMinutes
        }

        val categoryBreakdown = categories.associateWith { category ->
            events
                .filter { (it.categoryId ?: it.suggestedCategoryId) == category.id }
                .sumOf { it.durationMinutes }
        }.filter { it.value > 0 }

        val completionRate = if (events.isNotEmpty()) {
            completedEvents.size.toFloat() / events.size
        } else 0f

        return DailySummary(
            date = date,
            totalPlannedMinutes = totalPlanned,
            totalCompletedMinutes = totalCompleted,
            categoryBreakdown = categoryBreakdown,
            completionRate = completionRate,
            events = events,
        )
    }
}
