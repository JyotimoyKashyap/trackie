package com.jyotimoykashyap.trackie

import androidx.compose.runtime.Composable
import com.jyotimoykashyap.trackie.models.TimeEntry
import com.jyotimoykashyap.trackie.ui.LogbookScreen
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Preview
@Composable
fun LogbookScreenPreview() {
    LogbookScreen(logs = listOf(
        TimeEntry(
            startTime = Clock.System.now(),
            endTime = Clock.System.now(),
            durationInSeconds = 7828L,
            description = "Hello"
        )
    ),
        onClearPreviousDaysLogs = {

        })
}