package com.qena.arqam.ui.navigation

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qena.arqam.ui.theme.*

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector,
)

val bottomNavItems = listOf(
    BottomNavItem("more", "المزيد", Icons.Rounded.MoreHoriz),
    BottomNavItem("analytics", "التحليلات", Icons.Rounded.Analytics),
    BottomNavItem("data", "البيانات", Icons.Rounded.BarChart),
    BottomNavItem("villages", "القرى", Icons.Rounded.LocationOn),
    BottomNavItem("home", "الرئيسية", Icons.Rounded.Home),
)

@Composable
fun BottomNavBar(
    currentRoute: String,
    dark: Boolean,
    onItemSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp),
                ambientColor = GreenShadow,
                spotColor = GreenShadow
            )
            .background(
                if (dark) Color(0xFF09090b).copy(alpha = 0.9f)
                else Color.White.copy(alpha = 0.85f)
            )
            .padding(horizontal = 16.dp)
            .padding(top = 8.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        bottomNavItems.forEach { item ->
            val isActive = currentRoute == item.route
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onItemSelected(item.route) }
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                // Active indicator dot
                if (isActive) {
                    Box(
                        modifier = Modifier
                            .width(16.dp)
                            .height(3.dp)
                            .clip(RoundedCornerShape(999.dp))
                            .drawBehind {
                                drawRoundRect(
                                    brush = Brush.horizontalGradient(listOf(PrimaryDark, PrimaryLight)),
                                    cornerRadius = CornerRadius(999f, 999f)
                                )
                            }
                    )
                } else {
                    Spacer(modifier = Modifier.height(3.dp))
                }

                Spacer(modifier = Modifier.height(4.dp))

                Icon(
                    imageVector = item.icon,
                    contentDescription = item.label,
                    modifier = Modifier.size(24.dp),
                    tint = if (isActive) PrimaryMedium else if (dark) Zinc400 else Zinc500
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = item.label,
                    fontFamily = TajawalFontFamily,
                    fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
                    fontSize = 11.sp,
                    color = if (isActive) PrimaryMedium else if (dark) Zinc400 else Zinc500
                )
            }
        }
    }
}
