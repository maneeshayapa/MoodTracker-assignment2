package com.example.moodtracker.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MoodDao {
    @Query("SELECT * FROM moods ORDER BY timestamp DESC")
    fun getAllMoods(): Flow<List<Mood>>

    @Query("SELECT * FROM moods WHERE id = :id")
    fun getMoodById(id: Long): Flow<Mood?>

    @Query("SELECT * FROM moods WHERE timestamp >= :startDate ORDER BY timestamp DESC")
    fun getMoodsSince(startDate: Long): Flow<List<Mood>>

    @Insert
    suspend fun insert(mood: Mood)

    @Update
    suspend fun update(mood: Mood)

    @Delete
    suspend fun delete(mood: Mood)

    @Query("DELETE FROM moods WHERE id = :id")
    suspend fun deleteById(id: Long)
}
