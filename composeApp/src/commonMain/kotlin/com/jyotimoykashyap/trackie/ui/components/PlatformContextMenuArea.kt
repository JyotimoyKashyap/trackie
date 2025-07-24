package com.jyotimoykashyap.trackie.ui.components

import androidx.compose.runtime.Composable
import com.jyotimoykashyap.trackie.ui.models.CommonContextMenuItem

@Composable
expect fun PlatformContextMenuArea(
    items: () -> List<CommonContextMenuItem>,
    content: @Composable () -> Unit
)