package com.example.ui.screens.legal

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.NobleBlack
import com.example.ui.theme.NobleCardBorder
import com.example.ui.theme.NobleDarkGrey
import com.example.ui.theme.NobleLightGrey
import com.example.ui.theme.NobleRed
import com.example.ui.theme.NobleRedLight
import com.example.ui.theme.NobleWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("contact_screen"),
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .shadow(elevation = 2.dp)
                    .testTag("contact_top_bar"),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NobleWhite,
                    navigationIconContentColor = NobleRed,
                    titleContentColor = NobleBlack
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.testTag("contact_back_button")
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
                        text = "Contact Us",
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
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = NobleLightGrey)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Need Assistance or Have Feedback?",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = NobleBlack
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Our customer experience team is available 24/7 to resolve inquiries regarding tip releases, VIP subscriptions, or application support.",
                        fontSize = 13.sp,
                        color = NobleDarkGrey,
                        lineHeight = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            ContactChannelRow(
                icon = Icons.Default.Email,
                title = "Customer Support Email",
                subtitle = "support@noblebet.example.com",
                note = "[Configurable by application administrator]"
            )

            ContactChannelRow(
                icon = Icons.Default.SupportAgent,
                title = "VIP Dedicated Desk",
                subtitle = "vip@noblebet.example.com",
                note = "Priority response within 2 hours"
            )

            ContactChannelRow(
                icon = Icons.Default.Public,
                title = "Official Website",
                subtitle = "https://noblebet.example.com",
                note = "[Configurable by application administrator]"
            )

            ContactChannelRow(
                icon = Icons.Default.HelpOutline,
                title = "Hours of Operation",
                subtitle = "Monday - Sunday: 24 Hours",
                note = "Worldwide coverage across all football time zones"
            )
        }
    }
}

@Composable
private fun ContactChannelRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    note: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(NobleWhite)
            .border(1.dp, NobleCardBorder, RoundedCornerShape(12.dp))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(CircleShape)
                .background(NobleRedLight)
                .border(1.dp, NobleRed, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = NobleRed,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = NobleBlack
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = NobleRed
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = note,
                fontSize = 11.sp,
                color = NobleDarkGrey
            )
        }
    }
}
