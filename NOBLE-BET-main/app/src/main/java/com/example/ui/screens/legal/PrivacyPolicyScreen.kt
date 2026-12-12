package com.example.ui.screens.legal

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PrivacyTip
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
fun PrivacyPolicyScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("privacy_policy_screen"),
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .shadow(elevation = 2.dp)
                    .testTag("privacy_top_bar"),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NobleWhite,
                    navigationIconContentColor = NobleRed,
                    titleContentColor = NobleBlack
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.testTag("privacy_back_button")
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
                        text = "Privacy Policy",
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
            // Header Badge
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
                        imageVector = Icons.Default.PrivacyTip,
                        contentDescription = null,
                        tint = NobleRed,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Noble Bet Privacy Agreement",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = NobleRed
                    )
                    Text(
                        text = "Last updated: October 2026",
                        fontSize = 12.sp,
                        color = NobleDarkGrey
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            PolicySection(
                title = "1. Introduction",
                content = "Noble Bet is committed to protecting your privacy and personal data. This Privacy Policy details how our mobile application collects, uses, protects, and discloses information when you use our sports prediction services."
            )

            PolicySection(
                title = "2. Information We Collect",
                content = "• Device Telemetry & Diagnostics: Anonymous operating system version, app version, and crash logs to improve app stability.\n• Preference Data: Locally stored category filters, viewing history, and UI preferences.\n• We do not sell, rent, or trade your personal information to third parties."
            )

            PolicySection(
                title = "3. How We Use Information",
                content = "Information collected is strictly utilized to:\n• Provide reliable sports betting predictions and VIP statistical analytics.\n• Ensure system performance and prevent fraud.\n• Deliver customer support and respond to user inquiries."
            )

            PolicySection(
                title = "4. Third-Party Services",
                content = "Our application may interface with trusted third-party analytics and cloud infrastructure (such as Google Play Services and Firebase) solely to maintain application uptime and secure data transmission in compliance with standard mobile privacy frameworks."
            )

            PolicySection(
                title = "5. Data Security",
                content = "We employ industry-standard encryption, SSL/TLS protocols, and zero-trust backend architectures to safeguard any transmission of prediction requests or telemetry."
            )

            PolicySection(
                title = "6. Responsible Entertainment & Age Policy",
                content = "Noble Bet provides informational sports insights and tips. We strictly adhere to 18+ responsible gambling principles. We do not facilitate direct monetary wagering inside the application."
            )

            PolicySection(
                title = "7. Contact & Business Details",
                content = "If you have questions regarding this Privacy Policy or data requests, please contact our Data Protection Officer at:\n\n[TO BE CONFIGURED BY APP OWNER: support@noblebet.example.com]\nNoble Bet Operations Ltd.\n[TO BE CONFIGURED BY APP OWNER: Official Registered Business Address]"
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun PolicySection(
    title: String,
    content: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(bottom = 18.dp)) {
        Text(
            text = title,
            fontSize = 16.sp,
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
