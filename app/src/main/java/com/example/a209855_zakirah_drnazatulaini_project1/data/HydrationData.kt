package com.example.a209855_zakirah_drnazatulaini_project1.data

// Stores a single water intake entry
data class WaterLog(val label: String, val amount: Int)

data class HydrationData(
    val totalWater: Int = 0,
    val goal: Int = 2000,
    val username: String = "Guest",
    val email: String = "",
    val password: String = "1234",
    val waterLogs: List<WaterLog> = emptyList()   // ← added, existing fields unchanged
)