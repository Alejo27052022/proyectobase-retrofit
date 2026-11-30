package com.example.projectretrofit.data

import com.google.gson.annotations.SerializedName

data class Character(
    val id: Int,
    val name: String,
    val ki: String,
    val race: String,
    val description: String,
    val image: String
)


data class Meta(
    val totalItems: Int,
    val itemCount: Int,
    val itemsPerPage: Int,
    val totalPages: Int,
    val currentPage: Int
)
data class CharactersResponse(
    val items: List<Character>,
    val meta: Meta
)