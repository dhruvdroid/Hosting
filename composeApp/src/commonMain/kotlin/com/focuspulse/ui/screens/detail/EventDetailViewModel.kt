package com.focuspulse.ui.screens.detail

import androidx.lifecycle.ViewModel
import com.focuspulse.data.model.CalendarEvent
import com.focuspulse.data.model.Category
import com.focuspulse.data.repository.CalendarRepository
import com.focuspulse.data.repository.CategoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class EventDetailUiState(
    val event: CalendarEvent? = null,
    val categories: List<Category> = emptyList(),
    val selectedCategoryId: String? = null,
    val actualMinutes: Int? = null,
    val isCompleted: Boolean = false,
)

class EventDetailViewModel(
    private val calendarRepository: CalendarRepository,
    private val categoryRepository: CategoryRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(EventDetailUiState())
    val uiState: StateFlow<EventDetailUiState> = _uiState.asStateFlow()

    fun loadEvent(eventId: String) {
        val event = calendarRepository.getEventById(eventId) ?: return
        _uiState.value = EventDetailUiState(
            event = event,
            categories = categoryRepository.categories.value,
            selectedCategoryId = event.categoryId ?: event.suggestedCategoryId,
            actualMinutes = event.actualMinutesSpent,
            isCompleted = event.isCompleted,
        )
    }

    fun selectCategory(categoryId: String) {
        _uiState.value = _uiState.value.copy(selectedCategoryId = categoryId)
        saveChanges()
    }

    fun setActualMinutes(minutes: Int?) {
        _uiState.value = _uiState.value.copy(actualMinutes = minutes)
        saveChanges()
    }

    fun toggleCompletion() {
        _uiState.value = _uiState.value.copy(isCompleted = !_uiState.value.isCompleted)
        saveChanges()
    }

    private fun saveChanges() {
        val event = _uiState.value.event ?: return
        val updated = event.copy(
            categoryId = _uiState.value.selectedCategoryId,
            actualMinutesSpent = _uiState.value.actualMinutes,
            isCompleted = _uiState.value.isCompleted,
        )
        calendarRepository.updateEvent(updated)
        _uiState.value = _uiState.value.copy(event = updated)
    }
}
