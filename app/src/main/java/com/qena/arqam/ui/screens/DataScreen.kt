package com.qena.arqam.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun DataScreen(dark: Boolean) {
    var mode by remember { mutableStateOf("numbers") }
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(if (dark) Zinc950 else SurfaceLight)
            .padding(horizontal = 20.dp)
            .padding(top = 48.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // Mode toggle
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(RadiusPill))
                    .background(if (dark) Color.White.copy(0.06f) else Color.White.copy(0.7f))
                    .border(1.dp, if (dark) Color.White.copy(0.1f) else Color.White.copy(0.8f), RoundedCornerShape(RadiusPill))
                    .padding(4.dp)
            ) {
                listOf("numbers" to "أرقام", "impact" to "تأثير").forEach { (key, label) ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(RadiusPill))
                            .then(
                                if (mode == key)
                                    Modifier.drawBehind {
                                        drawRoundRect(
                                            brush = Brush.horizontalGradient(listOf(PrimaryDark, PrimaryLight)),
                                            cornerRadius = CornerRadius(999f, 999f)
                                        )
                                    }
                                else Modifier
                            )
                            .clickable { mode = key }
                            .padding(horizontal = 16.dp, vertical = 6.dp)
                    ) {
                        Text(label, fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = if (mode == key) Color.White else if (dark) Color.White else Zinc500)
                    }
                }
            }
            Text("لوحة البيانات", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 26.sp, color = if (dark) Color.White else Zinc900)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier.verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Donut chart
            GlassCard(dark = dark, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text("توزيع الاستثمار", fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = if (dark) Color.White else Zinc900, textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        // Legend
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            investmentDistribution.forEach { seg ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("${seg.value}%", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = if (dark) Color.White.copy(0.8f) else Color(0xFF52525b))
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(seg.label, fontFamily = TajawalFontFamily, fontSize = 13.sp, color = if (dark) Color.White else Zinc900)
                                        Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(seg.color))
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.width(20.dp))

                        // Donut
                        Box(contentAlignment = Alignment.Center) {
                            DonutChart(
                                segments = investmentDistribution,
                                trackColor = if (dark) Color.White.copy(0.06f) else Color(0xFFEEEEEE)
                            )
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("100%", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 22.sp, color = if (dark) Color.White else Zinc900)
                                Text("إجمالي", fontFamily = TajawalFontFamily, fontSize = 11.sp, color = if (dark) Color.White.copy(0.6f) else Zinc500)
                            }
                        }
                    }
                }
            }

            // HDI Area chart
            GlassCard(dark = dark, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text("مؤشر التنمية البشرية", fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = if (dark) Color.White else Zinc900, textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())
                    Text("2019 — 2025", fontFamily = TajawalFontFamily, fontSize = 12.sp, color = if (dark) Color.White.copy(0.6f) else TextSecondary, textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(12.dp))
                    AreaChart(data = hdiData, dark = dark)

                    // Year labels
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        hdiData.reversed().forEach { d ->
                            Text("${d.year}", fontFamily = TajawalFontFamily, fontSize = 9.sp, color = if (dark) Color.White.copy(0.5f) else Color(0xFF9ca3af))
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Stat pills
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            "+122%" to "تحسّن المؤشر",
                            "49" to "نقاط الفرق",
                            "23→24" to "أعلى نمو"
                        ).forEach { (value, label) ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(RadiusPill))
                                    .drawBehind {
                                        drawRoundRect(
                                            brush = Brush.horizontalGradient(listOf(AccentSoft, PrimaryLight)),
                                            cornerRadius = CornerRadius(999f, 999f)
                                        )
                                    }
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(label, fontFamily = TajawalFontFamily, fontSize = 11.sp, color = DarkBg)
                                    Text(value, fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 12.sp, color = DarkBg)
                                }
                            }
                        }
                    }
                }
            }

            // Services bar chart
            GlassCard(dark = dark, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text("الخدمات المقدمة", fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = if (dark) Color.White else Zinc900, textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())
                    Spacer(modifier = Modifier.height(16.dp))
                    BarChart(bars = servicesBars, dark = dark)
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}
