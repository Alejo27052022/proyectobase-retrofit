package com.example.projectretrofit.main

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.projectretrofit.services.RetrofitInstance
import com.example.projectretrofit.R
import com.example.projectretrofit.data.CharacterDetail
import kotlinx.coroutines.launch

class DetallePersonaje : ComponentActivity() {
    companion object {
        const val EXTRA_ID = "extra_id"
    }

    private val retrofitService by lazy {
        RetrofitInstance.getRetrofitService()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detallepersonaje)

        val id = intent.getIntExtra(EXTRA_ID, -1)
        if (id == -1){
            finish()
            return
        }

        fetchDetalle(id)
    }

    private fun fetchDetalle(id: Int){
        lifecycleScope.launch {
            try {
                val detalle = retrofitService.getCharacter(id)
                mostrarDetalle(detalle)
            } catch (e: Exception){
                e.printStackTrace()
            }
        }
    }

    private fun mostrarDetalle(detallePersonaje: CharacterDetail){
        Glide.with(this).load(detallePersonaje.photo).into(findViewById(R.id.detalle_foto))
        findViewById<TextView>(R.id.detalle_nombre).text =detallePersonaje.name
        findViewById<TextView>(R.id.detalle_ki).text = detallePersonaje.ki
        findViewById<TextView>(R.id.detalle_maxKi).text = detallePersonaje.maxKi
        findViewById<TextView>(R.id.detalle_gender).text = detallePersonaje.gender
        findViewById<TextView>(R.id.detalle_race).text = detallePersonaje.race
    }
}
