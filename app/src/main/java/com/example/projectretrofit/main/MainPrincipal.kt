package com.example.projectretrofit.main

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import com.example.projectretrofit.R

class MainPrincipal : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.mainprincipal)

        findViewById<TextView>(R.id.main).setOnClickListener {
            startActivity(Intent(this, Pantalla::class.java))
        }
    }
}