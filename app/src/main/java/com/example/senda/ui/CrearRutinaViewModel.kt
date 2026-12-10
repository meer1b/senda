package com.example.senda.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.room.withTransaction
import com.example.senda.datos.AppDatabase
import com.example.senda.datos.Pictogramas
import com.example.senda.datos.Rutina
import com.example.senda.datos.Tarea
import kotlinx.coroutines.launch

// Una tarea mientras se está editando: todavía no está en la base de datos
data class TareaBorrador(
    val nombre: String,
    val pictograma: String   // la clave, p. ej. "desayunar"
)

class CrearRutinaViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    // Viene de la ruta "crearRutina/{perfilId}"
    private val perfilId: Long = checkNotNull(savedStateHandle["perfilId"])

    private val db = AppDatabase.obtener(application)
    private val dao = db.dao()

    var nombreRutina by mutableStateOf("")
    var nombreTarea by mutableStateOf("")
    var pictogramaElegido by mutableStateOf<String?>(null)

    // El orden de esta lista es el orden de la rutina
    val tareas = mutableStateListOf<TareaBorrador>()

    var error by mutableStateOf<String?>(null)
        private set
    var guardando by mutableStateOf(false)
        private set

    fun elegirPictograma(clave: String) {
        pictogramaElegido = clave
        error = null
    }

    fun anadirTarea() {
        val clave = pictogramaElegido
        if (clave == null) {
            error = "Elige un pictograma para la tarea"
            return
        }
        // Si no escribes nombre, se usa el del pictograma
        val nombre = nombreTarea.trim().ifEmpty { Pictogramas.porClave(clave)?.nombre ?: clave }
        tareas.add(TareaBorrador(nombre, clave))
        nombreTarea = ""
        pictogramaElegido = null
        error = null
    }

    fun quitarTarea(indice: Int) {
        tareas.removeAt(indice)
    }

    fun guardar(onGuardada: () -> Unit) {
        // Si hay una tarea a medias con pictograma elegido, se añade antes de guardar
        if (pictogramaElegido != null) anadirTarea()

        val nombre = nombreRutina.trim()
        if (nombre.isEmpty()) {
            error = "Escribe un nombre para la rutina"
            return
        }
        if (tareas.isEmpty()) {
            error = "Añade al menos una tarea"
            return
        }
        if (guardando) return

        guardando = true
        error = null
        val lista = tareas.toList()

        viewModelScope.launch {
            // Todo o nada: si algo falla a mitad, no se guarda la rutina a medias
            db.withTransaction {
                val rutinaId = dao.insertarRutina(Rutina(nombre = nombre, perfilId = perfilId))
                dao.insertarTareas(
                    lista.mapIndexed { indice, t ->
                        Tarea(
                            nombre = t.nombre,
                            pictograma = t.pictograma,
                            orden = indice + 1,
                            rutinaId = rutinaId
                        )
                    }
                )
            }
            guardando = false
            onGuardada()
        }
    }
}