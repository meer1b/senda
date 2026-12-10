package com.example.senda.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.senda.datos.AppDatabase
import com.example.senda.datos.Rutina
import com.example.senda.datos.Tarea
import kotlinx.coroutines.launch

class DetalleRutinaViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    // Viene de la ruta "rutina/{rutinaId}"
    private val rutinaId: Long = checkNotNull(savedStateHandle["rutinaId"])

    private val dao = AppDatabase.obtener(application).dao()

    var rutina by mutableStateOf<Rutina?>(null)
        private set

    var tareas by mutableStateOf<List<Tarea>>(emptyList())
        private set

    init {
        viewModelScope.launch {
            rutina = dao.rutinaPorId(rutinaId)
            tareas = dao.tareasDeRutina(rutinaId)   // ya viene ordenado por "orden"
        }
    }
}