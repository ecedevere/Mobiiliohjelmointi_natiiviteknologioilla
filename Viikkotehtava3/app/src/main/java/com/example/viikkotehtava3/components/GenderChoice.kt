package com.example.viikkotehtava3.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment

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
            Text("Female")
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
            Text("Male")
        }
    }
}