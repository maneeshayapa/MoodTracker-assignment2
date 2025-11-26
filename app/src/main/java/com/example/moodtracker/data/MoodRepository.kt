package com.example.moodtracker.data

import kotlinx.coroutines.flow.Flow

interface MoodRepository {
    val moods: Flow<List<Mood>>

    fun getMoodById(id: Long): Flow<Mood?>

    fun getMoodsSince(startDate: Long): Flow<List<Mood>>

    suspend fun addMood(mood: Mood)

    suspend fun updateMood(mood: Mood)

    suspend fun deleteMood(mood: Mood)

    suspend fun deleteMoodById(id: Long)
}
