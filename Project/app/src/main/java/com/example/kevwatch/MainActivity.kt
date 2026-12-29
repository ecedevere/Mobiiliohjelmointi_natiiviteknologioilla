package com.example.kevwatch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kevwatch.screens.InfoScreen
import com.example.kevwatch.screens.MainScreen
import com.example.kevwatch.screens.VulnerabilityDetailScreen
import com.example.kevwatch.screens.WelcomeScreen
import com.example.kevwatch.ui.theme.KEVWatchTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KEVWatchTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Navigation(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}



@Composable
fun Navigation (modifier: Modifier = Modifier){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {
        composable (route = "welcome") {
            WelcomeScreen(navController = navController, modifier)
        }
        composable (route = "main") {
            MainScreen(navController = navController, modifier)
        }
        composable (route = "info") {
            InfoScreen(navController = navController, modifier)
        }
        composable (route = "details") {
            VulnerabilityDetailScreen(navController = navController, modifier)
        }
    }
}