package com.example.projectretrofit.services

import com.example.projectretrofit.data.CharacterDetail
import com.example.projectretrofit.data.CharactersResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface RetrofitService {
    @GET("characters")
    suspend fun getCharacters(): CharactersResponse

    @GET("characters/{id}")
    suspend fun getCharacter(@Path("id") id: Int): CharacterDetail
}

object RetrofitInstance {
    private const val BASE_URL = "https://dragonball-api.com/api/"

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    fun getRetrofitService(): RetrofitService {
        return retrofit.create(RetrofitService::class.java)
    }
}

//https://dragonball-api.com/api/characters