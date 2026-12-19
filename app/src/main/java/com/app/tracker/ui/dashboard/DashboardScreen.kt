package com.app.tracker.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.app.tracker.data.copy.CopyContext
import com.app.tracker.data.copy.CopyPicker
import com.app.tracker.data.local.TaskEntity
import com.app.tracker.data.local.UserSettings
import com.app.tracker.data.repository.DashboardState
import com.app.tracker.ui.components.*
import com.app.tracker.ui.motion.*
import com.app.tracker.ui.theme.LocalPersona
import com.app.tracker.ui.theme.Spacing

@Composable
fun DashboardScreen(
    state: DashboardState,
    settings: UserSettings,
    onQuickAddTask: () -> Unit,
    onCompleteNextAction: (TaskEntity) -> Unit,
    onLogRecoveryHabit: (Long) -> Unit,
    onOpenSettings: () -> Unit,
) {
    val persona = LocalPersona.current
    val reducedMotion = isReducedMotion(settings.motionLevel)
    var burstTrigger by remember { mutableIntStateOf(0) }
    val epochDay = state.today.toEpochDay()
    val greeting = remember(persona.id, epochDay) {
        CopyPicker.pick(persona.voice, CopyContext.GREETING, epochDay)
    }

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(Spacing.lg),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg),
        ) {
            BrutalCard(containerColor = MaterialTheme.colorScheme.surface) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${persona.displayName} • ${state.today}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(Modifier.height(Spacing.xs))
                        Text(greeting, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onSurface)
                    }
                    if (settings.mascotEnabled) {
                        Spacer(Modifier.width(Spacing.md))
                        RivetMascot(mood = persona.mascotMood, reducedMotion = reducedMotion)
                    }
                }
                Spacer(Modifier.height(Spacing.md))
                val next = state.nextAction
                if (next != null) {
                    Text("NEXT ACTION", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(Spacing.xs))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(next.title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                        Spacer(Modifier.width(Spacing.sm))
                        BrutalButton(
                            text = "DONE",
                            icon = AppIcons.Check,
                            modifier = Modifier.springPress(reducedMotion = reducedMotion) {
                                burstTrigger++
                                onCompleteNextAction(next)
                            },
                            onClick = {
                                burstTrigger++
                                onCompleteNextAction(next)
                            }
                        )
                    }
                } else {
                    Text(
                        CopyPicker.pick(persona.voice, CopyContext.EMPTY_STATE, epochDay),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            BrutalCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("TODAY", style = MaterialTheme.typography.titleMedium)
                    BrutalButton(text = "QUICK ADD", icon = AppIcons.Plus, onClick = onQuickAddTask)
                }
                Spacer(Modifier.height(Spacing.md))
                Text(
                    "Tasks: ${state.doneToday} done / ${state.remainingToday} left" +
                        if (state.overdueCount > 0) " • ${state.overdueCount} overdue" else "",
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    "Habits: ${state.habitsDoneTodayCount} / ${state.habitsDueCount} logged",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (state.upcomingEvents.isNotEmpty()) {
                    Spacer(Modifier.height(Spacing.sm))
                    state.upcomingEvents.forEach { ev ->
                        val hh = ev.startMinutes / 60
                        val mm = ev.startMinutes % 60
                        Text("• %02d:%02d  %s".format(hh, mm, ev.title), style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            BrutalCard {
                Text("CONSISTENCY • ${(state.weeklyHabitRate * 100).toInt()}% THIS WEEK", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(Spacing.md))
                Heatmap8WeekCanvas(counts = state.heatmap56Days)
                state.recoveryHabit?.let { habit ->
                    Spacer(Modifier.height(Spacing.md))
                    Text(
                        "RECOVERY REP: ${habit.recoveryVersion}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(Spacing.xs))
                    BrutalButton(
                        text = "LOG RECOVERY",
                        secondary = true,
                        onClick = { onLogRecoveryHabit(habit.id) }
                    )
                }
            }

            BrutalCard {
                Text("REALITY CHECK (7D)", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(Spacing.sm))
                PlannedVsDoneBarCanvas(planned = state.planned7d, completed = state.completed7d)
                Spacer(Modifier.height(Spacing.sm))
                Text(
                    "${state.completed7d} / ${state.planned7d} finished • Realistic capacity: ~${state.realisticCapacity} tasks/day",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            BrutalCard {
                Text("LIFE LOG (14D MOOD)", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(Spacing.sm))
                if (state.moodSparkline14d.size >= 2) {
                    MoodSparklineCanvas(values = state.moodSparkline14d)
                } else {
                    Text(
                        "Log mood on 2+ days in the Logs tab to unlock your trend line.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            state.insight?.let { ins ->
                BrutalCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                    Text(ins.title, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(Spacing.xs))
                    Text(ins.body, style = MaterialTheme.typography.bodyLarge)
                }
            }

            BrutalButton(text = "SETTINGS & CUSTOMIZE", secondary = true, onClick = onOpenSettings, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(Spacing.xl))
        }

        TaskCompleteBurst(triggerKey = burstTrigger, reducedMotion = reducedMotion)
    }
}
