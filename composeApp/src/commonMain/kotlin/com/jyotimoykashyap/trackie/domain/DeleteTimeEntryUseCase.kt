package com.jyotimoykashyap.trackie.domain

import com.jyotimoykashyap.trackie.domain.entity.TimeEntry
import kotlinx.serialization.json.Json

class DeleteTimeEntryUseCase(
    private val readAllEntriesUseCase: ReadAllEntriesUseCase,
    private val timeLogRepository: TimeLogRepository
) {
    private val json = Json { prettyPrint = true }

    suspend operator fun invoke(timeEntries: List<TimeEntry>): Result<Unit> {

        val entriesToDeleteSet = timeEntries.toSet()
        val allDateEntries = readAllEntriesUseCase()
            .onFailure {
                return Result.failure(it)
            }
            .getOrElse {
                return Result.failure(it)
            }.toMutableList()

        val updatedDateEntries = allDateEntries.mapNotNull { dateEntry ->
            val remainingTimeEntries =
                dateEntry.timeEntries.filter { it !in entriesToDeleteSet }

            if (remainingTimeEntries.isNotEmpty()) {
                dateEntry.copy(timeEntries = remainingTimeEntries)
            } else {
                null
            }
        }

        val updatedJsonString = json.encodeToString(updatedDateEntries)

        return timeLogRepository.deleteTimeEntries(updatedJsonString)
    }
}