package com.example.moodtracker.data

import kotlinx.coroutines.flow.Flow

class OfflineMoodRepository(private val moodDao: MoodDao) : MoodRepository {
    override val moods: Flow<List<Mood>> = moodDao.getAllMoods()

    override fun getMoodById(id: Long): Flow<Mood?> = moodDao.getMoodById(id)

    override fun getMoodsSince(startDate: Long): Flow<List<Mood>> {
        return moodDao.getMoodsSince(startDate)
    }

    override suspend fun addMood(mood: Mood) {
        moodDao.insert(mood)
    }

    override suspend fun updateMood(mood: Mood) {
        moodDao.update(mood)
    }

    override suspend fun deleteMood(mood: Mood) {
        moodDao.delete(mood)
    }

    override suspend fun deleteMoodById(id: Long) {
        moodDao.deleteById(id)
    }
}
