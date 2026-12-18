package com.qena.arqam

import androidx.compose.runtime.*
import androidx.navigation.compose.rememberNavController
import com.qena.arqam.ui.navigation.NavGraph
import com.qena.arqam.ui.theme.LocalDarkMode
import com.qena.arqam.ui.theme.QenaTheme

@Composable
fun QenaApp() {
    QenaTheme {
        val darkState = LocalDarkMode.current
        val navController = rememberNavController()

        NavGraph(
            navController = navController,
            dark = darkState.value,
            onToggleDark = { darkState.value = !darkState.value }
        )
    }
}
