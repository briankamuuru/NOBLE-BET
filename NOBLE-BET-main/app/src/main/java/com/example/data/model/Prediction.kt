package com.example.data.model

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class MatchStatus(val label: String) {
    UPCOMING("Pending"),
    LIVE("Live"),
    FINISHED("Finished"),
    POSTPONED("Postponed")
}

enum class ResultStatus(val label: String) {
    PENDING("Pending"),
    WON("Won"),
    LOST("Lost"),
    VOID("Void")
}

data class Prediction(
    val id: String,
    val categoryId: String,
    val homeTeam: String,
    val awayTeam: String,
    val league: String = "",
    val matchDate: String,
    val kickoffTime: String,
    val prediction: String,
    val odds: String,
    val matchStatus: MatchStatus = MatchStatus.UPCOMING,
    val resultStatus: ResultStatus = ResultStatus.PENDING,
    val datePublished: String = "",
    val confidence: String = "",
    val tipAnalysis: String = ""
) {
    // Explicit pick accessor
    val pick: String
        get() = prediction
}

/**
 * Represents matches grouped under a single calendar date with their accumulated multiplied odds.
 */
data class DateGroupedMatches(
    val dateHeading: String,
    val matches: List<Prediction>,
    val accumulatedOdds: Double?,
    val formattedAccumulatedOdds: String
)

object OddsCalculationHelper {

    /**
     * Calculates the total accumulated odds by multiplying the decimal odds of all matches.
     * Formula: Total = Odd 1 * Odd 2 * ... * Odd N.
     * Returns null if matches list is empty or any odds entry is missing or <= 0.
     */
    fun calculateAccumulatedOdds(matches: List<Prediction>): Double? {
        if (matches.isEmpty()) return null
        var total = 1.0
        for (m in matches) {
            val parsed = m.odds.trim().toDoubleOrNull()
            if (parsed == null || parsed <= 0.0) {
                return null // Missing or invalid odds
            }
            total *= parsed
        }
        return total
    }

    /**
     * Formats the accumulated odds to two decimal places or returns error indicator.
     */
    fun formatAccumulatedOdds(odds: Double?): String {
        return if (odds != null && odds > 0.0) {
            String.format(Locale.US, "%.2f", odds)
        } else {
            "N/A"
        }
    }

    private val supportedDateFormats = listOf(
        SimpleDateFormat("dd MMMM yyyy", Locale.US),
        SimpleDateFormat("d MMMM yyyy", Locale.US),
        SimpleDateFormat("MMM dd, yyyy", Locale.US),
        SimpleDateFormat("yyyy-MM-dd", Locale.US)
    )

    fun parseDateForSort(dateStr: String): Date {
        val clean = dateStr.trim()
        for (format in supportedDateFormats) {
            try {
                format.isLenient = false
                val parsed = format.parse(clean)
                if (parsed != null) return parsed
            } catch (_: Exception) {}
        }
        return Date(0) // Fallback for sorting
    }

    /**
     * Groups a list of predictions by match date chronologically,
     * with matches within each date sorted chronologically by kickoff time,
     * and calculates the multiplied accumulated odds for each date.
     */
    fun groupByDate(predictions: List<Prediction>): List<DateGroupedMatches> {
        if (predictions.isEmpty()) return emptyList()

        // Group by exact matchDate
        val groupedByDateMap = predictions.groupBy { it.matchDate.trim().uppercase(Locale.US) }

        // Sort dates chronologically
        val sortedDateKeys = groupedByDateMap.keys.sortedWith(
            compareBy { parseDateForSort(it) }
        )

        return sortedDateKeys.map { rawDateKey ->
            val matchesForDate = groupedByDateMap[rawDateKey] ?: emptyList()
            // Sort matches chronologically by kickoffTime within this date
            val sortedMatches = matchesForDate.sortedWith(
                compareBy { it.kickoffTime.trim() }
            )
            val accOdds = calculateAccumulatedOdds(sortedMatches)
            DateGroupedMatches(
                dateHeading = if (rawDateKey.startsWith("DATE:")) rawDateKey else "DATE: $rawDateKey",
                matches = sortedMatches,
                accumulatedOdds = accOdds,
                formattedAccumulatedOdds = formatAccumulatedOdds(accOdds)
            )
        }
    }
}
