package com.example.ui.screens.legal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.NobleBlack
import com.example.ui.theme.NobleCardBorder
import com.example.ui.theme.NobleDarkGrey
import com.example.ui.theme.NobleRed
import com.example.ui.theme.NobleRedLight
import com.example.ui.theme.NobleWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermsConditionsScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("terms_conditions_screen"),
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .shadow(elevation = 2.dp)
                    .testTag("terms_top_bar"),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NobleWhite,
                    navigationIconContentColor = NobleRed,
                    titleContentColor = NobleBlack
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.testTag("terms_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = NobleRed
                        )
                    }
                },
                title = {
                    Text(
                        text = "Terms & Conditions",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = NobleBlack
                    )
                }
            )
        },
        containerColor = NobleWhite
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(NobleRedLight)
                    .padding(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(NobleWhite),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Gavel,
                        contentDescription = null,
                        tint = NobleRed,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Noble Bet Terms of Service",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = NobleRed
                    )
                    Text(
                        text = "Applicable to all users • 18+",
                        fontSize = 12.sp,
                        color = NobleDarkGrey
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            TermItem(
                title = "1. Informational & Entertainment Use Only",
                content = "Noble Bet provides mathematical sports predictions, odds comparisons, and analytical tip insights strictly for entertainment, statistical evaluation, and informational purposes. Predictions do not guarantee profit, and historical strike rates do not assure future outcomes."
            )

            TermItem(
                title = "2. No Gambling Operator Status",
                content = "Noble Bet is not a bookmaker, gambling operator, or betting exchange. We do not accept bets, process wagers, or manage monetary accounts. Users must exercise their own discretion and verify local sports wagering laws in their respective jurisdiction."
            )

            TermItem(
                title = "3. Age Restriction (18+)",
                content = "Access to the Noble Bet application is strictly restricted to individuals aged 18 years and older (or the legal age of majority in your jurisdiction). By using this app, you represent and warrant that you satisfy this age requirement."
            )

            TermItem(
                title = "4. Responsible Gaming",
                content = "We strongly advocate responsible bankroll management and healthy betting habits. Never bet funds you cannot afford to lose. If sports betting stops being fun, seek guidance from international support organizations such as GamCare or BeGambleAware."
            )

            TermItem(
                title = "5. Limitation of Liability",
                content = "Under no circumstances shall Noble Bet or its creators be held liable for any financial losses, damages, or claims resulting from betting choices made based on predictions or opinions featured within this application."
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun TermItem(
    title: String,
    content: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(bottom = 18.dp)) {
        Text(
            text = title,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = NobleBlack
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = content,
            fontSize = 13.sp,
            color = NobleDarkGrey,
            lineHeight = 20.sp
        )
        Spacer(modifier = Modifier.height(14.dp))
        HorizontalDivider(color = NobleCardBorder, thickness = 0.5.dp)
    }
}
