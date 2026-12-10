package com.example.senda.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.senda.ui.PantallaCitas
import com.example.senda.ui.PantallaCrearRutina
import com.example.senda.ui.PantallaDetalleRutina
import com.example.senda.ui.PantallaPerfiles
import com.example.senda.ui.PantallaPictogramas
import com.example.senda.ui.PantallaRutinas

object Rutas {
    const val PERFILES = "perfiles"
    const val RUTINAS = "rutinas/{perfilId}"
    const val CREAR_RUTINA = "crearRutina/{perfilId}"
    const val DETALLE_RUTINA = "rutina/{rutinaId}"
    const val CITAS = "citas"
    const val PICTOGRAMAS = "pictogramas"

    fun rutinas(perfilId: Long) = "rutinas/$perfilId"
    fun crearRutina(perfilId: Long) = "crearRutina/$perfilId"
    fun detalleRutina(rutinaId: Long) = "rutina/$rutinaId"
}

@Composable
fun SendaNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Rutas.PERFILES) {

        composable(Rutas.PERFILES) {
            PantallaPerfiles(
                onAbrirPerfil = { perfilId -> navController.navigate(Rutas.rutinas(perfilId)) },
                onIrACitas = { navController.navigate(Rutas.CITAS) }
            )
        }

        composable(
            route = Rutas.RUTINAS,
            arguments = listOf(navArgument("perfilId") { type = NavType.LongType })
        ) {
            PantallaRutinas(
                onNuevaRutina = { perfilId -> navController.navigate(Rutas.crearRutina(perfilId)) },
                onAbrirRutina = { rutinaId -> navController.navigate(Rutas.detalleRutina(rutinaId)) },
                onVolver = { navController.popBackStack() }
            )
        }

        composable(
            route = Rutas.CREAR_RUTINA,
            arguments = listOf(navArgument("perfilId") { type = NavType.LongType })
        ) {
            PantallaCrearRutina(
                onVolver = { navController.popBackStack() }
            )
        }

        composable(
            route = Rutas.DETALLE_RUTINA,
            arguments = listOf(navArgument("rutinaId") { type = NavType.LongType })
        ) {
            PantallaDetalleRutina(
                onVolver = { navController.popBackStack() }
            )
        }

        composable(Rutas.CITAS) {
            PantallaCitas(
                onVolver = { navController.popBackStack() }
            )
        }

        composable(Rutas.PICTOGRAMAS) {
            PantallaPictogramas(
                onVolver = { navController.popBackStack() }
            )
        }
    }
}