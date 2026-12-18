package com.qena.arqam.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.qena.arqam.ui.screens.*

@Composable
fun MainTabScreen(
    dark: Boolean,
    onToggleDark: () -> Unit,
    onNavigateVillage: (String) -> Unit,
    onNavigateShare: () -> Unit
) {
    var currentTab by remember { mutableStateOf("home") }

    Box(modifier = Modifier.fillMaxSize()) {
        // Screen content
        when (currentTab) {
            "home" -> HomeScreen(
                dark = dark,
                onToggleDark = onToggleDark,
                onNavigateVillages = { currentTab = "villages" },
                onNavigateShare = onNavigateShare
            )
            "villages" -> VillagesScreen(
                dark = dark,
                onVillageClick = onNavigateVillage
            )
            "data" -> DataScreen(dark = dark)
            "analytics" -> AnalyticsScreen(dark = dark)
            "more" -> MoreScreen(
                dark = dark,
                onToggleDark = onToggleDark,
                onNavigateShare = onNavigateShare
            )
        }

        // Bottom nav bar
        BottomNavBar(
            currentRoute = currentTab,
            dark = dark,
            onItemSelected = { currentTab = it },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
