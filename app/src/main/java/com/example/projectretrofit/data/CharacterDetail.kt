package com.example.projectretrofit.data

import com.google.gson.annotations.SerializedName

data class CharacterDetail (
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("image") val photo: String,
    @SerializedName("ki") val ki: String?,
    @SerializedName("maxKi") val maxKi: String?,
    @SerializedName("race") val race: String?,
    @SerializedName("gender") val gender: String?
)
