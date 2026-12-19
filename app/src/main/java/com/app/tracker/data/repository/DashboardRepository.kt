package com.app.tracker.data.repository

import com.app.tracker.data.local.*
import com.app.tracker.persona.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import java.time.LocalDate
import java.time.LocalTime

data class DashboardState(
    val isLoading: Boolean = true,
    val today: LocalDate = LocalDate.now(),
    val nextAction: TaskEntity? = null,
    val doneToday: Int = 0,
    val remainingToday: Int = 0,
    val overdueCount: Int = 0,
    val habitsDueCount: Int = 0,
    val habitsDoneTodayCount: Int = 0,
    val recoveryHabit: HabitEntity? = null,
    val upcomingEvents: List<CalendarEventEntity> = emptyList(),
    val weeklyHabitRate: Float = 0f,
    val heatmap56Days: List<Int> = List(56) { 0 },
    val planned7d: Int = 0,
    val completed7d: Int = 0,
    val realisticCapacity: Int = 3,
    val moodSparkline14d: List<Float> = emptyList(),
    val insight: InsightResult? = null,
    val dayStats: DayStats = DayStats(),
)

class DashboardRepository(private val db: AppDatabase) {
    @OptIn(ExperimentalCoroutinesApi::class)
    fun observeDashboard(todayFlow: Flow<LocalDate>): Flow<DashboardState> =
        todayFlow.flatMapLatest { today ->
            val epochToday = today.toEpochDay()
            val start7d = epochToday - 6
            val start14d = epochToday - 13
            val start56d = epochToday - 55
            val nowMins = LocalTime.now().let { it.hour * 60 + it.minute }

            val tasksFlow = combine(
                db.taskDao().observeNextAction(epochToday),
                db.taskDao().observeDoneToday(epochToday),
                db.taskDao().observeRemainingToday(epochToday),
                db.taskDao().observeOverdueCount(epochToday),
                db.taskDao().observePlannedVsDone(start7d, epochToday),
            ) { next, done, rem, overdue, pvd ->
                TaskBundle(next, done, rem, overdue, pvd)
            }

            val habitsFlow = combine(
                db.habitDao().observeActiveHabits(),
                db.habitDao().observeLogsInRange(epochToday - 1, epochToday),
                db.habitDao().observeHeatmapCounts(start56d, epochToday),
            ) { habits, recentLogs, heatmap ->
                HabitBundle(habits, recentLogs, heatmap)
            }

            combine(
                tasksFlow,
                habitsFlow,
                db.calendarDao().observeUpcomingToday(epochToday, nowMins),
                db.lifeLogDao().observeDailyAverages(start14d, epochToday),
                db.taskDao().observeCompletedByDay(start56d, epochToday),
            ) { t, h, events, moodRows, completedRows ->
                val doneTodayHabitIds = h.recentLogs.filter { it.date == epochToday && it.status != "SKIPPED" }.map { it.habitId }.toSet()
                val doneYestHabitIds = h.recentLogs.filter { it.date == epochToday - 1 && it.status != "SKIPPED" }.map { it.habitId }.toSet()
                val missedYesterday = h.habits.filter { it.id !in doneYestHabitIds && it.id !in doneTodayHabitIds }

                val heatMapLookup = h.heatmap.associate { it.date to it.count }
                val heatmap56 = (0L..55L).map { offset -> heatMapLookup[start56d + offset] ?: 0 }
                val last7Heat = heatmap56.takeLast(7).count { it > 0 }
                val weeklyRate = if (h.habits.isEmpty()) 0f else last7Heat / 7f

                val historyPoints = completedRows.map { DailyCompletionPoint(it.date, it.count) }
                val capacity = InsightEngine.computeRealisticCapacity(historyPoints.filter { it.epochDay >= start14d })
                val insight = InsightEngine.pickDailyInsight(today, historyPoints, t.pvd.planned, t.pvd.completed)

                val completionRate7d = if (t.pvd.planned == 0) 0f else t.pvd.completed.toFloat() / t.pvd.planned
                val lastMoodRow = moodRows.lastOrNull()
                val stats = DayStats(
                    completionRate7d = completionRate7d,
                    overdueCount = t.overdue,
                    maxHabitStreak = heatmap56.reversed().takeWhile { it > 0 }.size,
                    missedHabitsYesterday = missedYesterday.size,
                    hourOfDay = LocalTime.now().hour,
                    lastMood = lastMoodRow?.avgMood?.toInt(),
                    lastEnergy = lastMoodRow?.avgEnergy?.toInt(),
                    totalLoggedDays = historyPoints.size,
                )

                DashboardState(
                    isLoading = false,
                    today = today,
                    nextAction = t.next,
                    doneToday = t.done,
                    remainingToday = t.rem,
                    overdueCount = t.overdue,
                    habitsDueCount = h.habits.size,
                    habitsDoneTodayCount = doneTodayHabitIds.size,
                    recoveryHabit = missedYesterday.firstOrNull(),
                    upcomingEvents = events,
                    weeklyHabitRate = weeklyRate,
                    heatmap56Days = heatmap56,
                    planned7d = t.pvd.planned,
                    completed7d = t.pvd.completed,
                    realisticCapacity = capacity,
                    moodSparkline14d = moodRows.map { it.avgMood },
                    insight = insight,
                    dayStats = stats,
                )
            }
        }.flowOn(Dispatchers.Default)

    private data class TaskBundle(
        val next: TaskEntity?,
        val done: Int,
        val rem: Int,
        val overdue: Int,
        val pvd: PlannedVsDoneRow,
    )

    private data class HabitBundle(
        val habits: List<HabitEntity>,
        val recentLogs: List<HabitLogEntity>,
        val heatmap: List<DayCountRow>,
    )
}
