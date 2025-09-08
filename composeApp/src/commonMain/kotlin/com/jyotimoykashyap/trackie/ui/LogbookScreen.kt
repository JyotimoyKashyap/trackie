package com.jyotimoykashyap.trackie.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jyotimoykashyap.trackie.models.DateEntry
import com.jyotimoykashyap.trackie.models.TimeEntry
import com.jyotimoykashyap.trackie.ui.components.LogDetailPane
import com.jyotimoykashyap.trackie.ui.components.LogListPane
import com.jyotimoykashyap.trackie.ui.components.PaneDragHandle
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate


@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun LogbookScreen(logs: List<DateEntry>, deleteTimeEntry: (TimeEntry) -> Unit) {
    val scaffoldState = rememberListDetailPaneScaffoldNavigator()
    var selectedDateId by remember { mutableStateOf<LocalDate?>(null) }
    val scope = rememberCoroutineScope()

    ListDetailPaneScaffold(
        scaffoldState = scaffoldState.scaffoldState,
        listPane = {
            Column(
                modifier = Modifier
                    .padding(top = 16.dp, bottom = 16.dp, start = 8.dp, end = 8.dp)
            ) {
                if (logs.isNotEmpty()) {
                    LogListPane(
                        dateEntries = logs,
                        onClick = {
                            selectedDateId = it.localDate
                            scope.launch {
                                scaffoldState.navigateTo(ListDetailPaneScaffoldRole.Detail)
                            }
                        }
                    )
                }
                else {
                    Text(text = "No Work Log Entries Found", modifier = Modifier.padding(top = 8.dp))
                }
            }
        },
        directive = scaffoldState.scaffoldDirective,
        detailPane = {
            LogDetailPane(
                selectedDate = selectedDateId,
                onBackClick = {
                    scope.launch {
                        scaffoldState.navigateBack()
                    }
                },
                deleteTimeEntry = deleteTimeEntry,
                dateEntries = logs
            )
        },
        paneExpansionDragHandle = {
            PaneDragHandle()
        },
    )
}