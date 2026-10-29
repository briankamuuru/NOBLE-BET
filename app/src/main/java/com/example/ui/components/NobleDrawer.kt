package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.NobleBlack
import com.example.ui.theme.NobleCardBorder
import com.example.ui.theme.NobleCardGradient
import com.example.ui.theme.NobleDarkGrey
import com.example.ui.theme.NobleLightGrey
import com.example.ui.theme.NobleRed
import com.example.ui.theme.NobleRedLight
import com.example.ui.theme.NobleWhite

sealed class DrawerDestination(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val testTag: String
) {
    data object Home : DrawerDestination("home", "Home", Icons.Default.Home, "drawer_home")
    data object PrivacyPolicy : DrawerDestination("privacy_policy", "Privacy Policy", Icons.Default.PrivacyTip, "drawer_privacy")
    data object TermsConditions : DrawerDestination("terms_conditions", "Terms and Conditions", Icons.Default.Gavel, "drawer_terms")
    data object About : DrawerDestination("about", "About Noble Bet", Icons.Default.Info, "drawer_about")
    data object Contact : DrawerDestination("contact", "Contact Us", Icons.Default.Mail, "drawer_contact")

    companion object {
        val items = listOf(
            Home,
            PrivacyPolicy,
            TermsConditions,
            About,
            Contact
        )
    }
}

@Composable
fun NobleDrawerContent(
    currentRoute: String?,
    onDestinationClick: (DrawerDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    ModalDrawerSheet(
        modifier = modifier
            .fillMaxHeight()
            .width(310.dp)
            .testTag("noble_drawer"),
        drawerContainerColor = NobleWhite
    ) {
        // Drawer Header with Noble Bet Crest
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(brush = NobleCardGradient)
                .padding(horizontal = 20.dp, vertical = 28.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(58.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(NobleBlack)
                        .border(1.5.dp, NobleRed, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.noble_bet_logo),
                        contentDescription = "Noble Bet Official Logo",
                        modifier = Modifier.size(56.dp)
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column {
                    Text(
                        text = "NOBLE BET",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = NobleBlack,
                        letterSpacing = 0.5.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Drawer Items
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        ) {
            DrawerDestination.items.forEach { item ->
                val isSelected = currentRoute == item.route
                NavigationDrawerItem(
                    label = {
                        Text(
                            text = item.title,
                            fontSize = 15.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                        )
                    },
                    icon = {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title,
                            tint = if (isSelected) NobleRed else NobleDarkGrey
                        )
                    },
                    selected = isSelected,
                    onClick = { onDestinationClick(item) },
                    colors = NavigationDrawerItemDefaults.colors(
                        selectedContainerColor = NobleRedLight,
                        selectedTextColor = NobleRed,
                        selectedIconColor = NobleRed,
                        unselectedContainerColor = NobleWhite,
                        unselectedTextColor = NobleBlack,
                        unselectedIconColor = NobleDarkGrey
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .padding(vertical = 4.dp)
                        .testTag(item.testTag)
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        HorizontalDivider(color = NobleCardBorder, thickness = 0.5.dp)

        // Footer in Drawer: Responsible Gambling & Version
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(NobleRed)
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "18+",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = NobleWhite
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Play responsibly. 18+ only.",
                    fontSize = 11.sp,
                    color = NobleDarkGrey
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Noble Bet v1.0 • Native Android",
                fontSize = 11.sp,
                color = NobleDarkGrey.copy(alpha = 0.6f)
            )
        }
    }
}
