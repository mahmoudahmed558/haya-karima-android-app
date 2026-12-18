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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qena.arqam.ui.components.GlassCard
import com.qena.arqam.ui.theme.*

@Composable
fun MoreScreen(
    dark: Boolean,
    onToggleDark: () -> Unit,
    onNavigateShare: () -> Unit = {}
) {
    val scrollState = rememberScrollState()
    var showAboutDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }

    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            title = {
                Text("عن التطبيق", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, textAlign = TextAlign.Right, modifier = Modifier.fillMaxWidth())
            },
            text = {
                Text("تطبيق قنا في أرقام هو نافذة تفاعلية تهدف إلى استعراض إنجازات وتأثير مبادرة حياة كريمة في محافظة قنا، وتوفير بيانات دقيقة عن المشروعات والخدمات.", fontFamily = TajawalFontFamily, textAlign = TextAlign.Right, modifier = Modifier.fillMaxWidth())
            },
            confirmButton = {
                TextButton(onClick = { showAboutDialog = false }) {
                    Text("حسناً", fontFamily = TajawalFontFamily, color = PrimaryDark)
                }
            },
            containerColor = if (dark) Zinc900 else Color.White,
            titleContentColor = if (dark) Color.White else Zinc900,
            textContentColor = if (dark) Color.White.copy(0.8f) else TextSecondary
        )
    }

    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            title = {
                Text("سياسة الخصوصية", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, textAlign = TextAlign.Right, modifier = Modifier.fillMaxWidth())
            },
            text = {
                Text("نحن نحترم خصوصيتك. هذا التطبيق لا يقوم بجمع أي بيانات شخصية، بل يهدف فقط لتوفير المعلومات والإحصائيات العامة للمستخدمين.", fontFamily = TajawalFontFamily, textAlign = TextAlign.Right, modifier = Modifier.fillMaxWidth())
            },
            confirmButton = {
                TextButton(onClick = { showPrivacyDialog = false }) {
                    Text("أوافق", fontFamily = TajawalFontFamily, color = PrimaryDark)
                }
            },
            containerColor = if (dark) Zinc900 else Color.White,
            titleContentColor = if (dark) Color.White else Zinc900,
            textContentColor = if (dark) Color.White.copy(0.8f) else TextSecondary
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(if (dark) Zinc950 else SurfaceLight)
            .padding(horizontal = 20.dp)
            .padding(top = 48.dp)
            .verticalScroll(scrollState)
    ) {
        Text("المزيد", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 26.sp, color = if (dark) Color.White else Zinc900, textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(20.dp))

        // Profile card
        GlassCard(dark = dark, modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                TextButton(onClick = { }) {
                    Text("تعديل", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = PrimaryMedium)
                }
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                    Text("المستخدم", fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = if (dark) Color.White else Zinc900)
                    Text("اضغط للتعديل", fontFamily = TajawalFontFamily, fontSize = 12.sp, color = if (dark) Color.White.copy(0.6f) else TextSecondary)
                }
                Box(
                    modifier = Modifier.size(56.dp).clip(CircleShape).drawBehind {
                        drawRoundRect(
                            brush = Brush.linearGradient(listOf(PrimaryDark, PrimaryMedium, PrimaryLight)),
                            cornerRadius = CornerRadius(999f, 999f)
                        )
                    },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(26.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Settings card
        GlassCard(dark = dark, noPadding = true, modifier = Modifier.fillMaxWidth()) {
            Column {
                // Dark mode
                SettingsRow(
                    icon = null,
                    emoji = if (dark) "🌙" else "☀️",
                    label = "الوضع الداكن",
                    dark = dark,
                    isGradientIcon = true,
                    trailing = {
                        CustomSwitch(checked = dark, onCheckedChange = { onToggleDark() })
                    }
                )
                SettingsDivider(dark)

                // Language
                SettingsRow(icon = Icons.Rounded.Language, label = "اللغة", dark = dark, trailing = {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Rounded.ChevronLeft, contentDescription = null, modifier = Modifier.size(16.dp), tint = if (dark) Color.White.copy(0.5f) else Color(0xFF9ca3af))
                        Text("العربية", fontFamily = TajawalFontFamily, fontSize = 13.sp, color = if (dark) Color.White.copy(0.6f) else TextSecondary)
                    }
                })
                SettingsDivider(dark)

                // Font size
                SettingsRow(icon = Icons.Rounded.FormatSize, label = "حجم الخط", dark = dark, trailing = {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Rounded.ChevronLeft, contentDescription = null, modifier = Modifier.size(16.dp), tint = if (dark) Color.White.copy(0.5f) else Color(0xFF9ca3af))
                        Text("متوسط", fontFamily = TajawalFontFamily, fontSize = 13.sp, color = if (dark) Color.White.copy(0.6f) else TextSecondary)
                    }
                })
                SettingsDivider(dark)

                // Notifications
                SettingsRow(icon = Icons.Rounded.Notifications, label = "الإشعارات", dark = dark, trailing = {
                    CustomSwitch(checked = true, onCheckedChange = { })
                })
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // More options
        GlassCard(dark = dark, noPadding = true, modifier = Modifier.fillMaxWidth()) {
            Column {
                val moreItems = listOf(
                    Triple(Icons.Rounded.Info, "عن التطبيق") { showAboutDialog = true },
                    Triple(Icons.Rounded.Share, "شارك التطبيق") { onNavigateShare() },
                    Triple(Icons.Rounded.Star, "تقييم التطبيق") { },
                    Triple(Icons.Rounded.Shield, "سياسة الخصوصية") { showPrivacyDialog = true },
                )
                moreItems.forEachIndexed { i, (icon, label, action) ->
                    SettingsRow(
                        icon = icon, 
                        label = label, 
                        dark = dark, 
                        onClick = action,
                        trailing = {
                            Icon(Icons.Rounded.ChevronLeft, contentDescription = null, modifier = Modifier.size(16.dp), tint = if (dark) Color.White.copy(0.5f) else Color(0xFF9ca3af))
                        }
                    )
                    if (i < moreItems.size - 1) SettingsDivider(dark)
                }
            }
        }

        // Footer
        Spacer(modifier = Modifier.height(24.dp))
        Column(
            modifier = Modifier.fillMaxWidth().padding(bottom = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("الإصدار 1.0.0", fontFamily = TajawalFontFamily, fontSize = 12.sp, color = if (dark) Color.White.copy(0.5f) else Zinc400)
            Spacer(modifier = Modifier.height(4.dp))
            Text("صنع بـ ❤️ في مصر", fontFamily = TajawalFontFamily, fontSize = 12.sp, color = if (dark) Color.White.copy(0.6f) else TextSecondary)
        }
    }
}

@Composable
private fun SettingsRow(
    icon: ImageVector?,
    label: String,
    dark: Boolean,
    emoji: String? = null,
    isGradientIcon: Boolean = false,
    onClick: (() -> Unit)? = null,
    trailing: @Composable () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        trailing()
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(label, fontFamily = TajawalFontFamily, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = if (dark) Color.White else Zinc900)
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .then(
                        if (isGradientIcon) Modifier.drawBehind {
                            drawRoundRect(
                                brush = Brush.linearGradient(listOf(PrimaryDark, PrimaryMedium, PrimaryLight)),
                                cornerRadius = CornerRadius(12.dp.toPx())
                            )
                        }
                        else Modifier.background(if (dark) Color.White.copy(0.08f) else SurfaceLight)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (emoji != null) {
                    Text(emoji, fontSize = 14.sp)
                } else if (icon != null) {
                    Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = PrimaryDark)
                }
            }
        }
    }
}

@Composable
private fun SettingsDivider(dark: Boolean) {
    HorizontalDivider(color = if (dark) Color.White.copy(0.06f) else Color.Black.copy(0.04f))
}

@Composable
private fun CustomSwitch(checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Box(
        modifier = Modifier
            .width(48.dp)
            .height(28.dp)
            .clip(RoundedCornerShape(14.dp))
            .then(
                if (checked) Modifier.drawBehind {
                    drawRoundRect(
                        brush = Brush.horizontalGradient(listOf(PrimaryDark, PrimaryLight)),
                        cornerRadius = CornerRadius(14.dp.toPx())
                    )
                }
                else Modifier.background(Color(0xFFd4d4d8))
            )
            .clickable { onCheckedChange(!checked) }
            .padding(2.dp),
        contentAlignment = if (checked) Alignment.CenterStart else Alignment.CenterEnd
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(Color.White)
        )
    }
}
