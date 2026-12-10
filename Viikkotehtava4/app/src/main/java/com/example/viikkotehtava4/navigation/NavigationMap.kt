package com.example.viikkotehtava4.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.viikkotehtava4.R
import com.example.viikkotehtava4.screens.HomeScreen
import com.example.viikkotehtava4.screens.InfoScreen
import com.example.viikkotehtava4.screens.SettingsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val homeRoute = stringResource(R.string.home_nav)
    val infoRoute = stringResource(R.string.info_nav)
    val settingsRoute = stringResource(R.string.settings_nav)

    NavHost (
        navController = navController,
        startDestination = homeRoute
    ) {
        composable (route = homeRoute) {
            HomeScreen(navController)
        }
        composable (route = infoRoute) {
            InfoScreen(navController)
        }
        composable (route = settingsRoute) {
            SettingsScreen(navController)
        }
    }
}
