# Vernasta

Aplicación Android nativa escrita en Java, sin bibliotecas de terceros.

## Estado actual
- Activity Android conectada al ciclo de vida de la superficie gráfica.
- Renderizado 3D mediante OpenGL ES 2.0.
- Renderer independiente con shaders, buffers, cámara y matrices.
- Prueba gráfica: cubo multicolor con rotación continua.
- Sin Kotlin ni dependencias externas de aplicación.

La carpeta "App que si jala" contiene el proyecto generado y probado desde VS Android. El directorio app/ conserva el esqueleto Gradle anterior.

## Archivos principales
- MainActivity.java: crea la superficie OpenGL y administra pausa/reanudación.
- VernastaRenderer.java: geometría, shaders, proyección, transformaciones y dibujo.
- AndroidManifest.xml: declara el requisito de OpenGL ES 2.0.
