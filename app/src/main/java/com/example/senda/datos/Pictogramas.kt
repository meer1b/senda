package com.example.senda.datos

import androidx.annotation.DrawableRes
import com.example.senda.R

data class Pictograma(
    val clave: String,
    val nombre: String,
    @DrawableRes val recurso: Int
)

object Pictogramas {

    val todos: List<Pictograma> = listOf(
        Pictograma("desayunar", "Desayunar", R.drawable.picto_desayunar),
        Pictograma("vestirse", "Vestirse", R.drawable.picto_vestirse),
        Pictograma("dientes", "Lavarse los dientes", R.drawable.picto_dientes),
        Pictograma("mochila", "Mochila", R.drawable.picto_mochila),
        Pictograma("ducha", "Ducha", R.drawable.picto_ducha),
        Pictograma("comer", "Comer", R.drawable.picto_comer),
        Pictograma("dormir", "Dormir", R.drawable.picto_dormir),
        Pictograma("jugar", "Jugar", R.drawable.picto_jugar),
        Pictograma("bano", "Baño", R.drawable.picto_bano),
        Pictograma("manos", "Lavarse las manos", R.drawable.picto_manos),
        Pictograma("peinarse", "Peinarse", R.drawable.picto_peinarse),
        Pictograma("zapatos", "Zapatos", R.drawable.picto_zapatos),
        Pictograma("autobus", "Autobús", R.drawable.picto_autobus),
        Pictograma("colegio", "Colegio", R.drawable.picto_colegio),
        Pictograma("deberes", "Deberes", R.drawable.picto_deberes),
        Pictograma("cenar", "Cenar", R.drawable.picto_cenar),
        Pictograma("pijama", "Pijama", R.drawable.picto_pijama),
        Pictograma("medico", "Médico", R.drawable.picto_medico),
        Pictograma("merienda", "Merienda", R.drawable.picto_merienda),
        Pictograma("leer", "Leer", R.drawable.picto_leer)
    )

    fun porClave(clave: String): Pictograma? = todos.firstOrNull { it.clave == clave }
}