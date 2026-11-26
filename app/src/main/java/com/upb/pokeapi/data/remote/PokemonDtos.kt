package com.upb.pokeapi.data.remote

import com.google.gson.annotations.SerializedName

// GET https://pokeapi.co/api/v2/pokemon?limit=20&offset=0
data class PokemonListResponse(
    val count: Int,
    val next: String?,
    val results: List<PokemonItemDto>
)

data class PokemonItemDto(
    val name: String,
    val url: String
)

// GET https://pokeapi.co/api/v2/pokemon/pikachu
data class PokemonDetailDto(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val types: List<TipoSlotDto>,
    val stats: List<StatDto>
)

data class TipoSlotDto(
    val type: NombreDto
)

data class StatDto(
    @SerializedName("base_stat") val baseStat: Int,
    val stat: NombreDto
)

data class NombreDto(
    val name: String
)
