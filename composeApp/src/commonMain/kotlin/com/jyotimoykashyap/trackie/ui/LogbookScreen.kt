package com.jyotimoykashyap.trackie.ui

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.*
import com.jyotimoykashyap.trackie.models.DateEntry
import com.jyotimoykashyap.trackie.models.TimeEntry
import com.jyotimoykashyap.trackie.ui.components.LogDetailPane
import com.jyotimoykashyap.trackie.ui.components.LogListPane
import com.jyotimoykashyap.trackie.util.PreviewMockData
import kotlinx.coroutines.launch



@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun LogbookScreen(logs: List<TimeEntry>, onClearPreviousDaysLogs: () -> Unit) {
    val dateEntries = PreviewMockData.generateDummyData()
    val scaffoldState = rememberListDetailPaneScaffoldNavigator()
    var selectedDate by remember { mutableStateOf<DateEntry?>(null) }
    val scope = rememberCoroutineScope()

    ListDetailPaneScaffold(
        scaffoldState = scaffoldState.scaffoldState,
        listPane = {
            LogListPane(
                dateEntries = dateEntries,
                onClick = {
                    selectedDate = it
                    scope.launch {
                        scaffoldState.navigateTo(ListDetailPaneScaffoldRole.Detail)
                    }
                }
            )
        },
        directive = scaffoldState.scaffoldDirective,
        detailPane = {
            LogDetailPane(selectedDate, onBackClick = {
                scope.launch {
                    scaffoldState.navigateBack()
                }
            })
        },
        paneExpansionDragHandle = {

        },
    )
}