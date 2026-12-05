package cl.duoc.nora.catalogo.ui

import cl.duoc.nora.catalogo.data.model.Producto

data class DetalleUiState(
    val cargando: Boolean = false,
    val producto: Producto? = null,
    val mensaje: String = "",
    val esError: Boolean = false
)
