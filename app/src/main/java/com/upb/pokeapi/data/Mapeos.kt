package com.upb.pokeapi.data

import com.google.gson.Gson
import com.upb.pokeapi.data.remote.ContactoDto
import com.upb.pokeapi.data.remote.PokemonDetailDto
import com.upb.pokeapi.data.remote.PokemonItemDto
import com.upb.pokeapi.data.remote.UsuarioDto
import com.upb.pokeapi.model.Contacto
import com.upb.pokeapi.model.Estadistica
import com.upb.pokeapi.model.PokemonDetalle
import com.upb.pokeapi.model.PokemonResumen
import com.upb.pokeapi.model.Usuario
import com.upb.pokeapi.util.listaDesdeTexto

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

fun UsuarioDto.aUsuario(): Usuario {
    val lista = Gson().listaDesdeTexto<ContactoDto>(contactos)
    return Usuario(
        id = id,
        nombre = nombreCompleto,
        cargo = cargo ?: "",
        contactos = lista.map { Contacto(it.tipo, it.valor, it.principal == 1) }
    )
}
