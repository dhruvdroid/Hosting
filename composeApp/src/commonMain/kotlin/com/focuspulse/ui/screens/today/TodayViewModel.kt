package com.focuspulse.ui.screens.today

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.focuspulse.data.model.CalendarEvent
import com.focuspulse.data.model.Category
import com.focuspulse.data.model.DailySummary
import com.focuspulse.data.repository.CalendarRepository
import com.focuspulse.data.repository.CategoryRepository
import com.focuspulse.domain.usecase.GetDailySummaryUseCase
import com.focuspulse.domain.usecase.SyncCalendarUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.plus
import kotlinx.datetime.todayIn

data class TodayUiState(
    val selectedDate: LocalDate = Clock.System.todayIn(TimeZone.currentSystemDefault()),
    val events: List<CalendarEvent> = emptyList(),
    val categories: List<Category> = emptyList(),
    val dailySummary: DailySummary? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
)

class TodayViewModel(
    private val syncCalendar: SyncCalendarUseCase,
    private val getDailySummary: GetDailySummaryUseCase,
    private val calendarRepository: CalendarRepository,
    private val categoryRepository: CategoryRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(TodayUiState())
    val uiState: StateFlow<TodayUiState> = _uiState.asStateFlow()

    init {
        loadToday()
    }

    fun loadToday() {
        val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
        loadDate(today)
    }

    fun loadDate(date: LocalDate) {
        _uiState.value = _uiState.value.copy(selectedDate = date, isLoading = true)

        viewModelScope.launch {
            try {
                syncCalendar.syncDay(date)
                refreshState(date)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message,
                )
            }
        }
    }

    fun navigatePreviousDay() {
        val newDate = _uiState.value.selectedDate.minus(DatePeriod(days = 1))
        loadDate(newDate)
    }

    fun navigateNextDay() {
        val newDate = _uiState.value.selectedDate.plus(DatePeriod(days = 1))
        loadDate(newDate)
    }

    fun toggleEventCompletion(eventId: String) {
        val event = calendarRepository.getEventById(eventId) ?: return
        calendarRepository.updateEvent(event.copy(isCompleted = !event.isCompleted))
        refreshState(_uiState.value.selectedDate)
    }

    private fun refreshState(date: LocalDate) {
        val events = calendarRepository.getEventsForDate(date)
        val summary = getDailySummary.execute(date)

        _uiState.value = _uiState.value.copy(
            events = events,
            categories = categoryRepository.categories.value,
            dailySummary = summary,
            isLoading = false,
            error = null,
        )
    }
}
