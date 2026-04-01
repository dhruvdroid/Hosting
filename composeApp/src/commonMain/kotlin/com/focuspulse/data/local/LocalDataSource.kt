package com.focuspulse.data.local

import com.focuspulse.data.model.CalendarEvent
import com.focuspulse.data.model.Category
import com.focuspulse.data.model.RsvpStatus
import kotlinx.datetime.Instant

class LocalDataSource(driverFactory: DatabaseDriverFactory) {

    private val database = FocusPulseDatabase(driverFactory.createDriver())
    private val queries = database.focusPulseQueries

    // --- Events ---

    fun getEventsByDateRange(startTime: String, endTime: String): List<CalendarEvent> {
        return queries.selectTrackedEventsByDateRange(startTime, endTime)
            .executeAsList()
            .map { it.toCalendarEvent() }
    }

    fun getEventById(id: String): CalendarEvent? {
        return queries.selectEventById(id)
            .executeAsOneOrNull()
            ?.toCalendarEvent()
    }

    fun insertEvent(event: CalendarEvent) {
        queries.insertEvent(
            id = event.id,
            googleEventId = event.googleEventId,
            title = event.title,
            description = event.description,
            startTime = event.startTime.toString(),
            endTime = event.endTime.toString(),
            durationMinutes = event.durationMinutes.toLong(),
            isCreatedByUser = if (event.isCreatedByUser) 1L else 0L,
            rsvpStatus = event.rsvpStatus.name,
            categoryId = event.categoryId,
            suggestedCategoryId = event.suggestedCategoryId,
            isCompleted = if (event.isCompleted) 1L else 0L,
            actualMinutesSpent = event.actualMinutesSpent?.toLong(),
            syncedAt = event.syncedAt.toString(),
        )
    }

    fun updateEventCategory(id: String, categoryId: String?, suggestedCategoryId: String?) {
        queries.updateEventCategory(
            categoryId = categoryId,
            suggestedCategoryId = suggestedCategoryId,
            id = id,
        )
    }

    fun updateEventCompletion(id: String, isCompleted: Boolean, actualMinutesSpent: Int?) {
        queries.updateEventCompletion(
            isCompleted = if (isCompleted) 1L else 0L,
            actualMinutesSpent = actualMinutesSpent?.toLong(),
            id = id,
        )
    }

    fun deleteEventsBefore(syncedAt: String) {
        queries.deleteEventsBefore(syncedAt)
    }

    // --- Categories ---

    fun getAllCategories(): List<Category> {
        return queries.selectAllCategories()
            .executeAsList()
            .map { it.toCategory() }
    }

    fun insertCategory(category: Category) {
        queries.insertCategory(
            id = category.id,
            name = category.name,
            targetPercentage = category.targetPercentage.toLong(),
            color = category.color,
            keywords = category.keywords.joinToString(","),
            isDefault = if (category.isDefault) 1L else 0L,
        )
    }

    fun deleteCategory(id: String) {
        queries.deleteCategory(id)
    }

    // --- Mappers ---

    private fun CalendarEventEntity.toCalendarEvent(): CalendarEvent {
        return CalendarEvent(
            id = id,
            googleEventId = googleEventId,
            title = title,
            description = description,
            startTime = Instant.parse(startTime),
            endTime = Instant.parse(endTime),
            durationMinutes = durationMinutes.toInt(),
            isCreatedByUser = isCreatedByUser == 1L,
            rsvpStatus = RsvpStatus.valueOf(rsvpStatus),
            categoryId = categoryId,
            suggestedCategoryId = suggestedCategoryId,
            isCompleted = isCompleted == 1L,
            actualMinutesSpent = actualMinutesSpent?.toInt(),
            syncedAt = Instant.parse(syncedAt),
        )
    }

    private fun CategoryEntity.toCategory(): Category {
        return Category(
            id = id,
            name = name,
            targetPercentage = targetPercentage.toInt(),
            color = color,
            keywords = keywords.split(",").filter { it.isNotBlank() },
            isDefault = isDefault == 1L,
        )
    }
}
