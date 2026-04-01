package com.focuspulse.domain.usecase

import com.focuspulse.data.model.CalendarEvent
import com.focuspulse.data.repository.CalendarRepository
import com.focuspulse.data.repository.CategoryRepository
import com.focuspulse.domain.categorizer.EventCategorizer
import kotlinx.datetime.LocalDate

class SyncCalendarUseCase(
    private val calendarRepository: CalendarRepository,
    private val categoryRepository: CategoryRepository,
    private val categorizer: EventCategorizer,
) {
    suspend fun syncDay(date: LocalDate) {
        calendarRepository.syncEvents(date)
        autoCategorizeNewEvents()
    }

    suspend fun syncWeek(weekStart: LocalDate) {
        calendarRepository.syncEventsForWeek(weekStart)
        autoCategorizeNewEvents()
    }

    private fun autoCategorizeNewEvents() {
        val categories = categoryRepository.categories.value
        val events = calendarRepository.getTrackedEvents()

        events.filter { it.suggestedCategoryId == null }.forEach { event ->
            val suggested = categorizer.suggestCategory(event.title, categories)
            if (suggested != null) {
                calendarRepository.updateEvent(
                    event.copy(suggestedCategoryId = suggested.id)
                )
            }
        }
    }
}
