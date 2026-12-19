package com.app.tracker.ui.motion

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.app.tracker.persona.MascotMood
import com.app.tracker.ui.theme.LocalPersona

@Composable
fun RivetMascot(
    mood: MascotMood,
    reducedMotion: Boolean,
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
) {
    val persona = LocalPersona.current
    val infinite = rememberInfiniteTransition(label = "mascot_idle")
    val bobY by infinite.animateFloat(
        initialValue = -2f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(
            animation = tween((1200 / persona.motion.intensity.coerceAtLeast(0.5f)).toInt(), easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "bobY"
    )

    val primary = MaterialTheme.colorScheme.primary
    val ink = MaterialTheme.colorScheme.onPrimary
    val border = MaterialTheme.colorScheme.outline

    AnimatedContent(
        targetState = mood,
        transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(150)) },
        label = "mascot_mood"
    ) { targetMood ->
        Canvas(
            modifier = modifier
                .size(size)
                .graphicsLayer { translationY = if (reducedMotion) 0f else bobY }
                .semantics { contentDescription = "Mascot mood: ${targetMood.name.lowercase()}" }
        ) {
            val w = this.size.width
            val h = this.size.height
            val stroke = Stroke(width = w * 0.06f, cap = StrokeCap.Square)

            drawRoundRect(
                color = border,
                topLeft = Offset(w * 0.14f, h * 0.18f),
                size = Size(w * 0.78f, h * 0.74f),
                cornerRadius = CornerRadius(w * 0.12f, w * 0.12f)
            )
            drawRoundRect(
                color = primary,
                topLeft = Offset(w * 0.08f, h * 0.12f),
                size = Size(w * 0.78f, h * 0.74f),
                cornerRadius = CornerRadius(w * 0.12f, w * 0.12f)
            )
            drawRoundRect(
                color = border,
                topLeft = Offset(w * 0.08f, h * 0.12f),
                size = Size(w * 0.78f, h * 0.74f),
                cornerRadius = CornerRadius(w * 0.12f, w * 0.12f),
                style = stroke
            )

            val eyeY = h * 0.42f
            val leftEyeX = w * 0.34f
            val rightEyeX = w * 0.60f

            when (targetMood) {
                MascotMood.HYPER -> {
                    drawCircle(ink, radius = w * 0.07f, center = Offset(leftEyeX, eyeY))
                    drawCircle(ink, radius = w * 0.07f, center = Offset(rightEyeX, eyeY))
                    drawLine(ink, Offset(w * 0.32f, h * 0.64f), Offset(w * 0.62f, h * 0.64f), strokeWidth = w * 0.06f)
                }
                MascotMood.SLEEPY -> {
                    drawLine(ink, Offset(leftEyeX - 8f, eyeY), Offset(leftEyeX + 8f, eyeY), strokeWidth = w * 0.05f)
                    drawLine(ink, Offset(rightEyeX - 8f, eyeY), Offset(rightEyeX + 8f, eyeY), strokeWidth = w * 0.05f)
                    drawCircle(ink, radius = w * 0.04f, center = Offset(w * 0.47f, h * 0.65f))
                }
                MascotMood.SMUG -> {
                    drawLine(ink, Offset(leftEyeX - 8f, eyeY - 4f), Offset(leftEyeX + 8f, eyeY + 2f), strokeWidth = w * 0.06f)
                    drawLine(ink, Offset(rightEyeX - 8f, eyeY + 2f), Offset(rightEyeX + 8f, eyeY - 4f), strokeWidth = w * 0.06f)
                    drawLine(ink, Offset(w * 0.36f, h * 0.65f), Offset(w * 0.60f, h * 0.60f), strokeWidth = w * 0.05f)
                }
                MascotMood.GENTLE -> {
                    drawCircle(ink, radius = w * 0.05f, center = Offset(leftEyeX, eyeY))
                    drawCircle(ink, radius = w * 0.05f, center = Offset(rightEyeX, eyeY))
                    drawArc(ink, 0f, 180f, false, topLeft = Offset(w * 0.35f, h * 0.54f), size = Size(w * 0.24f, h * 0.14f), style = stroke)
                }
                MascotMood.CHAOTIC -> {
                    drawRect(ink, topLeft = Offset(leftEyeX - 7f, eyeY - 7f), size = Size(14f, 14f))
                    drawCircle(ink, radius = w * 0.04f, center = Offset(rightEyeX, eyeY))
                    drawLine(ink, Offset(w * 0.30f, h * 0.66f), Offset(w * 0.44f, h * 0.58f), strokeWidth = w * 0.05f)
                    drawLine(ink, Offset(w * 0.44f, h * 0.58f), Offset(w * 0.62f, h * 0.66f), strokeWidth = w * 0.05f)
                }
                MascotMood.ZEN -> {
                    drawLine(ink, Offset(leftEyeX - 8f, eyeY), Offset(leftEyeX + 8f, eyeY), strokeWidth = w * 0.05f)
                    drawLine(ink, Offset(rightEyeX - 8f, eyeY), Offset(rightEyeX + 8f, eyeY), strokeWidth = w * 0.05f)
                    drawLine(ink, Offset(w * 0.38f, h * 0.64f), Offset(w * 0.56f, h * 0.64f), strokeWidth = w * 0.05f)
                }
            }
        }
    }
}
