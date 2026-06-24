package com.example.mobile_activity_03

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editMaquina = findViewById<EditText>(R.id.editMaquina)
        val editProduzidas = findViewById<EditText>(R.id.editProduzidas)
        val editRejeitadas = findViewById<EditText>(R.id.editRejeitadas)
        val spinnerTurno = findViewById<Spinner>(R.id.spinnerTurno)
        val btnGerarRelatorio = findViewById<Button>(R.id.btnGerarRelatorio)

        val turnos = arrayOf("Manhã", "Tarde", "Noite")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, turnos)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTurno.adapter = adapter

        btnGerarRelatorio.setOnClickListener {
            val maquina = editMaquina.text.toString()
            val produzidasStr = editProduzidas.text.toString()
            val rejeitadasStr = editRejeitadas.text.toString()

            if (maquina.isBlank() || produzidasStr.isBlank() || rejeitadasStr.isBlank()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val produzidas = produzidasStr.toIntOrNull() ?: 0
            val rejeitadas = rejeitadasStr.toIntOrNull() ?: 0

            val aprovadas = produzidas - rejeitadas
            val percentual = if (produzidas > 0) (rejeitadas * 100.0) / produzidas else 0.0
            
            val situacao = when {
                percentual <= 3.0 -> "Excelente"
                percentual <= 7.0 -> "Atenção"
                else -> "Crítica"
            }

            val intent = Intent(this, RelatorioActivity::class.java)
            intent.putExtra("MAQUINA", maquina)
            intent.putExtra("PRODUZIDAS", produzidas)
            intent.putExtra("REJEITADAS", rejeitadas)
            intent.putExtra("APROVADAS", aprovadas)
            intent.putExtra("PERCENTUAL", percentual)
            intent.putExtra("SITUACAO", situacao)

            startActivity(intent)
        }
    }
}