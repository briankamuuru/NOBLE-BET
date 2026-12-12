package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Mandatory Brand Colors
val NobleWhite = Color(0xFFFFFFFF)
val NobleBlack = Color(0xFF111111)
val NobleDarkGrey = Color(0xFF555555)
val NobleMediumGrey = Color(0xFF757575)
val NobleLightGrey = Color(0xFFEEEEEE)
val NobleCardBorder = Color(0xFFE0E0E0)

// Vibrant Red Accent & Outlines
val NobleRed = Color(0xFFFF1616)
val NobleRedLight = Color(0xFFFFECEC)

// Mandatory Card Gradient
val GradientGreen = Color(0xFF7CFF00)   // Luminous green
val GradientYellow = Color(0xFFFFF59D)  // Pale yellow
val GradientOrange = Color(0xFFFF9800)  // Vivid orange

// Reusable Brush for Main Navigation and VIP Category Cards
val NobleCardGradient = Brush.horizontalGradient(
    colors = listOf(GradientGreen, GradientYellow, GradientOrange)
)

// Subtle Card Gradient with softer contrast if needed
val NobleSoftGradient = Brush.horizontalGradient(
    colors = listOf(
        Color(0xFFE8F5E9),
        Color(0xFFFFFDE7),
        Color(0xFFFFF3E0)
    )
)

// Prediction Result & Status Colors
val StatusWon = Color(0xFF00A844)
val StatusLost = Color(0xFFD32F2F)
val StatusVoid = Color(0xFF616161)
val StatusPending = Color(0xFFEF6C00)

val StatusWonBg = Color(0xFFE8F8EE)
val StatusLostBg = Color(0xFFFFEBEE)
val StatusVoidBg = Color(0xFFEEEEEE)
val StatusPendingBg = Color(0xFFFFF3E0)

// Category Accent Colors
val GoldVipColor = Color(0xFFFFB300)
val SilverVipColor = Color(0xFF90A4AE)
val ProVipColor = Color(0xFF0288D1)
val MaxbetterColor = Color(0xFF7B1FA2)
val ExclusiveVipColor = Color(0xFFE65100)
val FreeTipsColor = Color(0xFF2E7D32)
