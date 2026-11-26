package com.upb.pokeapi

import com.upb.pokeapi.data.DirectorioRepository
import com.upb.pokeapi.data.PokemonRepository
import com.upb.pokeapi.data.remote.DirectorioService
import com.upb.pokeapi.data.remote.FabricaRetrofit
import com.upb.pokeapi.data.remote.PokeApiService
import com.upb.pokeapi.util.Resultado
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.assertEquals
import org.junit.Test

class ErroresTest {

    @Test fun respuesta_404_da_error_con_el_codigo() = runBlocking {
        val servidor = MockWebServer().apply { start() }
        servidor.enqueue(MockResponse().setResponseCode(404))
        val api = FabricaRetrofit.crear(servidor.url("/").toString()).create(PokeApiService::class.java)

        val resultado = PokemonRepository(api).obtenerPokemon("noexiste")

        servidor.shutdown()
        assertEquals(Resultado.Error("El servidor respondió con un error (código 404)."), resultado)
    }

    @Test fun servidor_caido_da_error_de_conexion() = runBlocking {
        val servidor = MockWebServer().apply { start() }
        val url = servidor.url("/").toString()
        servidor.shutdown()
        val api = FabricaRetrofit.crear(url).create(PokeApiService::class.java)

        val resultado = PokemonRepository(api).obtenerPokemon("pikachu")

        assertEquals(Resultado.Error("No hay conexión a internet. Revisa tu red e inténtalo de nuevo."), resultado)
    }

    @Test fun data_vacia_no_es_error() = runBlocking {
        val servidor = MockWebServer().apply { start() }
        servidor.enqueue(
            MockResponse().addHeader("Content-Type", "application/json").setBody("""{"data":[]}""")
        )
        val api = FabricaRetrofit.crear(servidor.url("/").toString()).create(DirectorioService::class.java)

        val resultado = DirectorioRepository(api).buscar("zzz")

        servidor.shutdown()
        assertEquals(Resultado.Exito(emptyList<Any>()), resultado)
    }
}
