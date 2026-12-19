package com.app.tracker.persona

object PersonaCatalog {
    val Volt = Persona(
        id = "volt",
        displayName = "VOLT",
        palette = PersonaPalette(
            light = ColorTokens(
                background = 0xFFF4F1EA, surface = 0xFFFFFFFF, surfaceVariant = 0xFFE6E2D8,
                primary = 0xFFD4FF00, onPrimary = 0xFF111111, secondary = 0xFFFF4D00, onSecondary = 0xFF111111,
                onBackground = 0xFF111111, onSurface = 0xFF111111, onSurfaceVariant = 0xFF4A4A4A,
                border = 0xFF111111, shadow = 0xFF111111, error = 0xFFD90429, onError = 0xFFFFFFFF
            ),
            dark = ColorTokens(
                background = 0xFF0F1115, surface = 0xFF1A1D24, surfaceVariant = 0xFF252A34,
                primary = 0xFFD4FF00, onPrimary = 0xFF111111, secondary = 0xFFFF5C1A, onSecondary = 0xFF111111,
                onBackground = 0xFFF4F1EA, onSurface = 0xFFF4F1EA, onSurfaceVariant = 0xFFA8ABB3,
                border = 0xFFF4F1EA, shadow = 0xFF000000, error = 0xFFFF4D6D, onError = 0xFF111111
            )
        ),
        shapes = PersonaShapes(14f, 4f, 14f, 4f, 6f, 4f, 2.5f, 4f, 4f),
        motion = MotionSpec(1.15f, 680f, 0.45f, 130, 240, 380),
        mascotMood = MascotMood.HYPER,
        voice = com.app.tracker.data.copy.CopyBanks.Volt
    )

    val Grit = Persona(
        id = "grit",
        displayName = "GRIT",
        palette = PersonaPalette(
            light = ColorTokens(
                background = 0xFFECEAE4, surface = 0xFFFFFFFF, surfaceVariant = 0xFFDDD9CE,
                primary = 0xFFFFB703, onPrimary = 0xFF111111, secondary = 0xFF219EBC, onSecondary = 0xFF111111,
                onBackground = 0xFF111111, onSurface = 0xFF111111, onSurfaceVariant = 0xFF474747,
                border = 0xFF111111, shadow = 0xFF111111, error = 0xFFC1121F, onError = 0xFFFFFFFF
            ),
            dark = ColorTokens(
                background = 0xFF121212, surface = 0xFF1E1E1E, surfaceVariant = 0xFF2B2B2B,
                primary = 0xFFFFB703, onPrimary = 0xFF111111, secondary = 0xFF38B6D4, onSecondary = 0xFF111111,
                onBackground = 0xFFF1EFEA, onSurface = 0xFFF1EFEA, onSurfaceVariant = 0xFFA5A5A5,
                border = 0xFFF1EFEA, shadow = 0xFF000000, error = 0xFFFF5964, onError = 0xFF111111
            )
        ),
        shapes = PersonaShapes(4f, 14f, 4f, 14f, 4f, 4f, 3f, 5f, 5f),
        motion = MotionSpec(1.0f, 600f, 0.52f, 150, 260, 420),
        mascotMood = MascotMood.SMUG,
        voice = com.app.tracker.data.copy.CopyBanks.Grit
    )

    val Diesel = Persona(
        id = "diesel",
        displayName = "DIESEL",
        palette = PersonaPalette(
            light = ColorTokens(
                background = 0xFFEBECE8, surface = 0xFFF8F9F6, surfaceVariant = 0xFFD9DDD4,
                primary = 0xFF6B8E23, onPrimary = 0xFFFFFFFF, secondary = 0xFFD97706, onSecondary = 0xFF111111,
                onBackground = 0xFF141712, onSurface = 0xFF141712, onSurfaceVariant = 0xFF4B5246,
                border = 0xFF141712, shadow = 0xFF141712, error = 0xFFB91C1C, onError = 0xFFFFFFFF
            ),
            dark = ColorTokens(
                background = 0xFF111411, surface = 0xFF1B201B, surfaceVariant = 0xFF272E27,
                primary = 0xFF9ACD32, onPrimary = 0xFF111111, secondary = 0xFFF59E0B, onSecondary = 0xFF111111,
                onBackground = 0xFFE8ECE6, onSurface = 0xFFE8ECE6, onSurfaceVariant = 0xFFA2ACA0,
                border = 0xFFE8ECE6, shadow = 0xFF000000, error = 0xFFF87171, onError = 0xFF111111
            )
        ),
        shapes = PersonaShapes(10f, 10f, 10f, 10f, 8f, 6f, 2f, 3f, 3f),
        motion = MotionSpec(0.65f, 420f, 0.78f, 220, 360, 520),
        mascotMood = MascotMood.SLEEPY,
        voice = com.app.tracker.data.copy.CopyBanks.Diesel
    )

    val Anchor = Persona(
        id = "anchor",
        displayName = "ANCHOR",
        palette = PersonaPalette(
            light = ColorTokens(
                background = 0xFFF0F4F8, surface = 0xFFFFFFFF, surfaceVariant = 0xFFDCE5EE,
                primary = 0xFF00B4D8, onPrimary = 0xFF0B132B, secondary = 0xFF2EC4B6, onSecondary = 0xFF0B132B,
                onBackground = 0xFF0B132B, onSurface = 0xFF0B132B, onSurfaceVariant = 0xFF3E4C5E,
                border = 0xFF0B132B, shadow = 0xFF0B132B, error = 0xFFD62828, onError = 0xFFFFFFFF
            ),
            dark = ColorTokens(
                background = 0xFF0B1320, surface = 0xFF152033, surfaceVariant = 0xFF202F47,
                primary = 0xFF48CAE4, onPrimary = 0xFF0B132B, secondary = 0xFF56CFE1, onSecondary = 0xFF0B132B,
                onBackground = 0xFFEBF2F7, onSurface = 0xFFEBF2F7, onSurfaceVariant = 0xFF9FB1C4,
                border = 0xFFEBF2F7, shadow = 0xFF000000, error = 0xFFFF6B6B, onError = 0xFF0B132B
            )
        ),
        shapes = PersonaShapes(16f, 16f, 16f, 16f, 10f, 8f, 2f, 3f, 3f),
        motion = MotionSpec(0.75f, 460f, 0.75f, 190, 320, 480),
        mascotMood = MascotMood.GENTLE,
        voice = com.app.tracker.data.copy.CopyBanks.Anchor
    )

    val Static = Persona(
        id = "static",
        displayName = "STATIC",
        palette = PersonaPalette(
            light = ColorTokens(
                background = 0xFFF5F3EE, surface = 0xFFFFFFFF, surfaceVariant = 0xFFE3E0D8,
                primary = 0xFF00F5D4, onPrimary = 0xFF111111, secondary = 0xFFFF5E5B, onSecondary = 0xFF111111,
                onBackground = 0xFF111111, onSurface = 0xFF111111, onSurfaceVariant = 0xFF484848,
                border = 0xFF111111, shadow = 0xFF111111, error = 0xFFD90429, onError = 0xFFFFFFFF
            ),
            dark = ColorTokens(
                background = 0xFF0E0F14, surface = 0xFF191B24, surfaceVariant = 0xFF262938,
                primary = 0xFF00F5D4, onPrimary = 0xFF111111, secondary = 0xFFFF6B6B, onSecondary = 0xFF111111,
                onBackground = 0xFFF5F3EE, onSurface = 0xFFF5F3EE, onSurfaceVariant = 0xFFA6A9B8,
                border = 0xFFF5F3EE, shadow = 0xFF000000, error = 0xFFFF4D6D, onError = 0xFF111111
            )
        ),
        shapes = PersonaShapes(2f, 18f, 2f, 18f, 2f, 2f, 3f, 5f, 4f),
        motion = MotionSpec(1.2f, 720f, 0.40f, 120, 220, 350),
        mascotMood = MascotMood.CHAOTIC,
        voice = com.app.tracker.data.copy.CopyBanks.Static
    )

    val Monolith = Persona(
        id = "monolith",
        displayName = "MONOLITH",
        palette = PersonaPalette(
            light = ColorTokens(
                background = 0xFFF2F2F0, surface = 0xFFFFFFFF, surfaceVariant = 0xFFE2E2DE,
                primary = 0xFF111111, onPrimary = 0xFFF2F2F0, secondary = 0xFFEA580C, onSecondary = 0xFFFFFFFF,
                onBackground = 0xFF111111, onSurface = 0xFF111111, onSurfaceVariant = 0xFF525252,
                border = 0xFF111111, shadow = 0xFF111111, error = 0xFFB91C1C, onError = 0xFFFFFFFF
            ),
            dark = ColorTokens(
                background = 0xFF0D0D0D, surface = 0xFF181818, surfaceVariant = 0xFF262626,
                primary = 0xFFF2F2F0, onPrimary = 0xFF111111, secondary = 0xFFFB923C, onSecondary = 0xFF111111,
                onBackground = 0xFFF2F2F0, onSurface = 0xFFF2F2F0, onSurfaceVariant = 0xFFA3A3A3,
                border = 0xFFF2F2F0, shadow = 0xFF000000, error = 0xFFF87171, onError = 0xFF111111
            )
        ),
        shapes = PersonaShapes(2f, 2f, 2f, 2f, 2f, 2f, 2.5f, 4f, 4f),
        motion = MotionSpec(0.8f, 520f, 0.70f, 160, 280, 420),
        mascotMood = MascotMood.ZEN,
        voice = com.app.tracker.data.copy.CopyBanks.Monolith
    )

    val all: List<Persona> = listOf(Volt, Grit, Diesel, Anchor, Static, Monolith)
    fun byId(id: String?): Persona? = all.firstOrNull { it.id == id }
}
