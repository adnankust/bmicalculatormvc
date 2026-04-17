package com.example.bmicalculatormvc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var model: BMIModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        model = BMIModel()
        val weight = findViewById<EditText>(R.id.etWeight)
        val height = findViewById<EditText>(R.id.etHeight)
        val button = findViewById<Button>(R.id.btnCalculate)
        val result = findViewById<TextView>(R.id.tvResult)

        button.setOnClickListener {
            val w = weight.text.toString()
            val h = height.text.toString()

            if(w.isNotEmpty() && h.isNotEmpty()) {
                val weightValue = w.toFloat()
                val heightValue = h.toFloat()

                val bmi = model.calculateBMI(weightValue, heightValue)
                val category = model.getCategory(bmi)

                result.text = "BMI: %2.f\nCategory:%s".format(bmi, category)

            } else {
                Toast.makeText(this, "Enter all valuees", Toast.LENGTH_LONG).show()
            }
        }
    }
}