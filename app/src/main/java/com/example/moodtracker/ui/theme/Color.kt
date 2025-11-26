package com.example.moodtracker.ui.theme

import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

// Function to get a color based on the mood
fun getMoodColor(mood: String): Color {
    return when {
        mood.contains("Happy") -> Color(0xFF4CAF50) // Green
        mood.contains("Sad") -> Color(0xFF2196F3) // Blue
        mood.contains("Angry") -> Color(0xFFF44336) // Red
        mood.contains("Tired") -> Color(0xFF607D8B) // Blue Grey
        mood.contains("Excited") -> Color(0xFFFFEB3B) // Yellow
        mood.contains("Calm") -> Color(0xFF00BCD4) // Cyan
        mood.contains("Anxious") -> Color(0xFF9C27B0) // Purple
        else -> Color.Gray
    }
}
