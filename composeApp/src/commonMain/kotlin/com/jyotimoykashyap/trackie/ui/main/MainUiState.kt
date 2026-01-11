package com.jyotimoykashyap.trackie.ui.main

import com.jyotimoykashyap.trackie.domain.entity.DateEntry
import kotlinx.collections.immutable.PersistentList
import kotlinx.collections.immutable.persistentListOf


data class MainUiState(
    val selectedTab: Int = 0,
    val isRunning: Boolean = false,
    val elapsedTime: String = "00:00:00",
    val description: String = "",
    val logEntries: PersistentList<DateEntry> = persistentListOf(),
    val errorMessage: String? = null
)
