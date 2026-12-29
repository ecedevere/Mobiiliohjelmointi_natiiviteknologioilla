package com.example.kevwatch.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun InfoScreen(navController: NavController, modifier: Modifier = Modifier) {

    Column (
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
        // DELETE, when TopAppBar added
        Text(
            modifier = modifier,
            text = "Info Screen"
        )
        Text(
            text = "KEV Watch"
        )
        Text(
            text = "version 1.0"
        )
        Text(
            text = "What is KEV?"
        )
        Text(
            text = "Known Exploited Vulnerabilites that hackers are already using."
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