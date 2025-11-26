package com.example.moodtracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moodtracker.data.Mood
import com.example.moodtracker.data.MoodEntry
import com.example.moodtracker.data.MoodRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MoodViewModel(private val repository: MoodRepository) : ViewModel() {

    val moods: StateFlow<List<MoodEntry>> = repository.moods
        .map { moodList ->
            moodList.map { moodEntity ->
                MoodEntry(
                    id = moodEntity.id,
                    mood = moodEntity.mood,
                    timestamp = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(moodEntity.timestamp)),
                    date = moodEntity.timestamp,
                    notes = moodEntity.notes
                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _mood = MutableStateFlow<Mood?>(null)
    val mood: StateFlow<Mood?> = _mood.asStateFlow()

    private var loadMoodJob: Job? = null

    fun getMoodsSince(startDate: Long): Flow<List<MoodEntry>> {
        return repository.getMoodsSince(startDate)
            .map { moodList ->
                moodList.map { moodEntity ->
                    MoodEntry(
                        id = moodEntity.id,
                        mood = moodEntity.mood,
                        timestamp = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(moodEntity.timestamp)),
                        date = moodEntity.timestamp,
                        notes = moodEntity.notes
                    )
                }
            }
    }

    fun loadMood(id: Long) {
        loadMoodJob?.cancel()

        if (id == -1L || id == 0L) {
            _mood.value = null
            return
        }

        loadMoodJob = viewModelScope.launch {
            repository.getMoodById(id).collect { moodFromRepo ->
                _mood.value = moodFromRepo
            }
        }
    }

    fun clearMood() {
        _mood.value = null
    }

    fun addMood(mood: String, notes: String) {
        viewModelScope.launch {
            val newMood = Mood(mood = mood, notes = notes, timestamp = System.currentTimeMillis())
            repository.addMood(newMood)
        }
    }

    fun updateMood(mood: Mood) {
        viewModelScope.launch {
            repository.updateMood(mood)
        }
    }

    fun deleteMoodById(id: Long) {
        viewModelScope.launch {
            repository.deleteMoodById(id)
        }
    }
}
