package com.example.moodtracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.moodtracker.data.MoodEntry
import com.example.moodtracker.ui.theme.MoodTrackerTheme
import java.util.Calendar

@Composable
fun WeeklyMoodChart(moods: List<MoodEntry>) {
    val moodsByDay = moods.groupBy { entry ->
        val calendar = Calendar.getInstance().apply { timeInMillis = entry.date }
        calendar.get(Calendar.DAY_OF_WEEK)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("This Week's Moods", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp), // Define max graph height
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.Bottom // Align bars to the bottom
            ) {
                val daysOfWeek = listOf("S", "M", "T", "W", "T", "F", "S")
                val today = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)

                daysOfWeek.forEachIndexed { index, day ->
                    val dayOfWeek = (index + 1)
                    val isToday = (dayOfWeek == today)

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom,
                    ) {
                        val dayMoods = moodsByDay[dayOfWeek]

                        // --- Bar Section ---
                        if (!dayMoods.isNullOrEmpty()) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                // Reverse to stack from bottom to top
                                dayMoods.reversed().forEach { mood ->
                                    Box(
                                        modifier = Modifier
                                            .width(28.dp)
                                            .height(20.dp)
                                            .background(MoodTrackerTheme.moodColors.getColor(mood.mood))
                                            .border(1.dp, MaterialTheme.colorScheme.surfaceVariant)
                                    )
                                }
                            }
                        } else {
                            // Placeholder for days with no moods
                             Box(
                                modifier = Modifier
                                    .width(28.dp)
                                    .height(20.dp)
                                    .background(Color.LightGray.copy(alpha = 0.3f))
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        // --- Day Label Section ---
                        Text(
                            text = day,
                            color = if (isToday) MaterialTheme.colorScheme.primary else Color.Unspecified
                        )
                    }
                }
            }
        }
    }
}
