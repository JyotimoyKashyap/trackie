package com.jyotimoykashyap.trackie.ui.main

import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jyotimoykashyap.trackie.domain.DeleteTimeEntryUseCase
import com.jyotimoykashyap.trackie.domain.ReadAllEntriesUseCase
import com.jyotimoykashyap.trackie.domain.SaveTimeEntryUseCase
import com.jyotimoykashyap.trackie.domain.entity.TimeEntry
import com.jyotimoykashyap.trackie.util.formatTime
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
@Stable
class MainViewModel(
    private val readAllEntriesUseCase: ReadAllEntriesUseCase,
    private val saveTimeEntryUseCase: SaveTimeEntryUseCase,
    private val deleteTimeEntryUseCase: DeleteTimeEntryUseCase
) : ViewModel() {
    private var timerJob: Job? = null
    private var startTime: Instant? = null

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadLogEntries()
    }

    fun updateDescription(description: String) {
        _uiState.value = _uiState.value.copy(description = description)
    }

    fun updateSelectTab(selectedTab: Int) {
        _uiState.value = _uiState.value.copy(selectedTab = selectedTab)
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    fun loadLogEntries() {
        viewModelScope.launch {
            readAllEntriesUseCase().fold(
                onSuccess = { entries ->
                    _uiState.value = _uiState.value.copy(
                        logEntries = entries.toPersistentList()
                    )
                },
                onFailure = {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = it.message
                    )
                }
            )
        }
    }

    fun toggleTimer() {
        if (_uiState.value.isRunning) {
            stopAndSaveTimer()
        } else {
            startTimer()
        }
    }

    fun deleteTimeEntry(timeEntry: TimeEntry) {
        viewModelScope.launch {
            deleteTimeEntryUseCase(listOf(timeEntry)).fold(
                onSuccess = {
                    loadLogEntries()
                },
                onFailure = {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = it.message
                    )
                }
            )
        }
    }

    private fun startTimer() {
        _uiState.value = _uiState.value.copy(isRunning = true)

        startTime = Clock.System.now()
        timerJob = viewModelScope.launch {
            while (currentCoroutineContext().isActive) {
                _uiState.value = _uiState.value.copy(
                    elapsedTime = formatTime(
                        (Clock.System.now() - (startTime ?: Clock.System.now())).inWholeSeconds
                    )
                )

                delay(1000)
            }
        }
    }

    private fun stopAndSaveTimer() {
        timerJob?.cancel()
        _uiState.value = _uiState.value.copy(isRunning = false)

        val endTime = Clock.System.now()
        val finalStartTime = startTime
        if (finalStartTime != null && _uiState.value.description.isNotBlank()) {
            val entry = TimeEntry(
                startTime = finalStartTime,
                endTime = endTime,
                durationInSeconds = (Clock.System.now() - (startTime
                    ?: Clock.System.now())).inWholeSeconds,
                description = _uiState.value.description
            )
            viewModelScope.launch {
                saveTimeEntryUseCase(entry).fold(
                    onSuccess = {
                        loadLogEntries()
                    },
                    onFailure = {
                        _uiState.value = _uiState.value.copy(
                            errorMessage = it.message
                        )
                    }
                )
            }
        }

        _uiState.value = _uiState.value.copy(elapsedTime = "00:00:00")
        _uiState.value = _uiState.value.copy(description = "")

        startTime = null
    }

}