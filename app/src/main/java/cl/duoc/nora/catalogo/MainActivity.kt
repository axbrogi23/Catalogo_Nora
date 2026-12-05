package cl.duoc.nora.catalogo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.nora.catalogo.ui.ProductosScreen
import cl.duoc.nora.catalogo.ui.ProductosViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                val productosViewModel: ProductosViewModel = viewModel()
                ProductosScreen(productosViewModel)
            }
        }
    }
}
