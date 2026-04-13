package com.aulasandroid.pokedex.model

import androidx.compose.ui.graphics.Color


data class PokemonListResponse(
    val results: List<PokemonEntry>
)

data class PokemonEntry(
    val name: String,
    val url: String
)

data class PokemonDetailResponse(
    val id: Int,
    val name: String,
    val types: List<TypeSlot>
)

data class TypeSlot(
    val type: TypeInfo
)

data class TypeInfo(
    val name: String
)
data class PokemonUI(
    val id: String,
    val name: String,
    val color: Color,
    val imageName: String
)
fun obterCorPorTipo(tipo: String?): Color {
    return when (tipo?.lowercase()) {
        "grass" -> Color(0xFF74CB48)
        "fire" -> Color(0xFFF57D31)
        "water" -> Color(0xFF6493EB)
        "bug" -> Color(0xFFA7B723)
        "electric" -> Color(0xFFF9CF30)
        "poison" -> Color(0xFFA43E9E)
        "ghost" -> Color(0xFF70559B)
        "psychic" -> Color(0xFFFB5584)
        "ice" -> Color(0xFF9AD6DF)
        "dragon" -> Color(0xFF7037FF)
        "rock" -> Color(0xFFB69E31)
        "ground" -> Color(0xFFDEC16B)
        "fairy" -> Color(0xFFE69EAC)
        "fighting" -> Color(0xFFC12239)
        else -> Color(0xFF666666)
    }
}
