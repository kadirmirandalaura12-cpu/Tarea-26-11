package com.upb.pokeapi.data.remote

import com.google.gson.annotations.SerializedName
import retrofit2.http.Body
import retrofit2.http.POST

data class BuscarRequest(
    val apikey: String,
    val q: String,
    val area: String,
    val limit: String,
    val offset: String
)

data class RespuestaApi<T>(
    val data: List<T>
)

data class UsuarioDto(
    val id: Int,
    @SerializedName("nombre_completo") val nombreCompleto: String,
    val cargo: String?,
    @SerializedName("area_codigo") val areaCodigo: String?,
    val contactos: String? // OJO: llega como TEXTO que contiene un JSON, no como lista
)

data class ContactoDto(
    val tipo: String,
    val valor: String,
    val principal: Int
)

interface DirectorioService {
    // La URL completa es baseUrl + "directorio_buscar"
    @POST("directorio_buscar")
    suspend fun buscar(@Body cuerpo: BuscarRequest): RespuestaApi<UsuarioDto>
}

object DirectorioClient {
    private const val BASE_URL = "https://clgqxx5idk.g4.sqlite.cloud:443/v2/functions/"

    val api: DirectorioService by lazy {
        FabricaRetrofit.crear(BASE_URL).create(DirectorioService::class.java)
    }
}
