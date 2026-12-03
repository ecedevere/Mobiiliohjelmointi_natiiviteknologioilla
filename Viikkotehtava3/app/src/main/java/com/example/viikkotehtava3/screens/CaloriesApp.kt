package com.example.viikkotehtava3.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.viikkotehtava3.components.GenderChoice
import com.example.viikkotehtava3.components.Heading
import com.example.viikkotehtava3.components.IntensityList
import com.example.viikkotehtava3.components.NumericField


@Composable
fun CaloriesApp (modifier: Modifier = Modifier) {
    val formModifier: Modifier = Modifier.fillMaxWidth()

    var weight by remember { mutableStateOf("") }
    var female by remember {mutableStateOf(true)}

    var intensity by remember { mutableStateOf(1.3f) }

    Column(
        modifier= modifier.padding(8.dp)
    ) {
        Heading(formModifier,"Calories")
        NumericField("Enter weight", weight) {
            weight = it
        }
        GenderChoice(female) {
            female = it
        }
        IntensityList( ) {
            intensity = it
        }
        Button(
            onClick = {}
        ) {Text("Calculate".uppercase()) }
    }

}