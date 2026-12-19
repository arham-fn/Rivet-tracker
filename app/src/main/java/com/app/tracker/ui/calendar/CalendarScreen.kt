package com.app.tracker.ui.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.app.tracker.data.local.CalendarEventEntity
import com.app.tracker.ui.components.*
import com.app.tracker.ui.theme.Spacing
import java.time.LocalDate

@Composable
fun CalendarScreen(
    selectedDate: LocalDate,
    events: List<CalendarEventEntity>,
    onSelectDate: (LocalDate) -> Unit,
    onAddEvent: (title: String, startHour: Int) -> Unit,
    onDeleteEvent: (CalendarEventEntity) -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var startHour by remember { mutableIntStateOf(9) }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.md),
    ) {
        Text("AGENDA • $selectedDate", style = MaterialTheme.typography.headlineMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            BrutalChip(label = "PREV", selected = false, onClick = { onSelectDate(selectedDate.minusDays(1)) })
            BrutalChip(label = "TODAY", selected = selectedDate == LocalDate.now(), onClick = { onSelectDate(LocalDate.now()) })
            BrutalChip(label = "NEXT", selected = false, onClick = { onSelectDate(selectedDate.plusDays(1)) })
        }
        BrutalCard {
            BrutalTextField(value = title, onValueChange = { title = it }, placeholder = "Event title...")
            Spacer(Modifier.height(Spacing.sm))
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                BrutalChip(label = "%02d:00".format(startHour), selected = true, onClick = { startHour = (startHour + 1) % 24 })
                BrutalButton(
                    text = "ADD BLOCK",
                    icon = AppIcons.Calendar,
                    onClick = {
                        if (title.isNotBlank()) {
                            onAddEvent(title.trim(), startHour)
                            title = ""
                        }
                    }
                )
            }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
            items(events, key = { it.id }) { ev ->
                BrutalCard {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("%02d:%02d - %02d:%02d".format(ev.startMinutes / 60, ev.startMinutes % 60, ev.endMinutes / 60, ev.endMinutes % 60), style = MaterialTheme.typography.labelSmall)
                            Text(ev.title, style = MaterialTheme.typography.titleMedium)
                        }
                        BrutalChip(label = "DEL", selected = false, onClick = { onDeleteEvent(ev) })
                    }
                }
            }
        }
    }
}
