package com.app.tracker.persona

import java.time.LocalDate
import kotlin.random.Random

object PersonaEngine {
    fun resolve(
        date: LocalDate,
        stats: DayStats,
        mode: PersonaMode = PersonaMode.AUTO,
        lockedPersonaId: String? = null,
        shuffleSalt: Int = 0,
    ): Persona {
        if (mode == PersonaMode.LOCKED) {
            PersonaCatalog.byId(lockedPersonaId)?.let { return it }
        }

        val epochDay = date.toEpochDay()
        val seed = (epochDay * 0x9E3779B97F4A7C15L.toLong()) xor (shuffleSalt.toLong() * 31L)
        val rng = Random(seed)

        if (mode == PersonaMode.SHUFFLE) {
            return PersonaCatalog.all[rng.nextInt(PersonaCatalog.all.size)]
        }

        val weighted = buildList {
            add(PersonaCatalog.Volt to 15)
            add(PersonaCatalog.Grit to 15)
            add(PersonaCatalog.Diesel to 15)
            add(PersonaCatalog.Anchor to 15)
            add(PersonaCatalog.Static to 15)
            add(PersonaCatalog.Monolith to 15)

            if (stats.missedHabitsYesterday >= 2 || (stats.lastMood != null && stats.lastMood <= 2) || (stats.lastEnergy != null && stats.lastEnergy <= 2)) {
                add(PersonaCatalog.Anchor to 45)
                add(PersonaCatalog.Diesel to 25)
            }
            if (stats.maxHabitStreak >= 7 || stats.completionRate7d >= 0.8f) {
                add(PersonaCatalog.Grit to 45)
                add(PersonaCatalog.Volt to 25)
            }
            if (stats.hourOfDay < 7 || stats.hourOfDay >= 22) {
                add(PersonaCatalog.Diesel to 20)
                add(PersonaCatalog.Monolith to 20)
            }
        }

        val totalWeight = weighted.sumOf { it.second }
        var roll = rng.nextInt(totalWeight)
        for ((persona, weight) in weighted) {
            roll -= weight
            if (roll < 0) return persona
        }
        return PersonaCatalog.Volt
    }
}
