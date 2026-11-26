package com.upb.pokeapi.ui.publicar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.upb.pokeapi.data.PublicacionesRepository
import com.upb.pokeapi.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class PublicarUiState(
    val titulo: String = "",
    val cuerpo: String = "",
    val enviando: Boolean = false,
    val idCreado: Int? = null,
    val error: String? = null
)

class PublicarViewModel(
    private val repositorio: PublicacionesRepository = PublicacionesRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(PublicarUiState())
    val uiState: StateFlow<PublicarUiState> = _uiState.asStateFlow()

    fun cambiarTitulo(texto: String) {
        _uiState.update { it.copy(titulo = texto) }
    }

    fun cambiarCuerpo(texto: String) {
        _uiState.update { it.copy(cuerpo = texto) }
    }

    fun publicar() {
        val actual = _uiState.value
        if (actual.titulo.isBlank() || actual.cuerpo.isBlank()) {
            _uiState.update { it.copy(error = "Escribe un título y un texto.") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(enviando = true, error = null, idCreado = null) }
            when (val resultado = repositorio.crear(actual.titulo, actual.cuerpo)) {
                is Resultado.Exito -> _uiState.update { it.copy(enviando = false, idCreado = resultado.datos.id) }
                is Resultado.Error -> _uiState.update { it.copy(enviando = false, error = resultado.mensaje) }
            }
        }
    }
}
