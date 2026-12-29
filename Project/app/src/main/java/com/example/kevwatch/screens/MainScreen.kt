package com.example.kevwatch.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.kevwatch.components.MainTopAppBar

@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        topBar = {
            MainTopAppBar("KEV Watch", navController)
        },
    ) {
        innerPadding ->
        Text(
            modifier = Modifier.padding(innerPadding),
            text = "Main Screen"
        )
    }
}