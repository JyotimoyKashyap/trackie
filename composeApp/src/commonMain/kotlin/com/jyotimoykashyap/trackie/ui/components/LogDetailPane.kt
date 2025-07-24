package com.jyotimoykashyap.trackie.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jyotimoykashyap.trackie.models.DateEntry
import com.jyotimoykashyap.trackie.models.TimeEntry
import kotlinx.datetime.LocalDate


@Composable
fun LogDetailPane(selectedDate: LocalDate?, dateEntries: List<DateEntry>, onBackClick: () -> Unit, deleteTimeEntry: (TimeEntry) -> Unit) {
    val selectedDateEntry = dateEntries.find { it.localDate == selectedDate }
    selectedDateEntry?.let { dateEntry ->
        Column(modifier = Modifier.fillMaxSize()) {
            // Back button is important for navigation on small screens
            IconButton(
                onClick = onBackClick,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }
            // Display the time entries for the selected date
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        "Logs for ${dateEntry.day}, ${dateEntry.month} ${dateEntry.date}",
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
                items(dateEntry.timeEntries) { timeEntry ->
                    // Reuse your existing LogEntryItem composable
                    LogEntryItem(timeEntry, deleteEntry = deleteTimeEntry)
                }
            }
        }
    }
}