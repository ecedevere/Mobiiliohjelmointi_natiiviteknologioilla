package com.example.viikkotehtava3.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.viikkotehtava3.R
import com.example.viikkotehtava3.components.Calculation
import com.example.viikkotehtava3.components.GenderChoice
import com.example.viikkotehtava3.components.Heading
import com.example.viikkotehtava3.components.IntensityList
import com.example.viikkotehtava3.components.NumericField


@Composable
fun CaloriesApp (modifier: Modifier = Modifier) {
    var weight by remember { mutableStateOf("") }
    var female by remember {mutableStateOf(true)}
    var intensity by remember { mutableStateOf(1.3f) }
    var result by remember {mutableIntStateOf(0)}

    Column(
        modifier= modifier.padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Heading(stringResource(R.string.calories))
        NumericField(stringResource(R.string.enter_weight), weight) {
            weight = it
        }
        GenderChoice(female) {
            female = it
        }
        IntensityList( ) {
            intensity = it
        }
        Text(
            text = result.toString(),
            color = MaterialTheme.colorScheme.secondary,
            fontWeight = FontWeight.Bold
        )
        Calculation(
            female = female,
            weight = weight,
            intensity = intensity,
            setResult = {result = it}
        )
    }

}