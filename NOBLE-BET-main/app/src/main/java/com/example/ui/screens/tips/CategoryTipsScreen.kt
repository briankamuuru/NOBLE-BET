package com.example.ui.screens.tips

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.ui.components.DateGroupSection
import com.example.ui.components.EmptyStateView
import com.example.ui.components.ErrorStateView
import com.example.ui.components.LoadingIndicatorView
import com.example.ui.theme.NobleBlack
import com.example.ui.theme.NobleRed
import com.example.ui.theme.NobleRedLight
import com.example.ui.theme.NobleWhite
import com.example.viewmodel.TipsUiState
import com.example.viewmodel.TipsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryTipsScreen(
    categoryId: String,
    viewModel: TipsViewModel,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val category = PredictionCategory.fromId(categoryId)

    LaunchedEffect(categoryId) {
        viewModel.loadCategoryTips(categoryId)
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("category_tips_screen_${categoryId}"),
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .shadow(elevation = 2.dp)
                    .testTag("tips_top_bar"),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = NobleWhite,
                    navigationIconContentColor = NobleRed,
                    titleContentColor = NobleBlack,
                    actionIconContentColor = NobleRed
                ),
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack,
                        modifier = Modifier.testTag("tips_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = NobleRed
                        )
                    }
                },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .nobleRedLightBg(),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = category.icon,
                                contentDescription = null,
                                tint = NobleRed,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = category.displayName,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Black,
                            color = NobleBlack,
                            letterSpacing = 0.5.sp
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { viewModel.refresh() },
                        modifier = Modifier.testTag("tips_refresh_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Refresh Tips",
                            tint = NobleRed
                        )
                    }
                }
            )
        },
        containerColor = NobleWhite
    ) { innerPadding ->
        when (val state = uiState) {
            is TipsUiState.Loading -> {
                LoadingIndicatorView(
                    message = "Fetching ${category.displayName}...",
                    modifier = Modifier.padding(innerPadding)
                )
            }
            is TipsUiState.Error -> {
                ErrorStateView(
                    message = state.message,
                    onRetry = { viewModel.refresh() },
                    modifier = Modifier.padding(innerPadding)
                )
            }
            is TipsUiState.Success -> {
                val dateGroups = remember(state.predictions) {
                    OddsCalculationHelper.groupByDate(state.predictions)
                }

                if (dateGroups.isEmpty()) {
                    EmptyStateView(
                        title = "No Matches Available",
                        subtitle = "There are no matches scheduled for this category currently.",
                        modifier = Modifier.padding(innerPadding)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .padding(horizontal = 10.dp),
                        contentPadding = PaddingValues(top = 10.dp, bottom = 20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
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

private fun Modifier.nobleRedLightBg(): Modifier = this.background(NobleRedLight)
