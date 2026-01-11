package com.jyotimoykashyap.trackie.domain

import com.jyotimoykashyap.trackie.domain.entity.DateEntry

class ReadAllEntriesUseCase(
    private val timeLogRepository: TimeLogRepository
) {
    suspend operator fun invoke(): Result<List<DateEntry>> {
        return timeLogRepository.readAllEntries().fold(
            onSuccess = { entries ->
                Result.success(entries)
            },
            onFailure = { failure ->
                Result.failure(failure)
            }
        )
    }
}