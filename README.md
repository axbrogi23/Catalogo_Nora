# Proyecto base · Catálogo NORA

La interfaz está preparada. El botón no realiza llamadas reales hasta completar los pasos 6 a 9 de la guía.

1. Extrae en una ruta corta, por ejemplo C:/clases/CatalogoNora.
2. Abre esta carpeta en Android Studio.
3. Selecciona Gradle JDK 17, SDK Platform 36 y Build Tools 35.0.0.
4. Sincroniza Gradle y ejecuta en Android API 24 o superior.

Dependencias Maven: https://nexus.tech-solutions.cl/repository/maven-public/
API pública: https://nora-core.tech-solutions.cl/api/demo/mobile/productos

No se requieren tokens. No se utiliza settings.xml de Maven: la configuración
está en settings.gradle.kts. Android Studio debe generar local.properties con
la ruta del SDK de TU computador. No compartas ese archivo.

Terminal PowerShell con JDK 17:

    .\gradlew.bat assembleDebug

La distribución de Gradle y el SDK se obtienen de sus distribuidores oficiales.
No se incluyen cachés ni archivos personales. Este proyecto no modifica la VPS.
