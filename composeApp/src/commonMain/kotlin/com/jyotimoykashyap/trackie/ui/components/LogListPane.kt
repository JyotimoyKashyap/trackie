package com.jyotimoykashyap.trackie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.jyotimoykashyap.trackie.models.DateEntry
import com.jyotimoykashyap.trackie.ui.models.CommonContextMenuItem
import kotlin.time.Duration.Companion.seconds


@Composable
fun LogListPane(dateEntries: List<DateEntry>, onClick: (DateEntry) -> Unit) {
    val groupedByMonth = dateEntries.groupBy { "${it.month} ${it.year}" }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // 2. Iterate over each group (each month)
        groupedByMonth.forEach { (monthYear, entriesInMonth) ->

            // 3. Create a sticky header for the current month
            stickyHeader {
                MonthHeader(text = monthYear)
            }

            // 4. List all items belonging to that month
            items(entriesInMonth) { dateEntry ->
                PlatformContextMenuArea(
                    items = {
                        listOf(
                            CommonContextMenuItem("Delete") {}
                        )
                    }
                ) {
                    ListItem(
                        leadingContent = {
                            BadgeView(count = dateEntry.date)
                        },
                        headlineContent = {
                            Text(
                                dateEntry.day.replaceFirstChar { it.titlecase() },
                                fontWeight = FontWeight.Bold
                            )
                        },
                        supportingContent = {
                            Text(text = calculateTimeLoggedPerDay(dateEntry))
                        },
                        trailingContent = {
                            BadgeView(
                                count = dateEntry.timeEntries.size.toString(),
                                size = 30.dp,
                                backgroundColor = MaterialTheme.colorScheme.tertiaryContainer,
                                countColor = MaterialTheme.colorScheme.onTertiaryContainer,
                                countTextStyle = MaterialTheme.typography.labelMedium,
                            )
                        },
                        modifier = Modifier
                            .background(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = MaterialTheme.shapes.medium.copy(CornerSize(percent = 12))
                            )
                            .clip(MaterialTheme.shapes.medium.copy(CornerSize(percent = 12)))
                            .clickable {
                                onClick(dateEntry)
                            },
                        colors = ListItemDefaults.colors()
                    )
                }
            }
        }
    }
}

private fun calculateTimeLoggedPerDay(dateEntry: DateEntry) : String {
    val totalSeconds = dateEntry.timeEntries.sumOf { it.durationInSeconds }

    if (totalSeconds == 0L) {
        return "0s logged"
    }

    val totalDuration = totalSeconds.seconds

    // The lambda parameters are (hours, minutes, seconds, nanoseconds).
    // This fixes the bug where components were being read incorrectly.
    return totalDuration.toComponents { hours, minutes, seconds, _ ->
        when {
            // If more than an hour, show hours and minutes
            hours > 0 -> "${hours}h ${minutes}m logged"
            // If less than an hour but more than a minute, show minutes and seconds
            minutes > 0 -> "${minutes}m ${seconds}s logged"
            // If less than a minute, show only seconds
            else -> "${seconds}s logged"
        }
    }
}