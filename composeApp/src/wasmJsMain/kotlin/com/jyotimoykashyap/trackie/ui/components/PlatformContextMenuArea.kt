package com.jyotimoykashyap.trackie.ui.components

import androidx.compose.runtime.Composable
import com.jyotimoykashyap.trackie.ui.models.CommonContextMenuItem
import androidx.compose.ui.Modifier

@Composable
actual fun PlatformContextMenuArea(

    items: () -> List<CommonContextMenuItem>,
    content: @Composable () -> Unit
) {
    // On web, we just show the content without a context menu.
    content()
}