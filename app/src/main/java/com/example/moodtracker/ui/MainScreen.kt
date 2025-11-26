package com.example.moodtracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moodtracker.data.Mood
import com.example.moodtracker.data.defaultMoods
import com.example.moodtracker.ui.components.EmptyState
import com.example.moodtracker.ui.components.MoodHistoryItem
import com.example.moodtracker.ui.components.MoodSelector
import com.example.moodtracker.viewmodel.MoodViewModel
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    viewModel: MoodViewModel,
    onNavigateToDetail: (Long) -> Unit,
    onNavigateToWeeklyReport: () -> Unit
) {
    val moods by viewModel.moods.collectAsState(initial = emptyList())
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    var selectedMood by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Mood Tracker 📝") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text(
                text = "How are you feeling?",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            MoodSelector(
                moods = defaultMoods,
                selectedMood = selectedMood,
                onMoodSelected = { mood ->
                    selectedMood = mood
                    viewModel.addMood(mood, "") // Corrected function call
                    coroutineScope.launch {
                        // Scroll to top when new mood is added
                        listState.animateScrollToItem(0)
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "History",
                    style = MaterialTheme.typography.titleLarge
                )
                Button(onClick = onNavigateToWeeklyReport) {
                    Text("Weekly Report")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (moods.isEmpty()) {
                EmptyState()
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = moods,
                        key = { it.id }
                    ) { mood ->
                        MoodHistoryItem(
                            mood = mood.mood,
                            timestamp = mood.timestamp,
                            notes = mood.notes, // Correctly passing notes
                            onDelete = {
                                viewModel.deleteMoodById(mood.id) // Corrected delete call
                            },
                            onClick = {
                                onNavigateToDetail(mood.id)
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
