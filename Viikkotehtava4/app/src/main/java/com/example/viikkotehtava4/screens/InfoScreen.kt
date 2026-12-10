package com.example.viikkotehtava4.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.viikkotehtava4.R
import com.example.viikkotehtava4.components.ScreenTopBar

@Composable
fun InfoScreen(navController: NavController) {
    Scaffold(
        topBar = {
            ScreenTopBar(stringResource(R.string.info_name), navController)
        },
    ) { innerPadding ->
        Text(
            text = stringResource(R.string.info_screen),
            modifier = Modifier.padding(innerPadding)
        )
    }
}
