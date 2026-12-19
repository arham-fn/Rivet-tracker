package com.app.tracker.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

data class DayCountRow(val date: Long, val count: Int)
data class PlannedVsDoneRow(val planned: Int, val completed: Int, val estMinutes: Int, val actualMinutes: Int)
data class DailyMoodRow(val date: Long, val avgMood: Float, val avgEnergy: Float)

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks ORDER BY completedAt IS NOT NULL, dueDate ASC, priority DESC, id DESC")
    fun observeAll(): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE dueDate <= :today AND completedAt IS NULL ORDER BY priority DESC, dueDate ASC LIMIT 1")
    fun observeNextAction(today: Long): Flow<TaskEntity?>

    @Query("SELECT COUNT(*) FROM tasks WHERE dueDate = :today AND completedAt IS NOT NULL")
    fun observeDoneToday(today: Long): Flow<Int>

    @Query("SELECT COUNT(*) FROM tasks WHERE dueDate = :today AND completedAt IS NULL")
    fun observeRemainingToday(today: Long): Flow<Int>

    @Query("SELECT COUNT(*) FROM tasks WHERE dueDate < :today AND completedAt IS NULL")
    fun observeOverdueCount(today: Long): Flow<Int>

    @Query("""
        SELECT COUNT(*) as planned,
               SUM(CASE WHEN completedAt IS NOT NULL THEN 1 ELSE 0 END) as completed,
               COALESCE(SUM(estimatedMinutes), 0) as estMinutes,
               COALESCE(SUM(CASE WHEN completedAt IS NOT NULL THEN COALESCE(actualMinutes, estimatedMinutes) ELSE 0 END), 0) as actualMinutes
        FROM tasks WHERE dueDate BETWEEN :startDay AND :endDay
    """)
    fun observePlannedVsDone(startDay: Long, endDay: Long): Flow<PlannedVsDoneRow>

    @Query("""
        SELECT dueDate as date, COUNT(*) as count
        FROM tasks WHERE completedAt IS NOT NULL AND dueDate BETWEEN :startDay AND :endDay
        GROUP BY dueDate
    """)
    fun observeCompletedByDay(startDay: Long, endDay: Long): Flow<List<DayCountRow>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: TaskEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tasks: List<TaskEntity>)

    @Update
    suspend fun update(task: TaskEntity)

    @Delete
    suspend fun delete(task: TaskEntity)
}

@Dao
interface HabitDao {
    @Query("SELECT * FROM habits WHERE archived = 0 ORDER BY id ASC")
    fun observeActiveHabits(): Flow<List<HabitEntity>>

    @Query("SELECT * FROM habit_logs WHERE date BETWEEN :startDay AND :endDay")
    fun observeLogsInRange(startDay: Long, endDay: Long): Flow<List<HabitLogEntity>>

    @Query("""
        SELECT date, COUNT(*) as count
        FROM habit_logs
        WHERE status IN ('DONE', 'RECOVERY') AND date BETWEEN :startDay AND :endDay
        GROUP BY date
    """)
    fun observeHeatmapCounts(startDay: Long, endDay: Long): Flow<List<DayCountRow>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabit(habit: HabitEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLog(log: HabitLogEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLogs(logs: List<HabitLogEntity>)

    @Query("DELETE FROM habit_logs WHERE habitId = :habitId AND date = :date")
    suspend fun deleteLog(habitId: Long, date: Long)

    @Delete
    suspend fun deleteHabit(habit: HabitEntity)
}

@Dao
interface CalendarDao {
    @Query("SELECT * FROM calendar_events WHERE date = :date ORDER BY startMinutes ASC")
    fun observeForDate(date: Long): Flow<List<CalendarEventEntity>>

    @Query("SELECT * FROM calendar_events WHERE date = :date AND endMinutes >= :nowMinutes ORDER BY startMinutes ASC LIMIT 3")
    fun observeUpcomingToday(date: Long, nowMinutes: Int): Flow<List<CalendarEventEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(event: CalendarEventEntity): Long

    @Delete
    suspend fun delete(event: CalendarEventEntity)
}

@Dao
interface LifeLogDao {
    @Query("SELECT * FROM life_logs ORDER BY timestamp DESC LIMIT 50")
    fun observeRecent(): Flow<List<LifeLogEntity>>

    @Query("""
        SELECT date, AVG(mood) as avgMood, AVG(energy) as avgEnergy
        FROM life_logs WHERE date BETWEEN :startDay AND :endDay
        GROUP BY date ORDER BY date ASC
    """)
    fun observeDailyAverages(startDay: Long, endDay: Long): Flow<List<DailyMoodRow>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: LifeLogEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(logs: List<LifeLogEntity>)

    @Delete
    suspend fun delete(log: LifeLogEntity)
}
