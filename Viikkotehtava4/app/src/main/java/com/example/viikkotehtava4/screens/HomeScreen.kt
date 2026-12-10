package com.example.viikkotehtava4.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.viikkotehtava4.R
import com.example.viikkotehtava4.components.MainTopAppBar

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            MainTopAppBar(stringResource(R.string.my_app), navController)
        },
    ) { innerPadding ->
        Text(
            text = stringResource(R.string.home_screen),
            modifier = Modifier.padding(innerPadding)
        )
    }
}