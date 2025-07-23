package com.jyotimoykashyap.trackie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp


@Composable
fun BadgeView(
    count: String,
    size: Dp = 50.dp,
    backgroundColor: Color = MaterialTheme.colorScheme.primary,
    shape: Shape = CircleShape,
    countColor: Color = MaterialTheme.colorScheme.onPrimary,
    countTextStyle: TextStyle = MaterialTheme.typography.bodyLarge,
) {
    Box(
        modifier = Modifier
            .size(size)
            .background(
                color = backgroundColor,
                shape = shape
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = count,
            style = countTextStyle,
            fontWeight = FontWeight.Bold,
            color = countColor
        )
    }
}