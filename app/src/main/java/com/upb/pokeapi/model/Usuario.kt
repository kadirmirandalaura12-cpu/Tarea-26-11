package com.upb.pokeapi.model

data class Usuario(
    val id: Int,
    val nombre: String,
    val cargo: String,
    val contactos: List<Contacto>
)

data class Contacto(
    val tipo: String,
    val valor: String,
    val principal: Boolean
)
