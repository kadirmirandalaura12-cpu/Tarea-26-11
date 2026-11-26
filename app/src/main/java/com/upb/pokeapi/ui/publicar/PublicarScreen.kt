package com.upb.pokeapi.ui.publicar

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PublicarScreen(
    onVolver: () -> Unit,
    viewModel: PublicarViewModel = viewModel()
) {
    val estado by viewModel.uiState.collectAsState()
    val idCreado = estado.idCreado
    val error = estado.error

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onVolver) { Text("Volver") }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Nueva publicación (POST)", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = estado.titulo,
            onValueChange = viewModel::cambiarTitulo,
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = estado.cuerpo,
            onValueChange = viewModel::cambiarCuerpo,
            label = { Text("Texto") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = viewModel::publicar, enabled = !estado.enviando) {
            Text(if (estado.enviando) "Enviando..." else "Publicar")
        }
        Spacer(modifier = Modifier.height(16.dp))

        if (idCreado != null) {
            Text("Publicación creada con id $idCreado")
        }
        if (error != null) {
            Text(error, color = MaterialTheme.colorScheme.error)
        }
    }
}
