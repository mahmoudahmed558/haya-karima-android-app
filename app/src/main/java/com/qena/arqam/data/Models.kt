package com.qena.arqam.data

import androidx.compose.ui.graphics.Color

enum class VillageStatus {
    DONE, IN_PROGRESS, NEEDS_WORK
}

data class Village(
    val name: String,
    val district: String,
    val status: VillageStatus,
    val population: String,
    val projects: Int,
    val progress: Int
)

data class KPI(
    val value: String,
    val label: String,
    val icon: IconKey,
    val spark: List<Int>
)

data class Sector(
    val name: String,
    val count: String,
    val icon: IconKey,
    val progress: Int
)

data class Insight(
    val title: String,
    val desc: String
)

data class InvestmentSegment(
    val label: String,
    val value: Int,
    val color: Color
)

data class HdiEntry(
    val year: Int,
    val before: Int,
    val after: Int
)

data class ServiceBar(
    val label: String,
    val value: Int,
    val icon: IconKey
)

data class StatusInfo(
    val label: String,
    val color: Color,
    val bg: Color
)

enum class IconKey {
    USERS, PIN, WALLET, TRENDING, GRADUATION, HEART, ROAD, DROP, ZAP
}
