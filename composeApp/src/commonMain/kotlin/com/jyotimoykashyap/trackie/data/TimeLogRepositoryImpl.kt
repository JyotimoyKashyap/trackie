package com.jyotimoykashyap.trackie.data

import com.jyotimoykashyap.trackie.data.platform.FileProcessor
import com.jyotimoykashyap.trackie.domain.TimeLogRepository
import com.jyotimoykashyap.trackie.domain.entity.DateEntry
import com.jyotimoykashyap.trackie.util.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
class TimeLogRepositoryImpl(
    private val fileProcessor: FileProcessor
) : TimeLogRepository {

    private val json = Json { prettyPrint = true }

    override suspend fun saveTimeEntry(jsonString: String): Result<Unit> =
        withContext(Dispatchers.Default) {
            try {
                fileProcessor.writeJsonToStorage(jsonString)
                Result.success(Unit)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Logger.error("Failed to save time entry: $jsonString", e)
                Result.failure(e)
            }
        }

    override suspend fun readAllEntries(): Result<List<DateEntry>> =
        withContext(Dispatchers.Default) {
            try {
                val entries = fileProcessor.readJsonFromStorage()?.takeIf { it.isNotBlank() }?.let {
                    json.decodeFromString<List<DateEntry>>(it)
                } ?: emptyList()
                Result.success(entries)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Logger.error("Failed to read all entries", e)
                Result.failure(e)
            }
        }

    override suspend fun deleteTimeEntries(updatedJsonString: String): Result<Unit> =
        withContext(Dispatchers.Default) {
            try {
                fileProcessor.writeJsonToStorage(updatedJsonString)
                Result.success(Unit)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Logger.error("Failed to delete time entry", e)
                Result.failure(e)
            }
        }
}