package cl.duoc.nora.catalogo.ui

import cl.duoc.nora.catalogo.data.model.Producto

data class ProductosUiState(
    val cargando: Boolean = false,
    val productos: List<Producto> = emptyList(),
    val mensaje: String = "Pulsa Cargar productos para consultar NORA Core.",
    val esError: Boolean = false
)
