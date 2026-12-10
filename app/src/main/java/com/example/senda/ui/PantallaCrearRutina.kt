package com.example.senda.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.senda.datos.Pictogramas

@Composable
fun PantallaCrearRutina(
    onVolver: () -> Unit,
    vm: CrearRutinaViewModel = viewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Nueva rutina", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = vm.nombreRutina,
            onValueChange = { vm.nombreRutina = it },
            label = { Text("Nombre de la rutina") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // --- Tareas ya añadidas ---
        Text("Tareas de la rutina", style = MaterialTheme.typography.titleMedium)

        if (vm.tareas.isEmpty()) {
            Text("Todavía no has añadido tareas")
        }

        vm.tareas.forEachIndexed { indice, tarea ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("${indice + 1}.", style = MaterialTheme.typography.titleMedium)
                Pictogramas.porClave(tarea.pictograma)?.let { picto ->
                    Image(
                        painter = painterResource(picto.recurso),
                        contentDescription = tarea.nombre,
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color.White)
                    )
                }
                Text(tarea.nombre, modifier = Modifier.weight(1f))
                TextButton(onClick = { vm.quitarTarea(indice) }) { Text("Quitar") }
            }
        }

        // --- Añadir una tarea ---
        Text("Añadir tarea", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = vm.nombreTarea,
            onValueChange = { vm.nombreTarea = it },
            label = { Text("Nombre de la tarea (opcional)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Elige un pictograma")
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(Pictogramas.todos, key = { it.clave }) { picto ->
                val elegido = vm.pictogramaElegido == picto.clave
                val colorBorde =
                    if (elegido) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.outlineVariant

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .width(80.dp)
                        .clickable { vm.elegirPictograma(picto.clave) }
                ) {
                    Image(
                        painter = painterResource(picto.recurso),
                        contentDescription = picto.nombre,
                        modifier = Modifier
                            .size(72.dp)
                            .background(Color.White)
                            .border(if (elegido) 3.dp else 1.dp, colorBorde)
                    )
                    Text(
                        picto.nombre,
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center,
                        maxLines = 2
                    )
                }
            }
        }

        OutlinedButton(onClick = { vm.anadirTarea() }, modifier = Modifier.fillMaxWidth()) {
            Text("Añadir tarea")
        }

        vm.error?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = { vm.guardar(onVolver) },
            enabled = !vm.guardando,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar rutina")
        }

        OutlinedButton(onClick = onVolver, modifier = Modifier.fillMaxWidth()) {
            Text("Cancelar")
        }
    }
}