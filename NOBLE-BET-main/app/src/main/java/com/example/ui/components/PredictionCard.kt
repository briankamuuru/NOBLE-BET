package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DateGroupedMatches
import com.example.data.model.Prediction
import com.example.data.model.ResultStatus
import com.example.ui.theme.NobleBlack
import com.example.ui.theme.NobleCardBorder
import com.example.ui.theme.NobleDarkGrey
import com.example.ui.theme.NobleLightGrey
import com.example.ui.theme.NobleRed
import com.example.ui.theme.NobleRedLight
import com.example.ui.theme.NobleWhite
import com.example.ui.theme.StatusLost
import com.example.ui.theme.StatusLostBg
import com.example.ui.theme.StatusPending
import com.example.ui.theme.StatusPendingBg
import com.example.ui.theme.StatusVoid
import com.example.ui.theme.StatusVoidBg
import com.example.ui.theme.StatusWon
import com.example.ui.theme.StatusWonBg

/**
 * Renders a full date group of matches with:
 * 1. Clear Date Heading (e.g. DATE: 29 OCTOBER 2026)
 * 2. Compact match rows (Home Team, Away Team, Time, Pick, Odd, Status)
 * 3. Total Accumulated Odds calculated per date at the bottom (multiplied odds).
 */
@Composable
fun DateGroupSection(
    dateGroup: DateGroupedMatches,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(elevation = 1.5.dp, shape = RoundedCornerShape(10.dp))
            .border(width = 1.dp, color = NobleCardBorder, shape = RoundedCornerShape(10.dp))
            .testTag("date_group_${dateGroup.dateHeading}"),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = NobleWhite)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // 1. DATE HEADING (e.g. DATE: 29 OCTOBER 2026)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NobleLightGrey)
                    .padding(horizontal = 12.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = dateGroup.dateHeading,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = NobleBlack,
                    letterSpacing = 0.5.sp
                )
            }

            // Table Column Headers
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NobleWhite)
                    .padding(horizontal = 10.dp, vertical = 5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "MATCH",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = NobleDarkGrey,
                    modifier = Modifier.weight(1.3f)
                )
                Text(
                    text = "TIME",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = NobleDarkGrey,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(42.dp)
                )
                Text(
                    text = "PICK",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = NobleDarkGrey,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(62.dp)
                )
                Text(
                    text = "ODD",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = NobleDarkGrey,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.width(40.dp)
                )
                Text(
                    text = "STATUS",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = NobleDarkGrey,
                    textAlign = TextAlign.End,
                    modifier = Modifier.width(54.dp)
                )
            }

            HorizontalDivider(color = NobleCardBorder, thickness = 0.5.dp)

            // 2. COMPACT MATCH ROWS
            dateGroup.matches.forEachIndexed { index, match ->
                CompactMatchRow(
                    prediction = match,
                    modifier = Modifier.fillMaxWidth()
                )
                if (index < dateGroup.matches.lastIndex) {
                    HorizontalDivider(color = NobleCardBorder.copy(alpha = 0.5f), thickness = 0.5.dp)
                }
            }

            // 3. TOTAL ACCUMULATED ODDS PER DATE
            if (dateGroup.matches.isNotEmpty()) {
                HorizontalDivider(color = NobleRed.copy(alpha = 0.3f), thickness = 1.dp)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(NobleRedLight)
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "TOTAL ACCUMULATED ODDS",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = NobleBlack,
                        letterSpacing = 0.3.sp
                    )

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(NobleWhite)
                            .border(1.dp, NobleRed, RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = dateGroup.formattedAccumulatedOdds,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            color = NobleRed
                        )
                    }
                }
            }
        }
    }
}

/**
 * Compact match row displaying strictly:
 * 1. Home Team
 * 2. Away Team
 * 3. Play Time
 * 4. Pick
 * 5. Odd
 * 6. Status
 */
@Composable
fun CompactMatchRow(
    prediction: Prediction,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .background(NobleWhite)
            .padding(horizontal = 10.dp, vertical = 7.dp)
            .testTag("compact_match_${prediction.id}"),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Teams (Home vs Away)
        Column(modifier = Modifier.weight(1.3f)) {
            Text(
                text = prediction.homeTeam,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = NobleBlack,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = prediction.awayTeam,
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                color = NobleDarkGrey,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // Play Time
        Text(
            text = prediction.kickoffTime,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            color = NobleBlack,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(42.dp)
        )

        // Pick
        Text(
            text = prediction.pick,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = NobleBlack,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.width(62.dp)
        )

        // Odd
        Text(
            text = prediction.odds,
            fontSize = 12.sp,
            fontWeight = FontWeight.Black,
            color = NobleRed,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(40.dp)
        )

        // Status
        Box(
            modifier = Modifier.width(54.dp),
            contentAlignment = Alignment.CenterEnd
        ) {
            CompactStatusBadge(status = prediction.resultStatus)
        }
    }
}

@Composable
fun CompactStatusBadge(
    status: ResultStatus,
    modifier: Modifier = Modifier
) {
    val (bgColor, textColor) = when (status) {
        ResultStatus.WON -> Pair(StatusWonBg, StatusWon)
        ResultStatus.LOST -> Pair(StatusLostBg, StatusLost)
        ResultStatus.VOID -> Pair(StatusVoidBg, StatusVoid)
        ResultStatus.PENDING -> Pair(StatusPendingBg, StatusPending)
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .background(bgColor)
            .padding(horizontal = 5.dp, vertical = 2.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = status.label,
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }
}

/**
 * Backward compatibility alias for single prediction card if called directly.
 */
@Composable
fun PredictionCard(
    prediction: Prediction,
    modifier: Modifier = Modifier,
    showCategoryBadge: Boolean = false
) {
    CompactMatchRow(
        prediction = prediction,
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .border(1.dp, NobleCardBorder, RoundedCornerShape(8.dp))
    )
}
