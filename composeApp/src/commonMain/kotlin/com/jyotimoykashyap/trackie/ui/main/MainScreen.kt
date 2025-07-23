package com.jyotimoykashyap.trackie.ui.main

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.twotone.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.jyotimoykashyap.trackie.ui.LogbookScreen
import com.jyotimoykashyap.trackie.ui.TimerScreen
import com.jyotimoykashyap.trackie.ui.models.appDestinations
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun MainScreen(viewModel: TimerViewModel) {
    var selectedTab by rememberSaveable { mutableStateOf(0) }

    MaterialTheme {
        NavigationRail(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.inverseOnSurface)
                .offset(x = (-1).dp),
        ) {
            Column(
                modifier = Modifier.fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(12.dp, alignment = Alignment.CenterVertically),
            ) {
                appDestinations.forEachIndexed { index, destination ->
                    NavigationRailItem(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        icon = {
                            Icon(
                                imageVector = if (selectedTab == index) destination.selectedIcon else destination.unselectedIcon,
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

        Surface(modifier = Modifier.fillMaxSize()
            .padding(start = 80.dp)
        ) {
            Scaffold { contentPadding ->
                Column (modifier = Modifier.padding(contentPadding)) {
                    // Content area that switches based on the selected tab
                    when (selectedTab) {
                        0 -> TimerScreen(viewModel) // We'll extract the timer UI into this
                        1 -> LogbookScreen(viewModel.logEntries.value, onClearPreviousDaysLogs = { })
                    }
                }
            }
        }
    }
}


@Composable
@Preview
fun AppPreview() {
    MainScreen(TimerViewModel())
}