package com.example.projectretrofit.data

import com.google.gson.annotations.SerializedName

data class CharactersResponse (
    @SerializedName("items") val items: List<Characters>
)
