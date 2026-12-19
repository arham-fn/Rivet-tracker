package com.app.tracker.ui.dashboard

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

@Composable
fun Heatmap8WeekCanvas(
    counts: List<Int>,
    modifier: Modifier = Modifier,
) {
    val activeColor = MaterialTheme.colorScheme.primary
    val neutralColor = MaterialTheme.colorScheme.surfaceVariant
    val border = MaterialTheme.colorScheme.outline
    val activeDays = counts.count { it > 0 }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(92.dp)
            .semantics { contentDescription = "8-week consistency heatmap: $activeDays active days out of 56" }
    ) {
        val cols = 14
        val rows = 4
        val gap = 4.dp.toPx()
        val cellW = (size.width - gap * (cols - 1)) / cols
        val cellH = (size.height - gap * (rows - 1)) / rows

        counts.take(56).forEachIndexed { idx, count ->
            val col = idx % cols
            val row = idx / cols
            val x = col * (cellW + gap)
            val y = row * (cellH + gap)
            val fill = if (count > 0) activeColor else neutralColor
            drawRect(color = fill, topLeft = Offset(x, y), size = Size(cellW, cellH))
            drawRect(color = border, topLeft = Offset(x, y), size = Size(cellW, cellH), style = Stroke(width = 1.5f))
        }
    }
}

@Composable
fun PlannedVsDoneBarCanvas(
    planned: Int,
    completed: Int,
    modifier: Modifier = Modifier,
) {
    val primary = MaterialTheme.colorScheme.primary
    val track = MaterialTheme.colorScheme.surfaceVariant
    val border = MaterialTheme.colorScheme.outline
    val ratio = if (planned <= 0) 0f else (completed.toFloat() / planned).coerceIn(0f, 1f)

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(22.dp)
            .semantics { contentDescription = "Completed $completed of $planned planned tasks" }
    ) {
        drawRect(color = track, size = size)
        drawRect(color = primary, size = Size(size.width * ratio, size.height))
        drawRect(color = border, size = size, style = Stroke(width = 2.5.dp.toPx()))
    }
}

@Composable
fun MoodSparklineCanvas(
    values: List<Float>,
    modifier: Modifier = Modifier,
) {
    val lineColor = MaterialTheme.colorScheme.secondary
    val dotColor = MaterialTheme.colorScheme.onSurface
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .semantics { contentDescription = "14-day mood trend with ${values.size} data points" }
    ) {
        if (values.size < 2) return@Canvas
        val stepX = size.width / (values.size - 1)
        val path = Path()
        values.forEachIndexed { i, v ->
            val x = i * stepX
            val y = size.height - ((v - 1f) / 4f).coerceIn(0f, 1f) * (size.height - 12f) - 6f
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(path, color = lineColor, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Square))
        values.forEachIndexed { i, v ->
            val x = i * stepX
            val y = size.height - ((v - 1f) / 4f).coerceIn(0f, 1f) * (size.height - 12f) - 6f
            drawCircle(dotColor, radius = 4.dp.toPx(), center = Offset(x, y))
        }
    }
}
