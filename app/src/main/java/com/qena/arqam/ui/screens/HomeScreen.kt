package com.qena.arqam.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qena.arqam.data.*
import com.qena.arqam.ui.components.*
import com.qena.arqam.ui.theme.*

@Composable
fun HomeScreen(
    dark: Boolean,
    onToggleDark: () -> Unit,
    onNavigateVillages: () -> Unit,
    onNavigateShare: () -> Unit
) {
    val scrollState = rememberScrollState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (dark) Zinc950 else SurfaceLight)
    ) {
        // Background blobs
        Box(
            modifier = Modifier
                .offset(x = (-64).dp, y = (-80).dp)
                .size(288.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(
                    if (dark) PrimaryMedium.copy(alpha = 0.18f)
                    else AccentSoft.copy(alpha = 0.5f)
                )
        )
        Box(
            modifier = Modifier
                .offset(x = 64.dp, y = 250.dp)
                .size(256.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(
                    if (dark) PrimaryDark.copy(alpha = 0.2f)
                    else PrimaryLight.copy(alpha = 0.35f)
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (dark) DarkBg.copy(alpha = 0.7f)
                        else Color.White.copy(alpha = 0.7f)
                    )
                    .padding(horizontal = 20.dp)
                    .padding(top = 48.dp, bottom = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Theme toggle (left in RTL)
                IconButton(
                    onClick = onToggleDark,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(
                            if (dark) Color.White.copy(alpha = 0.1f)
                            else Color.White.copy(alpha = 0.6f)
                        )
                ) {
                    Icon(
                        imageVector = if (dark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                        contentDescription = "Toggle dark mode",
                        tint = if (dark) Color(0xFFfbbf24) else PrimaryDark,
                    )
                }

                // Greeting + Logo (right in RTL)
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text("مرحبًا 👋", fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = if (dark) Color.White else Zinc900)
                        Text("اكتشف أرقام محافظة قنا", fontFamily = TajawalFontFamily, fontSize = 12.sp, color = if (dark) Color.White.copy(alpha = 0.6f) else TextSecondary)
                    }
                    Image(
                        painter = androidx.compose.ui.res.painterResource(id = com.qena.arqam.R.drawable.app_logo),
                        contentDescription = "Logo",
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(14.dp))
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // KPIs
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                reverseLayout = true
            ) {
                itemsIndexed(kpis) { idx, k ->
                    GlassCard(dark = dark, modifier = Modifier.width(170.dp)) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Sparkline(data = k.spark)
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .drawBehind {
                                            drawRoundRect(
                                                brush = Brush.linearGradient(listOf(PrimaryDark, PrimaryLight)),
                                                cornerRadius = CornerRadius(14.dp.toPx())
                                            )
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    AppIcon(icon = k.icon)
                                }
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(k.value, fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 26.sp, color = if (dark) Color.White else Zinc900)
                            Text(k.label, fontFamily = TajawalFontFamily, fontSize = 13.sp, color = if (dark) Color.White.copy(alpha = 0.6f) else TextSecondary)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Sectors header
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TextButton(onClick = onNavigateVillages) {
                    Icon(Icons.Rounded.ChevronLeft, contentDescription = null, tint = PrimaryMedium, modifier = Modifier.size(16.dp))
                    Text("عرض الكل", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = PrimaryMedium)
                }
                Text("أبرز القطاعات", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 18.sp, color = if (dark) Color.White else Zinc900)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 2x2 sector grid
            val screenWidth = 360 // approximate
            Column(modifier = Modifier.padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                for (row in sectors.chunked(2)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        for (s in row) {
                            GlassCard(dark = dark, modifier = Modifier.weight(1f)) {
                                Column {
                                    Box(
                                        modifier = Modifier
                                            .size(48.dp)
                                            .clip(RoundedCornerShape(14.dp))
                                            .drawBehind {
                                                drawRoundRect(
                                                    brush = Brush.linearGradient(listOf(PrimaryDark, PrimaryLight)),
                                                    cornerRadius = CornerRadius(14.dp.toPx())
                                                )
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        AppIcon(icon = s.icon)
                                    }
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(s.name, fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = if (dark) Color.White else Zinc900)
                                    Text(s.count, fontFamily = TajawalFontFamily, fontSize = 12.sp, color = if (dark) Color.White.copy(alpha = 0.6f) else TextSecondary)
                                    Spacer(modifier = Modifier.height(12.dp))
                                    AnimatedProgressBar(progress = s.progress, delay = 500, dark = dark)
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Insights
            Text(
                "أحدث الرؤى",
                modifier = Modifier.padding(horizontal = 20.dp),
                fontFamily = TajawalFontFamily,
                fontWeight = FontWeight.Black,
                fontSize = 18.sp,
                color = if (dark) Color.White else Zinc900
            )
            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                reverseLayout = true
            ) {
                itemsIndexed(insights) { _, it ->
                    Card(
                        modifier = Modifier.width(260.dp),
                        shape = RoundedCornerShape(RadiusXl),
                        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                        border = BorderStroke(2.dp, Brush.linearGradient(listOf(PrimaryDark, PrimaryMedium, PrimaryLight)))
                    ) {
                        Column(
                            modifier = Modifier
                                .background(if (dark) DarkBg else Color.White.copy(alpha = 0.95f))
                                .clickable { onNavigateShare() }
                                .padding(16.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(it.title, fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = if (dark) Color.White else Zinc900)
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .drawBehind {
                                            drawRoundRect(
                                                brush = Brush.linearGradient(listOf(PrimaryDark, PrimaryLight)),
                                                cornerRadius = CornerRadius(999f)
                                            )
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.White)
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(it.desc, fontFamily = TajawalFontFamily, fontSize = 13.sp, lineHeight = 21.sp, color = if (dark) Color.White.copy(alpha = 0.7f) else TextSecondary)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}
