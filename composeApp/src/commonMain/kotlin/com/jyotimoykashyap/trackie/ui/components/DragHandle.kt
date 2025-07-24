package com.jyotimoykashyap.trackie.ui.components

import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable

@Composable
fun PaneDragHandle() {
    VerticalDivider(color = DividerDefaults.color.copy(alpha = 0.5f))
}