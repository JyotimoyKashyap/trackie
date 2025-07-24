package com.jyotimoykashyap.trackie.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.twotone.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jyotimoykashyap.trackie.models.TimeEntry
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Duration.Companion.seconds
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
@Composable
fun LogEntryItem(entry: TimeEntry, deleteEntry: (TimeEntry) -> Unit) {
    Card(
        modifier = Modifier.wrapContentWidth().padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
        ),
    ) {
        Row {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = entry.description,
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Duration: ${entry.durationInSeconds.seconds}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Start time: ${formatInstant(entry.startTime)}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Column {
                IconButton(onClick = {
                    // delete that time entry
                    deleteEntry(entry)
                }) {
                    Icon(
                        imageVector = Icons.TwoTone.Delete,
                        contentDescription = null,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalTime::class)
private fun formatInstant(instant: Instant): String {
    // 1. Convert kotlin.time.Instant to kotlinx.datetime.Instant
    val kotlinxInstant = Instant.fromEpochSeconds(instant.epochSeconds)

    // 2. Get the current system's timezone
    val systemTimeZone = TimeZone.currentSystemDefault()

    // 3. Convert the Instant to a local date and time in that timezone
    val localDateTime = kotlinxInstant.toLocalDateTime(systemTimeZone)

    // 4. Manually build the formatted string
    val dayOfWeek = localDateTime.dayOfWeek.name.take(3).lowercase().replaceFirstChar { it.titlecase() }
    val dayOfMonth = localDateTime.day.toString().padStart(2, '0')
    val month = localDateTime.month.name.take(3).lowercase().replaceFirstChar { it.titlecase() }
    val year = localDateTime.year
    val hour = localDateTime.hour.toString().padStart(2, '0')
    val minute = localDateTime.minute.toString().padStart(2, '0')

    return "$dayOfWeek, $dayOfMonth $month $year at $hour:$minute"
}