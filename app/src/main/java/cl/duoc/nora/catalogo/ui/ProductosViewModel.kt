package cl.duoc.nora.catalogo.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.nora.catalogo.data.repository.ProductosRepository
import com.google.gson.JsonParseException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class ProductosViewModel(
    private val repository: ProductosRepository = ProductosRepository()
) : ViewModel() {
    var uiState by mutableStateOf(ProductosUiState())
        private set

    var detalleState by mutableStateOf(DetalleUiState())
        private set

    fun cargar(categoria: String) {
        if (uiState.cargando) return
        uiState = ProductosUiState(cargando = true, mensaje = "Consultando NORA Core…")

        viewModelScope.launch {
            try {
                val productos = repository.listar(categoria)
                uiState = ProductosUiState(
                    productos = productos,
                    mensaje = if (productos.isEmpty()) {
                        "No hay productos para esa categoría."
                    } else {
                        "${productos.size} productos recibidos desde la API."
                    }
                )
            } catch (e: CancellationException) {
                throw e // Respeta la cancelación cuando se cierra la pantalla.
            } catch (e: HttpException) {
                mostrarError("El servidor respondió HTTP ${e.code()}. Intenta nuevamente.")
            } catch (e: JsonParseException) {
                mostrarError("La respuesta no coincide con el formato JSON esperado.")
            } catch (e: IOException) {
                mostrarError("No se pudo conectar. Revisa tu conexión e intenta nuevamente.")
            } catch (e: Exception) {
                mostrarError("No se pudo completar la consulta. Revisa la configuración.")
            }
        }
    }

    fun buscarPorId(texto: String) {
        if (detalleState.cargando) return

        // Validación local: no se llama a la API con un ID inválido.
        val id = texto.trim().toIntOrNull()
        if (id == null || id <= 0) {
            mostrarErrorDetalle("Ingresa un ID entero mayor que cero.")
            return
        }

        detalleState = DetalleUiState(cargando = true, mensaje = "Buscando producto $id…")

        viewModelScope.launch {
            try {
                val producto = repository.obtener(id)
                detalleState = DetalleUiState(producto = producto, mensaje = "Producto encontrado.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: HttpException) {
                if (e.code() == 404) {
                    mostrarErrorDetalle("Producto no encontrado.")
                } else {
                    mostrarErrorDetalle("El servidor respondió HTTP ${e.code()}. Intenta nuevamente.")
                }
            } catch (e: JsonParseException) {
                mostrarErrorDetalle("La respuesta no coincide con el formato JSON esperado.")
            } catch (e: IOException) {
                mostrarErrorDetalle("No se pudo conectar. Revisa tu conexión e intenta nuevamente.")
            } catch (e: Exception) {
                mostrarErrorDetalle("No se pudo completar la consulta. Revisa la configuración.")
            }
        }
    }

    private fun mostrarError(mensaje: String) {
        uiState = ProductosUiState(mensaje = mensaje, esError = true)
    }

    private fun mostrarErrorDetalle(mensaje: String) {
        detalleState = DetalleUiState(mensaje = mensaje, esError = true)
    }
}
