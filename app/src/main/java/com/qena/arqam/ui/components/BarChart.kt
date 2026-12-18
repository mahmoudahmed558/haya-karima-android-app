package com.qena.arqam.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qena.arqam.data.ServiceBar
import com.qena.arqam.ui.theme.*

@Composable
fun BarChart(
    bars: List<ServiceBar>,
    modifier: Modifier = Modifier,
    dark: Boolean = false,
    animationDelay: Int = 400
) {
    val maxValue = bars.maxOf { it.value }.toFloat()

    val animatedProgress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        animatedProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(1200, easing = CubicBezierEasing(0.33f, 1f, 0.68f, 1f))
        )
    }

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(220.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.Bottom
    ) {
        bars.forEach { bar ->
            val barHeight = (bar.value / maxValue) * 130f * animatedProgress.value

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = bar.value.toString(),
                    fontFamily = TajawalFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 12.sp,
                    color = if (dark) Color.White else Zinc900,
                )

                Spacer(modifier = Modifier.height(4.dp))

                Box(
                    modifier = Modifier
                        .width(36.dp)
                        .height(barHeight.dp)
                        .clip(RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp))
                        .drawBehind {
                            drawRoundRect(
                                brush = Brush.verticalGradient(listOf(PrimaryDark, PrimaryLight)),
                                cornerRadius = CornerRadius(14.dp.toPx(), 14.dp.toPx())
                            )
                        }
                )

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(if (dark) Color.White.copy(alpha = 0.08f) else SurfaceLight),
                    contentAlignment = Alignment.Center
                ) {
                    AppIcon(icon = bar.icon, tint = PrimaryDark)
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = bar.label,
                    fontFamily = TajawalFontFamily,
                    fontWeight = FontWeight.Normal,
                    fontSize = 11.sp,
                    color = if (dark) Color.White.copy(alpha = 0.6f) else TextSecondary,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}
