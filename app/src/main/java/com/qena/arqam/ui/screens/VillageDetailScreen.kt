package com.qena.arqam.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qena.arqam.data.*
import com.qena.arqam.ui.components.*
import com.qena.arqam.ui.theme.*

@Composable
fun VillageDetailScreen(
    villageName: String,
    dark: Boolean,
    onBack: () -> Unit,
    onShare: () -> Unit
) {
    val v = villages.find { it.name == villageName } ?: villages[0]
    val st = statusLabels[v.status]!!
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(if (dark) Zinc950 else SurfaceLight)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(if (dark) DarkBg.copy(alpha = 0.7f) else Color.White.copy(alpha = 0.7f))
                .padding(horizontal = 20.dp)
                .padding(top = 48.dp, bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = onShare,
                modifier = Modifier.size(40.dp).clip(CircleShape).background(if (dark) Color.White.copy(0.08f) else Color.White.copy(0.7f))
            ) {
                Icon(Icons.Rounded.Share, contentDescription = null, tint = if (dark) Color.White else PrimaryDark, modifier = Modifier.size(18.dp))
            }
            Text(v.name, fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = if (dark) Color.White else Zinc900)
            IconButton(
                onClick = onBack,
                modifier = Modifier.size(40.dp).clip(CircleShape).background(if (dark) Color.White.copy(0.08f) else Color.White.copy(0.7f))
            ) {
                Icon(Icons.Rounded.ArrowForward, contentDescription = null, tint = if (dark) Color.White else PrimaryDark, modifier = Modifier.size(20.dp))
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp)
                .padding(top = 8.dp, bottom = 40.dp)
        ) {
            // Hero card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(RadiusXl))
                    .drawBehind {
                        drawRoundRect(
                            brush = Brush.linearGradient(listOf(PrimaryDark, PrimaryMedium, PrimaryLight)),
                            cornerRadius = CornerRadius(RadiusXl.toPx())
                        )
                    }
                    .padding(24.dp)
            ) {
                // Decorative blob
                Box(
                    modifier = Modifier
                        .offset(x = (-48).dp, y = (-48).dp)
                        .size(192.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.1f))
                )

                Column {
                    Text(v.name, fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 32.sp, color = Color.White)
                    Text("${v.district} • 26.16°N, 32.72°E", fontFamily = TajawalFontFamily, fontSize = 13.sp, color = Color.White.copy(0.8f))

                    Spacer(modifier = Modifier.height(8.dp))

                    // Status badge
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(RadiusPill))
                            .background(Color.White.copy(alpha = 0.2f))
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(st.label, fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.White)
                            Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(st.color))
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Stat cards
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color.White.copy(alpha = 0.15f))
                                .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(14.dp))
                                .padding(16.dp)
                        ) {
                            Column {
                                Icon(Icons.Rounded.People, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(v.population, fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 22.sp, color = Color.White)
                                Text("عدد السكان", fontFamily = TajawalFontFamily, fontSize = 12.sp, color = Color.White.copy(0.8f))
                            }
                        }
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color.White.copy(alpha = 0.15f))
                                .border(1.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(14.dp))
                                .padding(16.dp)
                        ) {
                            Column {
                                Icon(Icons.Rounded.Work, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.height(6.dp))
                                Text("${v.projects}", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 22.sp, color = Color.White)
                                Text("عدد المشاريع", fontFamily = TajawalFontFamily, fontSize = 12.sp, color = Color.White.copy(0.8f))
                            }
                        }
                    }
                }
            }

            // Services
            Spacer(modifier = Modifier.height(24.dp))
            Text("الخدمات المقدمة", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 18.sp, color = if (dark) Color.White else Zinc900)
            Spacer(modifier = Modifier.height(12.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), reverseLayout = true) {
                items(services) { s ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(RadiusPill))
                            .drawBehind {
                                drawRoundRect(
                                    brush = Brush.horizontalGradient(listOf(PrimaryDark, PrimaryLight)),
                                    cornerRadius = CornerRadius(999f, 999f)
                                )
                            }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(s, fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color.White)
                    }
                }
            }

            // Progress donut
            Spacer(modifier = Modifier.height(24.dp))
            Text("تقدم المشاريع", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 18.sp, color = if (dark) Color.White else Zinc900)
            Spacer(modifier = Modifier.height(12.dp))
            GlassCard(dark = dark, modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    ProgressDonut(
                        progress = v.progress,
                        trackColor = if (dark) Color.White.copy(alpha = 0.1f) else Color(0xFFEEEEEE)
                    )
                    Text("${v.progress}%", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 24.sp, color = if (dark) Color.White else Zinc900)
                }
            }

            // Investment distribution
            Spacer(modifier = Modifier.height(24.dp))
            Text("تفاصيل الاستثمار", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 18.sp, color = if (dark) Color.White else Zinc900)
            Spacer(modifier = Modifier.height(12.dp))
            GlassCard(dark = dark, modifier = Modifier.fillMaxWidth()) {
                Column {
                    villageInvestments.forEachIndexed { i, it ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${it.value}%", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = if (dark) Color.White.copy(0.8f) else Color(0xFF52525b))
                            Text(it.label, fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = if (dark) Color.White else Zinc900)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        AnimatedProgressBar(progress = (it.value * 2.5).toInt(), delay = i * 100, height = 8.dp, dark = dark)
                        if (i < villageInvestments.size - 1) Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }

            // Before / After
            Spacer(modifier = Modifier.height(24.dp))
            Text("قبل وبعد", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 18.sp, color = if (dark) Color.White else Zinc900)
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                // Before
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(RadiusXl),
                    border = BorderStroke(1.dp, if (dark) Color.White.copy(0.1f) else Color.White.copy(0.8f)),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(4f / 3f)
                                .background(if (dark) Color.White.copy(0.06f) else Color(0xFFe8d5b0)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.Image, contentDescription = null, modifier = Modifier.size(40.dp), tint = if (dark) Color.White.copy(0.3f) else Color(0xFFa3845e))
                        }
                        Box(
                            modifier = Modifier.fillMaxWidth().background(if (dark) Color.White.copy(0.06f) else Color.White).padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("قبل التطوير", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = if (dark) Color.White.copy(0.7f) else TextSecondary)
                        }
                    }
                }
                // After
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(RadiusXl),
                    border = BorderStroke(1.dp, if (dark) Color.White.copy(0.1f) else Color.White.copy(0.8f)),
                    colors = CardDefaults.cardColors(containerColor = Color.Transparent)
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(4f / 3f)
                                .background(if (dark) PrimaryMedium.copy(0.2f) else Color(0xFFc8e6d0)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Rounded.Image, contentDescription = null, modifier = Modifier.size(40.dp), tint = if (dark) PrimaryLight else PrimaryDark)
                        }
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .drawBehind {
                                    drawRect(brush = Brush.horizontalGradient(listOf(PrimaryDark, PrimaryLight)))
                                }
                                .padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("بعد التطوير", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}
