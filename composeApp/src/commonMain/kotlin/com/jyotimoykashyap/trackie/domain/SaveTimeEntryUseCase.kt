package com.jyotimoykashyap.trackie.domain

import com.jyotimoykashyap.trackie.domain.entity.DateEntry
import com.jyotimoykashyap.trackie.domain.entity.TimeEntry
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlinx.serialization.json.Json
import kotlin.time.ExperimentalTime

class SaveTimeEntryUseCase(
    private val readAllEntriesUseCase: ReadAllEntriesUseCase,
    private val timeLogRepository: TimeLogRepository
) {
    private val json = Json { prettyPrint = true }

    @OptIn(ExperimentalTime::class)
    suspend operator fun invoke(timeEntry: TimeEntry): Result<Unit> {

        val allDateEntries = readAllEntriesUseCase()
            .onFailure {
                return Result.failure(it)
            }
            .getOrElse {
                return Result.failure(it)
            }.toMutableList()

        val entryDate =
            timeEntry.startTime.toLocalDateTime(TimeZone.currentSystemDefault()).date

        val dateEntryIndex = allDateEntries.indexOfFirst { it.localDate == entryDate }

        if (dateEntryIndex != -1) {
            val existingDateEntry = allDateEntries[dateEntryIndex]
            val updatedTimeEntries = existingDateEntry.timeEntries + timeEntry
            allDateEntries[dateEntryIndex] =
                existingDateEntry.copy(timeEntries = updatedTimeEntries)
        } else {
            val newDateEntry = DateEntry(localDate = entryDate, timeEntries = listOf(timeEntry))
            allDateEntries.add(newDateEntry)
        }

        val sortedEntries = allDateEntries.sortedByDescending { it.localDate }

        val jsonString = json.encodeToString(sortedEntries)

        return timeLogRepository.saveTimeEntry(jsonString)
    }
}