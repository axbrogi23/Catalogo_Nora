# Catálogo NORA

App Android que consulta en tiempo real el catálogo de productos de **NORA Core** (datos ficticios), muestra su precio en pesos chilenos y su stock, y permite filtrar por categoría o buscar un producto por su ID.

Proyecto de **DSY1105 · Desarrollo de Aplicaciones Móviles** (Duoc UC).

## Equipo

| Integrante | Rol |
|---|---|
| [Nombre integrante 1] | [Rol] |
| [Nombre integrante 2] | [Rol] |

- **Docente:** [Nombre del docente]
- **Socio formador:** NORA Core · Tech Solutions
- **Sede:** [Sede]

## Qué hace la app

- **Listar productos:** carga el catálogo completo desde la API.
- **Filtrar por categoría:** `audio`, `accesorios` o `energia`.
- **Buscar por ID:** muestra el detalle de un producto; si no existe, avisa con «Producto no encontrado».
- **Estados claros:** indicador de carga, lista vacía (sin error), «Sin stock» cuando el stock es 0, y mensajes de error con botón **Reintentar** si falla la conexión.

## Tecnologías

- **Kotlin** y **Jetpack Compose** (Material 3) para la interfaz
- **MVVM** con `ViewModel` y estado observable
- **Retrofit** + **Gson** para consumir la API REST
- **Corrutinas** (`viewModelScope`, funciones `suspend`) para no bloquear la interfaz
- **Gradle** (Kotlin DSL) con dependencias desde NORA Nexus

## Arquitectura

```
Botón → ProductosViewModel → ProductosRepository → Retrofit → NORA Core
```

La respuesta regresa por las mismas capas y termina en el estado que dibuja la pantalla.

```
app/src/main/java/cl/duoc/nora/catalogo/
├── MainActivity.kt
├── data/
│   ├── model/Producto.kt
│   ├── network/ProductosApi.kt, RetrofitClient.kt
│   └── repository/ProductosRepository.kt
└── ui/
    ├── ProductosScreen.kt
    ├── ProductosViewModel.kt
    ├── ProductosUiState.kt
    └── DetalleUiState.kt
```

## API utilizada

Base: `https://nora-core.tech-solutions.cl/` (pública, solo lectura, sin token).

| Consulta | Ruta |
|---|---|
| Listar | `GET /api/demo/mobile/productos` |
| Filtrar | `GET /api/demo/mobile/productos?categoria=audio` |
| Detalle | `GET /api/demo/mobile/productos/{id}` |

La colección de Postman para probarla está en `NORA-Core-Practica.postman_collection.json`.

## Cómo ejecutarlo

1. Clona el repositorio en una ruta corta, por ejemplo `C:/clases/CatalogoNora`.
2. En Android Studio elige **Open** y abre la carpeta que contiene `settings.gradle.kts` (no solo `app`).
3. En **Settings → Build Tools → Gradle**, selecciona **Gradle JDK 17**.
4. En **SDK Manager**, instala **Android SDK Platform 36** y **Build Tools 35.0.0**.
5. Sincroniza Gradle y ejecuta en un emulador o teléfono con **Android 7.0 (API 24) o superior** y conexión a internet.

Desde PowerShell, con JDK 17:

```
.\gradlew.bat assembleDebug
```

El APK de depuración queda en `app/build/outputs/apk/debug/app-debug.apk`.

> Android Studio genera su propio `local.properties` con la ruta del SDK de cada computador. No se sube al repositorio.

## Pruebas manuales realizadas

1. Categoría vacía → **Cargar productos**: se muestran 6 productos.
2. Categoría `audio`: se muestran 2 productos, uno «Sin stock».
3. Categoría `inexistente`: mensaje de lista vacía, sin error.
4. Sin conexión: mensaje de error y botón **Reintentar**; al volver la red, se recuperan los productos.
5. ID `1`: muestra el producto. ID `999`: «Producto no encontrado».

## Alcance

MVP académico probado en emulador Android; no está publicado en tiendas. Todos los datos son ficticios. La API es de solo lectura, por lo que la app no crea, edita ni elimina productos.
