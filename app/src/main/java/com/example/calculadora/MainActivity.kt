package com.example.calculadora

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(){

    private lateinit var txtResultado: TextView
    private var numeroActual = ""
    private var numeroAnterior = ""
    private var operacion = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtResultado = findViewById(R.id.txtResultado)
    }

    fun numero(view: View){
        val boton = view as Button
        numeroActual += boton.text
        txtResultado.text = numeroActual
    }

    fun operacion(view: View){
        val boton = view as Button
        operacion = boton.text.toString()
        numeroAnterior = numeroActual
        numeroActual = ""
    }

    fun calcular(view: View){
        val n1 = numeroAnterior.toDouble()
        val n2 = numeroActual.toDouble()

        val resultado = when(operacion){
            "+" -> n1 + n2
            "-" -> n1 - n2
            "*" -> n1 * n2
            "/" -> n1 / n2
            else -> 0.0
        }

        txtResultado.text = resultado.toString()
        numeroActual = resultado.toString()
    }

    fun limpiar(view: View){
        numeroActual = ""
        numeroAnterior = ""
        operacion = ""
        txtResultado.text = "0"
    }
}