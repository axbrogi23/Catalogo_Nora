package cl.duoc.nora.catalogo.data.repository

import cl.duoc.nora.catalogo.data.model.Producto
import cl.duoc.nora.catalogo.data.network.ProductosApi
import cl.duoc.nora.catalogo.data.network.RetrofitClient
import retrofit2.HttpException
import java.io.IOException

class ProductosRepository(private val api: ProductosApi = RetrofitClient.api) {
    suspend fun listar(categoria: String? = null): List<Producto> {
        val filtro = categoria?.trim()?.takeIf { it.isNotEmpty() }
        val response = api.listarProductos(filtro)
        if (!response.isSuccessful) {
            throw HttpException(response)
        }
        return response.body() ?: throw IOException("El servidor respondió sin contenido JSON.")
    }

    // Desafío final: un 404 llega como HttpException y el ViewModel decide el mensaje.
    suspend fun obtener(id: Int): Producto {
        val response = api.obtenerProducto(id)
        if (!response.isSuccessful) {
            throw HttpException(response)
        }
        return response.body() ?: throw IOException("El servidor respondió sin contenido JSON.")
    }
}
