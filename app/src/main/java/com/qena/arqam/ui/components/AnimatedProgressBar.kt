package com.qena.arqam.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.qena.arqam.ui.theme.PrimaryDark
import com.qena.arqam.ui.theme.PrimaryLight
import com.qena.arqam.ui.theme.PrimaryMedium

@Composable
fun AnimatedProgressBar(
    progress: Int,
    modifier: Modifier = Modifier,
    height: Dp = 6.dp,
    delay: Int = 0,
    dark: Boolean = false
) {
    val animatedProgress = remember { Animatable(0f) }

    LaunchedEffect(progress) {
        kotlinx.coroutines.delay(delay.toLong())
        animatedProgress.animateTo(
            targetValue = progress / 100f,
            animationSpec = tween(
                durationMillis = 1200,
                easing = EaseOutCubic
            )
        )
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(999.dp))
            .drawBehind {
                // Track
                drawRoundRect(
                    color = if (dark) Color.White.copy(alpha = 0.1f) else Color(0xFFEEEEEE),
                    cornerRadius = CornerRadius(999f, 999f)
                )
                // Fill
                val fillWidth = size.width * animatedProgress.value
                if (fillWidth > 0) {
                    drawRoundRect(
                        brush = Brush.horizontalGradient(
                            colors = listOf(PrimaryDark, PrimaryMedium, PrimaryLight),
                            startX = 0f,
                            endX = size.width
                        ),
                        size = Size(fillWidth, size.height),
                        cornerRadius = CornerRadius(999f, 999f)
                    )
                }
            }
    )
}

private val EaseOutCubic = CubicBezierEasing(0.33f, 1f, 0.68f, 1f)
