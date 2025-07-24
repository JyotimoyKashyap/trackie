package com.jyotimoykashyap.trackie.repository

import com.jyotimoykashyap.trackie.data.readJsonFromStorage
import com.jyotimoykashyap.trackie.data.writeJsonToStorage
import com.jyotimoykashyap.trackie.models.DateEntry
import com.jyotimoykashyap.trackie.models.TimeEntry
import com.jyotimoykashyap.trackie.util.Logger
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlinx.serialization.json.Json
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
class DefaultTimeLogRepositoryImpl : TimeLogRepository {

    private val json = Json { prettyPrint = true }

    override fun saveTimeEntry(timeEntry: TimeEntry) {
        val allDateEntries = readAllEntries().toMutableList()
        val entryDate = timeEntry.startTime.toLocalDateTime(TimeZone.currentSystemDefault()).date

        val dateEntryIndex = allDateEntries.indexOfFirst { it.localDate == entryDate }

        if (dateEntryIndex != -1) {
            val existingDateEntry = allDateEntries[dateEntryIndex]
            val updatedTimeEntries = existingDateEntry.timeEntries + timeEntry
            allDateEntries[dateEntryIndex] = existingDateEntry.copy(timeEntries = updatedTimeEntries)
        } else {
            val newDateEntry = DateEntry(localDate = entryDate, timeEntries = listOf(timeEntry))
            allDateEntries.add(newDateEntry)
        }

        val sortedEntries = allDateEntries.sortedByDescending { it.localDate }

        val jsonString = json.encodeToString(sortedEntries)
        // call platform-specific logic to save write the text
        writeJsonToStorage(jsonString)
    }

    override fun readAllEntries(): List<DateEntry> =
        readJsonFromStorage()?.takeIf { it.isNotBlank() }?.let {
            try {
                json.decodeFromString<List<DateEntry>>(it)
            } catch (ex: Exception) {
                Logger.error("Failed to parse json from storage: $it")
                emptyList()
            }
        } ?: emptyList()

    override fun deleteTimeEntries(timeEntries: List<TimeEntry>) {
        val entriesToDeleteSet = timeEntries.toSet()
        val allDateEntries = readAllEntries()

        // Create a new list of DateEntry objects
        val updatedDateEntries = allDateEntries.mapNotNull { dateEntry ->
            // Filter out the time entries that are marked for deletion
            val remainingTimeEntries = dateEntry.timeEntries.filter { it !in entriesToDeleteSet }

            if (remainingTimeEntries.isNotEmpty()) {
                // If entries remain for this date, update the DateEntry
                dateEntry.copy(timeEntries = remainingTimeEntries)
            } else {
                // If this date group is now empty, remove it from the list by returning null
                null
            }
        }

        val updatedJsonString = json.encodeToString(updatedDateEntries)
        writeJsonToStorage(updatedJsonString)
    }
}