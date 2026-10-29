package com.example.data.repository

import com.example.data.model.MatchStatus
import com.example.data.model.Prediction
import com.example.data.model.PredictionCategory
import com.example.data.model.ResultStatus
import kotlinx.coroutines.delay

class PredictionRepositoryImpl : PredictionRepository {

    // Allowed VIP category IDs strictly enforced
    private val allowedVipCategoryIds = PredictionCategory.vipCategories.map { it.id }.toSet()

    // Active predictions partitioned cleanly by category, arranged with realistic calendar dates
    private val activePredictionsMap: Map<String, List<Prediction>> = mapOf(
        "free" to listOf(
            Prediction(
                id = "free_1",
                categoryId = "free",
                homeTeam = "Arsenal",
                awayTeam = "Aston Villa",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "14:00",
                prediction = "Home",
                odds = "1.85",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "free_2",
                categoryId = "free",
                homeTeam = "Inter Milan",
                awayTeam = "Fiorentina",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "16:30",
                prediction = "Away",
                odds = "2.10",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "free_3",
                categoryId = "free",
                homeTeam = "Bayer Leverkusen",
                awayTeam = "RB Leipzig",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "19:00",
                prediction = "Draw",
                odds = "1.65",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "free_4",
                categoryId = "free",
                homeTeam = "Napoli",
                awayTeam = "Roma",
                matchDate = "30 OCTOBER 2026",
                kickoffTime = "18:00",
                prediction = "Home",
                odds = "1.75",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "free_5",
                categoryId = "free",
                homeTeam = "Real Sociedad",
                awayTeam = "Athletic Bilbao",
                matchDate = "30 OCTOBER 2026",
                kickoffTime = "21:00",
                prediction = "Under 2.5",
                odds = "1.60",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            )
        ),
        "pro_vip" to listOf(
            Prediction(
                id = "pro_1",
                categoryId = "pro_vip",
                homeTeam = "Real Madrid",
                awayTeam = "Villarreal",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "17:00",
                prediction = "Home",
                odds = "1.92",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "pro_2",
                categoryId = "pro_vip",
                homeTeam = "Sporting CP",
                awayTeam = "Braga",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "21:30",
                prediction = "Over 2.5",
                odds = "2.10",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "pro_3",
                categoryId = "pro_vip",
                homeTeam = "Monaco",
                awayTeam = "Lyon",
                matchDate = "30 OCTOBER 2026",
                kickoffTime = "20:45",
                prediction = "BTTS",
                odds = "1.80",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            )
        ),
        "maxbetter" to listOf(
            Prediction(
                id = "max_1",
                categoryId = "maxbetter",
                homeTeam = "Manchester City",
                awayTeam = "Everton",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "15:00",
                prediction = "Home",
                odds = "1.82",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "max_2",
                categoryId = "maxbetter",
                homeTeam = "Bayern Munich",
                awayTeam = "VfB Stuttgart",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "18:30",
                prediction = "Over 2.5",
                odds = "1.90",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "max_3",
                categoryId = "maxbetter",
                homeTeam = "Juventus",
                awayTeam = "Lazio",
                matchDate = "30 OCTOBER 2026",
                kickoffTime = "20:45",
                prediction = "Home",
                odds = "1.85",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            )
        ),
        "exclusive_vip" to listOf(
            Prediction(
                id = "excl_1",
                categoryId = "exclusive_vip",
                homeTeam = "Paris Saint-Germain",
                awayTeam = "Lille",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "19:00",
                prediction = "Home",
                odds = "2.20",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "excl_2",
                categoryId = "exclusive_vip",
                homeTeam = "Atalanta",
                awayTeam = "Napoli",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "21:00",
                prediction = "Over 2.5",
                odds = "1.95",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "excl_3",
                categoryId = "exclusive_vip",
                homeTeam = "Sevilla",
                awayTeam = "Valencia",
                matchDate = "30 OCTOBER 2026",
                kickoffTime = "18:30",
                prediction = "Draw",
                odds = "3.20",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            )
        ),
        "silver_vip" to listOf(
            Prediction(
                id = "silv_1",
                categoryId = "silver_vip",
                homeTeam = "Feyenoord",
                awayTeam = "AZ Alkmaar",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "16:45",
                prediction = "Home",
                odds = "1.65",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "silv_2",
                categoryId = "silver_vip",
                homeTeam = "Borussia Dortmund",
                awayTeam = "Hoffenheim",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "19:30",
                prediction = "Over 1.5",
                odds = "1.50",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "silv_3",
                categoryId = "silver_vip",
                homeTeam = "Ajax",
                awayTeam = "Utrecht",
                matchDate = "30 OCTOBER 2026",
                kickoffTime = "14:30",
                prediction = "Home",
                odds = "1.70",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            )
        ),
        "gold_vip" to listOf(
            Prediction(
                id = "gold_1",
                categoryId = "gold_vip",
                homeTeam = "Liverpool",
                awayTeam = "Chelsea",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "17:30",
                prediction = "Home",
                odds = "2.15",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "gold_2",
                categoryId = "gold_vip",
                homeTeam = "Barcelona",
                awayTeam = "Atletico Madrid",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "21:00",
                prediction = "BTTS",
                odds = "1.85",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            ),
            Prediction(
                id = "gold_3",
                categoryId = "gold_vip",
                homeTeam = "Benfica",
                awayTeam = "Porto",
                matchDate = "30 OCTOBER 2026",
                kickoffTime = "20:30",
                prediction = "Over 2.5",
                odds = "1.95",
                matchStatus = MatchStatus.UPCOMING,
                resultStatus = ResultStatus.PENDING
            )
        )
    )

    // VIP History: strictly the 5 VIP categories ONLY (NEVER contains 'free')
    private val historicalVipPredictions: List<Prediction> = listOf(
        Prediction(
            id = "hist_1",
            categoryId = "gold_vip",
            homeTeam = "Real Madrid",
            awayTeam = "Borussia Dortmund",
            matchDate = "26 OCTOBER 2026",
            kickoffTime = "21:00",
            prediction = "Home",
            odds = "2.10",
            matchStatus = MatchStatus.FINISHED,
            resultStatus = ResultStatus.WON
        ),
        Prediction(
            id = "hist_2",
            categoryId = "maxbetter",
            homeTeam = "Arsenal",
            awayTeam = "Shakhtar Donetsk",
            matchDate = "25 OCTOBER 2026",
            kickoffTime = "21:00",
            prediction = "Home",
            odds = "1.85",
            matchStatus = MatchStatus.FINISHED,
            resultStatus = ResultStatus.WON
        ),
        Prediction(
            id = "hist_3",
            categoryId = "pro_vip",
            homeTeam = "Juventus",
            awayTeam = "VfB Stuttgart",
            matchDate = "24 OCTOBER 2026",
            kickoffTime = "19:00",
            prediction = "Draw",
            odds = "1.72",
            matchStatus = MatchStatus.FINISHED,
            resultStatus = ResultStatus.LOST
        ),
        Prediction(
            id = "hist_4",
            categoryId = "exclusive_vip",
            homeTeam = "PSG",
            awayTeam = "PSV Eindhoven",
            matchDate = "24 OCTOBER 2026",
            kickoffTime = "21:00",
            prediction = "Over 3.0",
            odds = "2.05",
            matchStatus = MatchStatus.FINISHED,
            resultStatus = ResultStatus.VOID
        ),
        Prediction(
            id = "hist_5",
            categoryId = "silver_vip",
            homeTeam = "Aston Villa",
            awayTeam = "Bologna",
            matchDate = "23 OCTOBER 2026",
            kickoffTime = "18:45",
            prediction = "Home",
            odds = "1.65",
            matchStatus = MatchStatus.FINISHED,
            resultStatus = ResultStatus.WON
        ),
        Prediction(
            id = "hist_6",
            categoryId = "gold_vip",
            homeTeam = "Barcelona",
            awayTeam = "Bayern Munich",
            matchDate = "23 OCTOBER 2026",
            kickoffTime = "21:00",
            prediction = "Over 3.5",
            odds = "2.35",
            matchStatus = MatchStatus.FINISHED,
            resultStatus = ResultStatus.WON
        ),
        Prediction(
            id = "hist_7",
            categoryId = "maxbetter",
            homeTeam = "Liverpool",
            awayTeam = "Chelsea",
            matchDate = "19 OCTOBER 2026",
            kickoffTime = "13:30",
            prediction = "Home",
            odds = "1.70",
            matchStatus = MatchStatus.FINISHED,
            resultStatus = ResultStatus.WON
        ),
        Prediction(
            id = "hist_8",
            categoryId = "pro_vip",
            homeTeam = "AC Milan",
            awayTeam = "Udinese",
            matchDate = "19 OCTOBER 2026",
            kickoffTime = "16:00",
            prediction = "Home",
            odds = "1.98",
            matchStatus = MatchStatus.FINISHED,
            resultStatus = ResultStatus.WON
        ),
        Prediction(
            id = "hist_9",
            categoryId = "silver_vip",
            homeTeam = "Tottenham",
            awayTeam = "West Ham",
            matchDate = "19 OCTOBER 2026",
            kickoffTime = "18:30",
            prediction = "Over 2.5",
            odds = "1.85",
            matchStatus = MatchStatus.FINISHED,
            resultStatus = ResultStatus.WON
        ),
        Prediction(
            id = "hist_10",
            categoryId = "exclusive_vip",
            homeTeam = "Celta Vigo",
            awayTeam = "Real Madrid",
            matchDate = "19 OCTOBER 2026",
            kickoffTime = "21:00",
            prediction = "Away",
            odds = "1.95",
            matchStatus = MatchStatus.FINISHED,
            resultStatus = ResultStatus.WON
        )
    )

    override suspend fun getFreeTips(): Result<List<Prediction>> {
        delay(150)
        return Result.success(activePredictionsMap["free"] ?: emptyList())
    }

    override suspend fun getProVipTips(): Result<List<Prediction>> {
        delay(150)
        return Result.success(activePredictionsMap["pro_vip"] ?: emptyList())
    }

    override suspend fun getMaxbetterTips(): Result<List<Prediction>> {
        delay(150)
        return Result.success(activePredictionsMap["maxbetter"] ?: emptyList())
    }

    override suspend fun getExclusiveVipTips(): Result<List<Prediction>> {
        delay(150)
        return Result.success(activePredictionsMap["exclusive_vip"] ?: emptyList())
    }

    override suspend fun getSilverVipTips(): Result<List<Prediction>> {
        delay(150)
        return Result.success(activePredictionsMap["silver_vip"] ?: emptyList())
    }

    override suspend fun getGoldVipTips(): Result<List<Prediction>> {
        delay(150)
        return Result.success(activePredictionsMap["gold_vip"] ?: emptyList())
    }

    override suspend fun getTipsByCategory(categoryId: String): Result<List<Prediction>> {
        delay(150)
        return when (categoryId.lowercase()) {
            "free" -> getFreeTips()
            "pro_vip" -> getProVipTips()
            "maxbetter" -> getMaxbetterTips()
            "exclusive_vip" -> getExclusiveVipTips()
            "silver_vip" -> getSilverVipTips()
            "gold_vip" -> getGoldVipTips()
            else -> Result.failure(IllegalArgumentException("Unknown category: $categoryId"))
        }
    }

    override suspend fun getVipHistory(categoryFilter: String?): Result<List<Prediction>> {
        delay(180)
        // Strictly filter to VIP categories only - FREE TIPS are permanently excluded
        val vipOnlyHistory = historicalVipPredictions.filter { prediction ->
            allowedVipCategoryIds.contains(prediction.categoryId)
        }

        val filtered = if (categoryFilter != null && categoryFilter.isNotBlank()) {
            val sanitized = categoryFilter.lowercase()
            if (allowedVipCategoryIds.contains(sanitized)) {
                vipOnlyHistory.filter { it.categoryId == sanitized }
            } else {
                vipOnlyHistory
            }
        } else {
            vipOnlyHistory
        }

        return Result.success(filtered)
    }
}
