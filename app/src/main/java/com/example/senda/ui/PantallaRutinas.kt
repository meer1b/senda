package com.example.senda.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PantallaRutinas(
    onNuevaRutina: (Long) -> Unit,
    onAbrirRutina: (Long) -> Unit,
    onVolver: () -> Unit,
    vm: RutinasViewModel = viewModel()
) {
    val rutinas by vm.rutinas.collectAsState()
    val perfil = vm.perfil

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        val titulo = if (perfil != null) {
            "Rutinas de ${AVATARES.getOrElse(perfil.avatar - 1) { "🙂" }} ${perfil.nombre}"
        } else {
            "Rutinas"
        }
        Text(titulo, style = MaterialTheme.typography.headlineMedium)

        Button(
            onClick = { onNuevaRutina(vm.perfilId) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Nueva rutina")
        }

        if (rutinas.isEmpty()) {
            Text("Todavía no hay rutinas")
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(rutinas, key = { it.id }) { rutina ->
                Text(
                    text = rutina.nombre,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onAbrirRutina(rutina.id) }
                        .padding(vertical = 12.dp)
                )
            }
        }

        OutlinedButton(onClick = onVolver, modifier = Modifier.fillMaxWidth()) {
            Text("Volver")
        }
    }
}