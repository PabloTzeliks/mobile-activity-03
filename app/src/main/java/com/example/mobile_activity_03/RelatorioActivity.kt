package com.example.mobile_activity_03

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RelatorioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_relatorio)

        val tvMaquina = findViewById<TextView>(R.id.tvMaquina)
        val tvProduzidas = findViewById<TextView>(R.id.tvProduzidas)
        val tvRejeitadas = findViewById<TextView>(R.id.tvRejeitadas)
        val tvAprovadas = findViewById<TextView>(R.id.tvAprovadas)
        val tvPercentual = findViewById<TextView>(R.id.tvPercentual)
        val tvSituacao = findViewById<TextView>(R.id.tvSituacao)
        val btnNovoRegistro = findViewById<Button>(R.id.btnNovoRegistro)

        val maquina = intent.getStringExtra("MAQUINA") ?: ""
        val produzidas = intent.getIntExtra("PRODUZIDAS", 0)
        val rejeitadas = intent.getIntExtra("REJEITADAS", 0)
        val aprovadas = intent.getIntExtra("APROVADAS", 0)
        val percentual = intent.getDoubleExtra("PERCENTUAL", 0.0)
        val situacao = intent.getStringExtra("SITUACAO") ?: ""

        tvMaquina.text = getString(R.string.lbl_maquina, maquina)
        tvProduzidas.text = getString(R.string.lbl_produzidas, produzidas.toString())
        tvRejeitadas.text = getString(R.string.lbl_rejeitadas, rejeitadas.toString())
        tvAprovadas.text = getString(R.string.lbl_aprovadas, aprovadas.toString())
        tvPercentual.text = getString(R.string.lbl_percentual, percentual)
        tvSituacao.text = getString(R.string.lbl_situacao, situacao)

        btnNovoRegistro.setOnClickListener {
            finish()
        }
    }
}
