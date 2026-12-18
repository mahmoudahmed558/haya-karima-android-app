package com.qena.arqam.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush

// Primary Greens
val PrimaryDark = Color(0xFF1F6F5F)
val PrimaryMedium = Color(0xFF2FA084)
val PrimaryLight = Color(0xFF6FCF97)
val AccentSoft = Color(0xFFa7e3c0)
val DarkBg = Color(0xFF0e3d34)

// Surfaces
val SurfaceLight = Color(0xFFEEEEEE)
val SurfaceWhite = Color(0xFFFFFFFF)

// Text
val TextPrimary = Color(0xFF18181B) // zinc-900
val TextSecondary = Color(0xFF71717A) // zinc-500

// Zinc palette
val Zinc900 = Color(0xFF18181B)
val Zinc950 = Color(0xFF09090b)
val Zinc500 = Color(0xFF71717A)
val Zinc400 = Color(0xFFa1a1aa)
val Zinc100 = Color(0xFFf4f4f5)

// Status colors
val StatusDone = Color(0xFF22c55e)
val StatusProgress = Color(0xFFf59e0b)
val StatusNeeds = Color(0xFF9ca3af)

// Social colors
val WhatsAppGreen = Color(0xFF25D366)
val FacebookBlue = Color(0xFF1877F2)
val TwitterDark = Color(0xFF0f172a)

// Glassmorphism
val GlassWhite = Color.White.copy(alpha = 0.7f)
val GlassBorder = Color.White.copy(alpha = 0.4f)
val GlassWhiteDark = Color.White.copy(alpha = 0.06f)
val GlassBorderDark = Color.White.copy(alpha = 0.1f)

// Shadow color
val GreenShadow = Color(0x261F6F5F) // rgba(31,111,95,0.15)

// Gradients
val GreenGradient = Brush.horizontalGradient(
    colors = listOf(PrimaryDark, PrimaryMedium, PrimaryLight)
)

val GreenGradientVertical = Brush.verticalGradient(
    colors = listOf(PrimaryDark, PrimaryMedium, PrimaryLight)
)

val GreenGradientDiagonal = Brush.linearGradient(
    colors = listOf(PrimaryDark, PrimaryMedium, PrimaryLight)
)

val SoftGradient = Brush.horizontalGradient(
    colors = listOf(AccentSoft, PrimaryLight)
)
