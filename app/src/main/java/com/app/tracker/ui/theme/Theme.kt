package com.app.tracker.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.app.tracker.persona.ColorTokens
import com.app.tracker.persona.Persona
import com.app.tracker.persona.PersonaPalette
import com.app.tracker.persona.PersonaShapes

val LocalPersona = staticCompositionLocalOf<Persona> { error("No persona provided") }
val LocalIsDarkTheme = staticCompositionLocalOf { false }

fun PersonaPalette.tokens(darkTheme: Boolean): ColorTokens = if (darkTheme) dark else light

fun PersonaPalette.toColorScheme(darkTheme: Boolean): ColorScheme {
    val t = tokens(darkTheme)
    return if (darkTheme) {
        darkColorScheme(
            primary = Color(t.primary),
            onPrimary = Color(t.onPrimary),
            secondary = Color(t.secondary),
            onSecondary = Color(t.onSecondary),
            background = Color(t.background),
            onBackground = Color(t.onBackground),
            surface = Color(t.surface),
            onSurface = Color(t.onSurface),
            surfaceVariant = Color(t.surfaceVariant),
            onSurfaceVariant = Color(t.onSurfaceVariant),
            outline = Color(t.border),
            error = Color(t.error),
            onError = Color(t.onError),
        )
    } else {
        lightColorScheme(
            primary = Color(t.primary),
            onPrimary = Color(t.onPrimary),
            secondary = Color(t.secondary),
            onSecondary = Color(t.onSecondary),
            background = Color(t.background),
            onBackground = Color(t.onBackground),
            surface = Color(t.surface),
            onSurface = Color(t.onSurface),
            surfaceVariant = Color(t.surfaceVariant),
            onSurfaceVariant = Color(t.onSurfaceVariant),
            outline = Color(t.border),
            error = Color(t.error),
            onError = Color(t.onError),
        )
    }
}

fun PersonaShapes.toMaterialShapes(): Shapes = Shapes(
    small = RoundedCornerShape(chipRadiusDp.dp),
    medium = RoundedCornerShape(
        topStart = cardTopStartDp.dp,
        topEnd = cardTopEndDp.dp,
        bottomEnd = cardBottomEndDp.dp,
        bottomStart = cardBottomStartDp.dp,
    ),
    large = RoundedCornerShape(buttonRadiusDp.dp),
)

@Composable
fun AppTheme(
    persona: Persona,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalPersona provides persona,
        LocalIsDarkTheme provides darkTheme,
    ) {
        MaterialTheme(
            colorScheme = persona.palette.toColorScheme(darkTheme),
            typography = AppTypography,
            shapes = persona.shapes.toMaterialShapes(),
            content = content,
        )
    }
}
