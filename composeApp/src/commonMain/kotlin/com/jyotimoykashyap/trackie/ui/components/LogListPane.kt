package com.jyotimoykashyap.trackie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CornerSize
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
                        Text("${dateEntry.timeEntries.size} time entries")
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