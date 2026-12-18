package com.qena.arqam.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.qena.arqam.ui.theme.PrimaryDark
import com.qena.arqam.ui.theme.PrimaryLight

@Composable
fun Sparkline(
    data: List<Int>,
    modifier: Modifier = Modifier,
    width: Dp = 64.dp,
    height: Dp = 32.dp
) {
    if (data.isEmpty()) return
    val maxVal = data.max().toFloat()
    val minVal = data.min().toFloat()
    val range = if (maxVal == minVal) 1f else maxVal - minVal

    Canvas(modifier = modifier.width(width).height(height)) {
        val stepX = size.width / (data.size - 1).coerceAtLeast(1)
        val path = Path()

        data.forEachIndexed { i, v ->
            val x = i * stepX
            val y = size.height - ((v - minVal) / range) * size.height * 0.8f - size.height * 0.1f
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }

        drawPath(
            path = path,
            brush = Brush.horizontalGradient(listOf(PrimaryDark, PrimaryLight)),
            style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
        )
    }
}
