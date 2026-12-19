package com.app.tracker.persona

import org.junit.Assert.*
import org.junit.Test
import java.time.LocalDate

class InsightEngineTest {
    @Test
    fun `insight stays hidden under 14 days of data`() {
        val today = LocalDate.of(2026, 6, 1)
        val shortHistory = (0L..5L).map { DailyCompletionPoint(today.minusDays(it).toEpochDay(), 3) }
        assertNull(InsightEngine.pickDailyInsight(today, shortHistory, 10, 8))
    }

    @Test
    fun `insight triggers at 14+ days and uses hedged wording`() {
        val today = LocalDate.of(2026, 6, 15)
        val history = (0L..20L).map { DailyCompletionPoint(today.minusDays(it).toEpochDay(), 4) }
        val insight = InsightEngine.pickDailyInsight(today, history, 20, 8)
        assertNotNull(insight)
        assertTrue(insight!!.body.contains("tend", ignoreCase = true) || insight.body.contains("so far", ignoreCase = true))
    }

    @Test
    fun `empty db returns safe default capacity`() {
        assertEquals(3, InsightEngine.computeRealisticCapacity(emptyList()))
    }
}
