package com.example.viikkotehtava3.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.viikkotehtava3.components.Heading


@Composable
fun CaloriesApp (modifier: Modifier = Modifier) {
    val formModifier: Modifier = Modifier.fillMaxWidth()

    Column(
        modifier= modifier.padding(8.dp)
    ) {
        Heading(formModifier,"Calories")
    }

}