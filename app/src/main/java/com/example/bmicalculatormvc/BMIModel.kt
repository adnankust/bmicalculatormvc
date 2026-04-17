package com.example.bmicalculatormvc

class BMIModel {

    fun calculateBMI (weight: Float, height: Float): Float {
        return weight/(height * height)
    }

    fun getCategory(bmi: Float): String {
        return when {
            bmi < 18.5 -> "Underweight"
            bmi < 24.9 -> "Normal"
            bmi < 29.9 -> "Overweight"
            else -> "Obese"
        }
    }
}