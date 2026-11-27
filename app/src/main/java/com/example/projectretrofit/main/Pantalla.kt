package com.example.projectretrofit.main

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.projectretrofit.adapter.CharacterAdapter
import com.example.projectretrofit.data.Characters
import com.example.projectretrofit.services.RetrofitInstance
import com.example.projectretrofit.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class Pantalla : ComponentActivity() {
    private val retrofitService by lazy {
        RetrofitInstance.getRetrofitService()
    }

    private lateinit var recyclerView: RecyclerView
    private val characters = mutableListOf<Characters>()
    private lateinit var characterAdapter: CharacterAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.pantallaweb)

        /* Configuracion de RecyclerView */
        recyclerView = findViewById(R.id.recycler)
        characterAdapter = CharacterAdapter(characters) { personaje ->
            val intent = Intent(this, DetallePersonaje::class.java)
            intent.putExtra(DetallePersonaje.EXTRA_ID, personaje.id)
            startActivity(intent)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = characterAdapter

        fetch()
    }

    private fun fetch(){
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val respuesta = retrofitService.getCharacters()
                withContext(Dispatchers.Main){
                    characters.clear()
                    characters.addAll(respuesta.items)
                    characterAdapter.notifyDataSetChanged()
                }
            } catch (e: Exception){
                e.printStackTrace();
            }
        }
    }
}
