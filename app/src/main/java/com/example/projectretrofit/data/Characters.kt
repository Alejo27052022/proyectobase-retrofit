package com.example.projectretrofit.data

import com.google.gson.annotations.SerializedName

data class Characters (
    @SerializedName("id") val id: Int,
    @SerializedName("name") val nombre: String,
    @SerializedName("image") val photo: String
)
