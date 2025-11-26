package com.example.moodtracker.data

data class MoodEntry(
    val id: Long,
    val mood: String,
    val timestamp: String, // Formatted for display
    val date: Long, // Raw timestamp for calculations
    val notes: String? // Optional notes for the mood
)
