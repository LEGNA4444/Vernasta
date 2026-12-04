# Construcción de Vernasta

## Configuración fijada

- Android Gradle Plugin: 8.6.1
- Gradle: 8.7
- JDK: 17
- Compile SDK: Android 35
- Build Tools: 35.0.0
- Java del código de la aplicación: Java 11
- Minimum SDK: Android 7.0 (API 24)
- Target SDK: Android 15 (API 35)

## APK de depuración

Desde la raíz del proyecto, con Android SDK y Gradle disponibles:

```sh
gradle wrapper --gradle-version 8.7 --distribution-type bin
./gradlew --no-daemon assembleDebug
```

El APK aparece en `app/build/outputs/apk/debug/app-debug.apk`.

El workflow `.github/workflows/android.yml` realiza estos pasos en un runner de GitHub y publica el APK como artefacto descargable. El wrapper se genera durante el workflow; no se almacena el JAR binario del wrapper en este repositorio.

## Diagnóstico

- Error de SDK: comprueba que Android 35 y Build Tools 35.0.0 estén instalados.
- Error de Java: el proceso Gradle/AGP requiere JDK 17; el código fuente puede seguir compilándose con compatibilidad Java 11.
- Error de descarga de dependencias: revisa la conexión y vuelve a ejecutar el workflow.
- Error de OpenGL en un dispositivo: verifica que el dispositivo admita OpenGL ES 2.0.

No se considera validada una compilación hasta que el job de GitHub Actions termine en verde y el artefacto se haya generado.
