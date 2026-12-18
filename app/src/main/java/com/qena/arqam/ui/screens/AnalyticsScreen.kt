package com.qena.arqam.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.TrendingUp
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qena.arqam.R
import com.qena.arqam.ui.components.GlassCard
import com.qena.arqam.ui.theme.*

@Composable
fun AnalyticsScreen(dark: Boolean) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(if (dark) Zinc950 else SurfaceLight)
            .padding(horizontal = 20.dp)
            .padding(top = 48.dp)
            .verticalScroll(scrollState)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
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
                Icon(Icons.Rounded.Analytics, contentDescription = null, tint = Color.White)
            }
            Text("التحليلات المتقدمة", fontFamily = TajawalFontFamily, fontWeight = FontWeight.Black, fontSize = 26.sp, color = if (dark) Color.White else Zinc900)
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "نظرة تفصيلية على أرقام وإحصائيات مبادرة حياة كريمة في قنا من خلال الرسوم البيانية.",
            fontFamily = TajawalFontFamily,
            fontSize = 14.sp,
            color = if (dark) Color.White.copy(0.7f) else TextSecondary,
            textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Chart 1
        AnalyticsCard(
            dark = dark,
            title = "تحليل الاستثمارات وتوزيع المشروعات",
            description = "يوضح هذا الرسم البياني التوزيع التفصيلي للاستثمارات في مختلف القطاعات الحيوية مثل الصحة والتعليم والبنية التحتية.",
            icon = Icons.Rounded.Insights,
            imageRes = R.drawable.img
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Chart 2
        AnalyticsCard(
            dark = dark,
            title = "معدلات الإنجاز عبر القرى",
            description = "تحليل لمعدلات الإنجاز في مشروعات القرى المستهدفة ضمن المرحلة الأولى للمبادرة الرئاسية.",
            icon = Icons.Rounded.TrendingUp,
            imageRes = R.drawable.img_1
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Chart 3
        AnalyticsCard(
            dark = dark,
            title = "مؤشرات التنمية والنمو",
            description = "مقارنة بين مؤشرات التنمية قبل وبعد تنفيذ مشروعات حياة كريمة، مما يبرز الأثر الإيجابي الواضح.",
            icon = Icons.Rounded.AutoGraph,
            imageRes = R.drawable.img_2
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Chart 4
        AnalyticsCard(
            dark = dark,
            title = "القطاعات الأكثر دعماً",
            description = "تفصيل لحجم الدعم الموجه لقطاعات المياه، الصرف الصحي، والمجمعات الحكومية.",
            icon = Icons.Rounded.Analytics,
            imageRes = R.drawable.img_3
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Chart 5
        AnalyticsCard(
            dark = dark,
            title = "مقارنة الأداء السنوي",
            description = "التطور السنوي لميزانيات حياة كريمة المخصصة لمحافظة قنا منذ بدء المبادرة.",
            icon = Icons.Rounded.TrendingUp,
            imageRes = R.drawable.img_4
        )
        
        Spacer(modifier = Modifier.height(20.dp))

        // Chart 6
        AnalyticsCard(
            dark = dark,
            title = "ملخص الإحصائيات العامة",
            description = "نظرة شمولية على كافة الإحصائيات والأرقام المجمعة لتأثير المبادرة على مستوى المحافظة.",
            icon = Icons.Rounded.Insights,
            imageRes = R.drawable.img_5
        )

        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
fun AnalyticsCard(
    dark: Boolean,
    title: String,
    description: String,
    icon: ImageVector,
    imageRes: Int
) {
    GlassCard(dark = dark, noPadding = true, modifier = Modifier.fillMaxWidth()) {
        Column {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(icon, contentDescription = null, tint = PrimaryMedium, modifier = Modifier.size(24.dp))
                Text(title, fontFamily = TajawalFontFamily, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, color = if (dark) Color.White else Zinc900)
            }
            
            // Image
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                contentScale = ContentScale.FillWidth,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
            )
            
            // Description
            Text(
                text = description,
                fontFamily = TajawalFontFamily,
                fontSize = 13.sp,
                lineHeight = 22.sp,
                color = if (dark) Color.White.copy(0.7f) else TextSecondary,
                textAlign = TextAlign.Right,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )
        }
    }
}
