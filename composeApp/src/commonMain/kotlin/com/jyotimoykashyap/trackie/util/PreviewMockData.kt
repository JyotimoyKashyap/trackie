package com.jyotimoykashyap.trackie.util

import com.jyotimoykashyap.trackie.domain.entity.DateEntry
import com.jyotimoykashyap.trackie.domain.entity.TimeEntry
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes
import kotlin.time.ExperimentalTime


object PreviewMockData {

    @OptIn(ExperimentalTime::class)
    fun generateDummyData(): List<DateEntry> {
        val now = Clock.System.now()
        val today = now.toLocalDateTime(TimeZone.currentSystemDefault()).date
        val yesterday = today.minus(1, DateTimeUnit.DAY)

        // Entries for today
        val todayEntries = listOf(
            TimeEntry(
                startTime = now - 45.minutes,
                endTime = now - 20.minutes,
                durationInSeconds = 25 * 60,
                description = "Finalize UI for list-detail screen"
            ),
            TimeEntry(
                startTime = now - 2.hours,
                endTime = now - 1.hours,
                durationInSeconds = 60 * 60,
                description = "Refactor ViewModel state management"
            )
        )

        // Entries for yesterday
        val yesterdayEntries = listOf(
            TimeEntry(
                startTime = now - 24.hours - 30.minutes,
                endTime = now - 24.hours,
                durationInSeconds = 30 * 60,
                description = "Deploy web app to GitHub Pages"
            ),
            TimeEntry(
                startTime = now - 26.hours,
                endTime = now - 25.hours,
                durationInSeconds = 60 * 60,
                description = "Write Medium article about the project"
            ),
            TimeEntry(
                startTime = now - 28.hours,
                endTime = now - 27.hours,
                durationInSeconds = 60 * 60,
                description = "Implement common logger"
            )
        )

        return listOf(
            DateEntry(localDate = today, timeEntries = todayEntries),
            DateEntry(localDate = yesterday, timeEntries = yesterdayEntries)
        )
    }
}