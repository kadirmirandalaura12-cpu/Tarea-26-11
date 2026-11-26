package com.upb.pokeapi.ui.detalle

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.upb.pokeapi.ui.components.MensajeDeError

@Composable
fun DetallePokemonScreen(
    nombre: String,
    onVolver: () -> Unit,
    viewModel: DetallePokemonViewModel = viewModel()
) {
    LaunchedEffect(nombre) {
        viewModel.cargar(nombre)
    }

    val estado by viewModel.uiState.collectAsState()
    val error = estado.error
    val pokemon = estado.pokemon

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onVolver) { Text("Volver") }
        Spacer(modifier = Modifier.height(16.dp))

        when {
            estado.cargando -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            error != null -> MensajeDeError(mensaje = error, onReintentar = { viewModel.cargar(nombre) })
            pokemon != null -> {
                Text("#${pokemon.id} ${pokemon.nombre}", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Altura: ${pokemon.altura / 10.0} m")
                Text("Peso: ${pokemon.peso / 10.0} kg")
                Text("Tipos: ${pokemon.tipos.joinToString(", ")}")
                Spacer(modifier = Modifier.height(8.dp))
                Text("Estadísticas", style = MaterialTheme.typography.titleMedium)
                pokemon.estadisticas.forEach { estadistica ->
                    Text("${estadistica.nombre}: ${estadistica.valor}")
                }
            }
        }
    }
}
