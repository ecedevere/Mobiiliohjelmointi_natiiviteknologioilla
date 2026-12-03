package com.example.viikkotehtava3.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.viikkotehtava3.R

@Composable
fun Calculation (female: Boolean, weight: String, intensity: Float, setResult: (Int) -> Unit) {
    val weightInt = weight.toIntOrNull() ?:0
    Button(
        modifier = Modifier.fillMaxWidth(),
        onClick = {
            if (female) {
                setResult(((795 + 7.18 * weightInt) * intensity).toInt())
            } else {
                setResult(((879 + 10.2 * weightInt) * intensity).toInt())
            }
        },
    ) {
        Text(stringResource(R.string.calculate).uppercase())
    }
}
