package com.qena.arqam.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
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
import com.qena.arqam.ui.components.GlassCard
import com.qena.arqam.ui.components.Sparkline
import com.qena.arqam.ui.theme.*

@Composable
fun ShareScreen(
    dark: Boolean,
    onBack: () -> Unit
) {
    val scrollState = rememberScrollState()

    val socials = listOf(
        Triple("WhatsApp", Color(0xFF25D366), "W"),
        Triple("Facebook", Color(0xFF1877F2), "f"),
        Triple("X", Color(0xFF0f172a), "X"),
        Triple("نسخ", Color(0xFF71717A), null),
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (dark) Zinc950 else SurfaceLight)
    ) {
        // Background blobs
        Box(modifier = Modifier.offset(x = 40.dp, y = 80.dp).size(240.dp).clip(CircleShape).background(PrimaryLight.copy(0.3f)))
        Box(modifier = Modifier.offset(x = (-40).dp, y = 400.dp).size(240.dp).clip(CircleShape).background(PrimaryMedium.copy(0.3f)))

        Column(modifier = Modifier.fillMaxSize().verticalScroll(scrollState)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(top = 48.dp, bottom = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(modifier = Modifier.size(40.dp)) // Spacer for centering
                Text("شارك الأثر", fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = if (dark) Color.White else Zinc900)
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(40.dp).clip(CircleShape).background(if (dark) Color.White.copy(0.08f) else Color.White.copy(0.7f))
                ) {
                    Icon(Icons.Rounded.ArrowForward, contentDescription = null, tint = if (dark) Color.White else PrimaryDark, modifier = Modifier.size(20.dp))
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Share card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp),
                shape = RoundedCornerShape(RadiusXl),
                elevation = CardDefaults.cardElevation(defaultElevation = 20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column {
                    // Card top — gradient
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .drawBehind {
                                drawRect(
                                    brush = Brush.linearGradient(listOf(PrimaryDark, PrimaryMedium, PrimaryLight))
                                )
                            }
                            .padding(24.dp)
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("قنا في أرقام", fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = Color.White)
                                Box(
                                    modifier = Modifier.size(36.dp).clip(RoundedCornerShape(12.dp)).background(Color.White.copy(0.2f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("ح", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 18.sp, color = Color.White)
                                }
                            }
                            Spacer(modifier = Modifier.height(24.dp))
                            Text("1.5 مليون", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 36.sp, color = Color.White, lineHeight = 44.sp)
                            Text("مستفيد من المبادرة", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.White.copy(0.85f))
                        }
                    }

                    // Card bottom
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("القرية", fontFamily = TajawalFontFamily, fontSize = 12.sp, color = TextSecondary)
                        Text("نجع حمادي", fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = Zinc900)
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.Start) {
                                Text("نسبة الإنجاز", fontFamily = TajawalFontFamily, fontSize = 11.sp, color = TextSecondary)
                                Text("95%", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 22.sp, color = PrimaryDark)
                            }
                            Sparkline(data = listOf(3, 5, 8, 6, 11, 14, 12, 18, 22), width = 140.dp, height = 42.dp)
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        HorizontalDivider(color = Zinc100)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("مبادرة حياة كريمة • محافظة قنا", fontFamily = TajawalFontFamily, fontSize = 11.sp, color = Zinc400)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Social buttons
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("شارك على", fontFamily = TajawalFontFamily, fontSize = 13.sp, color = if (dark) Color.White.copy(0.7f) else TextSecondary)
                Spacer(modifier = Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    socials.forEach { (name, color, letter) ->
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(color)
                                .clickable { },
                            contentAlignment = Alignment.Center
                        ) {
                            if (letter != null) {
                                Text(letter, fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 22.sp, color = Color.White)
                            } else {
                                Icon(Icons.Rounded.ContentCopy, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Save button
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(RadiusPill),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .drawBehind {
                                drawRoundRect(
                                    brush = Brush.horizontalGradient(listOf(PrimaryDark, PrimaryMedium, PrimaryLight)),
                                    cornerRadius = CornerRadius(999f, 999f)
                                )
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("حفظ كصورة", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.White)
                            Icon(Icons.Rounded.Download, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}
