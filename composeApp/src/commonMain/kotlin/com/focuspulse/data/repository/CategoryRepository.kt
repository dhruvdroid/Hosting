package com.focuspulse.data.repository

import com.focuspulse.data.model.Category
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CategoryRepository {
    private val _categories = MutableStateFlow(Category.defaults())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    fun addCategory(category: Category) {
        _categories.value = _categories.value + category
    }

    fun updateCategory(category: Category) {
        _categories.value = _categories.value.map {
            if (it.id == category.id) category else it
        }
    }

    fun deleteCategory(categoryId: String) {
        _categories.value = _categories.value.filter { it.id != categoryId }
    }

    fun getCategoryById(id: String): Category? {
        return _categories.value.find { it.id == id }
    }
}
