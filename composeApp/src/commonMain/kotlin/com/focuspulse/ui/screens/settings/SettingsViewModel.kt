package com.focuspulse.ui.screens.settings

import androidx.lifecycle.ViewModel
import com.focuspulse.data.model.Category
import com.focuspulse.data.remote.GoogleAuthProvider
import com.focuspulse.data.repository.CategoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class SettingsUiState(
    val categories: List<Category> = emptyList(),
    val editingCategory: Category? = null,
    val userEmail: String? = null,
)

class SettingsViewModel(
    private val categoryRepository: CategoryRepository,
    private val authProvider: GoogleAuthProvider,
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        refreshState()
    }

    fun addCategory(name: String, targetPercentage: Int, color: Long, keywords: List<String>) {
        val category = Category(
            id = name.lowercase().replace(" ", "_"),
            name = name,
            targetPercentage = targetPercentage,
            color = color,
            keywords = keywords,
        )
        categoryRepository.addCategory(category)
        refreshState()
    }

    fun updateCategory(category: Category) {
        categoryRepository.updateCategory(category)
        refreshState()
    }

    fun deleteCategory(categoryId: String) {
        categoryRepository.deleteCategory(categoryId)
        refreshState()
    }

    fun startEditing(category: Category) {
        _uiState.value = _uiState.value.copy(editingCategory = category)
    }

    fun stopEditing() {
        _uiState.value = _uiState.value.copy(editingCategory = null)
    }

    private fun refreshState() {
        _uiState.value = _uiState.value.copy(
            categories = categoryRepository.categories.value,
            userEmail = authProvider.getUserEmail(),
        )
    }
}
