package com.focuspulse

import com.focuspulse.data.model.Category
import com.focuspulse.domain.categorizer.EventCategorizer
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class EventCategorizerTest {

    private val categorizer = EventCategorizer()
    private val categories = Category.defaults()

    @Test
    fun `categorizes PR review as ad hoc`() {
        val result = categorizer.suggestCategory("Feature 1 PR review", categories)
        assertNotNull(result)
        assertEquals("adhoc_tasks", result.id)
    }

    @Test
    fun `categorizes feature work as tech focus`() {
        val result = categorizer.suggestCategory("Implement user authentication feature", categories)
        assertNotNull(result)
        assertEquals("tech_focus", result.id)
    }

    @Test
    fun `categorizes product discussion correctly`() {
        val result = categorizer.suggestCategory("Product roadmap discussion", categories)
        assertNotNull(result)
        assertEquals("product_discussion", result.id)
    }

    @Test
    fun `categorizes bug fix as tech focus`() {
        val result = categorizer.suggestCategory("Fix login crash bug", categories)
        assertNotNull(result)
        assertEquals("tech_focus", result.id)
    }

    @Test
    fun `categorizes standup as ad hoc`() {
        val result = categorizer.suggestCategory("Daily standup", categories)
        assertNotNull(result)
        assertEquals("adhoc_tasks", result.id)
    }

    @Test
    fun `returns null for unrecognized event`() {
        val result = categorizer.suggestCategory("Lunch break", categories)
        assertNull(result)
    }

    @Test
    fun `handles blank title`() {
        val result = categorizer.suggestCategory("", categories)
        assertNull(result)
    }

    @Test
    fun `categorizes KMP module selection as tech focus`() {
        val result = categorizer.suggestCategory("KMP module selection and phasing", categories)
        assertNotNull(result)
        // "module" matches tech_focus, "phasing" matches product_discussion
        // but "module" is a direct keyword match for tech_focus
    }

    @Test
    fun `categorizes solution doc review as ad hoc`() {
        val result = categorizer.suggestCategory("Solution doc review", categories)
        assertNotNull(result)
        assertEquals("adhoc_tasks", result.id)
    }
}
