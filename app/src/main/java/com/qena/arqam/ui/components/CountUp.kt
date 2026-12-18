package com.qena.arqam.ui.components

import androidx.compose.animation.core.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.qena.arqam.ui.theme.TajawalFontFamily
import kotlin.math.roundToInt

@Composable
fun CountUp(
    target: Int,
    modifier: Modifier = Modifier,
    style: TextStyle = TextStyle(
        fontFamily = TajawalFontFamily,
        fontWeight = FontWeight.Black,
        fontSize = 26.sp,
    ),
    color: Color = Color.Unspecified,
    suffix: String = "",
    prefix: String = "",
    delay: Int = 0,
    durationMs: Int = 1500
) {
    val animatedValue = remember { Animatable(0f) }

    LaunchedEffect(target) {
        kotlinx.coroutines.delay(delay.toLong())
        animatedValue.animateTo(
            targetValue = target.toFloat(),
            animationSpec = tween(
                durationMillis = durationMs,
                easing = CubicBezierEasing(0.33f, 1f, 0.68f, 1f)
            )
        )
    }

    Text(
        text = "$prefix${animatedValue.value.roundToInt()}$suffix",
        modifier = modifier,
        style = style,
        color = color,
    )
}
