package com.upb.pokeapi.data

import com.upb.pokeapi.data.remote.PokemonDetailDto
import com.upb.pokeapi.data.remote.PokemonItemDto
import com.upb.pokeapi.model.Estadistica
import com.upb.pokeapi.model.PokemonDetalle
import com.upb.pokeapi.model.PokemonResumen

fun PokemonItemDto.aResumen(): PokemonResumen {
    val id = url.trimEnd('/').substringAfterLast('/').toInt() // ".../pokemon/25/" -> 25
    return PokemonResumen(
        id = id,
        nombre = name,
        imagenUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png"
    )
}

fun PokemonDetailDto.aDetalle(): PokemonDetalle =
    PokemonDetalle(
        id = id,
        nombre = name,
        altura = height,
        peso = weight,
        tipos = types.map { it.type.name },
        estadisticas = stats.map { Estadistica(it.stat.name, it.baseStat) }
    )
