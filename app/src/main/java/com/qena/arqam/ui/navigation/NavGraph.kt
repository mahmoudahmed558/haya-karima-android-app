package com.qena.arqam.ui.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.qena.arqam.ui.screens.*

@Composable
fun NavGraph(
    navController: NavHostController,
    dark: Boolean,
    onToggleDark: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = "splash",
        enterTransition = {
            slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(350))
        },
        exitTransition = {
            slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(350))
        },
        popEnterTransition = {
            slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(350))
        },
        popExitTransition = {
            slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(350))
        }
    ) {
        composable(
            "splash",
            enterTransition = { fadeIn(tween(300)) },
            exitTransition = { fadeOut(tween(300)) }
        ) {
            SplashScreen(
                onFinished = {
                    navController.navigate("onboarding") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }

        composable(
            "onboarding",
            enterTransition = { fadeIn(tween(300)) },
            exitTransition = { fadeOut(tween(300)) }
        ) {
            OnboardingScreen(
                onFinished = {
                    navController.navigate("main") {
                        popUpTo("onboarding") { inclusive = true }
                    }
                }
            )
        }

        composable(
            "main",
            enterTransition = { fadeIn(tween(300)) },
            exitTransition = { fadeOut(tween(200)) }
        ) {
            MainTabScreen(
                dark = dark,
                onToggleDark = onToggleDark,
                onNavigateVillage = { name ->
                    navController.navigate("village/$name")
                },
                onNavigateShare = {
                    navController.navigate("share")
                }
            )
        }

        composable("village/{name}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            VillageDetailScreen(
                villageName = name,
                dark = dark,
                onBack = { navController.popBackStack() },
                onShare = { navController.navigate("share") }
            )
        }

        composable(
            "share",
            enterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Up, tween(350)) },
            exitTransition = { slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.Down, tween(350)) }
        ) {
            ShareScreen(
                dark = dark,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
