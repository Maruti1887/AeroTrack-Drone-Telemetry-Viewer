package com.example.dronetelemetryviewer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun StatusChip(
    status: String
) {

    val color = when (status) {
        "Connected" -> Color(0xFF4CAF50)
        "Disconnected" -> Color.Red
        "Reconnecting..." -> Color(0xFFFF9800)
        else -> Color.Gray
    }

    val emoji = when (status) {
        "Connected" -> "🟢"
        "Disconnected" -> "🔴"
        "Reconnecting..." -> "🟠"
        else -> "⚪"
    }

    Text(
        text = "$emoji $status",
        modifier = Modifier
            .background(
                color.copy(alpha = 0.15f),
                RoundedCornerShape(50)
            )
            .padding(horizontal = 16.dp, vertical = 8.dp),
        color = color,
        style = MaterialTheme.typography.bodyMedium
    )
}