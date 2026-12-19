package com.app.tracker.ui.lifelog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.app.tracker.data.local.LifeLogEntity
import com.app.tracker.ui.components.*
import com.app.tracker.ui.theme.Spacing
import java.time.LocalDate

@Composable
fun LifeLogScreen(
    logs: List<LifeLogEntity>,
    onAddLog: (mood: Int, energy: Int, note: String) -> Unit,
) {
    var mood by remember { mutableIntStateOf(3) }
    var energy by remember { mutableIntStateOf(3) }
    var note by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.md),
    ) {
        Text("LIFE LOG", style = MaterialTheme.typography.displaySmall)
        BrutalCard {
            Text("MOOD ($mood/5)", style = MaterialTheme.typography.labelSmall)
            Spacer(Modifier.height(Spacing.xs))
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                (1..5).forEach { v -> BrutalChip(label = "$v", selected = mood == v, onClick = { mood = v }) }
            }
            Spacer(Modifier.height(Spacing.sm))
            Text("ENERGY ($energy/5)", style = MaterialTheme.typography.labelSmall)
            Spacer(Modifier.height(Spacing.xs))
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                (1..5).forEach { v -> BrutalChip(label = "$v", selected = energy == v, onClick = { energy = v }) }
            }
            Spacer(Modifier.height(Spacing.sm))
            BrutalTextField(value = note, onValueChange = { note = it }, placeholder = "Quick note (optional)...")
            Spacer(Modifier.height(Spacing.sm))
            BrutalButton(
                text = "LOG CHECK-IN",
                icon = AppIcons.Bolt,
                onClick = {
                    onAddLog(mood, energy, note.trim())
                    note = ""
                }
            )
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            items(logs, key = { it.id }) { log ->
                BrutalCard {
                    Text("${LocalDate.ofEpochDay(log.date)} • Mood ${log.mood}/5 • Energy ${log.energy}/5", style = MaterialTheme.typography.labelSmall)
                    if (log.note.isNotBlank()) {
                        Spacer(Modifier.height(Spacing.xs))
                        Text(log.note, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}
