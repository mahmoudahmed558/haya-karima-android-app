package com.qena.arqam.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.qena.arqam.data.HdiEntry
import com.qena.arqam.ui.theme.PrimaryDark
import com.qena.arqam.ui.theme.PrimaryMedium
import com.qena.arqam.ui.theme.PrimaryLight

@Composable
fun AreaChart(
    data: List<HdiEntry>,
    modifier: Modifier = Modifier,
    dark: Boolean = false,
    animationDelay: Int = 300
) {
    val animatedProgress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        animatedProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(1500, easing = EaseOutCubic)
        )
    }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(160.dp)
    ) {
        if (data.isEmpty()) return@Canvas

        val w = size.width
        val h = size.height - 24.dp.toPx() // Leave space for labels
        val stepX = w / (data.size - 1).coerceAtLeast(1)

        // Build paths
        val beforePath = Path()
        val afterPath = Path()
        val afterAreaPath = Path()

        data.forEachIndexed { i, d ->
            val x = i * stepX
            val yBefore = h - (d.before / 100f) * h * animatedProgress.value
            val yAfter = h - (d.after / 100f) * h * animatedProgress.value

            if (i == 0) {
                beforePath.moveTo(x, yBefore)
                afterPath.moveTo(x, yAfter)
                afterAreaPath.moveTo(0f, h)
                afterAreaPath.lineTo(x, yAfter)
            } else {
                beforePath.lineTo(x, yBefore)
                afterPath.lineTo(x, yAfter)
                afterAreaPath.lineTo(x, yAfter)
            }
        }

        // Close area path
        afterAreaPath.lineTo(w, h)
        afterAreaPath.close()

        // Draw area fill
        drawPath(
            path = afterAreaPath,
            brush = Brush.verticalGradient(
                colors = listOf(
                    PrimaryMedium.copy(alpha = 0.5f),
                    PrimaryLight.copy(alpha = 0f)
                )
            )
        )

        // Draw before line (dashed)
        drawPath(
            path = beforePath,
            color = if (dark) Color.White.copy(alpha = 0.3f) else Color(0xFF9ca3af),
            style = Stroke(
                width = 2.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 8f))
            )
        )

        // Draw after line
        drawPath(
            path = afterPath,
            brush = Brush.horizontalGradient(listOf(PrimaryDark, PrimaryLight)),
            style = Stroke(width = 2.5f.dp.toPx(), cap = StrokeCap.Round)
        )
    }
}

private val EaseOutCubic = CubicBezierEasing(0.33f, 1f, 0.68f, 1f)
