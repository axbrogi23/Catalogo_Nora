package cl.duoc.nora.catalogo.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import cl.duoc.nora.catalogo.data.model.Producto
import java.text.NumberFormat
import java.util.Locale

@Composable
fun ProductosScreen(viewModel: ProductosViewModel) {
    var categoria by rememberSaveable { mutableStateOf("") }
    var idTexto by rememberSaveable { mutableStateOf("") }
    val estado = viewModel.uiState
    val detalle = viewModel.detalleState

    Scaffold { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Catálogo NORA", style = MaterialTheme.typography.headlineMedium)
            Text("Datos ficticios · API REST · precios en CLP")
            OutlinedTextField(
                value = categoria,
                onValueChange = { categoria = it },
                label = { Text("Categoría opcional") },
                placeholder = { Text("audio, accesorios o energia") },
                singleLine = true,
                enabled = !estado.cargando,
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = { viewModel.cargar(categoria) },
                enabled = !estado.cargando,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (estado.esError) "Reintentar" else "Cargar productos")
            }
            if (estado.cargando) CircularProgressIndicator()
            Text(
                text = estado.mensaje,
                color = if (estado.esError) MaterialTheme.colorScheme.error
                    else MaterialTheme.colorScheme.onSurface
            )

            // Desafío final: búsqueda por ID.
            OutlinedTextField(
                value = idTexto,
                onValueChange = { idTexto = it },
                label = { Text("ID de producto") },
                placeholder = { Text("1, 2, 3…") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                enabled = !detalle.cargando,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedButton(
                onClick = { viewModel.buscarPorId(idTexto) },
                enabled = !detalle.cargando,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Buscar producto")
            }
            if (detalle.cargando) CircularProgressIndicator()
            if (detalle.mensaje.isNotBlank()) {
                Text(
                    text = detalle.mensaje,
                    color = if (detalle.esError) MaterialTheme.colorScheme.error
                        else MaterialTheme.colorScheme.onSurface
                )
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // El detalle se muestra primero y la lista completa debajo.
                detalle.producto?.let { producto ->
                    item(key = "detalle-${producto.id}") {
                        ProductoCard(producto)
                    }
                }
                items(estado.productos, key = { it.id }) { producto ->
                    ProductoCard(producto)
                }
            }
        }
    }
}

@Composable
private fun ProductoCard(producto: Producto) {
    val precio = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL"))
        .apply { maximumFractionDigits = 0 }.format(producto.precio)

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(producto.nombre, style = MaterialTheme.typography.titleMedium)
            Text(producto.descripcion)
            Text("$precio CLP · ${producto.categoria}")
            Text(if (producto.stock == 0) "Sin stock" else "Stock: ${producto.stock}")
        }
    }
}
