package com.app.tracker.data.local

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.app.tracker.persona.PersonaMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "rivet_settings")

enum class ThemeMode { SYSTEM, LIGHT, DARK }
enum class DensityMode { COMFORTABLE, COMPACT }
enum class MotionLevel { FULL, REDUCED, OFF }
enum class CornerStyle { PERSONA, SHARP, ROUNDED }

data class UserSettings(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val personaMode: PersonaMode = PersonaMode.AUTO,
    val lockedPersonaId: String = "volt",
    val shuffleSalt: Int = 0,
    val mascotEnabled: Boolean = true,
    val motionLevel: MotionLevel = MotionLevel.FULL,
    val densityMode: DensityMode = DensityMode.COMFORTABLE,
    val cornerStyle: CornerStyle = CornerStyle.PERSONA,
    val activeIconAlias: String = "default",
)

class SettingsDataStore(private val context: Context) {
    private object Keys {
        val THEME = stringPreferencesKey("theme_mode")
        val PERSONA_MODE = stringPreferencesKey("persona_mode")
        val LOCKED_PERSONA = stringPreferencesKey("locked_persona")
        val SHUFFLE_SALT = intPreferencesKey("shuffle_salt")
        val MASCOT = booleanPreferencesKey("mascot_enabled")
        val MOTION = stringPreferencesKey("motion_level")
        val DENSITY = stringPreferencesKey("density_mode")
        val CORNER = stringPreferencesKey("corner_style")
        val ICON_ALIAS = stringPreferencesKey("icon_alias")
    }

    val settings: Flow<UserSettings> = context.dataStore.data.map { p ->
        UserSettings(
            themeMode = p[Keys.THEME]?.let { runCatching { ThemeMode.valueOf(it) }.getOrNull() } ?: ThemeMode.SYSTEM,
            personaMode = p[Keys.PERSONA_MODE]?.let { runCatching { PersonaMode.valueOf(it) }.getOrNull() } ?: PersonaMode.AUTO,
            lockedPersonaId = p[Keys.LOCKED_PERSONA] ?: "volt",
            shuffleSalt = p[Keys.SHUFFLE_SALT] ?: 0,
            mascotEnabled = p[Keys.MASCOT] ?: true,
            motionLevel = p[Keys.MOTION]?.let { runCatching { MotionLevel.valueOf(it) }.getOrNull() } ?: MotionLevel.FULL,
            densityMode = p[Keys.DENSITY]?.let { runCatching { DensityMode.valueOf(it) }.getOrNull() } ?: DensityMode.COMFORTABLE,
            cornerStyle = p[Keys.CORNER]?.let { runCatching { CornerStyle.valueOf(it) }.getOrNull() } ?: CornerStyle.PERSONA,
            activeIconAlias = p[Keys.ICON_ALIAS] ?: "default",
        )
    }

    suspend fun updateTheme(mode: ThemeMode) = context.dataStore.edit { it[Keys.THEME] = mode.name }
    suspend fun updatePersonaMode(mode: PersonaMode) = context.dataStore.edit { it[Keys.PERSONA_MODE] = mode.name }
    suspend fun updateLockedPersona(id: String) = context.dataStore.edit {
        it[Keys.LOCKED_PERSONA] = id
        it[Keys.PERSONA_MODE] = PersonaMode.LOCKED.name
    }
    suspend fun shufflePersona() = context.dataStore.edit {
        it[Keys.PERSONA_MODE] = PersonaMode.SHUFFLE.name
        it[Keys.SHUFFLE_SALT] = (it[Keys.SHUFFLE_SALT] ?: 0) + 1
    }
    suspend fun setMascotEnabled(enabled: Boolean) = context.dataStore.edit { it[Keys.MASCOT] = enabled }
    suspend fun updateMotion(level: MotionLevel) = context.dataStore.edit { it[Keys.MOTION] = level.name }
    suspend fun updateDensity(mode: DensityMode) = context.dataStore.edit { it[Keys.DENSITY] = mode.name }
    suspend fun updateCornerStyle(style: CornerStyle) = context.dataStore.edit { it[Keys.CORNER] = style.name }
    suspend fun updateIconAlias(alias: String) = context.dataStore.edit { it[Keys.ICON_ALIAS] = alias }
}
