package com.example.a209855_zakirah_drnazatulaini_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.a209855_zakirah_drnazatulaini_project1.screen.AppEntry
import com.example.a209855_zakirah_drnazatulaini_project1.ui.theme.A209855_zakirah_drnazatulaini_project1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            A209855_zakirah_drnazatulaini_project1Theme {
                AppEntry()
            }
        }
    }
}