# Vernasta

Prototipo Android 3D en Java con OpenGL ES 2.0.

## Estado actual

Esta rama contiene la base compilable de la aplicación:
- Activity Android que aloja un `GLSurfaceView`.
- Renderizador OpenGL ES 2.0 con shaders.
- Paquetes separados para simulación y agentes.
- Configuración Gradle con Android Gradle Plugin 8.6.1.
- Construcción automática del APK de depuración mediante GitHub Actions.

El triángulo de prueba es únicamente una comprobación inicial del renderizador; todavía no representa el mundo definitivo ni los agentes evolutivos.

## Requisitos para compilar localmente

- JDK 17 para ejecutar Gradle/Android Gradle Plugin.
- Android SDK con Android 35 y Build Tools 35.0.0.
- Gradle 8.7 (el flujo de GitHub genera el Gradle Wrapper durante la compilación).

Abre la carpeta raíz del repositorio como proyecto Gradle/Android en el entorno que uses. La salida de depuración es:

`app/build/outputs/apk/debug/app-debug.apk`

## Obtener un APK desde GitHub

1. Abre la pestaña **Actions** del repositorio.
2. Ejecuta **Android build** con **Run workflow**, o espera a que termine después de un push.
3. Abre la ejecución completada.
4. Descarga el artefacto **vernasta-debug-apk**.

El APK de depuración es para pruebas. No es una versión firmada para publicar en una tienda.

## Arquitectura prevista

- `graphics/`: renderizado, cámara y shaders.
- `simulation/`: mundo, reloj y reglas físicas.
- `agents/`: estado, memoria y decisiones de los habitantes.
- `evolution/`: genética, herencia, mutaciones y población.
- `storage/`: persistencia, partidas y linajes.

La simulación debe permanecer independiente de Android y OpenGL. El renderizador lee el estado del mundo, pero no decide el comportamiento de los agentes.

Consulta [docs/architecture.md](docs/architecture.md).
