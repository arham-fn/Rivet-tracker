package com.app.tracker.ui.tasks

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.app.tracker.data.local.TaskEntity
import com.app.tracker.ui.components.*
import com.app.tracker.ui.theme.Spacing
import java.time.LocalDate

@Composable
fun TasksScreen(
    tasks: List<TaskEntity>,
    onAdd: (String, Int) -> Unit,
    onToggle: (TaskEntity) -> Unit,
    onDelete: (TaskEntity) -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var highPriority by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.md),
    ) {
        Text("TASKS", style = MaterialTheme.typography.displaySmall)
        BrutalCard {
            BrutalTextField(value = title, onValueChange = { title = it }, placeholder = "New task...")
            Spacer(Modifier.height(Spacing.sm))
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                BrutalChip(label = if (highPriority) "HIGH PRIORITY" else "NORMAL", selected = highPriority, onClick = { highPriority = !highPriority })
                BrutalButton(
                    text = "ADD",
                    icon = AppIcons.Plus,
                    onClick = {
                        if (title.isNotBlank()) {
                            onAdd(title.trim(), if (highPriority) 2 else 1)
                            title = ""
                            highPriority = false
                        }
                    }
                )
            }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            items(tasks, key = { it.id }) { task ->
                BrutalCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        BrutalCheckbox(
                            checked = task.completedAt != null,
                            onCheckedChange = { onToggle(task) },
                            label = task.title,
                            modifier = Modifier.weight(1f)
                        )
                        BrutalChip(label = "DEL", selected = false, onClick = { onDelete(task) })
                    }
                    Text(
                        "Due: ${LocalDate.ofEpochDay(task.dueDate)} • ${task.estimatedMinutes}m",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
