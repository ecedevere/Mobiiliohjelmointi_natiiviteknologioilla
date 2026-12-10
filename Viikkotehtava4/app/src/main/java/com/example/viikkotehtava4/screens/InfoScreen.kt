package com.example.viikkotehtava4.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text

@Composable
fun InfoScreen(navController: NavController, modifier: Modifier = Modifier) {
    Text (
        modifier = modifier,
        text = "Info Screen"
    )
}