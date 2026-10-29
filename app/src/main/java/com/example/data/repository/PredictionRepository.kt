package com.example.data.repository

import com.example.data.model.Prediction

interface PredictionRepository {
    suspend fun getFreeTips(): Result<List<Prediction>>
    suspend fun getProVipTips(): Result<List<Prediction>>
    suspend fun getMaxbetterTips(): Result<List<Prediction>>
    suspend fun getExclusiveVipTips(): Result<List<Prediction>>
    suspend fun getSilverVipTips(): Result<List<Prediction>>
    suspend fun getGoldVipTips(): Result<List<Prediction>>
    suspend fun getVipHistory(categoryFilter: String? = null): Result<List<Prediction>>
    suspend fun getTipsByCategory(categoryId: String): Result<List<Prediction>>
}
