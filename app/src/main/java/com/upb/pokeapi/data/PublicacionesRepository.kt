package com.upb.pokeapi.data

import com.upb.pokeapi.data.remote.NuevaPublicacionRequest
import com.upb.pokeapi.data.remote.PublicacionDto
import com.upb.pokeapi.data.remote.PublicacionesClient
import com.upb.pokeapi.data.remote.PublicacionesService
import com.upb.pokeapi.util.Resultado
import com.upb.pokeapi.util.llamarApi

class PublicacionesRepository(private val api: PublicacionesService = PublicacionesClient.api) {

    suspend fun crear(titulo: String, cuerpo: String): Resultado<PublicacionDto> =
        llamarApi {
            api.crear(NuevaPublicacionRequest(title = titulo, body = cuerpo, userId = 1))
        }
}
