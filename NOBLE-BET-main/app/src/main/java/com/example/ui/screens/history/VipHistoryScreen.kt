package com.example.ui.screens.history

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Refresh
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.model.OddsCalculationHelper
import com.example.data.model.PredictionCategory
import com.example.data.model.ResultStatus
import com.example.ui.components.DateGroupSection
import com.example.ui.components.EmptyStateView
import com.example.ui.components.ErrorStateView
import com.example.ui.components.LoadingIndicatorView
import com.example.ui.components.PredictionCard
import com.example.ui.theme.NobleBlack
import com.example.ui.theme.NobleCardBorder
import com.example.ui.theme.NobleCardGradient
import com.example.ui.theme.NobleDarkGrey
import com.example.ui.theme.NobleLightGrey
import com.example.ui.theme.NobleRed
import com.example.ui.theme.NobleRedLight
import com.example.ui.theme.NobleWhite
import com.example.ui.theme.StatusLost
import com.example.ui.theme.StatusVoid
import com.example.ui.theme.StatusWon
import com.example.viewmodel.VipHistoryUiState
import com.example.viewmodel.VipHistoryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VipHistoryScreen(
    viewModel: VipHistoryViewModel,
    onNavigateBack: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("vip_history_screen"),
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .shadow(elevation = 2.dp)
                    .testTag("vip_history_top_bar"),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NobleWhite,
                    navigationIconContentColor = NobleRed,
                    titleContentColor = NobleBlack,
                    actionIconContentColor = NobleRed
                ),
                navigationIcon = {
                    if (onNavigateBack != null) {
                        IconButton(
                            onClick = onNavigateBack,
                            modifier = Modifier.testTag("vip_history_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = NobleRed
                            )
                        }
                    } else {
                        Box(
                            modifier = Modifier
                                .padding(start = 16.dp)
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(NobleRedLight),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.History,
                                contentDescription = null,
                                tint = NobleRed,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                },
                title = {
                    Column {
                        Text(
                            text = "VIP HISTORY",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = NobleBlack,
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = "Verified VIP Predictions Only",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = NobleRed
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { viewModel.loadHistory() },
                        modifier = Modifier.testTag("history_refresh_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Refresh VIP History",
                            tint = NobleRed
                        )
                    }
                }
            )
        },
        containerColor = NobleWhite
    ) { innerPadding ->
        when (val state = uiState) {
            is VipHistoryUiState.Loading -> {
                LoadingIndicatorView(
                    message = "Loading verified VIP history...",
                    modifier = Modifier.padding(innerPadding)
                )
            }
            is VipHistoryUiState.Error -> {
                ErrorStateView(
                    message = state.message,
                    onRetry = { viewModel.loadHistory() },
                    modifier = Modifier.padding(innerPadding)
                )
            }
            is VipHistoryUiState.Success -> {
                val dateGroups = remember(state.filteredPredictions) {
                    OddsCalculationHelper.groupByDate(state.filteredPredictions)
                }

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(contentPadding)
                        .padding(horizontal = 16.dp),
                    contentPadding = PaddingValues(top = 16.dp, bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // VIP Performance Stats Card
                    item {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .shadow(elevation = 3.dp, shape = RoundedCornerShape(16.dp))
                                .border(width = 2.dp, color = NobleRed, shape = RoundedCornerShape(16.dp))
                                .clip(RoundedCornerShape(16.dp)),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(brush = NobleCardGradient)
                                    .padding(16.dp)
                            ) {
                                Column {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "VIP TRACK RECORD",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Black,
                                            color = NobleBlack,
                                            letterSpacing = 0.5.sp
                                        )

                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(NobleBlack)
                                                .padding(horizontal = 10.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = "${state.winRatePercentage}% WIN RATE",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Black,
                                                color = NobleWhite
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(14.dp))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        StatBox(
                                            title = "TOTAL",
                                            value = "${state.totalCount}",
                                            color = NobleBlack,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        StatBox(
                                            title = "WON",
                                            value = "${state.wonCount}",
                                            color = StatusWon,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        StatBox(
                                            title = "LOST",
                                            value = "${state.lostCount}",
                                            color = StatusLost,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        StatBox(
                                            title = "VOID",
                                            value = "${state.voidCount}",
                                            color = StatusVoid,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // VIP Category Filter Chips (Strictly the 5 VIP Categories)
                    item {
                        Column {
                            Text(
                                text = "FILTER BY VIP CATEGORY",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = NobleDarkGrey,
                                letterSpacing = 0.5.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilterChip(
                                    label = "All VIP",
                                    isSelected = state.selectedCategoryFilter == null,
                                    onClick = { viewModel.setCategoryFilter(null) },
                                    testTag = "filter_vip_all"
                                )

                                PredictionCategory.vipCategories.forEach { category ->
                                    FilterChip(
                                        label = category.displayName,
                                        isSelected = state.selectedCategoryFilter == category.id,
                                        onClick = { viewModel.setCategoryFilter(category.id) },
                                        testTag = "filter_vip_${category.id}"
                                    )
                                }
                            }
                        }
                    }

                    // Status Filter Chips
                    item {
                        Column {
                            Text(
                                text = "FILTER BY RESULT",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = NobleDarkGrey,
                                letterSpacing = 0.5.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilterChip(
                                    label = "All Results",
                                    isSelected = state.selectedStatusFilter == null,
                                    onClick = { viewModel.setStatusFilter(null) },
                                    testTag = "filter_status_all"
                                )

                                listOf(ResultStatus.WON, ResultStatus.LOST, ResultStatus.VOID).forEach { status ->
                                    FilterChip(
                                        label = status.label,
                                        isSelected = state.selectedStatusFilter == status,
                                        onClick = { viewModel.setStatusFilter(status) },
                                        testTag = "filter_status_${status.name.lowercase()}"
                                    )
                                }
                            }
                        }
                    }

                    if (dateGroups.isEmpty()) {
                        item {
                            EmptyStateView(
                                title = "No Matches Found",
                                subtitle = "No VIP historical records match the selected filter criteria.",
                                modifier = Modifier.height(260.dp)
                            )
                        }
                    } else {
                        items(
                            items = dateGroups,
                            key = { it.dateHeading }
                        ) { group ->
                            DateGroupSection(dateGroup = group)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatBox(
    title: String,
    value: String,
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(NobleWhite)
            .border(1.dp, NobleCardBorder, RoundedCornerShape(8.dp))
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                color = color
            )
            Text(
                text = title,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = NobleDarkGrey
            )
        }
    }
}

@Composable
private fun FilterChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) NobleRed else NobleLightGrey)
            .border(
                width = 1.dp,
                color = if (isSelected) NobleRed else NobleCardBorder,
                shape = RoundedCornerShape(20.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 7.dp)
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
            color = if (isSelected) NobleWhite else NobleBlack
        )
    }
}
