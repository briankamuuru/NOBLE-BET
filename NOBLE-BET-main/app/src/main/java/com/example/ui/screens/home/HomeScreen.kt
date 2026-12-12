package com.example.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.NobleMainSectionCard
import com.example.ui.components.NobleVipCategoryCard
import com.example.ui.theme.NobleBlack
import com.example.ui.theme.NobleCardBorder
import com.example.ui.theme.NobleDarkGrey
import com.example.ui.theme.NobleRed
import com.example.ui.theme.NobleRedLight
import com.example.ui.theme.NobleWhite

@Composable
fun HomeScreen(
    onNavigateToCategory: (String) -> Unit,
    onNavigateToVipHistory: () -> Unit,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NobleWhite)
            .padding(contentPadding)
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .testTag("home_screen")
    ) {
        // Premium Brand Hero Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(NobleWhite)
                .border(1.dp, NobleCardBorder, RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(NobleBlack)
                        .border(1.5.dp, NobleRed, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.noble_bet_logo),
                        contentDescription = "Noble Bet Official Logo",
                        modifier = Modifier.size(62.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "NOBLE BET",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Black,
                            color = NobleBlack,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(NobleRed)
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "OFFICIAL",
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Black,
                                color = NobleWhite
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ==============================================================
        // SECTION A: FREE TIPS
        // Display one large, attractive gradient card
        // ==============================================================
        NobleMainSectionCard(
            title = "FREE TIPS",
            subtitle = "Daily Free Tips",
            icon = Icons.Default.SportsSoccer,
            testTag = "home_section_free_tips",
            onClick = { onNavigateToCategory("free") }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // ==============================================================
        // SECTION B: VIP TIPS
        // VIP TIPS heading, premium crown icon, short subtitle
        // Exactly five independent VIP cards in a two-column grid, with three rows:
        // Row 1: PRO VIP TIPS | MAXBETTER TIPS
        // Row 2: EXCLUSIVE VIP TIPS | SILVER VIP TIPS
        // Row 3: GOLD VIP TIPS | [empty]
        // ==============================================================
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(NobleRedLight)
                        .border(1.dp, NobleRed, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.WorkspacePremium,
                        contentDescription = "VIP Crown",
                        tint = NobleRed,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Text(
                        text = "VIP TIPS",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = NobleBlack,
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = "Premium Predictions",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = NobleDarkGrey
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Row 1: PRO VIP TIPS | MAXBETTER TIPS
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                NobleVipCategoryCard(
                    categoryName = "PRO VIP TIPS",
                    subtitle = "High Accuracy",
                    icon = Icons.Default.TrendingUp,
                    testTag = "vip_card_pro_vip",
                    onClick = { onNavigateToCategory("pro_vip") },
                    modifier = Modifier.weight(1f)
                )

                NobleVipCategoryCard(
                    categoryName = "MAXBETTER TIPS",
                    subtitle = "Banker Picks",
                    icon = Icons.Default.Star,
                    testTag = "vip_card_maxbetter",
                    onClick = { onNavigateToCategory("maxbetter") },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Row 2: EXCLUSIVE VIP TIPS | SILVER VIP TIPS
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                NobleVipCategoryCard(
                    categoryName = "EXCLUSIVE VIP TIPS",
                    subtitle = "Curated Edge",
                    icon = Icons.Default.Diamond,
                    testTag = "vip_card_exclusive_vip",
                    onClick = { onNavigateToCategory("exclusive_vip") },
                    modifier = Modifier.weight(1f)
                )

                NobleVipCategoryCard(
                    categoryName = "SILVER VIP TIPS",
                    subtitle = "Steady Odds",
                    icon = Icons.Default.MilitaryTech,
                    testTag = "vip_card_silver_vip",
                    onClick = { onNavigateToCategory("silver_vip") },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Row 3: GOLD VIP TIPS (left column) | [empty] (right column)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                NobleVipCategoryCard(
                    categoryName = "GOLD VIP TIPS",
                    subtitle = "Golden Accumulator",
                    icon = Icons.Default.EmojiEvents,
                    testTag = "vip_card_gold_vip",
                    onClick = { onNavigateToCategory("gold_vip") },
                    modifier = Modifier.weight(1f)
                )

                // Leave right column empty to strictly satisfy specification
                Spacer(modifier = Modifier.weight(1f))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // ==============================================================
        // SECTION C: VIP HISTORY
        // Display one large gradient card below the entire VIP TIPS section
        // ==============================================================
        NobleMainSectionCard(
            title = "VIP HISTORY",
            subtitle = "View previous VIP predictions",
            icon = Icons.Default.History,
            testTag = "home_section_vip_history",
            onClick = onNavigateToVipHistory
        )

        Spacer(modifier = Modifier.height(28.dp))
    }
}
