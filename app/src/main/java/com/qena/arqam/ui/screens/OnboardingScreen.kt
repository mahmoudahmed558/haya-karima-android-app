package com.qena.arqam.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qena.arqam.ui.components.GradientButton
import com.qena.arqam.ui.theme.*
import kotlinx.coroutines.launch

data class OnboardingSlide(
    val icon: ImageVector,
    val title: String,
    val desc: String
)

@Composable
fun OnboardingScreen(onFinished: () -> Unit) {
    val slides = listOf(
        OnboardingSlide(Icons.Rounded.LocationOn, "اكتشف قرى قنا", "تابع 12 قرية ومشاريعها التنموية على ضفاف النيل"),
        OnboardingSlide(Icons.Rounded.BarChart, "أرقام حقيقية", "إحصائيات تفاعلية عن الاستثمارات والخدمات"),
        OnboardingSlide(Icons.Rounded.AutoAwesome, "شارك الأثر", "شارك إنجازات المبادرة مع الجميع"),
    )

    val pagerState = rememberPagerState(pageCount = { slides.size })
    val scope = rememberCoroutineScope()

    // Icon pulse animation
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val iconScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "iconScale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceLight)
    ) {
        // Background blobs
        Box(
            modifier = Modifier
                .size(288.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(PrimaryLight.copy(alpha = 0.2f))
                .align(Alignment.TopEnd)
        )
        Box(
            modifier = Modifier
                .offset(y = 80.dp)
                .size(288.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(PrimaryMedium.copy(alpha = 0.2f))
                .align(Alignment.BottomStart)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp)
                .padding(top = 60.dp, bottom = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Skip button
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                TextButton(onClick = onFinished) {
                    Text(
                        "تخطي",
                        fontFamily = TajawalFontFamily,
                        fontWeight = FontWeight.Medium,
                        fontSize = 15.sp,
                        color = TextSecondary,
                    )
                }
            }

            // Pager
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f),
                reverseLayout = true, // RTL
            ) { page ->
                val slide = slides[page]
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .scale(iconScale)
                            .size(128.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .drawBehind {
                                drawRoundRect(
                                    brush = Brush.linearGradient(
                                        listOf(PrimaryDark, PrimaryMedium, PrimaryLight)
                                    ),
                                    cornerRadius = CornerRadius(24.dp.toPx())
                                )
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = slide.icon,
                            contentDescription = null,
                            modifier = Modifier.size(56.dp),
                            tint = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    Text(
                        text = slide.title,
                        fontFamily = TajawalFontFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 28.sp,
                        color = Zinc900,
                        textAlign = TextAlign.Center,
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = slide.desc,
                        fontFamily = TajawalFontFamily,
                        fontWeight = FontWeight.Normal,
                        fontSize = 15.sp,
                        lineHeight = 26.sp,
                        color = TextSecondary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.widthIn(max = 300.dp),
                    )
                }
            }

            // Dot indicators
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                repeat(slides.size) { idx ->
                    val isActive = pagerState.currentPage == idx
                    val width by animateDpAsState(
                        targetValue = if (isActive) 28.dp else 8.dp,
                        animationSpec = spring(dampingRatio = 0.8f),
                        label = "dotWidth"
                    )
                    Box(
                        modifier = Modifier
                            .height(8.dp)
                            .width(width)
                            .clip(RoundedCornerShape(999.dp))
                            .then(
                                if (isActive)
                                    Modifier.drawBehind {
                                        drawRoundRect(
                                            brush = Brush.horizontalGradient(
                                                listOf(PrimaryDark, PrimaryLight)
                                            ),
                                            cornerRadius = CornerRadius(999f, 999f)
                                        )
                                    }
                                else
                                    Modifier.background(Color(0xFFd4d4d8))
                            )
                    )
                }
            }

            // Next/Start button
            GradientButton(
                text = if (pagerState.currentPage < slides.size - 1) "التالي" else "ابدأ الآن",
                onClick = {
                    if (pagerState.currentPage < slides.size - 1) {
                        scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                    } else {
                        onFinished()
                    }
                }
            )
        }
    }
}
