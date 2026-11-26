package com.upb.pokeapi.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upb.pokeapi.data.PokemonRepository
import com.upb.pokeapi.model.PokemonResumen
import com.upb.pokeapi.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ListaUiState(
    val cargando: Boolean = false,
    val cargandoMas: Boolean = false,
    val pokemones: List<PokemonResumen> = emptyList(),
    val hayMas: Boolean = true,
    val error: String? = null
)

class ListaPokemonViewModel(
    private val repositorio: PokemonRepository = PokemonRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ListaUiState())
    val uiState: StateFlow<ListaUiState> = _uiState.asStateFlow()

    init {
        cargar()
    }

    fun cargar() {
        viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, error = null) }
            when (val resultado = repositorio.obtenerPokemones(limite = LIMITE, desplazamiento = 0)) {
                is Resultado.Exito -> _uiState.update {
                    it.copy(cargando = false, pokemones = resultado.datos, hayMas = resultado.datos.size == LIMITE)
                }
                is Resultado.Error -> _uiState.update { it.copy(cargando = false, error = resultado.mensaje) }
            }
        }
    }

    fun cargarMas() {
        val actual = _uiState.value
        if (actual.cargandoMas || !actual.hayMas) return
        viewModelScope.launch {
            _uiState.update { it.copy(cargandoMas = true) }
            when (val resultado = repositorio.obtenerPokemones(limite = LIMITE, desplazamiento = actual.pokemones.size)) {
                is Resultado.Exito -> _uiState.update {
                    it.copy(
                        cargandoMas = false,
                        pokemones = it.pokemones + resultado.datos,
                        hayMas = resultado.datos.size == LIMITE
                    )
                }
                is Resultado.Error -> _uiState.update { it.copy(cargandoMas = false, error = resultado.mensaje) }
            }
        }
    }

    companion object {
        const val LIMITE = 20
    }
}
