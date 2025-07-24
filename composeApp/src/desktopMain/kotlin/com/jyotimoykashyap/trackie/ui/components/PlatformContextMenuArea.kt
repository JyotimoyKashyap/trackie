package com.jyotimoykashyap.trackie.ui.components


import androidx.compose.foundation.ContextMenuArea
import androidx.compose.foundation.ContextMenuItem
import androidx.compose.foundation.ContextMenuState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.jyotimoykashyap.trackie.ui.models.CommonContextMenuItem

@Composable
actual fun PlatformContextMenuArea(
    items: () -> List<CommonContextMenuItem>,
    content: @Composable () -> Unit
) {
    val state = remember { ContextMenuState() }
    ContextMenuArea(
        state = state,
        content = content,
        items = {
            items().map { (label, onClick) ->
                ContextMenuItem(label, onClick)
            }
        },
    )

}