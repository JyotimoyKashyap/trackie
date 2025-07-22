package com.jyotimoykashyap.trackie.ui.models

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.twotone.Book
import androidx.compose.material.icons.twotone.Timer
import androidx.compose.ui.graphics.vector.ImageVector

data class NavigationDest(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val description: String,
)

val appDestinations = listOf(
    NavigationDest(
        label = "Timer",
        selectedIcon = Icons.TwoTone.Timer,
        unselectedIcon = Icons.Outlined.Timer,
        description = "Work Log"
    ),
    NavigationDest(
        label = "Logbook",
        selectedIcon = Icons.TwoTone.Book,
        unselectedIcon = Icons.Outlined.Book,
        description = "Logbook"
    )
)