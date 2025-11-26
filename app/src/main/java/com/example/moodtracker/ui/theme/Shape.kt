package com.example.moodtracker.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Shapes = Shapes(
    small = RoundedCornerShape(4.dp),   // Small components (Buttons, Chips)
    medium = RoundedCornerShape(8.dp),  // Medium components (Cards)
    large = RoundedCornerShape(16.dp)   // Large components (Dialogs, Containers)
)
