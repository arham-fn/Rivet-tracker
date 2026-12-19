package com.app.tracker.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.app.tracker.data.local.*
import com.app.tracker.persona.PersonaCatalog
import com.app.tracker.persona.PersonaMode
import com.app.tracker.ui.components.*
import com.app.tracker.ui.theme.Spacing

@Composable
fun SettingsScreen(
    settings: UserSettings,
    onUpdateTheme: (ThemeMode) -> Unit,
    onUpdatePersonaMode: (PersonaMode) -> Unit,
    onLockPersona: (String) -> Unit,
    onShufflePersona: () -> Unit,
    onToggleMascot: (Boolean) -> Unit,
    onUpdateMotion: (MotionLevel) -> Unit,
    onSwitchIcon: (String) -> Unit,
    onSeed20k: () -> Unit,
    seedStatus: String?,
    onBack: () -> Unit,
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(Spacing.lg),
        verticalArrangement = Arrangement.spacedBy(Spacing.lg),
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("SETTINGS", style = MaterialTheme.typography.displaySmall)
            BrutalChip(label = "BACK", selected = false, onClick = onBack)
        }

        BrutalCard {
            Text("THEME", style = MaterialTheme.typography.labelSmall)
            Spacer(Modifier.height(Spacing.sm))
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                ThemeMode.entries.forEach { mode ->
                    BrutalChip(label = mode.name, selected = settings.themeMode == mode, onClick = { onUpdateTheme(mode) })
                }
            }
        }

        BrutalCard {
            Text("DAILY PERSONALITY", style = MaterialTheme.typography.labelSmall)
            Spacer(Modifier.height(Spacing.sm))
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                BrutalChip(label = "AUTO", selected = settings.personaMode == PersonaMode.AUTO, onClick = { onUpdatePersonaMode(PersonaMode.AUTO) })
                BrutalChip(label = "SHUFFLE", selected = settings.personaMode == PersonaMode.SHUFFLE, onClick = onShufflePersona)
            }
            Spacer(Modifier.height(Spacing.sm))
            Text("LOCK SPECIFIC PERSONA", style = MaterialTheme.typography.labelSmall)
            Spacer(Modifier.height(Spacing.xs))
            PersonaCatalog.all.chunked(3).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs), modifier = Modifier.padding(vertical = Spacing.xs)) {
                    row.forEach { p ->
                        BrutalChip(
                            label = p.displayName,
                            selected = settings.personaMode == PersonaMode.LOCKED && settings.lockedPersonaId == p.id,
                            onClick = { onLockPersona(p.id) }
                        )
                    }
                }
            }
        }

        BrutalCard {
            Text("MOTION & MASCOT", style = MaterialTheme.typography.labelSmall)
            Spacer(Modifier.height(Spacing.sm))
            BrutalCheckbox(checked = settings.mascotEnabled, onCheckedChange = onToggleMascot, label = "Show RIVET-BOT Mascot")
            Spacer(Modifier.height(Spacing.sm))
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                MotionLevel.entries.forEach { lvl ->
                    BrutalChip(label = lvl.name, selected = settings.motionLevel == lvl, onClick = { onUpdateMotion(lvl) })
                }
            }
        }

        BrutalCard {
            Text("LAUNCHER ICON (MAY FLASH HOME SCREEN)", style = MaterialTheme.typography.labelSmall)
            Spacer(Modifier.height(Spacing.sm))
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                BrutalChip(label = "DEFAULT", selected = settings.activeIconAlias == "default", onClick = {
                    IconSwitcher.switchTo(context, "default")
                    onSwitchIcon("default")
                })
                BrutalChip(label = "HAZARD", selected = settings.activeIconAlias == "hazard", onClick = {
                    IconSwitcher.switchTo(context, "hazard")
                    onSwitchIcon("hazard")
                })
            }
        }

        BrutalCard {
            Text("PERFORMANCE BENCHMARK", style = MaterialTheme.typography.labelSmall)
            Spacer(Modifier.height(Spacing.sm))
            BrutalButton(text = "SEED 20,000 DEBUG ROWS", secondary = true, onClick = onSeed20k)
            if (seedStatus != null) {
                Spacer(Modifier.height(Spacing.xs))
                Text(seedStatus, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
