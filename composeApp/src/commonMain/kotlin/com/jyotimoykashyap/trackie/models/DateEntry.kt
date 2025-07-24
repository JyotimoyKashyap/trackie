package com.jyotimoykashyap.trackie.models

import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable

@Serializable
data class DateEntry(
    val localDate: LocalDate,
    val timeEntries: List<TimeEntry>,
    val day: String = localDate.dayOfWeek.toString(),
    val date: String = localDate.day.toString(),
    val month: String = localDate.month.toString(),
    val year: String = localDate.year.toString()
)
