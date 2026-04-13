package com.aulasandroid.pokedex.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.aulasandroid.pokedex.model.*
import com.aulasandroid.pokedex.service.RetrofitFactory
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PokemonViewModel : ViewModel() {

    var pokemonList by mutableStateOf<List<PokemonUI>>(emptyList())
    private var allPokemons = listOf<PokemonUI>()

    init {
        buscarPokemonsDaApi()
    }

    private fun buscarPokemonsDaApi() {
        val service = RetrofitFactory().pokemonService()


        service.getPokemonList().enqueue(object : Callback<PokemonListResponse> {
            override fun onResponse(call: Call<PokemonListResponse>, response: Response<PokemonListResponse>) {
                if (response.isSuccessful) {
                    val pokemonsBrutos = response.body()?.results ?: emptyList()
                    val listaTemporaria = mutableListOf<PokemonUI>()


                    pokemonsBrutos.forEach { entry ->
                        service.getPokemonDetails(entry.name).enqueue(object : Callback<PokemonDetailResponse> {
                            override fun onResponse(call: Call<PokemonDetailResponse>, res: Response<PokemonDetailResponse>) {
                                if (res.isSuccessful) {
                                    val detalhes = res.body()
                                    val tipoPrincipal = detalhes?.types?.firstOrNull()?.type?.name ?: ""

                                    val pokemonPronto = PokemonUI(
                                        id = "#${detalhes?.id.toString().padStart(3, '0')}",
                                        name = entry.name.replaceFirstChar { it.uppercase() },
                                        color = obterCorDoTipo(tipoPrincipal),
                                        imageName = entry.name
                                    )

                                    listaTemporaria.add(pokemonPronto)


                                    if (listaTemporaria.size == pokemonsBrutos.size) {
                                        val listaOrdenada = listaTemporaria.sortedBy { it.id }
                                        allPokemons = listaOrdenada
                                        pokemonList = listaOrdenada
                                    }
                                }
                            }

                            override fun onFailure(call: Call<PokemonDetailResponse>, t: Throwable) {

                            }
                        })
                    }
                }
            }

            override fun onFailure(call: Call<PokemonListResponse>, t: Throwable) {
                // Erro de internet
            }
        })
    }

    fun pesquisar(query: String) {
        pokemonList = if (query.isEmpty()) {
            allPokemons
        } else {
            allPokemons.filter {
                it.name.contains(query, ignoreCase = true) || it.id.contains(query)
            }
        }
    }


    fun obterCorDoTipo(tipo: String): Color {
        return when (tipo.lowercase()) {
            "grass" -> Color(0xFF74CB48)
            "fire" -> Color(0xFFF57D31)
            "water" -> Color(0xFF6493EB)
            "bug" -> Color(0xFFA7B723)
            "normal" -> Color(0xFFAAA67F)
            "poison" -> Color(0xFFA43E9E)
            "electric" -> Color(0xFFF9CF30)
            "ground" -> Color(0xFFDEC16B)
            "fairy" -> Color(0xFFE69EAC)
            "fighting" -> Color(0xFFC12239)
            "psychic" -> Color(0xFFFB5584)
            "rock" -> Color(0xFFB69E31)
            "ghost" -> Color(0xFF70559B)
            "ice" -> Color(0xFF9AD6DF)
            "dragon" -> Color(0xFF7037FF)
            "steel" -> Color(0xFFB7B9D0)
            "flying" -> Color(0xFFA891EC)
            else -> Color(0xFF666666)
        }
    }
}