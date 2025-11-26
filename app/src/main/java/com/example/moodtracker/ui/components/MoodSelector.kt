package com.example.moodtracker.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moodtracker.ui.theme.MoodTrackerTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodSelector(
    moods: List<String>,
    selectedMood: String?,
    onMoodSelected: (String) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(moods) { mood ->
            Card(
                onClick = { onMoodSelected(mood) },
                modifier = Modifier.padding(4.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = if (selectedMood == mood) 8.dp else 2.dp
                ),
                colors = CardDefaults.cardColors(containerColor = MoodTrackerTheme.moodColors.getColor(mood)),
            ) {
                Text(
                    text = mood,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
    }
}
