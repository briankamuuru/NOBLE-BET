package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.Prediction
import com.example.data.model.PredictionCategory
import com.example.data.repository.PredictionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface TipsUiState {
    data object Loading : TipsUiState
    data class Success(
        val category: PredictionCategory,
        val predictions: List<Prediction>
    ) : TipsUiState
    data class Error(val message: String) : TipsUiState
}

class TipsViewModel(
    private val repository: PredictionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<TipsUiState>(TipsUiState.Loading)
    val uiState: StateFlow<TipsUiState> = _uiState.asStateFlow()

    private var currentCategoryId: String = ""

    fun loadCategoryTips(categoryId: String) {
        currentCategoryId = categoryId
        fetchTips(categoryId)
    }

    fun refresh() {
        if (currentCategoryId.isNotBlank()) {
            fetchTips(currentCategoryId)
        }
    }

    private fun fetchTips(categoryId: String) {
        viewModelScope.launch {
            _uiState.value = TipsUiState.Loading
            val category = PredictionCategory.fromId(categoryId)
            val result = repository.getTipsByCategory(categoryId)
            result.fold(
                onSuccess = { list ->
                    _uiState.value = TipsUiState.Success(
                        category = category,
                        predictions = list
                    )
                },
                onFailure = { error ->
                    _uiState.value = TipsUiState.Error(
                        message = error.localizedMessage ?: "Failed to retrieve predictions. Please try again."
                    )
                }
            )
        }
    }
}
