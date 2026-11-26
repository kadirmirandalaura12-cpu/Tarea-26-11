package com.upb.pokeapi.data

import com.upb.pokeapi.BuildConfig
import com.upb.pokeapi.data.remote.BuscarRequest
import com.upb.pokeapi.data.remote.DirectorioClient
import com.upb.pokeapi.data.remote.DirectorioService
import com.upb.pokeapi.model.Usuario
import com.upb.pokeapi.util.Resultado
import com.upb.pokeapi.util.llamarApi

class DirectorioRepository(private val api: DirectorioService = DirectorioClient.api) {

    suspend fun buscar(texto: String, area: String = "", pagina: Int = 0): Resultado<List<Usuario>> =
        llamarApi {
            api.buscar(cuerpoDeBusqueda(texto, area, pagina)).data.map { it.aUsuario() }
        }

    private fun cuerpoDeBusqueda(texto: String, area: String, pagina: Int): BuscarRequest =
        BuscarRequest(
            apikey = BuildConfig.API_KEY,
            q = texto,
            area = area,
            limit = "20",
            offset = (pagina * 20).toString()
        )
}
