package com.upb.pokeapi.ui.directorio

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
fun DirectorioScreen(
    onVolver: () -> Unit,
    viewModel: DirectorioViewModel = viewModel()
) {
    val estado by viewModel.uiState.collectAsState()
    val error = estado.error

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onVolver) { Text("Volver") }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Directorio (API del curso)", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = estado.texto,
                onValueChange = viewModel::cambiarTexto,
                label = { Text("Buscar") },
                modifier = Modifier.weight(1f)
            )
            Button(onClick = viewModel::buscar, enabled = !estado.cargando) { Text("Buscar") }
        }
        Spacer(modifier = Modifier.height(16.dp))

        when {
            estado.cargando -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            error != null -> MensajeDeError(mensaje = error, onReintentar = viewModel::buscar)
            estado.buscado && estado.usuarios.isEmpty() -> Text("Sin resultados")
            else -> LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(estado.usuarios, key = { it.id }) { usuario ->
                    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                        Text(usuario.nombre, style = MaterialTheme.typography.titleMedium)
                        if (usuario.cargo.isNotBlank()) Text(usuario.cargo)
                        usuario.contactos.forEach { contacto ->
                            Text("${contacto.tipo}: ${contacto.valor}" + if (contacto.principal) " (principal)" else "")
                        }
                    }
                }
            }
        }
    }
}
