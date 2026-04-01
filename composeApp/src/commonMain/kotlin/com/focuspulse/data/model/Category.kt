package com.focuspulse.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Category(
    val id: String,
    val name: String,
    val targetPercentage: Int,
    val color: Long,
    val keywords: List<String>,
    val isDefault: Boolean = false,
) {
    companion object {
        fun defaults(): List<Category> = listOf(
            Category(
                id = "tech_focus",
                name = "Tech Focus",
                targetPercentage = 20,
                color = 0xFF4CAF50,
                keywords = listOf(
                    "feature", "bug", "fix", "implement", "code", "debug",
                    "refactor", "migration", "build", "deploy", "release",
                    "architecture", "kmp", "module"
                ),
                isDefault = true,
            ),
            Category(
                id = "product_discussion",
                name = "Product & Discussion",
                targetPercentage = 30,
                color = 0xFF2196F3,
                keywords = listOf(
                    "product", "solution", "design", "discussion", "brainstorm",
                    "roadmap", "spec", "requirement", "planning", "strategy",
                    "phasing", "scope"
                ),
                isDefault = true,
            ),
            Category(
                id = "adhoc_tasks",
                name = "Ad Hoc & Reviews",
                targetPercentage = 30,
                color = 0xFFFF9800,
                keywords = listOf(
                    "pr review", "review", "doc review", "ws review",
                    "ad hoc", "sync", "standup", "1:1", "nit", "fix",
                    "hotfix", "urgent", "blocker"
                ),
                isDefault = true,
            ),
            Category(
                id = "other",
                name = "Other",
                targetPercentage = 20,
                color = 0xFF9C27B0,
                keywords = listOf(
                    "meeting", "team", "all-hands", "retro", "sprint",
                    "learning", "training", "interview"
                ),
                isDefault = true,
            ),
        )
    }
}
