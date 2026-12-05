package cl.duoc.nora.catalogo.data.network

import cl.duoc.nora.catalogo.data.model.Producto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ProductosApi {
    @GET("api/demo/mobile/productos")
    suspend fun listarProductos(
        @Query("categoria") categoria: String? = null
    ): Response<List<Producto>>

    // Se usa en el desafío final y en las pruebas del proyecto resuelto.
    @GET("api/demo/mobile/productos/{id}")
    suspend fun obtenerProducto(@Path("id") id: Int): Response<Producto>
}
