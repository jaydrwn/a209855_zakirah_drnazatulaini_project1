package com.example.a209855_zakirah_drnazatulaini_project1

import androidx.lifecycle.ViewModel
import com.example.a209855_zakirah_drnazatulaini_project1.data.HydrationData
import com.example.a209855_zakirah_drnazatulaini_project1.data.WaterLog
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class HydrateViewModel : ViewModel() {

    private val _state = MutableStateFlow(HydrationData(totalWater = 1200))
    val state: StateFlow<HydrationData> = _state

    // Adds water amount to current total intake
    fun addWater(amount: Int) {
        _state.update { current ->
            current.copy(totalWater = current.totalWater + amount)
        }
    }

    fun updateName(name: String) {
        _state.update { current ->
            current.copy(username = name)
        }
    }

    fun addLog(label: String, amount: Int) {
        _state.update { current ->
            current.copy(
                totalWater = current.totalWater + amount,
                waterLogs = current.waterLogs + WaterLog(label, amount)
            )
        }
    }

    fun updateGoal(newGoal: Int) {
        _state.update { current ->
            current.copy(goal = newGoal)
        }
    }

    fun updateEmail(email: String) {
        _state.update { current ->
            current.copy(email = email)
        }
    }

    fun updatePassword(password: String) {
        _state.update { current ->
            current.copy(password = password)
        }
    }
}