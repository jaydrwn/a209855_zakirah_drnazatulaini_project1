package com.example.a209855_zakirah_drnazatulaini_project1

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ShowChart
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a209855_zakirah_drnazatulaini_project1.screen.StatsScreen
import com.example.a209855_zakirah_drnazatulaini_project1.screen.LogScreen
import com.example.a209855_zakirah_drnazatulaini_project1.screen.SummaryScreen
import com.example.a209855_zakirah_drnazatulaini_project1.screen.ProfileScreen

// ── Route constants ──────────────────────────────────────────────────────────
object Routes {
    const val HOME    = "home"
    const val STATS   = "stats"
    const val LOG     = "log"
    const val SUMMARY = "summary"
    const val PROFILE = "profile"
}

data class BottomNavItem(val route: String, val label: String, val icon: ImageVector)

@Composable
fun MainScreen(viewModel: HydrateViewModel = viewModel(), onLogout: () -> Unit = {}) {

    val navController = rememberNavController()

    val navItems = listOf(
        BottomNavItem(Routes.HOME,    "Home",    Icons.Default.Home),
        BottomNavItem(Routes.STATS,   "Stats",   Icons.AutoMirrored.Filled.ShowChart),
        BottomNavItem(Routes.LOG,     "Log",     Icons.Default.Edit),
        BottomNavItem(Routes.SUMMARY, "Summary", Icons.Default.List),
        BottomNavItem(Routes.PROFILE, "Profile", Icons.Default.Person)
    )

    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                navItems.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item.route,
                        onClick  = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState    = true
                            }
                        },
                        icon  = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController    = navController,
            startDestination = Routes.HOME,
        ) {
            composable(Routes.HOME)    { HydrateHomeUI(viewModel, padding, onLogout) }
            composable(Routes.STATS)   { StatsScreen(viewModel, padding) }
            composable(Routes.LOG)     { LogScreen(viewModel, padding) }
            composable(Routes.SUMMARY) { SummaryScreen(viewModel, padding) }
            composable(Routes.PROFILE) { ProfileScreen(viewModel, padding) }
        }
    }
}