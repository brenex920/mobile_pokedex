package com.aulasandroid.pokedex.service // 1. O package deve ser o primeiro

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class RetrofitFactory {
    private val URL = "https://pokeapi.co/api/v2/"

    private val retrofitFactory = Retrofit.Builder()
        .baseUrl(URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    fun pokemonService(): PokemonService {
        return retrofitFactory.create(PokemonService::class.java)
    }
}