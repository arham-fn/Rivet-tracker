package com.app.tracker.persona

import org.junit.Assert.*
import org.junit.Test
import java.time.LocalDate

class PersonaEngineTest {
    @Test
    fun `same date and stats always return identical persona`() {
        val date = LocalDate.of(2026, 5, 14)
        val stats = DayStats(completionRate7d = 0.5f, hourOfDay = 10)
        val p1 = PersonaEngine.resolve(date, stats)
        val p2 = PersonaEngine.resolve(date, stats)
        assertEquals(p1.id, p2.id)
    }

    @Test
    fun `midnight rollover changes seed across days`() {
        val base = LocalDate.of(2026, 5, 1)
        val stats = DayStats()
        val ids = (0L..14L).map { PersonaEngine.resolve(base.plusDays(it), stats).id }.toSet()
        assertTrue("Expected variety across 15 days, got $ids", ids.size >= 3)
    }

    @Test
    fun `rough yesterday strongly biases toward gentle or sleepy personas`() {
        val rough = DayStats(missedHabitsYesterday = 3, lastMood = 2, lastEnergy = 2)
        val base = LocalDate.of(2026, 1, 1)
        val gentleCount = (0L..99L).count {
            val id = PersonaEngine.resolve(base.plusDays(it), rough).id
            id == "anchor" || id == "diesel"
        }
        assertTrue("Expected >50% gentle/diesel bias, got $gentleCount%", gentleCount > 50)
    }

    @Test
    fun `empty data case never crashes`() {
        val persona = PersonaEngine.resolve(LocalDate.of(2026, 1, 1), DayStats())
        assertNotNull(persona.id)
        assertTrue(persona.voice.greetings.isNotEmpty())
    }
}
