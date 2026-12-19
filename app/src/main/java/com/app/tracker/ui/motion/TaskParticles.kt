package com.app.tracker.ui.motion

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun TaskCompleteBurst(
    triggerKey: Int,
    reducedMotion: Boolean,
    modifier: Modifier = Modifier,
) {
    if (triggerKey == 0 || reducedMotion) return
    val progress = remember(triggerKey) { Animatable(0f) }
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val ink = MaterialTheme.colorScheme.outline

    val particles = remember(triggerKey) {
        val rng = Random(triggerKey)
        List(18) {
            val angle = rng.nextFloat() * 6.28318f
            val speed = rng.nextFloat() * 180f + 80f
            Triple(angle, speed, it % 3)
        }
    }

    LaunchedEffect(triggerKey) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(520))
    }

    if (progress.value < 1f) {
        Canvas(modifier = modifier.fillMaxSize()) {
            val t = progress.value
            val alpha = (1f - t).coerceIn(0f, 1f)
            val cx = size.width / 2f
            val cy = size.height / 2f
            particles.forEach { (angle, speed, colorIdx) ->
                val dist = speed * t
                val x = cx + cos(angle) * dist
                val y = cy + sin(angle) * dist + (t * t * 90f)
                val c = when (colorIdx) {
                    0 -> primary
                    1 -> secondary
                    else -> ink
                }.copy(alpha = alpha)
                drawRect(color = c, topLeft = Offset(x, y), size = Size(10f, 10f))
            }
        }
    }
}
