package com.focuspulse.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GoogleCalendarEventList(
    val items: List<GoogleCalendarEvent> = emptyList(),
    val nextPageToken: String? = null,
)

@Serializable
data class GoogleCalendarEvent(
    val id: String,
    val summary: String? = null,
    val description: String? = null,
    val start: GoogleEventDateTime? = null,
    val end: GoogleEventDateTime? = null,
    val creator: GoogleEventPerson? = null,
    val organizer: GoogleEventPerson? = null,
    val attendees: List<GoogleEventAttendee> = emptyList(),
    val status: String? = null,
)

@Serializable
data class GoogleEventDateTime(
    val dateTime: String? = null,
    val date: String? = null,
    val timeZone: String? = null,
)

@Serializable
data class GoogleEventPerson(
    val email: String? = null,
    @SerialName("self")
    val isSelf: Boolean = false,
)

@Serializable
data class GoogleEventAttendee(
    val email: String? = null,
    val responseStatus: String? = null,
    @SerialName("self")
    val isSelf: Boolean = false,
)
