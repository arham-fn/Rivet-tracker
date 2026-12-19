package com.app.tracker.ui.habits

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.app.tracker.data.local.HabitEntity
import com.app.tracker.ui.components.*
import com.app.tracker.ui.theme.Spacing

@Composable
fun HabitsScreen(
    habits: List<HabitEntity>,
    doneTodayIds: Set<Long>,
    onAdd: (name: String, recovery: String) -> Unit,
    onToggleToday: (HabitEntity) -> Unit,
    onDelete: (HabitEntity) -> Unit,
) {
    var name by remember { mutableStateOf("") }
    var recovery by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.md),
    ) {
        Text("HABITS", style = MaterialTheme.typography.displaySmall)
        BrutalCard {
            BrutalTextField(value = name, onValueChange = { name = it }, placeholder = "Habit (e.g. Lift 45m)")
            Spacer(Modifier.height(Spacing.sm))
            BrutalTextField(value = recovery, onValueChange = { recovery = it }, placeholder = "Mini recovery rep (e.g. 10 pushups)")
            Spacer(Modifier.height(Spacing.sm))
            BrutalButton(
                text = "ADD HABIT",
                icon = AppIcons.Plus,
                onClick = {
                    if (name.isNotBlank()) {
                        onAdd(name.trim(), recovery.ifBlank { "2-minute version of ${name.trim()}" })
                        name = ""
                        recovery = ""
                    }
                }
            )
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            items(habits, key = { it.id }) { habit ->
                val done = habit.id in doneTodayIds
                BrutalCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        BrutalCheckbox(
                            checked = done,
                            onCheckedChange = { onToggleToday(habit) },
                            label = habit.name,
                            modifier = Modifier.weight(1f)
                        )
                        BrutalChip(label = "DEL", selected = false, onClick = { onDelete(habit) })
                    }
                    Text("Recovery: ${habit.recoveryVersion}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}
