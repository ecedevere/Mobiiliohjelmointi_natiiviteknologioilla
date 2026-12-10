package com.example.viikkotehtava4.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.viikkotehtava4.screens.HomeScreen
import com.example.viikkotehtava4.screens.InfoScreen
import com.example.viikkotehtava4.screens.SettingsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost (
        navController = navController,
        startDestination = "home"
    ) {
        composable (route = "home") {
            HomeScreen(navController)
        }
        composable (route = "info") {
            InfoScreen(navController)
        }
        composable (route = "settings") {
            SettingsScreen(navController)
        }
    }
}

