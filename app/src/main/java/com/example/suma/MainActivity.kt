package com.example.suma

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.text.Editable
import android.text.TextWatcher

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.edtNumero1)
        val num2 = findViewById<EditText>(R.id.edtNumero2)
        val resultado = findViewById<TextView>(R.id.txtResultado)
        val btnCalcular = findViewById<Button>(R.id.Calcular)

        val limpiarResultado = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                resultado.text = ""
            }

            override fun afterTextChanged(s: Editable?) {}
        }

        num1.addTextChangedListener(limpiarResultado)
        num2.addTextChangedListener(limpiarResultado)

        btnCalcular.setOnClickListener {

            val a = num1.text.toString().toDoubleOrNull()
            val b = num2.text.toString().toDoubleOrNull()

            if (a != null && b != null) {
                resultado.text = "Resultado: ${a + b}"
            } else {
                resultado.text = "Ingresa ambos números"
            }
        }
    }
}