package com.example.kevwatch.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kevwatch.screens.InfoScreen
import com.example.kevwatch.screens.MainScreen
import com.example.kevwatch.screens.VulnerabilityDetailScreen
import com.example.kevwatch.screens.WelcomeScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val welcomeRoute = "welcome"
    val mainRoute = "main"
    val infoRoute = "info"
    val detailsRoute = "details"

    NavHost(
        navController = navController,
        startDestination = welcomeRoute
    ) {
        composable(route = welcomeRoute) {
            WelcomeScreen(navController)
        }
        composable(route = mainRoute) {
            MainScreen(navController)
        }
        composable(route = infoRoute) {
            InfoScreen(navController)
        }
        composable(route = detailsRoute) {
            VulnerabilityDetailScreen(navController)
        }
    }
}
