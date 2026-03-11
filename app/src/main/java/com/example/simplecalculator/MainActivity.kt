package com.example.simplecalculator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.editNum1)
        val num2 = findViewById<EditText>(R.id.editNum2)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)

        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnAdd.setOnClickListener {
            val a = num1.text.toString().toDouble()
            val b = num2.text.toString().toDouble()
            txtResult.text = "Result: ${a + b}"
        }

        btnSub.setOnClickListener {
            val a = num1.text.toString().toDouble()
            val b = num2.text.toString().toDouble()
            txtResult.text = "Result: ${a - b}"
        }

        btnMul.setOnClickListener {
            val a = num1.text.toString().toDouble()
            val b = num2.text.toString().toDouble()
            txtResult.text = "Result: ${a * b}"
        }

        btnDiv.setOnClickListener {
            val a = num1.text.toString().toDouble()
            val b = num2.text.toString().toDouble()

            if (b != 0.0) {
                txtResult.text = "Result: ${a / b}"
            } else {
                txtResult.text = "Cannot divide by zero"
            }
        }
    }
}