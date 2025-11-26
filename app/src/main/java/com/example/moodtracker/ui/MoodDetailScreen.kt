package com.example.moodtracker.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.moodtracker.data.defaultMoods
import com.example.moodtracker.ui.components.MoodSelector
import com.example.moodtracker.viewmodel.MoodViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodDetailScreen(
    moodId: Long,
    viewModel: MoodViewModel,
    navController: NavController
) {
    val mood by viewModel.mood.collectAsState()
    var selectedMood by remember { mutableStateOf<String?>(null) }
    var notes by remember { mutableStateOf("") }
    var hasInitialized by remember { mutableStateOf(false) }

    // This effect runs when the screen is created.
    // If we're editing an existing mood, it loads the data.
    LaunchedEffect(moodId) {
        if (moodId != -1L) {
            viewModel.loadMood(moodId)
        }
    }

    // This effect runs whenever the 'mood' from the ViewModel changes.
    // It initializes the local state (selectedMood, notes) ONCE.
    LaunchedEffect(mood) {
        if (mood != null && !hasInitialized) {
            selectedMood = mood!!.mood
            notes = mood!!.notes ?: ""
            hasInitialized = true
        }
    }

    // This effect runs when the user leaves the screen.
    // It's a crucial cleanup step to prevent showing stale data later.
    DisposableEffect(Unit) {
        onDispose {
            viewModel.clearMood()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (moodId == -1L) "Add Mood" else "Edit Mood") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            // Show a loading spinner only when editing and the mood hasn't loaded yet.
            if (moodId != -1L && mood == null) {
                CircularProgressIndicator()
            } else {
                // Show timestamp only when editing an existing mood
                if (moodId != -1L && mood != null) {
                    Text(
                        text = "Timestamp: ${SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(mood!!.timestamp))}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                MoodSelector(
                    moods = defaultMoods,
                    selectedMood = selectedMood,
                    onMoodSelected = { newMood -> selectedMood = newMood }
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        // This is the key part. It checks if we are adding or editing.
                        if (moodId == -1L) {
                            // --- THIS IS THE FIX ---
                            // It calls the correct addMood function with only mood and notes.
                            viewModel.addMood(
                                mood = selectedMood!!,
                                notes = notes
                            )
                        } else {
                            // Update existing mood
                            val updatedMood = mood!!.copy(
                                mood = selectedMood!!,
                                notes = notes
                            )
                            viewModel.updateMood(updatedMood)
                        }
                        navController.navigateUp()
                    },
                    // The button is only enabled if a mood has been selected.
                    enabled = selectedMood != null,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (moodId == -1L) "Add" else "Save")
                }
            }
        }
    }
}