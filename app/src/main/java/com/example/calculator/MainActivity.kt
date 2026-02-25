package com.example.calculator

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

    private lateinit var txtNro1: EditText
    private lateinit var txtNro2: EditText
    private lateinit var tvResultado: TextView

    private lateinit var btSomar: Button
    private lateinit var btSubtrair: Button
    private lateinit var btMultiplicar: Button
    private lateinit var btDividir: Button
    private lateinit var btLeiOhn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Referências dos componentes
        txtNro1 = findViewById(R.id.txtNro1)
        txtNro2 = findViewById(R.id.txtNro2)
        tvResultado = findViewById(R.id.TvResultado)

        btSomar = findViewById(R.id.btSomar)
        btSubtrair = findViewById(R.id.btSubtrair)
        btMultiplicar = findViewById(R.id.btMultiplicar)
        btDividir = findViewById(R.id.btDividir)
        btLeiOhn = findViewById(R.id.btLeiOhn)

        // Eventos
        btSomar.setOnClickListener { somar() }
        btSubtrair.setOnClickListener { subtrair() }
        btMultiplicar.setOnClickListener { multiplicar() }
        btDividir.setOnClickListener { dividir() }
        btLeiOhn.setOnClickListener { leiDeOhm() }
    }

    private fun obterValores(): Pair<Double, Double>? {
        val valor1 = txtNro1.text.toString()
        val valor2 = txtNro2.text.toString()

        if (valor1.isEmpty() || valor2.isEmpty()) {
            Toast.makeText(this, "Preencha os dois valores!", Toast.LENGTH_SHORT).show()
            return null
        }

        return Pair(valor1.toDouble(), valor2.toDouble())
    }

    private fun somar() {
        val valores = obterValores() ?: return
        val resultado = valores.first + valores.second
        tvResultado.text = resultado.toString()
    }

    private fun subtrair() {
        val valores = obterValores() ?: return
        val resultado = valores.first - valores.second
        tvResultado.text = resultado.toString()
    }

    private fun multiplicar() {
        val valores = obterValores() ?: return
        val resultado = valores.first * valores.second
        tvResultado.text = resultado.toString()
    }

    private fun dividir() {
        val valores = obterValores() ?: return

        if (valores.second == 0.0) {
            Toast.makeText(this, "Não é possível dividir por zero!", Toast.LENGTH_SHORT).show()
            return
        }

        val resultado = valores.first / valores.second
        tvResultado.text = resultado.toString()
    }

    // Lei de Ohm: V = R × I
    // Campo 1 = Resistência
    // Campo 2 = Corrente
    private fun leiDeOhm() {
        val valores = obterValores() ?: return

        val resistencia = valores.first
        val corrente = valores.second

        val tensao = resistencia * corrente

        tvResultado.text = "Tensão (V) = $tensao V"
    }
}