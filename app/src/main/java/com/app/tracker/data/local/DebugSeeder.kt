package com.app.tracker.data.local

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import kotlin.random.Random

object DebugSeeder {
    suspend fun seed20kRows(db: AppDatabase): Long = withContext(Dispatchers.IO) {
        val start = System.currentTimeMillis()
        val today = LocalDate.now().toEpochDay()
        val rng = Random(42)

        val tasks = (1..15_000).map { i ->
            val offset = rng.nextLong(0, 365)
            val done = rng.nextBoolean()
            TaskEntity(
                title = "Bench task #$i",
                dueDate = today - offset,
                estimatedMinutes = listOf(15, 30, 45, 60).random(rng),
                actualMinutes = if (done) listOf(15, 25, 40, 55).random(rng) else null,
                completedAt = if (done) System.currentTimeMillis() - offset * 86_400_000L else null,
                priority = if (i % 5 == 0) 2 else 1,
            )
        }
        tasks.chunked(1000).forEach { db.taskDao().insertAll(it) }

        val logs = (1..5_000).map { i ->
            val offset = rng.nextLong(0, 365)
            LifeLogEntity(
                date = today - offset,
                timestamp = System.currentTimeMillis() - offset * 86_400_000L,
                mood = rng.nextInt(1, 6),
                energy = rng.nextInt(1, 6),
                note = "Log #$i"
            )
        }
        logs.chunked(1000).forEach { db.lifeLogDao().insertAll(it) }
        System.currentTimeMillis() - start
    }
}
