package com.example.a209855_zakirah_drnazatulaini_project1

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
@Composable
fun HydrateHomeUI(viewModel: HydrateViewModel, padding: PaddingValues, onLogout: () -> Unit) {
    val state by viewModel.state.collectAsState()

    var waterInput by remember { mutableStateOf("") }

    val totalWater = state.totalWater
    val goal = state.goal

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ){

        // HEADER — with logout button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("HydrateMe 💧", style = MaterialTheme.typography.titleLarge)
                Text("Stay hydrated!", fontSize = 14.sp)
            }
            TextButton(onClick = { onLogout() }) {
                Text("Logout", color = MaterialTheme.colorScheme.error)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // INPUT CARD
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text("Add Water Intake")

                Spacer(modifier = Modifier.height(8.dp))

                TextField(
                    value = waterInput,
                    onValueChange = { waterInput = it },
                    label = { Text("Enter ml") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))
                //add water
                Button(
                    onClick = {
                        val added = waterInput.toIntOrNull()
                        if (added != null) {
                            viewModel.addWater(added)
                            waterInput = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add Water")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // INTAKE CARD (progress bar)
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Today's Intake", fontSize = 18.sp)
                    Icon(Icons.Default.WaterDrop, contentDescription = null)
                }

                Spacer(modifier = Modifier.height(10.dp))

                //display addwater
                Text("$totalWater ml / $goal ml", fontSize = 22.sp)

                Spacer(modifier = Modifier.height(10.dp))

                // Progress Bar
                val progress by animateFloatAsState(
                    targetValue = (totalWater.toFloat() / goal).coerceAtMost(1f),
                    label = "progress"
                )

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // QUICK ADD
        Text("Quick Add")

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            QuickAddButton("250 ml") { viewModel.addWater(250) }
            QuickAddButton("500 ml") { viewModel.addWater(500) }
            QuickAddButton("750 ml") { viewModel.addWater(750) }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // TIPS
        Text("Hydration Tips")

        Spacer(modifier = Modifier.height(8.dp))

        ExpandableTip("Drink water after waking up")
        ExpandableTip("Carry a water bottle")
        ExpandableTip("Drink every 2 hours")
    }
}

@Composable
fun QuickAddButton(text: String, onClick: () -> Unit) {

    var pressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.9f else 1f,
        label = "scale"
    )

    LaunchedEffect(pressed) {
        if (pressed) {
            delay(100)
            pressed = false
        }
    }

    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .size(90.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E88E5)),
        onClick = {
            pressed = true
            onClick()
        }
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Text(text, color = Color.White)
        }
    }
}

@Composable
fun ExpandableTip(text: String) {

    var expanded by remember { mutableStateOf(false) }

    Card(
        onClick = { expanded = !expanded },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(
            modifier = Modifier
                .padding(12.dp)
                .animateContentSize()
        ) {
            Text(text)

            if (expanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("💡 This tip helps improve your hydration habits!")
            }
        }
    }
}
