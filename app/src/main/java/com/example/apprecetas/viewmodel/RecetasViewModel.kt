package com.example.apprecetas.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.apprecetas.model.Receta

class RecetasViewModel : ViewModel() {

    private val recetas = listOf(
        Receta(1, "Tacos", "Tacos de carne al pastor con salsa, verdura, y papas a la francesa."),
        Receta(2, "Pizza de Carnes Frias", "Pizza con queso, pepperoni, jamon y salchicha."),
        Receta(3, "Hamburguesa Especial", "Hamburguesa con carne, verdura, quesillo, salchicha y tocino."),
        Receta(4, "Torta Gigante", "Torta de milanesa, pierna, quesillo, verdura y chipotle."),
        Receta(5, "Sushi California Roll", "Rollo de arroz cocido envuelto en alga nori y relleno de pepino, queso philadelphia y salmon.")
    )

    private val _recetaSeleccionada =
        MutableStateFlow<Receta?>(null)

    val recetaSeleccionada: StateFlow<Receta?> =
        _recetaSeleccionada

    fun obtenerRecetas() = recetas

    fun seleccionarReceta(id: Int) {
        _recetaSeleccionada.value =
            recetas.find { it.id == id }
    }
}