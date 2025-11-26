package com.example.moodtracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "moods")
data class Mood(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val mood: String,
    val notes: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)
