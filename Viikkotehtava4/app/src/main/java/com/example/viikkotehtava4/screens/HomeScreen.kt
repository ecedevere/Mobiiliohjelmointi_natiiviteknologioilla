package com.example.viikkotehtava4.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.viikkotehtava4.components.MainTopAppBar

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            MainTopAppBar("My app", navController)
        },
    ) { innerPadding ->
        Text(
            text = "Home screen",
            modifier = Modifier.padding(innerPadding)
        )
    }
}