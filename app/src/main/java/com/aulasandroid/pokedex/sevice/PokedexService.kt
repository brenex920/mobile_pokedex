package com.aulasandroid.pokedex.service

import com.aulasandroid.pokedex.model.PokemonDetailResponse
import com.aulasandroid.pokedex.model.PokemonListResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface PokemonService {
    @GET("pokemon?limit=151")
    fun getPokemonList(): Call<PokemonListResponse>

    @GET("pokemon/{name}")
    fun getPokemonDetails(@Path("name") name: String): Call<PokemonDetailResponse>
}