package com.upb.pokeapi.model

data class PokemonResumen(
    val id: Int,
    val nombre: String,
    val imagenUrl: String
)

data class PokemonDetalle(
    val id: Int,
    val nombre: String,
    val altura: Int,
    val peso: Int,
    val tipos: List<String>,
    val estadisticas: List<Estadistica>
)

data class Estadistica(
    val nombre: String,
    val valor: Int
)
