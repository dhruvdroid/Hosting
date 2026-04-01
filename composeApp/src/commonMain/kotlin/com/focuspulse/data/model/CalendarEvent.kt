package com.focuspulse.data.model

import kotlinx.datetime.Instant
import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class CalendarEvent(
    val id: String,
    val googleEventId: String,
    val title: String,
    val description: String? = null,
    val startTime: Instant,
    val endTime: Instant,
    val durationMinutes: Int,
    val isCreatedByUser: Boolean,
    val rsvpStatus: RsvpStatus,
    val categoryId: String? = null,
    val suggestedCategoryId: String? = null,
    val isCompleted: Boolean = false,
    val actualMinutesSpent: Int? = null,
    val syncedAt: Instant,
) {
    val isTracked: Boolean
        get() = isCreatedByUser || rsvpStatus == RsvpStatus.ACCEPTED
}

@Serializable
enum class RsvpStatus {
    ACCEPTED,
    DECLINED,
    TENTATIVE,
    NEEDS_ACTION;

    companion object {
        fun fromGoogleStatus(status: String?): RsvpStatus = when (status?.lowercase()) {
            "accepted" -> ACCEPTED
            "declined" -> DECLINED
            "tentative" -> TENTATIVE
            else -> NEEDS_ACTION
        }
    }
}
