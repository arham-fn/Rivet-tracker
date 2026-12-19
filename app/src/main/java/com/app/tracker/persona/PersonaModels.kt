package com.app.tracker.persona

data class ColorTokens(
    val background: Long,
    val surface: Long,
    val surfaceVariant: Long,
    val primary: Long,
    val onPrimary: Long,
    val secondary: Long,
    val onSecondary: Long,
    val onBackground: Long,
    val onSurface: Long,
    val onSurfaceVariant: Long,
    val border: Long,
    val shadow: Long,
    val error: Long,
    val onError: Long,
)

data class PersonaPalette(
    val light: ColorTokens,
    val dark: ColorTokens,
)

data class PersonaShapes(
    val cardTopStartDp: Float,
    val cardTopEndDp: Float,
    val cardBottomEndDp: Float,
    val cardBottomStartDp: Float,
    val buttonRadiusDp: Float,
    val chipRadiusDp: Float,
    val borderWidthDp: Float,
    val shadowOffsetXDp: Float,
    val shadowOffsetYDp: Float,
)

data class MotionSpec(
    val intensity: Float,
    val snappyStiffness: Float,
    val bouncyDamping: Float,
    val shortDurationMs: Int,
    val mediumDurationMs: Int,
    val longDurationMs: Int,
)

enum class MascotMood {
    HYPER, SLEEPY, SMUG, GENTLE, CHAOTIC, ZEN
}

data class VoiceBank(
    val greetings: List<String>,
    val taskDone: List<String>,
    val habitMissed: List<String>,
    val emptyState: List<String>,
    val overdue: List<String>,
)

data class Persona(
    val id: String,
    val displayName: String,
    val palette: PersonaPalette,
    val shapes: PersonaShapes,
    val motion: MotionSpec,
    val mascotMood: MascotMood,
    val voice: VoiceBank,
)
