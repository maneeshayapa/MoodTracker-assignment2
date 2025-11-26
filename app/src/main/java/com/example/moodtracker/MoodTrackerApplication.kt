package com.example.moodtracker

import android.app.Application
import com.example.moodtracker.data.AppContainer
import com.example.moodtracker.data.AppDataContainer

class MoodTrackerApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
