package com.example.moodtracker.data

import android.content.Context

interface AppContainer {
    val moodRepository: MoodRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val moodRepository: MoodRepository by lazy {
        OfflineMoodRepository(AppDatabase.getDatabase(context).moodDao())
    }
}
