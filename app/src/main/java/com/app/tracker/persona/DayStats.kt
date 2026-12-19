package com.app.tracker.persona

enum class PersonaMode { AUTO, LOCKED, SHUFFLE }

data class DayStats(
    val completionRate7d: Float = 0f,
    val overdueCount: Int = 0,
    val maxHabitStreak: Int = 0,
    val missedHabitsYesterday: Int = 0,
    val hourOfDay: Int = 9,
    val lastMood: Int? = null,
    val lastEnergy: Int? = null,
    val totalLoggedDays: Int = 0,
)
