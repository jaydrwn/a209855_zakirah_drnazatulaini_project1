package com.example.a209855_zakirah_drnazatulaini_project1.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a209855_zakirah_drnazatulaini_project1.HydrateViewModel

/**
 * Screen 5 – Displays all logged water entries from ViewModel.
 * Data is shared via the same HydrateViewModel instance.
 */
@Composable
fun SummaryScreen(viewModel: HydrateViewModel, padding: PaddingValues) {

    //get latest hydration data from ViewModel
    val state by viewModel.state.collectAsState()
    val logs  = state.waterLogs

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(16.dp)
    ) {
        Text("Summary", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(8.dp))

        Text("Total logged: ${state.totalWater} ml / ${state.goal} ml", fontSize = 14.sp)

        Spacer(modifier = Modifier.height(16.dp))

        if (logs.isEmpty()) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("No entries yet. Go to Log to add one! 💧")
                }
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(logs) { log ->
                    Card(
                        shape    = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier             = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(log.label, fontSize = 16.sp)
                            Text("${log.amount} ml", fontSize = 16.sp)
                        }
                    }
                }
            }
        }
    }
}