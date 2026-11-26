package com.upb.pokeapi.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.upb.pokeapi.ui.components.MensajeDeError

@Composable
fun ListaPokemonScreen(
    onPokemonClick: (String) -> Unit,
    onIrPublicar: () -> Unit,
    onIrDirectorio: () -> Unit,
    viewModel: ListaPokemonViewModel = viewModel()
) {
    val estado by viewModel.uiState.collectAsState()
    val error = estado.error

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = onIrPublicar) { Text("POST") }
            Button(onClick = onIrDirectorio) { Text("API del curso") }
        }

        when {
            estado.cargando -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            error != null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                MensajeDeError(mensaje = error, onReintentar = viewModel::cargar)
            }
            else -> LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(estado.pokemones, key = { it.id }) { pokemon ->
                    Text(
                        text = "#${pokemon.id} ${pokemon.nombre}",
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onPokemonClick(pokemon.nombre) }
                            .padding(16.dp)
                    )
                }
                item {
                    Box(Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                        if (estado.cargandoMas) {
                            CircularProgressIndicator()
                        } else if (estado.hayMas) {
                            Button(onClick = viewModel::cargarMas) { Text("Cargar más") }
                        }
                    }
                }
            }
        }
    }
}
