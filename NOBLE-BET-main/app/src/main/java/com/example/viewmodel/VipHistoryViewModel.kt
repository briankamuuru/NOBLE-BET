package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.Prediction
import com.example.data.model.PredictionCategory
import com.example.data.model.ResultStatus
import com.example.data.repository.PredictionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface VipHistoryUiState {
    data object Loading : VipHistoryUiState
    data class Success(
        val allVipPredictions: List<Prediction>,
        val filteredPredictions: List<Prediction>,
        val selectedCategoryFilter: String?, // null = All VIP
        val selectedStatusFilter: ResultStatus?, // null = All statuses
        val totalCount: Int,
        val wonCount: Int,
        val lostCount: Int,
        val voidCount: Int,
        val winRatePercentage: Int
    ) : VipHistoryUiState
    data class Error(val message: String) : VipHistoryUiState
}

class VipHistoryViewModel(
    private val repository: PredictionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<VipHistoryUiState>(VipHistoryUiState.Loading)
    val uiState: StateFlow<VipHistoryUiState> = _uiState.asStateFlow()

    private var rawVipList: List<Prediction> = emptyList()
    private var currentCategoryFilter: String? = null
    private var currentStatusFilter: ResultStatus? = null

    init {
        loadHistory()
    }

    fun loadHistory() {
        viewModelScope.launch {
            _uiState.value = VipHistoryUiState.Loading
            // Query history strictly from VIP categories
            val result = repository.getVipHistory(categoryFilter = null)
            result.fold(
                onSuccess = { list ->
                    // Double check repository safety: exclude any non-VIP entries
                    val allowedVipIds = PredictionCategory.vipCategories.map { it.id }.toSet()
                    rawVipList = list.filter { allowedVipIds.contains(it.categoryId) }
                    applyFilters()
                },
                onFailure = { error ->
                    _uiState.value = VipHistoryUiState.Error(
                        message = error.localizedMessage ?: "Failed to load VIP history records."
                    )
                }
            )
        }
    }

    fun setCategoryFilter(categoryId: String?) {
        // Only allow null or a valid VIP category id
        val allowedVipIds = PredictionCategory.vipCategories.map { it.id }.toSet()
        currentCategoryFilter = if (categoryId != null && allowedVipIds.contains(categoryId)) {
            categoryId
        } else {
            null
        }
        applyFilters()
    }

    fun setStatusFilter(status: ResultStatus?) {
        currentStatusFilter = status
        applyFilters()
    }

    private fun applyFilters() {
        var filtered = rawVipList

        if (currentCategoryFilter != null) {
            filtered = filtered.filter { it.categoryId == currentCategoryFilter }
        }

        if (currentStatusFilter != null) {
            filtered = filtered.filter { it.resultStatus == currentStatusFilter }
        }

        val won = rawVipList.count { it.resultStatus == ResultStatus.WON }
        val lost = rawVipList.count { it.resultStatus == ResultStatus.LOST }
        val voidCount = rawVipList.count { it.resultStatus == ResultStatus.VOID }
        val decidedMatches = won + lost
        val winRate = if (decidedMatches > 0) ((won.toDouble() / decidedMatches) * 100).toInt() else 0

        _uiState.value = VipHistoryUiState.Success(
            allVipPredictions = rawVipList,
            filteredPredictions = filtered,
            selectedCategoryFilter = currentCategoryFilter,
            selectedStatusFilter = currentStatusFilter,
            totalCount = rawVipList.size,
            wonCount = won,
            lostCount = lost,
            voidCount = voidCount,
            winRatePercentage = winRate
        )
    }
}
