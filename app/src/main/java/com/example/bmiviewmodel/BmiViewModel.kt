package com.example.bmiviewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    var height = mutableStateOf("")
        private set

    var weight = mutableStateOf("")
        private set

    fun onHeightChange(value: String) {
        height.value = value
    }

    fun onWeightChange(value: String) {
        weight.value = value
    }

    val bmi: String
        get() {
            val h = height.value.toFloatOrNull()
            val w = weight.value.toFloatOrNull()

            return if (h != null && w != null && h > 0f) {
                val result = w / (h * h)
                String.format("%.1f", result)
            } else {
                ""
            }
        }
}
