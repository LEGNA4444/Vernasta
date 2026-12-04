# Construcción sin Gradle

El proyecto usa las herramientas del Android SDK directamente.

Requisitos:
- JDK compatible con las herramientas instaladas.
- Android SDK Platform (API 24 o superior).
- Android SDK Build Tools con aapt2, d8, zipalign y apksigner.

Configura ANDROID_SDK_ROOT o ANDROID_HOME y ejecuta ./build.sh desde la raíz del repositorio.

El script selecciona la plataforma y Build Tools instaladas de mayor versión. Genera una APK firmada con una clave local de depuración en build/Vernasta-debug.apk.

La clave es solo para pruebas. No debe usarse para publicar una versión de producción.
