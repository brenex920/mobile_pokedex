package com.aulasandroid.pokedex.ui.compose

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage // <--- IMPORT DO COIL
import com.aulasandroid.pokedex.R
import com.aulasandroid.pokedex.model.PokemonUI

@Composable
fun PokemonCard(pokemon: PokemonUI) {

    Card(
        modifier = Modifier
            .padding(4.dp)
            .fillMaxWidth()
            .aspectRatio(1f),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, pokemon.color),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = pokemon.id,
                modifier = Modifier.fillMaxWidth().padding(end = 8.dp, top = 4.dp),
                textAlign = TextAlign.End,
                color = pokemon.color,
                fontSize = 10.sp
            )

            AsyncImage(
                model = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/${pokemon.id.replace("#", "").toInt()}.png",
                contentDescription = pokemon.name,
                modifier = Modifier
                    .weight(1.2f)
                    .fillMaxWidth()
                    .padding(4.dp),
                contentScale = ContentScale.Fit,

            )

            Box(
                modifier = Modifier.fillMaxWidth().background(pokemon.color),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = pokemon.name,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
        }
    }
}