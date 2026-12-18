package com.qena.arqam.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.qena.arqam.data.InvestmentSegment

@Composable
fun DonutChart(
    segments: List<InvestmentSegment>,
    modifier: Modifier = Modifier,
    size: Dp = 140.dp,
    strokeWidth: Dp = 18.dp,
    trackColor: Color = Color(0xFFEEEEEE),
    animationDelay: Int = 200
) {
    val total = segments.sumOf { it.value }.toFloat()
    val animatedProgress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        animatedProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(1500, easing = EaseOutCubic)
        )
    }

    Canvas(modifier = modifier.size(size)) {
        val stroke = strokeWidth.toPx()
        val radius = (this.size.minDimension - stroke) / 2f
        val center = Offset(this.size.width / 2f, this.size.height / 2f)
        val topLeft = Offset(center.x - radius, center.y - radius)
        val arcSize = Size(radius * 2, radius * 2)

        // Track
        drawCircle(
            color = trackColor,
            radius = radius,
            center = center,
            style = Stroke(width = stroke)
        )

        // Segments
        var startAngle = -90f
        segments.forEach { seg ->
            val sweep = (seg.value / total) * 360f * animatedProgress.value
            drawArc(
                color = seg.color,
                startAngle = startAngle,
                sweepAngle = sweep,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Butt)
            )
            startAngle += (seg.value / total) * 360f * animatedProgress.value
        }
    }
}

@Composable
fun ProgressDonut(
    progress: Int,
    modifier: Modifier = Modifier,
    size: Dp = 160.dp,
    strokeWidth: Dp = 14.dp,
    trackColor: Color = Color(0xFFEEEEEE),
    animationDelay: Int = 200
) {
    val animatedProgress = remember { Animatable(0f) }

    LaunchedEffect(progress) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        animatedProgress.animateTo(
            targetValue = progress / 100f,
            animationSpec = tween(1500, easing = EaseOutCubic)
        )
    }

    Canvas(modifier = modifier.size(size)) {
        val stroke = strokeWidth.toPx()
        val radius = (this.size.minDimension - stroke) / 2f
        val center = Offset(this.size.width / 2f, this.size.height / 2f)
        val topLeft = Offset(center.x - radius, center.y - radius)
        val arcSize = Size(radius * 2, radius * 2)

        // Track
        drawCircle(
            color = trackColor,
            radius = radius,
            center = center,
            style = Stroke(width = stroke)
        )

        // Progress arc with gradient-like effect
        val sweep = 360f * animatedProgress.value
        drawArc(
            color = Color(0xFF1F6F5F),
            startAngle = -90f,
            sweepAngle = sweep * 0.5f,
            useCenter = false,
            topLeft = topLeft,
            size = arcSize,
            style = Stroke(width = stroke, cap = StrokeCap.Round)
        )
        if (sweep > 180f) {
            drawArc(
                color = Color(0xFF2FA084),
                startAngle = -90f + sweep * 0.5f,
                sweepAngle = sweep * 0.3f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
        }
        if (sweep > 288f) {
            drawArc(
                color = Color(0xFF6FCF97),
                startAngle = -90f + sweep * 0.8f,
                sweepAngle = sweep * 0.2f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
        }
    }
}

private val EaseOutCubic = CubicBezierEasing(0.33f, 1f, 0.68f, 1f)
