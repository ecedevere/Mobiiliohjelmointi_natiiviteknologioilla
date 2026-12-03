package com.example.viikkotehtava3.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import com.example.viikkotehtava3.R

@Composable
fun GenderChoice(female: Boolean, setFemale: (Boolean) -> Unit){
    Column {
        Row (
            verticalAlignment = Alignment.CenterVertically
        ){
            RadioButton(
                selected = female,
                onClick = {
                    setFemale(true)
                }
            )
            Text(stringResource(R.string.female))
        }
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = !female,
                onClick = {
                    setFemale(false)
                }
            )
            Text(stringResource(R.string.male))
        }
    }
}