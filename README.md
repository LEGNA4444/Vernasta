# Vernasta

Primera base Android de Vernasta: una aplicación Java nativa mínima que muestra un saludo.

## Decisiones actuales

- Java; no Kotlin.
- Android SDK nativo.
- Sin Gradle.
- Sin bibliotecas externas.
- Una sola Activity y un Manifest.
- La primera versión solo comprueba que la APK se pueda construir e instalar.

## Construcción directa

Se necesita un JDK, Android SDK (Platform y Build Tools), y las herramientas aapt2, d8, zipalign y apksigner.

Define ANDROID_SDK_ROOT o ANDROID_HOME con la ruta del SDK y ejecuta:

    chmod +x build.sh
    ./build.sh

La APK de depuración se genera en build/Vernasta-debug.apk.

El proyecto no usa archivos Gradle ni dependencias descargadas. El script llama directamente a las herramientas incluidas en el Android SDK.
