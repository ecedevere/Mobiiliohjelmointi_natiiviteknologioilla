package com.example.viikkotehtava3.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun Calculation (female: Boolean, weight: String, intensity: Float, setResult: (Int) -> Unit) {
    var weightInt = weight.toIntOrNull() ?:0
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
        Text("Calculate".uppercase())
    }
}
