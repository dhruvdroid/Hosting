package com.focuspulse.domain.categorizer

import com.focuspulse.data.model.Category

class EventCategorizer {

    fun suggestCategory(eventTitle: String, categories: List<Category>): Category? {
        if (eventTitle.isBlank()) return null

        val titleLower = eventTitle.lowercase()

        val scored = categories.map { category ->
            val score = category.keywords.sumOf { keyword ->
                when {
                    // Exact phrase match scores highest
                    titleLower.contains(keyword.lowercase()) -> 2
                    // Word-start match
                    titleLower.split(" ").any { word ->
                        word.startsWith(keyword.lowercase())
                    } -> 1
                    else -> 0
                }
            }
            category to score
        }

        return scored
            .filter { it.second > 0 }
            .maxByOrNull { it.second }
            ?.first
    }

    fun categorizeBatch(
        events: List<Pair<String, String>>,
        categories: List<Category>,
    ): Map<String, Category?> {
        return events.associate { (eventId, title) ->
            eventId to suggestCategory(title, categories)
        }
    }
}
