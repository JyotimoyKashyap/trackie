package com.jyotimoykashyap.trackie.domain

import com.jyotimoykashyap.trackie.domain.entity.DateEntry

interface TimeLogRepository {
    suspend fun saveTimeEntry(jsonString: String): Result<Unit>
    suspend fun readAllEntries(): Result<List<DateEntry>>
    suspend fun deleteTimeEntries(updatedJsonString: String): Result<Unit>
}