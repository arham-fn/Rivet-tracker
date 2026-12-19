package com.app.tracker.persona

import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale
import kotlin.math.roundToInt

data class DailyCompletionPoint(val epochDay: Long, val completedCount: Int)

data class InsightResult(
    val title: String,
    val body: String,
)

object InsightEngine {
    fun computeRealisticCapacity(completedLast14Days: List<DailyCompletionPoint>): Int {
        if (completedLast14Days.isEmpty()) return 3
        val activeDays = completedLast14Days.filter { it.completedCount > 0 }
        if (activeDays.isEmpty()) return 3
        val avg = activeDays.map { it.completedCount }.average()
        return avg.roundToInt().coerceIn(1, 15)
    }

    fun pickDailyInsight(
        today: LocalDate,
        history: List<DailyCompletionPoint>,
        planned7d: Int,
        completed7d: Int,
    ): InsightResult? {
        val distinctDays = history.map { it.epochDay }.distinct().size
        if (distinctDays < 14) return null

        val candidates = mutableListOf<InsightResult>()

        val byWeekday = history.groupBy { LocalDate.ofEpochDay(it.epochDay).dayOfWeek }
            .mapValues { (_, list) -> list.map { it.completedCount }.average() }
        val best = byWeekday.maxByOrNull { it.value }
        if (best != null && best.value >= 1.5) {
            val dayName = best.key.getDisplayName(TextStyle.FULL, Locale.getDefault())
            candidates += InsightResult(
                title = "STRONGEST DAY SO FAR",
                body = "You tend to finish the most tasks on ${dayName}s (averaging ${"%.1f".format(best.value)} completed)."
            )
        }

        if (planned7d >= 10 && completed7d.toFloat() / planned7d < 0.55f) {
            val capacity = computeRealisticCapacity(history)
            candidates += InsightResult(
                title = "OVERBOOKING SIGNAL",
                body = "So far this week you've planned $planned7d tasks and finished $completed7d. Planning around $capacity/day tends to fit better."
            )
        }

        val cap = computeRealisticCapacity(history)
        candidates += InsightResult(
            title = "REALISTIC PACE",
            body = "Across your recent active days, you tend to average about $cap finished tasks per day."
        )

        if (candidates.isEmpty()) return null
        val idx = (today.toEpochDay() % candidates.size).toInt().let { if (it < 0) it + candidates.size else it }
        return candidates[idx]
    }
}
