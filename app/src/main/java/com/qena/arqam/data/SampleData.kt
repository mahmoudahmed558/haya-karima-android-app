package com.qena.arqam.data

import androidx.compose.ui.graphics.Color

val kpis = listOf(
    KPI("1.5M", "مستفيد", IconKey.USERS, listOf(4, 8, 6, 12, 10, 16, 14, 22)),
    KPI("86", "قرية مطورة", IconKey.PIN, listOf(2, 4, 3, 6, 8, 7, 10, 12)),
    KPI("8.5 مليار", "إجمالي الاستثمار", IconKey.WALLET, listOf(3, 5, 8, 6, 11, 14, 12, 18)),
    KPI("73%", "معدل الإنجاز", IconKey.TRENDING, listOf(5, 7, 9, 11, 14, 17, 20, 23)),
)

val sectors = listOf(
    Sector("تعليم", "210 مدرسة", IconKey.GRADUATION, 78),
    Sector("صحة", "45 وحدة صحية", IconKey.HEART, 65),
    Sector("طرق", "320 كم", IconKey.ROAD, 82),
    Sector("صرف صحي", "120 محطة", IconKey.DROP, 58),
)

val insights = listOf(
    Insight("نمو غير مسبوق", "ارتفاع مؤشر التنمية البشرية بنسبة 122% في خمس سنوات"),
    Insight("أكبر مشروع", "محطة معالجة صرف صحي بطاقة 60 ألف م³ يوميًا"),
    Insight("فرص عمل", "خلق أكثر من 12,000 فرصة عمل مباشرة وغير مباشرة"),
)

val villages = listOf(
    Village("نجع حمادي", "مركز نجع حمادي", VillageStatus.DONE, "95,000", 26, 95),
    Village("أبو تشت", "مركز أبو تشت", VillageStatus.IN_PROGRESS, "62,000", 18, 64),
    Village("دشنا", "مركز دشنا", VillageStatus.DONE, "78,000", 22, 88),
    Village("فرشوط", "مركز فرشوط", VillageStatus.IN_PROGRESS, "54,000", 14, 47),
    Village("قفط", "مركز قفط", VillageStatus.DONE, "41,000", 12, 91),
    Village("قوص", "مركز قوص", VillageStatus.NEEDS_WORK, "33,000", 8, 22),
    Village("نقادة", "مركز نقادة", VillageStatus.IN_PROGRESS, "48,000", 16, 56),
    Village("الوقف", "مركز الوقف", VillageStatus.NEEDS_WORK, "29,000", 6, 18),
)

val statusLabels = mapOf(
    VillageStatus.DONE to StatusInfo("مكتملة", Color(0xFF22c55e), Color(0x1F22c55e)),
    VillageStatus.IN_PROGRESS to StatusInfo("قيد التنفيذ", Color(0xFFf59e0b), Color(0x1Ff59e0b)),
    VillageStatus.NEEDS_WORK to StatusInfo("تحتاج تطوير", Color(0xFF9ca3af), Color(0x269ca3af)),
)

val investmentDistribution = listOf(
    InvestmentSegment("التعليم", 28, Color(0xFF1F6F5F)),
    InvestmentSegment("الصحة", 22, Color(0xFF2FA084)),
    InvestmentSegment("الطرق", 18, Color(0xFF6FCF97)),
    InvestmentSegment("الصرف الصحي", 17, Color(0xFFa7e3c0)),
    InvestmentSegment("أخرى", 15, Color(0xFF0e3d34)),
)

val hdiData = listOf(
    HdiEntry(2019, 40, 40),
    HdiEntry(2020, 42, 48),
    HdiEntry(2021, 43, 58),
    HdiEntry(2022, 44, 70),
    HdiEntry(2023, 45, 82),
    HdiEntry(2024, 46, 86),
    HdiEntry(2025, 47, 89),
)

val servicesBars = listOf(
    ServiceBar("تعليم", 210, IconKey.GRADUATION),
    ServiceBar("صحة", 145, IconKey.HEART),
    ServiceBar("طرق", 320, IconKey.ROAD),
    ServiceBar("صرف", 120, IconKey.DROP),
    ServiceBar("كهرباء", 180, IconKey.ZAP),
)

val services = listOf("صحة", "تعليم", "طرق", "صرف", "كهرباء")

val villageInvestments = listOf(
    InvestmentSegment("تعليم", 32, Color(0xFF1F6F5F)),
    InvestmentSegment("صحة", 24, Color(0xFF2FA084)),
    InvestmentSegment("طرق", 18, Color(0xFF6FCF97)),
    InvestmentSegment("صرف", 14, Color(0xFFa7e3c0)),
    InvestmentSegment("أخرى", 12, Color(0xFF0e3d34)),
)
