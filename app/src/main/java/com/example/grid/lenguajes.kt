package com.example.grid

import android.content.Intent
import android.media.Image
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class lenguajes : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lenguajes)

        val cardReact: CardView = findViewById(R.id.cardReact)
        val cardPhp: CardView = findViewById(R.id.cardPhp)
        val cardKotlin: CardView = findViewById(R.id.cardKotlin)
        val cardTs: CardView = findViewById(R.id.cardTs)
        val cardJava: CardView = findViewById(R.id.cardJava)
        val cardPython: CardView = findViewById(R.id.cardPython)
        val cardHtml: CardView = findViewById(R.id.cardHtml)
        val cardJs: CardView = findViewById(R.id.cardJs)

        cardReact.setOnClickListener {
            abrirDetalle("React", "React es una librería de JavaScript para construir interfaces de usuario.", R.drawable.react)
        }

        cardPhp.setOnClickListener {
            abrirDetalle("PHP", "PHP es un lenguaje de programación del lado del servidor usado en desarrollo web.", R.drawable.php)
        }

        cardKotlin.setOnClickListener {
            abrirDetalle("Kotlin", "Kotlin es un lenguaje moderno usado principalmente para desarrollo Android.", R.drawable.kotlin)
        }

        cardTs.setOnClickListener {
            abrirDetalle("TypeScript", "TypeScript es un superconjunto de JavaScript que añade tipado estático.", R.drawable.ts)
        }

        cardJava.setOnClickListener {
            abrirDetalle("Java", "Java es un lenguaje orientado a objetos muy utilizado en aplicaciones empresariales.", R.drawable.java)
        }

        cardPython.setOnClickListener {
            abrirDetalle("Python", "Python es un lenguaje interpretado, versátil y muy usado en ciencia de datos.", R.drawable.python)
        }

        cardHtml.setOnClickListener {
            abrirDetalle("HTML", "HTML es el lenguaje de marcado estándar para crear páginas web.", R.drawable.html)
        }

        cardJs.setOnClickListener {
            abrirDetalle("JavaScript", "JavaScript es el lenguaje principal para dar interactividad a la web.", R.drawable.js)
        }
    }
    private fun abrirDetalle(nombre: String, descripcion: String, imagen: Int){
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("nombre", nombre)
        intent.putExtra("descripcion", descripcion)
        intent.putExtra("imagen", imagen)
        startActivity(intent)
    }
}