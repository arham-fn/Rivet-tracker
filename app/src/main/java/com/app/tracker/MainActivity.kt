package com.app.tracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.tracker.data.local.*
import com.app.tracker.data.repository.DashboardRepository
import com.app.tracker.data.repository.DashboardState
import com.app.tracker.persona.PersonaEngine
import com.app.tracker.ui.calendar.CalendarScreen
import com.app.tracker.ui.components.BrutalChip
import com.app.tracker.ui.dashboard.DashboardScreen
import com.app.tracker.ui.habits.HabitsScreen
import com.app.tracker.ui.lifelog.LifeLogScreen
import com.app.tracker.ui.settings.SettingsScreen
import com.app.tracker.ui.tasks.TasksScreen
import com.app.tracker.ui.theme.AppTheme
import com.app.tracker.ui.theme.Spacing
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate

private enum class Tab { DASH, TASKS, HABITS, AGENDA, LOGS, SETTINGS }

class MainActivity : ComponentActivity() {
    private val todayFlow = MutableStateFlow(LocalDate.now())

    override fun onResume() {
        super.onResume()
        todayFlow.value = LocalDate.now()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = AppDatabase.getInstance(applicationContext)
        val settingsStore = SettingsDataStore(applicationContext)
        val dashboardRepo = DashboardRepository(db)

        setContent {
            val scope = rememberCoroutineScope()
            LaunchedEffect(Unit) {
                while (true) {
                    delay(60_000L)
                    val now = LocalDate.now()
                    if (todayFlow.value != now) todayFlow.value = now
                }
            }

            val settings by settingsStore.settings.collectAsStateWithLifecycle(initialValue = UserSettings())
            val dashState by remember { dashboardRepo.observeDashboard(todayFlow) }
                .collectAsStateWithLifecycle(initialValue = DashboardState())

            val persona = remember(dashState.today, dashState.dayStats, settings.personaMode, settings.lockedPersonaId, settings.shuffleSalt) {
                PersonaEngine.resolve(
                    date = dashState.today,
                    stats = dashState.dayStats,
                    mode = settings.personaMode,
                    lockedPersonaId = settings.lockedPersonaId,
                    shuffleSalt = settings.shuffleSalt,
                )
            }

            val darkTheme = when (settings.themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            var currentTab by remember { mutableStateOf(Tab.DASH) }
            var selectedCalDate by remember { mutableStateOf(LocalDate.now()) }
            var seedStatus by remember { mutableStateOf<String?>(null) }

            val tasks by db.taskDao().observeAll().collectAsStateWithLifecycle(initialValue = emptyList())
            val habits by db.habitDao().observeActiveHabits().collectAsStateWithLifecycle(initialValue = emptyList())
            val todayEpoch = dashState.today.toEpochDay()
            val todayHabitLogs by db.habitDao().observeLogsInRange(todayEpoch, todayEpoch).collectAsStateWithLifecycle(initialValue = emptyList())
            val calEvents by db.calendarDao().observeForDate(selectedCalDate.toEpochDay()).collectAsStateWithLifecycle(initialValue = emptyList())
            val lifeLogs by db.lifeLogDao().observeRecent().collectAsStateWithLifecycle(initialValue = emptyList())

            AppTheme(persona = persona, darkTheme = darkTheme) {
                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    bottomBar = {
                        if (currentTab != Tab.SETTINGS) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(MaterialTheme.colorScheme.surface)
                                    .border(2.5.dp, MaterialTheme.colorScheme.outline)
                                    .navigationBarsPadding()
                                    .padding(Spacing.sm),
                                horizontalArrangement = Arrangement.SpaceEvenly,
                            ) {
                                listOf(Tab.DASH, Tab.TASKS, Tab.HABITS, Tab.AGENDA, Tab.LOGS).forEach { tab ->
                                    BrutalChip(
                                        label = tab.name,
                                        selected = currentTab == tab,
                                        onClick = { currentTab = tab }
                                    )
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding).statusBarsPadding()) {
                        when (currentTab) {
                            Tab.DASH -> DashboardScreen(
                                state = dashState,
                                settings = settings,
                                onQuickAddTask = { currentTab = Tab.TASKS },
                                onCompleteNextAction = { task ->
                                    scope.launch { db.taskDao().update(task.copy(completedAt = System.currentTimeMillis())) }
                                },
                                onLogRecoveryHabit = { habitId ->
                                    scope.launch { db.habitDao().upsertLog(HabitLogEntity(habitId = habitId, date = todayEpoch, status = "RECOVERY")) }
                                },
                                onOpenSettings = { currentTab = Tab.SETTINGS }
                            )
                            Tab.TASKS -> TasksScreen(
                                tasks = tasks,
                                onAdd = { title, prio ->
                                    scope.launch { db.taskDao().insert(TaskEntity(title = title, dueDate = todayEpoch, priority = prio)) }
                                },
                                onToggle = { t ->
                                    scope.launch {
                                        val nextDone = if (t.completedAt == null) System.currentTimeMillis() else null
                                        db.taskDao().update(t.copy(completedAt = nextDone))
                                    }
                                },
                                onDelete = { t -> scope.launch { db.taskDao().delete(t) } }
                            )
                            Tab.HABITS -> HabitsScreen(
                                habits = habits,
                                doneTodayIds = todayHabitLogs.map { it.habitId }.toSet(),
                                onAdd = { name, rec ->
                                    scope.launch { db.habitDao().insertHabit(HabitEntity(name = name, recoveryVersion = rec, createdAt = System.currentTimeMillis())) }
                                },
                                onToggleToday = { h ->
                                    scope.launch {
                                        if (todayHabitLogs.any { it.habitId == h.id }) {
                                            db.habitDao().deleteLog(h.id, todayEpoch)
                                        } else {
                                            db.habitDao().upsertLog(HabitLogEntity(habitId = h.id, date = todayEpoch, status = "DONE"))
                                        }
                                    }
                                },
                                onDelete = { h -> scope.launch { db.habitDao().deleteHabit(h) } }
                            )
                            Tab.AGENDA -> CalendarScreen(
                                selectedDate = selectedCalDate,
                                events = calEvents,
                                onSelectDate = { selectedCalDate = it },
                                onAddEvent = { title, startHour ->
                                    scope.launch {
                                        db.calendarDao().insert(
                                            CalendarEventEntity(
                                                title = title,
                                                date = selectedCalDate.toEpochDay(),
                                                startMinutes = startHour * 60,
                                                endMinutes = (startHour + 1) * 60
                                            )
                                        )
                                    }
                                },
                                onDeleteEvent = { ev -> scope.launch { db.calendarDao().delete(ev) } }
                            )
                            Tab.LOGS -> LifeLogScreen(
                                logs = lifeLogs,
                                onAddLog = { mood, energy, note ->
                                    scope.launch {
                                        db.lifeLogDao().insert(
                                            LifeLogEntity(
                                                date = todayEpoch,
                                                timestamp = System.currentTimeMillis(),
                                                mood = mood,
                                                energy = energy,
                                                note = note
                                            )
                                        )
                                    }
                                }
                            )
                            Tab.SETTINGS -> SettingsScreen(
                                settings = settings,
                                onUpdateTheme = { scope.launch { settingsStore.updateTheme(it) } },
                                onUpdatePersonaMode = { scope.launch { settingsStore.updatePersonaMode(it) } },
                                onLockPersona = { scope.launch { settingsStore.updateLockedPersona(it) } },
                                onShufflePersona = { scope.launch { settingsStore.shufflePersona() } },
                                onToggleMascot = { scope.launch { settingsStore.setMascotEnabled(it) } },
                                onUpdateMotion = { scope.launch { settingsStore.updateMotion(it) } },
                                onSwitchIcon = { scope.launch { settingsStore.updateIconAlias(it) } },
                                onSeed20k = {
                                    scope.launch {
                                        seedStatus = "Seeding 20,000 rows..."
                                        val ms = DebugSeeder.seed20kRows(db)
                                        seedStatus = "Seeded 20,000 rows in ${ms}ms. Dashboard stays live."
                                    }
                                },
                                seedStatus = seedStatus,
                                onBack = { currentTab = Tab.DASH }
                            )
                        }
                    }
                }
            }
        }
    }
}
