package com.app.tracker.data.local

import androidx.room.*

@Entity(
    tableName = "tasks",
    indices = [Index("dueDate"), Index("completedAt")]
)
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val dueDate: Long,
    val estimatedMinutes: Int = 30,
    val actualMinutes: Int? = null,
    val completedAt: Long? = null,
    val priority: Int = 1,
)

@Entity(
    tableName = "habits",
    indices = [Index("archived")]
)
data class HabitEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val recoveryVersion: String,
    val createdAt: Long,
    val archived: Boolean = false,
)

@Entity(
    tableName = "habit_logs",
    foreignKeys = [ForeignKey(
        entity = HabitEntity::class,
        parentColumns = ["id"],
        childColumns = ["habitId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index(value = ["habitId", "date"], unique = true), Index("date")]
)
data class HabitLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val habitId: Long,
    val date: Long,
    val status: String,
)

@Entity(
    tableName = "calendar_events",
    indices = [Index(value = ["date", "startMinutes"])]
)
data class CalendarEventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val date: Long,
    val startMinutes: Int,
    val endMinutes: Int,
    val notes: String = "",
)

@Entity(
    tableName = "life_logs",
    indices = [Index("date")]
)
data class LifeLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: Long,
    val timestamp: Long,
    val mood: Int,
    val energy: Int,
    val note: String = "",
)
