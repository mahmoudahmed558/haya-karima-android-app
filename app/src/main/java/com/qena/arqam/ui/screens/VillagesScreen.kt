package com.qena.arqam.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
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
fun VillagesScreen(
    dark: Boolean,
    onVillageClick: (String) -> Unit
) {
    var filter by remember { mutableStateOf("all") }
    var query by remember { mutableStateOf("") }

    val filtered = villages.filter { v ->
        val matchFilter = when (filter) {
            "all" -> true
            "done" -> v.status == VillageStatus.DONE
            "progress" -> v.status == VillageStatus.IN_PROGRESS
            "needs" -> v.status == VillageStatus.NEEDS_WORK
            else -> true
        }
        val matchQuery = query.isEmpty() || v.name.contains(query)
        matchFilter && matchQuery
    }

    val chips = listOf(
        Triple("all", "الكل", null),
        Triple("done", "مكتملة", StatusDone),
        Triple("progress", "قيد التنفيذ", StatusProgress),
        Triple("needs", "تحتاج تطوير", StatusNeeds),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(if (dark) Zinc950 else SurfaceLight)
            .padding(horizontal = 20.dp)
            .padding(top = 48.dp)
    ) {
        Text("قرى قنا", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 26.sp, color = if (dark) Color.White else Zinc900, textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())
        Text("تصفّح المشاريع التنموية في كل قرية", fontFamily = TajawalFontFamily, fontSize = 13.sp, color = if (dark) Color.White.copy(0.6f) else TextSecondary, textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(16.dp))

        // Search bar
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("ابحث عن قرية...", fontFamily = TajawalFontFamily, fontSize = 14.sp, textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())
            },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = if (dark) AccentSoft else PrimaryDark) },
            shape = RoundedCornerShape(RadiusPill),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = if (dark) Color.White.copy(0.06f) else Color.White.copy(0.7f),
                unfocusedContainerColor = if (dark) Color.White.copy(0.06f) else Color.White.copy(0.7f),
                focusedBorderColor = if (dark) Color.White.copy(0.1f) else Color.White.copy(0.8f),
                unfocusedBorderColor = if (dark) Color.White.copy(0.1f) else Color.White.copy(0.8f),
                focusedTextColor = if (dark) Color.White else TextPrimary,
                unfocusedTextColor = if (dark) Color.White else TextPrimary,
            ),
            singleLine = true,
            textStyle = LocalTextStyle.current.copy(fontFamily = TajawalFontFamily, fontSize = 14.sp, textAlign = TextAlign.End)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Filter chips
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            reverseLayout = true
        ) {
            itemsIndexed(chips) { _, (key, label, dotColor) ->
                val active = filter == key
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(RadiusPill))
                        .then(
                            if (active) Modifier.drawBehind {
                                drawRoundRect(
                                    brush = Brush.horizontalGradient(listOf(PrimaryDark, PrimaryLight)),
                                    cornerRadius = CornerRadius(999f, 999f)
                                )
                            }
                            else Modifier
                                .background(if (dark) Color.White.copy(0.06f) else Color.White)
                                .border(1.dp, if (dark) Color.White.copy(0.1f) else Color(0xFFe4e4e7), RoundedCornerShape(RadiusPill))
                        )
                        .clickable { filter = key }
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(label, fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = if (active) Color.White else if (dark) Color.White else Zinc500)
                        if (dotColor != null) {
                            Box(modifier = Modifier.size(8.dp).clip(RoundedCornerShape(4.dp)).background(if (active) Color.White else dotColor))
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Village list
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            itemsIndexed(filtered) { idx, v ->
                val st = statusLabels[v.status]!!
                GlassCard(
                    dark = dark,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onVillageClick(v.name) }
                ) {
                    Column {
                        // Top row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Rounded.ChevronLeft, contentDescription = null, tint = if (dark) AccentSoft else PrimaryDark, modifier = Modifier.size(20.dp))
                            Column(horizontalAlignment = Alignment.End) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(RadiusPill))
                                            .background(st.bg)
                                            .padding(horizontal = 12.dp, vertical = 4.dp)
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Text(st.label, fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 11.sp, color = st.color)
                                            Box(modifier = Modifier.size(6.dp).clip(RoundedCornerShape(3.dp)).background(st.color))
                                        }
                                    }
                                    Text(v.name, fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = if (dark) Color.White else Zinc900)
                                }
                                Text(v.district, fontFamily = TajawalFontFamily, fontSize = 12.sp, color = if (dark) Color.White.copy(0.6f) else TextSecondary)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Stat pills
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(RadiusPill))
                                        .background(if (dark) Color.White.copy(0.06f) else SurfaceLight)
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text("${v.projects} مشروع", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = if (dark) Color.White.copy(0.8f) else Color(0xFF52525b))
                                        Icon(Icons.Rounded.Work, contentDescription = null, modifier = Modifier.size(13.dp), tint = PrimaryMedium)
                                    }
                                }
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(RadiusPill))
                                        .background(if (dark) Color.White.copy(0.06f) else SurfaceLight)
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text("${v.population} نسمة", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = if (dark) Color.White.copy(0.8f) else Color(0xFF52525b))
                                        Icon(Icons.Rounded.People, contentDescription = null, modifier = Modifier.size(13.dp), tint = PrimaryMedium)
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Progress
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            AnimatedProgressBar(progress = v.progress, modifier = Modifier.weight(1f), height = 8.dp, delay = 200 + idx * 50, dark = dark)
                            Text("${v.progress}%", fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp, color = if (dark) Color.White else Zinc900)
                        }
                    }
                }
            }
        }
    }
}
