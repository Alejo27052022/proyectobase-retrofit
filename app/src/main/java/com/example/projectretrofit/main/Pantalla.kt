package com.example.projectretrofit.main

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.projectretrofit.R
import com.example.projectretrofit.adapter.CharacterAdapter
import com.example.projectretrofit.services.RetrofitInstance
import kotlinx.coroutines.launch
import android.content.Intent
import com.example.projectretrofit.data.CharacterDetail

class Pantalla : AppCompatActivity() {

    private lateinit var recycler: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.pantallaweb)

        recycler = findViewById(R.id.recycler)
        recycler.layoutManager = LinearLayoutManager(this)

        cargarPersonajes()
    }

    private fun cargarPersonajes() {
        lifecycleScope.launch {
            try {
                val respuesta = RetrofitInstance.api.getCharacters(
                    page = 1,
                    limit = 10
                )

                recycler.adapter = CharacterAdapter(respuesta.items) { character ->

                    val intent = Intent(this@Pantalla, DetallePersonaje::class.java)

                    intent.putExtra("nombre", character.name)
                    intent.putExtra("imagen", character.image)
                    intent.putExtra("descripcion", character.description)
                    intent.putExtra("ki", character.ki)

                    startActivity(intent)
                }

            } catch (e: Exception) {
                Toast.makeText(
                    this@Pantalla,
                    "Error al cargar personajes: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}
