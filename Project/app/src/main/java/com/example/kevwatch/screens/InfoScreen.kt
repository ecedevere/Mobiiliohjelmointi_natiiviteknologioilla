package com.example.kevwatch.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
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
            modifier = modifier.fillMaxSize().padding(innerPadding).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "KEV Watch",
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Text(
                text = "version 1.0",
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Text(
                text = "What is KEV?",
                modifier = Modifier.padding(top = 50.dp).align(Alignment.CenterHorizontally)
            )
            Text(
                modifier = Modifier.fillMaxWidth().padding(bottom = 50.dp),
                textAlign = TextAlign.Center,
                text = "Known Exploited Vulnerabilities that hackers are already using."
            )
            Row {
                Text(
                    text = "Data source: CISA KEV catalog"
                )
            }
            Text(
                modifier = Modifier.padding(top = 50.dp),
                text = "This is a student project."
            )
            Text(
                text = "Not affiliated with CISA."
            )
        }
    }
}
