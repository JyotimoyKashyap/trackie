package com.jyotimoykashyap.trackie.util

import kotlin.time.Duration.Companion.seconds

fun formatTime(seconds: Long): String {
    val duration = seconds.seconds
    return duration.toComponents { hours, minutes, secs, _ ->
        val formattedHours = hours.toString().padStart(2, '0')
        val formattedMinutes = minutes.toString().padStart(2, '0')
        val formattedSeconds = secs.toString().padStart(2, '0')
        "$formattedHours:$formattedMinutes:$formattedSeconds"
    }
}