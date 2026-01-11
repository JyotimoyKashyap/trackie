package com.jyotimoykashyap.trackie.ui.log_book

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jyotimoykashyap.trackie.domain.entity.DateEntry
import com.jyotimoykashyap.trackie.domain.entity.TimeEntry
import com.jyotimoykashyap.trackie.ui.components.LogDetailPane
import com.jyotimoykashyap.trackie.ui.components.LogListPane
import com.jyotimoykashyap.trackie.ui.components.PaneDragHandle
import kotlinx.collections.immutable.PersistentList
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import org.jetbrains.compose.resources.stringResource
import trackie.composeapp.generated.resources.Res
import trackie.composeapp.generated.resources.no_work_found


@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun LogbookScreen(
    logs: PersistentList<DateEntry>,
    deleteTimeEntry: (TimeEntry) -> Unit,
    modifier: Modifier = Modifier
) {

    val scaffoldState = rememberListDetailPaneScaffoldNavigator()

    var selectedDateId by remember { mutableStateOf<LocalDate?>(null) }

    val scope = rememberCoroutineScope()

    ListDetailPaneScaffold(
        modifier = modifier,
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
                } else {
                    Text(
                        text = stringResource(Res.string.no_work_found),
                        modifier = Modifier.padding(top = 8.dp)
                    )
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