package com.jyotimoykashyap.trackie.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jyotimoykashyap.trackie.ui.log_book.LogbookScreen
import com.jyotimoykashyap.trackie.ui.models.appDestinations
import com.jyotimoykashyap.trackie.ui.timer.TimerScreen
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel = koinViewModel()
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    uiState.value.errorMessage?.let { message ->
        LaunchedEffect(message) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearError()
        }
    }

    Row(
        modifier = modifier.fillMaxSize()
    ) {
        NavigationRail(
            modifier = Modifier.background(MaterialTheme.colorScheme.inverseOnSurface)
        ) {
            Column(
                modifier = Modifier.fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(
                    12.dp,
                    alignment = Alignment.CenterVertically
                ),
            ) {
                appDestinations.forEachIndexed { index, destination ->
                    NavigationRailItem(
                        selected = uiState.value.selectedTab == index,
                        onClick = { viewModel.updateSelectTab(index) },
                        icon = {
                            Icon(
                                imageVector = if (uiState.value.selectedTab == index) destination.selectedIcon else destination.unselectedIcon,
                                contentDescription = destination.description
                            )
                        },
                        label = {
                            Text(text = destination.label)
                        },
                        alwaysShowLabel = false
                    )
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            Scaffold(
                snackbarHost = {
                    SnackbarHost(snackbarHostState)
                }
            ) { contentPadding ->
                Column(
                    modifier = Modifier
                        .padding(contentPadding)
                ) {
                    when (uiState.value.selectedTab) {
                        0 -> {
                            TimerScreen(
                                isRunning = uiState.value.isRunning,
                                elapsedTime = uiState.value.elapsedTime,
                                description = uiState.value.description,
                                onDescriptionChange = {
                                    viewModel.updateDescription(it)
                                },
                                onToggleTimer = {
                                    viewModel.toggleTimer()
                                },
                            )
                        }

                        1 -> {
                            LogbookScreen(
                                logs = uiState.value.logEntries,
                                deleteTimeEntry = {
                                    viewModel.deleteTimeEntry(it)
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}