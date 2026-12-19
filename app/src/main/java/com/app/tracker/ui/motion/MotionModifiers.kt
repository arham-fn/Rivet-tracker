package com.app.tracker.ui.motion

import android.provider.Settings
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import com.app.tracker.data.local.MotionLevel
import com.app.tracker.ui.theme.LocalPersona
import kotlinx.coroutines.launch

@Composable
fun isReducedMotion(userLevel: MotionLevel): Boolean {
    if (userLevel == MotionLevel.OFF || userLevel == MotionLevel.REDUCED) return true
    val context = LocalContext.current
    val scale = remember(context) {
        runCatching {
            Settings.Global.getFloat(context.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f)
        }.getOrDefault(1f)
    }
    return scale == 0f
}

fun Modifier.springPress(
    enabled: Boolean = true,
    reducedMotion: Boolean = false,
    onClick: () -> Unit,
): Modifier = composed {
    val persona = LocalPersona.current
    val scale = remember { Animatable(1f) }
    val scope = rememberCoroutineScope()
    val haptic = LocalHapticFeedback.current

    this
        .graphicsLayer {
            scaleX = scale.value
            scaleY = scale.value
        }
        .pointerInput(enabled, reducedMotion, persona.id) {
            if (!enabled) return@pointerInput
            detectTapGestures(
                onPress = {
                    if (!reducedMotion) {
                        val target = 1f - (0.07f * persona.motion.intensity).coerceAtMost(0.10f)
                        scope.launch { scale.animateTo(target, spring(stiffness = persona.motion.snappyStiffness)) }
                    }
                    tryAwaitRelease()
                    if (!reducedMotion) {
                        scope.launch { scale.animateTo(1f, spring(dampingRatio = persona.motion.bouncyDamping, stiffness = persona.motion.snappyStiffness)) }
                    }
                },
                onTap = {
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    onClick()
                }
            )
        }
}
