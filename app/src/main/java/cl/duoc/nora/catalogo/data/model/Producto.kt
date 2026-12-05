package cl.duoc.nora.catalogo.data.model

// Los nombres y tipos coinciden con las propiedades del JSON de NORA Core.
data class Producto(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val precio: Int,
    val categoria: String,
    val stock: Int
)
