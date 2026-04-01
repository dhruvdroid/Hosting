package com.focuspulse.ui.screens.week

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.focuspulse.data.model.Category
import com.focuspulse.data.model.WeeklySummary
import com.focuspulse.domain.usecase.GetWeeklySummaryUseCase
import com.focuspulse.domain.usecase.SyncCalendarUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.plus
import kotlinx.datetime.todayIn

data class WeeklyUiState(
    val weekStart: LocalDate = getMonday(Clock.System.todayIn(TimeZone.currentSystemDefault())),
    val summary: WeeklySummary? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
)

fun getMonday(date: LocalDate): LocalDate {
    val daysFromMonday = date.dayOfWeek.ordinal
    return date.minus(DatePeriod(days = daysFromMonday))
}

class WeeklySummaryViewModel(
    private val syncCalendar: SyncCalendarUseCase,
    private val getWeeklySummary: GetWeeklySummaryUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(WeeklyUiState())
    val uiState: StateFlow<WeeklyUiState> = _uiState.asStateFlow()

    init {
        loadWeek(_uiState.value.weekStart)
    }

    fun loadWeek(weekStart: LocalDate) {
        _uiState.value = _uiState.value.copy(weekStart = weekStart, isLoading = true)

        viewModelScope.launch {
            try {
                syncCalendar.syncWeek(weekStart)
                val summary = getWeeklySummary.execute(weekStart)
                _uiState.value = _uiState.value.copy(
                    summary = summary,
                    isLoading = false,
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message,
                )
            }
        }
    }

    fun navigatePreviousWeek() {
        val newStart = _uiState.value.weekStart.minus(DatePeriod(days = 7))
        loadWeek(newStart)
    }

    fun navigateNextWeek() {
        val newStart = _uiState.value.weekStart.plus(DatePeriod(days = 7))
        loadWeek(newStart)
    }

    fun getEmailBody(): String? {
        return _uiState.value.summary?.toEmailBody()
    }
}
