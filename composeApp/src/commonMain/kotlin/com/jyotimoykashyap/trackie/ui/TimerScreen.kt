package com.jyotimoykashyap.trackie.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jyotimoykashyap.trackie.ui.main.TimerViewModel

// Extract the original UI into its own Composable for cleanliness
@Composable
fun TimerScreen(viewModel: TimerViewModel) {
    val isRunning by viewModel.isRunning
    val elapsedTime by viewModel.elapsedTimeFormatted
    val description by viewModel.description

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Time display
        Text(
            text = elapsedTime,
            fontSize = 60.sp,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(32.dp))

        // Description Text Field
        OutlinedTextField(
            value = description,
            onValueChange = { viewModel.description.value = it },
            label = { Text("What are you working on?") },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isRunning
        )

        Spacer(Modifier.height(32.dp))

        IconButton(
            onClick = { viewModel.toggleTimer() },
            modifier = Modifier
                .wrapContentSize()
                .border(1.dp, Color.Gray, CircleShape)
                .size(100.dp),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ),
            enabled = description.isNotBlank() || isRunning
        ) {
            Icon(
                imageVector = if (isRunning) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                contentDescription = "Icon Button",
                modifier = Modifier
            )
        }
    }
}