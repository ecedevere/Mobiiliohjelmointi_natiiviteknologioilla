package com.example.kevwatch.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun WelcomeScreen(navController: NavController, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            modifier = modifier,
            text = "KEV watch"
        )
        Text(
            text = "Vulnerabilities that hackers are using."
        )
        Row {
            Text(
                text = "Know them."
            )
            Text(
                text = "Patch them."
            )
        }
        Button(
            onClick = {
                navController.navigate("main")
            }
        ) {
            Text(
                "Get Started"
            )
        }
    }

}