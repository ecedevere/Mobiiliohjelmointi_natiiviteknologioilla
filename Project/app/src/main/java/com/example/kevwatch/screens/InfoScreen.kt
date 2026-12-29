package com.example.kevwatch.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.kevwatch.components.ScreenTopBar

@Composable
fun InfoScreen(navController: NavController, modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            ScreenTopBar("Info", navController)
        },
    ) { innerPadding ->
        Column(
            modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                modifier = Modifier.padding(innerPadding),
                text = "KEV Watch"
            )
            Text(
                text = "version 1.0"
            )
            Text(
                text = "What is KEV?"
            )
            Text(
                text = "Known Exploited Vulnerabilities that hackers are already using."
            )
            Row {
                Text(
                    text = "Data source: "
                )
                Text(
                    text = "CISA KEV catalog"
                )
            }
            Text(
                text = "This is a student project."
            )
            Text(
                text = "Not affiliated with CISA."
            )
        }
    }
}