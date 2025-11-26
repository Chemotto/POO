package com.julian.poo.main

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.julian.poo.R
import com.julian.poo.chapter1.Example1Activity
import com.julian.poo.chapter1.Example2Activity


private var TextView.text: String

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val buttonGoToEx1 = findViewById<Button>(R.id.btn_go_to_ex1)
        buttonGoToEx1.setOnClickListener {
            Log.d("MainActivity", "Button clicked")
            val intent = Intent(this, Example1Activity::class.java)
            startActivity(intent)
        }

        val buttonGoToEx2 = findViewById<Button>(R.id.btn_go_to_ex2)
        buttonGoToEx2.setOnClickListener {
            Log.d("MainActivity", "Button clicked")
            val intent = Intent(this, Example2Activity::class.java)
            startActivity(intent)
        }

    }
}

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editLado = findViewById<EditText>(R.id.editLado)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        btnCalcular.setOnClickListener {
            val ladoTexto = editLado.text.toString()

            if (ladoTexto.isNotEmpty()) {
                val lado = ladoTexto.toInt()
                val cuadrado = Cuadrado(lado)
                val area = cuadrado.calcularArea()

                txtResultado.text = "Área del cuadrado: $area"
            } else {
                txtResultado.text = "Ingresa un número válido"
            }
        }
    }
}


fun main() {
    val c = Cuadrado(5.0)
    c.imprimirArea()
}

private fun Cuadrado.imprimirArea() {
    TODO("Not yet implemented")
}



fun main() {
    val articulo1 = Articulo("Laptop", 1200.0)
    val articulo2 = Articulo("Cuaderno")  // precio por defecto = 0.0

    println("Artículo 1: ${articulo1.nombre}, precio: ${articulo1.precio}")
    println("Artículo 2: ${articulo2.nombre}, precio: ${articulo2.precio}")
}



fun main() {
    val correoValido = Email("usuario@example.com")
    println("Correo válido: ${correoValido.direccion}")

    // Esto lanzará IllegalArgumentException:
    val correoInvalido = Email("usuarioexample.com")
}




