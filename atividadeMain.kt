package com.example.combustivel

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.atividadeMain)

        val editEtanol = findViewById<EditText>(R.id.editEtanol)
        val editGasolina = findViewById<EditText>(R.id.editGasolina)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val textResultado = findViewById<TextView>(R.id.textResultado)

        btnCalcular.setOnClickListener {

            val etanolStr = editEtanol.text.toString()
            val gasolinaStr = editGasolina.text.toString()

            // Validação: campos vazios
            if (etanolStr.isEmpty() || gasolinaStr.isEmpty()) {
                textResultado.text = " Preencha todos os campos"
                return@setOnClickListener
            }

            val etanol = etanolStr.toDoubleOrNull()
            val gasolina = gasolinaStr.toDoubleOrNull()

            // Validação: valores inválidos
            if (etanol == null || gasolina == null || etanol <= 0.0 || gasolina <= 0.0) {
                textResultado.text = " Preços devem ser maiores que zero"
                return@setOnClickListener
            }

            val indice = etanol / gasolina

            if (indice < 0.70) {
                textResultado.text = " ETANOL é mais vantajoso"
            } else {
                textResultado.text = " GASOLINA é mais vantajoso"
            }
        }
    }
}