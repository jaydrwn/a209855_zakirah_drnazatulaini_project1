package com.example.a209855_zakirah_drnazatulaini_project1.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a209855_zakirah_drnazatulaini_project1.HydrateViewModel

@Composable
fun LogScreen(viewModel: HydrateViewModel, padding: PaddingValues) {

    val state by viewModel.state.collectAsState()

    var label   by remember { mutableStateOf("") }
    var amount  by remember { mutableStateOf("") }
    var saved   by remember { mutableStateOf(false) }
    var goalInput  by remember { mutableStateOf(state.goal.toString()) }  // ← new
    var goalSaved  by remember { mutableStateOf(false) }                  // ← new

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState())                         // ← scroll in case content overflows
            .padding(16.dp)
    ) {
        Text("Log Water Entry", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        // ── EXISTING: Add water log entry ────────────────────────────────
        Card(
            shape     = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(6.dp),
            modifier  = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                //user type label
                Text("Entry Label (e.g. Morning, Lunch)")
                Spacer(modifier = Modifier.height(8.dp))
                TextField(
                    value         = label,
                    onValueChange = { label = it; saved = false },
                    label         = { Text("Label") },
                    modifier      = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                //user enter amount
                Text("Amount (ml)")
                Spacer(modifier = Modifier.height(8.dp))
                TextField(
                    value         = amount,
                    onValueChange = { amount = it; saved = false },
                    label         = { Text("Enter ml") },
                    modifier      = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                // save label & amount into ViewModel
                Button(
                    onClick = {
                        val ml = amount.toIntOrNull()
                        if (ml != null && label.isNotBlank()) {
                            viewModel.addLog(label.trim(), ml)
                            label  = ""
                            amount = ""
                            saved  = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Save Log")
                }

                if (saved) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("✅ Entry saved! View it in Summary.", color = MaterialTheme.colorScheme.primary)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ── NEW: Change Daily Goal ───────────────────────────────────────
        Card(
            shape     = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(6.dp),
            modifier  = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text("Change Daily Goal", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                //display current daily goal
                Text("Current goal: ${state.goal} ml", fontSize = 13.sp, color = MaterialTheme.colorScheme.secondary)

                Spacer(modifier = Modifier.height(8.dp))

                //user enter new daily goal
                TextField(
                    value         = goalInput,
                    onValueChange = { goalInput = it; goalSaved = false },
                    label         = { Text("New goal (ml)") },
                    modifier      = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                //update daily goal in viewmodel
                Button(
                    onClick = {
                        val newGoal = goalInput.toIntOrNull()
                        if (newGoal != null && newGoal > 0) {
                            viewModel.updateGoal(newGoal)
                            goalSaved = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Update Goal")
                }

                if (goalSaved) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("✅ Goal updated to ${state.goal} ml!", color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}