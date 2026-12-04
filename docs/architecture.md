# Arquitectura inicial

Vernasta empieza deliberadamente con una sola Activity Android escrita en Java.

- MainActivity.java: punto de entrada y pantalla de prueba.
- AndroidManifest.xml: declara la aplicación y su Activity lanzadora.
- build.sh: compila Java, genera DEX, empaqueta y firma la APK usando directamente el Android SDK.

No hay Gradle, Kotlin, AppCompat ni bibliotecas externas. La lógica de juego, gráficos y menús se incorporarán después de confirmar que esta APK mínima se construye y arranca.
