package com.focuspulse.data.repository

import com.focuspulse.data.model.CalendarEvent
import com.focuspulse.data.model.GoogleCalendarEvent
import com.focuspulse.data.model.RsvpStatus
import com.focuspulse.data.remote.GoogleCalendarApi
import com.focuspulse.data.remote.GoogleAuthProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.toLocalDateTime

class CalendarRepository(
    private val calendarApi: GoogleCalendarApi,
    private val authProvider: GoogleAuthProvider,
) {
    private val _events = MutableStateFlow<List<CalendarEvent>>(emptyList())
    val events: StateFlow<List<CalendarEvent>> = _events.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    suspend fun syncEvents(date: LocalDate) {
        _isLoading.value = true
        try {
            val tz = TimeZone.currentSystemDefault()
            val startOfDay = date.atStartOfDayIn(tz)
            val endOfDay = date.plus(kotlinx.datetime.DatePeriod(days = 1)).atStartOfDayIn(tz)

            val googleEvents = calendarApi.getAllEvents(
                timeMin = startOfDay.toString(),
                timeMax = endOfDay.toString(),
            )

            val userEmail = authProvider.getUserEmail() ?: return
            val mapped = googleEvents.mapNotNull { it.toCalendarEvent(userEmail) }
            _events.value = mapped
        } finally {
            _isLoading.value = false
        }
    }

    suspend fun syncEventsForWeek(weekStart: LocalDate) {
        _isLoading.value = true
        try {
            val tz = TimeZone.currentSystemDefault()
            val startOfWeek = weekStart.atStartOfDayIn(tz)
            val endOfWeek = weekStart.plus(kotlinx.datetime.DatePeriod(days = 7)).atStartOfDayIn(tz)

            val googleEvents = calendarApi.getAllEvents(
                timeMin = startOfWeek.toString(),
                timeMax = endOfWeek.toString(),
            )

            val userEmail = authProvider.getUserEmail() ?: return
            val mapped = googleEvents.mapNotNull { it.toCalendarEvent(userEmail) }
            _events.value = mapped
        } finally {
            _isLoading.value = false
        }
    }

    fun updateEvent(event: CalendarEvent) {
        _events.value = _events.value.map {
            if (it.id == event.id) event else it
        }
    }

    fun getEventById(eventId: String): CalendarEvent? {
        return _events.value.find { it.id == eventId }
    }

    fun getTrackedEvents(): List<CalendarEvent> {
        return _events.value.filter { it.isTracked }
    }

    fun getEventsForDate(date: LocalDate): List<CalendarEvent> {
        val tz = TimeZone.currentSystemDefault()
        return _events.value.filter { event ->
            val eventDate = event.startTime.toLocalDateTime(tz).date
            eventDate == date && event.isTracked
        }
    }

    private fun GoogleCalendarEvent.toCalendarEvent(userEmail: String): CalendarEvent? {
        val startDateTime = start?.dateTime ?: return null
        val endDateTime = end?.dateTime ?: return null

        val startInstant = Instant.parse(startDateTime)
        val endInstant = Instant.parse(endDateTime)
        val durationMinutes = ((endInstant - startInstant).inWholeMinutes).toInt()

        val isCreatedByUser = creator?.isSelf == true || creator?.email == userEmail
        val selfAttendee = attendees.find { it.isSelf || it.email == userEmail }
        val rsvpStatus = RsvpStatus.fromGoogleStatus(selfAttendee?.responseStatus)

        return CalendarEvent(
            id = id,
            googleEventId = id,
            title = summary ?: "Untitled Event",
            description = description,
            startTime = startInstant,
            endTime = endInstant,
            durationMinutes = durationMinutes,
            isCreatedByUser = isCreatedByUser,
            rsvpStatus = rsvpStatus,
            syncedAt = Clock.System.now(),
        )
    }
}
