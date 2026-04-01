package com.focuspulse.data.remote

import com.focuspulse.data.model.GoogleCalendarEvent
import com.focuspulse.data.model.GoogleCalendarEventList
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter

class GoogleCalendarApi(
    private val httpClient: HttpClient,
    private val authProvider: GoogleAuthProvider,
) {
    companion object {
        private const val BASE_URL = "https://www.googleapis.com/calendar/v3"
    }

    suspend fun getEvents(
        calendarId: String = "primary",
        timeMin: String,
        timeMax: String,
        pageToken: String? = null,
    ): GoogleCalendarEventList {
        val token = authProvider.getAccessToken()
            ?: throw IllegalStateException("Not authenticated")

        return httpClient.get("$BASE_URL/calendars/$calendarId/events") {
            header("Authorization", "Bearer $token")
            parameter("timeMin", timeMin)
            parameter("timeMax", timeMax)
            parameter("singleEvents", true)
            parameter("orderBy", "startTime")
            parameter("maxResults", 250)
            pageToken?.let { parameter("pageToken", it) }
        }.body()
    }

    suspend fun getAllEvents(
        calendarId: String = "primary",
        timeMin: String,
        timeMax: String,
    ): List<GoogleCalendarEvent> {
        val allEvents = mutableListOf<GoogleCalendarEvent>()
        var pageToken: String? = null

        do {
            val response = getEvents(calendarId, timeMin, timeMax, pageToken)
            allEvents.addAll(response.items)
            pageToken = response.nextPageToken
        } while (pageToken != null)

        return allEvents
    }
}
