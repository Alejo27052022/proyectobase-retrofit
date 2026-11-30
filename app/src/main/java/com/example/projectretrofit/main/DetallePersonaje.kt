package com.example.projectretrofit.main

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.projectretrofit.R

class DetallePersonaje : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detallepersonaje)

        val imagen = findViewById<ImageView>(R.id.imgDetalle)
        val nombre = findViewById<TextView>(R.id.txtNombreDetalle)
        val descripcion = findViewById<TextView>(R.id.txtDescripcionDetalle)
        val ki = findViewById<TextView>(R.id.txtKiDetalle)

        val nombrePersonaje = intent.getStringExtra("nombre")
        val imagenPersonaje = intent.getStringExtra("imagen")
        val descripcionPersonaje = intent.getStringExtra("descripcion")
        val kiPersonaje = intent.getStringExtra("ki")

        nombre.text = nombrePersonaje ?: "Personaje"
        descripcion.text = descripcionPersonaje ?: "Sin descripción disponible"
        ki.text = "Ki: ${kiPersonaje ?: "No disponible"}"

        Glide.with(this)
            .load(imagenPersonaje)
            .into(imagen)
    }
}