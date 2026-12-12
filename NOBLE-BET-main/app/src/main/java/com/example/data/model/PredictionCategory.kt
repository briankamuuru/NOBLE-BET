package com.example.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.ui.graphics.vector.ImageVector

enum class PredictionCategory(
    val id: String,
    val displayName: String,
    val subtitle: String,
    val isVip: Boolean,
    val icon: ImageVector,
    val description: String
) {
    FREE(
        id = "free",
        displayName = "FREE TIPS",
        subtitle = "Daily Free Tips",
        isVip = false,
        icon = Icons.Default.SportsSoccer,
        description = "High-accuracy daily football predictions curated by senior tipsters."
    ),
    PRO_VIP(
        id = "pro_vip",
        displayName = "5 PRO VIP TIPS",
        subtitle = "Professional Insights",
        isVip = true,
        icon = Icons.Default.TrendingUp,
        description = "Solid statistical value with high strike-rate professional single and combo bets."
    ),
    MAXBETTER(
        id = "maxbetter",
        displayName = "10 MAXBETTERS TIPS",
        subtitle = "Maximum Stake Banker",
        isVip = true,
        icon = Icons.Default.Star,
        description = "Highest confidence banker selections built for solid compounding stakes."
    ),
    EXCLUSIVE_VIP(
        id = "exclusive_vip",
        displayName = "EXCLUSIVE CORRECT SCORE",
        subtitle = "Exclusive Tier Selections",
        isVip = true,
        icon = Icons.Default.Diamond,
        description = "Curated private club predictions with premium risk-to-reward ratios."
    ),
    SILVER_VIP(
        id = "silver_vip",
        displayName = "SILVER VIP TIPS",
        subtitle = "Balanced Odds",
        isVip = true,
        icon = Icons.Default.MilitaryTech,
        description = "Balanced multi-match doubles and trebles engineered for consistent growth."
    ),
    GOLD_VIP(
        id = "gold_vip",
        displayName = "GOLD VIP TIPS",
        subtitle = "Elite Golden Yield",
        isVip = true,
        icon = Icons.Default.EmojiEvents,
        description = "Elite high-yield golden accumulators with premium mathematical edge."
    );

    companion object {
        fun fromId(id: String): PredictionCategory {
            return entries.find { it.id.equals(id, ignoreCase = true) } ?: FREE
        }

        // The five VIP categories strictly enforced
        val vipCategories: List<PredictionCategory> = listOf(
            PRO_VIP,
            MAXBETTER,
            EXCLUSIVE_VIP,
            SILVER_VIP,
            GOLD_VIP
        )

        val allCategories: List<PredictionCategory> = entries.toList()
    }
}
