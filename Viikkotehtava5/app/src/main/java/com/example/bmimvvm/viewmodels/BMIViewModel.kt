package com.example.bmimvvm.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BMIViewModel : ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")

    private val height: Float
        get() {
            return heightInput.toFloatOrNull() ?: 0f
        }

    private val weight: Float
        get() {
            return weightInput.toFloatOrNull() ?: 0f
        }

    val result: Float
        get() {
            if (weight > 0 && height > 0) {
                return weight/(height*height)
            }
            else return 0f
        }
}
