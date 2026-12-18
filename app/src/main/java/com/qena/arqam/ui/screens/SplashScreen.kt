package com.qena.arqam.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qena.arqam.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val logoScale = remember { Animatable(0.6f) }
    val logoAlpha = remember { Animatable(0f) }
    val titleOffsetY = remember { Animatable(20f) }
    val titleAlpha = remember { Animatable(0f) }
    val subtitleOffsetY = remember { Animatable(20f) }
    val subtitleAlpha = remember { Animatable(0f) }
    val progressWidth = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        launch { logoScale.animateTo(1f, spring(dampingRatio = 0.6f, stiffness = 200f)) }
        launch { logoAlpha.animateTo(1f, tween(400)) }
        delay(300)
        launch { titleOffsetY.animateTo(0f, tween(400)) }
        launch { titleAlpha.animateTo(1f, tween(400)) }
        delay(150)
        launch { subtitleOffsetY.animateTo(0f, tween(400)) }
        launch { subtitleAlpha.animateTo(0.85f, tween(400)) }
        launch { progressWidth.animateTo(1f, tween(1800, easing = EaseInOutCubic)) }
        delay(1700)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawBehind {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(PrimaryDark, PrimaryMedium, PrimaryLight),
                        start = Offset.Zero,
                        end = Offset(size.width, size.height)
                    )
                )
            },
        contentAlignment = Alignment.Center
    ) {
        // Decorative blobs
        Box(
            modifier = Modifier
                .offset(x = 80.dp, y = (-80).dp)
                .size(288.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(AccentSoft.copy(alpha = 0.4f))
                .align(Alignment.TopEnd)
        )
        Box(
            modifier = Modifier
                .offset(x = (-64).dp, y = 96.dp)
                .size(320.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(DarkBg.copy(alpha = 0.3f))
                .align(Alignment.BottomStart)
        )
        Box(
            modifier = Modifier
                .offset(x = (-40).dp)
                .size(160.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(Color.White.copy(alpha = 0.3f))
                .align(Alignment.CenterStart)
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = androidx.compose.ui.res.painterResource(id = com.qena.arqam.R.drawable.app_logo),
                contentDescription = "Logo",
                modifier = Modifier
                    .scale(logoScale.value)
                    .alpha(logoAlpha.value)
                    .size(112.dp)
                    .clip(RoundedCornerShape(24.dp))
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text("قنا في أرقام", modifier = Modifier.offset(y = titleOffsetY.value.dp).alpha(titleAlpha.value), fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 32.sp, color = Color.White, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(8.dp))
            Text("تحليل تأثير مبادرة حياة كريمة", modifier = Modifier.offset(y = subtitleOffsetY.value.dp).alpha(subtitleAlpha.value), fontFamily = TajawalFontFamily, fontWeight = FontWeight.Normal, fontSize = 14.sp, color = Color.White.copy(alpha = 0.8f), textAlign = TextAlign.Center)
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 64.dp, start = 40.dp, end = 40.dp)
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(Color.White.copy(alpha = 0.2f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(progressWidth.value)
                    .clip(RoundedCornerShape(999.dp))
                    .background(Color.White)
            )
        }
    }
}

private val EaseInOutCubic = CubicBezierEasing(0.65f, 0f, 0.35f, 1f)
