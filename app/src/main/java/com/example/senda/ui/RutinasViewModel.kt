package com.example.senda.ui

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import com.example.senda.datos.AppDatabase
import com.example.senda.datos.Perfil
import com.example.senda.datos.Rutina
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RutinasViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    // Viene de la ruta "rutinas/{perfilId}"
    val perfilId: Long = checkNotNull(savedStateHandle["perfilId"])

    private val dao = AppDatabase.obtener(application).dao()

    var perfil by mutableStateOf<Perfil?>(null)
        private set

    val rutinas: StateFlow<List<Rutina>> = dao.observarRutinasDePerfil(perfilId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        viewModelScope.launch {
            perfil = dao.perfilPorId(perfilId)
        }
    }
}