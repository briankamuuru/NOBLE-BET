package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.model.OddsCalculationHelper
import com.example.data.model.Prediction
import com.example.data.model.PredictionCategory
import com.example.data.repository.PredictionRepositoryImpl
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ExampleRobolectricTest {

    @Test
    fun `read app_name string from context matches Noble Bet`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Noble Bet", appName)
    }

    @Test
    fun `accumulated odds multiplies odds correctly and never adds`() {
        val matches = listOf(
            Prediction(
                id = "1",
                categoryId = "free",
                homeTeam = "Team A",
                awayTeam = "Team B",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "14:00",
                prediction = "Home",
                odds = "1.85"
            ),
            Prediction(
                id = "2",
                categoryId = "free",
                homeTeam = "Team C",
                awayTeam = "Team D",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "16:30",
                prediction = "Away",
                odds = "2.10"
            ),
            Prediction(
                id = "3",
                categoryId = "free",
                homeTeam = "Team E",
                awayTeam = "Team F",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "19:00",
                prediction = "Draw",
                odds = "1.65"
            )
        )

        val total = OddsCalculationHelper.calculateAccumulatedOdds(matches)
        assertNotNull(total)
        // 1.85 * 2.10 * 1.65 = 6.41025
        val formatted = OddsCalculationHelper.formatAccumulatedOdds(total)
        assertEquals("6.41", formatted)
        // Verify it was NOT addition (1.85 + 2.10 + 1.65 = 5.60)
        assertFalse(formatted == "5.60")
    }

    @Test
    fun `groupByDate groups matches under date and sorts by time`() {
        val matches = listOf(
            Prediction(
                id = "1",
                categoryId = "free",
                homeTeam = "Team A",
                awayTeam = "Team B",
                matchDate = "30 OCTOBER 2026",
                kickoffTime = "19:00",
                prediction = "Home",
                odds = "1.80"
            ),
            Prediction(
                id = "2",
                categoryId = "free",
                homeTeam = "Team C",
                awayTeam = "Team D",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "20:00",
                prediction = "Away",
                odds = "2.00"
            ),
            Prediction(
                id = "3",
                categoryId = "free",
                homeTeam = "Team E",
                awayTeam = "Team F",
                matchDate = "29 OCTOBER 2026",
                kickoffTime = "14:00",
                prediction = "Draw",
                odds = "1.50"
            )
        )

        val groups = OddsCalculationHelper.groupByDate(matches)
        assertEquals(2, groups.size)
        // Earliest date should come first
        assertEquals("DATE: 29 OCTOBER 2026", groups[0].dateHeading)
        assertEquals("DATE: 30 OCTOBER 2026", groups[1].dateHeading)

        // Matches in Oct 29 should be sorted by time: 14:00 before 20:00
        assertEquals("14:00", groups[0].matches[0].kickoffTime)
        assertEquals("20:00", groups[0].matches[1].kickoffTime)

        // Accumulated odds: 1.50 * 2.00 = 3.00
        assertEquals("3.00", groups[0].formattedAccumulatedOdds)
    }

    @Test
    fun `vip history strictly excludes free tips`() = runBlocking {
        val repository = PredictionRepositoryImpl()
        val historyResult = repository.getVipHistory()
        assertTrue(historyResult.isSuccess)
        val historyList = historyResult.getOrThrow()

        // Verify not empty
        assertFalse(historyList.isEmpty())

        // Verify NO 'free' category prediction exists in VIP history
        val hasFreeTip = historyList.any { it.categoryId == "free" }
        assertFalse("VIP history must NEVER include Free tips", hasFreeTip)

        // Verify all history entries belong to the 5 VIP categories
        val allowedVipIds = PredictionCategory.vipCategories.map { it.id }.toSet()
        val allValidVip = historyList.all { allowedVipIds.contains(it.categoryId) }
        assertTrue("All VIP history items must be in the 5 VIP categories", allValidVip)
    }

    @Test
    fun `each category queries independently`() = runBlocking {
        val repository = PredictionRepositoryImpl()

        val freeResult = repository.getFreeTips()
        assertTrue(freeResult.isSuccess)
        assertTrue(freeResult.getOrThrow().all { it.categoryId == "free" })

        val proVipResult = repository.getProVipTips()
        assertTrue(proVipResult.isSuccess)
        assertTrue(proVipResult.getOrThrow().all { it.categoryId == "pro_vip" })

        val maxbetterResult = repository.getMaxbetterTips()
        assertTrue(maxbetterResult.isSuccess)
        assertTrue(maxbetterResult.getOrThrow().all { it.categoryId == "maxbetter" })

        val exclusiveResult = repository.getExclusiveVipTips()
        assertTrue(exclusiveResult.isSuccess)
        assertTrue(exclusiveResult.getOrThrow().all { it.categoryId == "exclusive_vip" })

        val silverResult = repository.getSilverVipTips()
        assertTrue(silverResult.isSuccess)
        assertTrue(silverResult.getOrThrow().all { it.categoryId == "silver_vip" })

        val goldResult = repository.getGoldVipTips()
        assertTrue(goldResult.isSuccess)
        assertTrue(goldResult.getOrThrow().all { it.categoryId == "gold_vip" })
    }
}
