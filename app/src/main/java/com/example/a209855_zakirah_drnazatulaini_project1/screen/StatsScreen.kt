package com.example.a209855_zakirah_drnazatulaini_project1.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a209855_zakirah_drnazatulaini_project1.HydrateViewModel

@Composable
fun StatsScreen(viewModel: HydrateViewModel, padding: PaddingValues) {

    val state by viewModel.state.collectAsState()
    val progress = (state.totalWater.toFloat() / state.goal) * 100

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {

        Text("Statistics", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text("Total Intake Today: ${state.totalWater} ml")
                Text("Daily Goal: ${state.goal} ml")

                Spacer(modifier = Modifier.height(8.dp))

                Text("Progress: ${progress.toInt()}%")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Hydration Status")

                Spacer(modifier = Modifier.height(8.dp))

                val message = when {
                    progress >= 100 -> "Excellent! 🎉"
                    progress >= 70 -> "Almost there 💪"
                    progress >= 40 -> "Keep drinking 💧"
                    else -> "You need more water ⚠️"
                }

                Text(message)
            }
        }
    }
}