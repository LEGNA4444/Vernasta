# Arquitectura inicial

Vernasta empieza con una sola Activity Android escrita en Java.

- MainActivity.java: muestra la pantalla inicial de prueba.
- AndroidManifest.xml: declara la aplicación y su Activity lanzadora.
- app/build.gradle: configuración mínima necesaria para que Android Code Studio reconozca y construya el módulo Android.

No se incluyen bibliotecas de terceros, Kotlin, AppCompat ni frameworks de interfaz. Gradle y Android Gradle Plugin se usan únicamente como herramientas de construcción exigidas por el entorno Android Code Studio. La lógica del juego y los gráficos se incorporarán después de verificar esta base.
