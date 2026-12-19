package com.app.tracker.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

object AppIcons {
    private fun icon(name: String, block: ImageVector.Builder.() -> Unit): ImageVector =
        ImageVector.Builder(
            name = name,
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply(block).build()

    private fun ImageVector.Builder.strokePath(pathBuilder: androidx.compose.ui.graphics.vector.PathBuilder.() -> Unit) {
        path(
            fill = null,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2.5f,
            strokeLineCap = StrokeCap.Square,
            strokeLineJoin = StrokeJoin.Miter,
            pathBuilder = pathBuilder,
        )
    }

    val Check: ImageVector by lazy {
        icon("Check") {
            strokePath {
                moveTo(4f, 12.5f)
                lineTo(9.5f, 18f)
                lineTo(20f, 6f)
            }
        }
    }

    val Plus: ImageVector by lazy {
        icon("Plus") {
            strokePath {
                moveTo(12f, 4f); lineTo(12f, 20f)
                moveTo(4f, 12f); lineTo(20f, 12f)
            }
        }
    }

    val Bolt: ImageVector by lazy {
        icon("Bolt") {
            strokePath {
                moveTo(13f, 2f)
                lineTo(4f, 14f)
                lineTo(11f, 14f)
                lineTo(10f, 22f)
                lineTo(20f, 10f)
                lineTo(13f, 10f)
                close()
            }
        }
    }

    val Calendar: ImageVector by lazy {
        icon("Calendar") {
            strokePath {
                moveTo(3f, 6f); lineTo(21f, 6f); lineTo(21f, 21f); lineTo(3f, 21f); close()
                moveTo(3f, 11f); lineTo(21f, 11f)
                moveTo(8f, 3f); lineTo(8f, 6f)
                moveTo(16f, 3f); lineTo(16f, 6f)
            }
        }
    }
}
