# Arquitectura actual

Vernasta usa Java nativo y APIs incluidas en Android. No utiliza motores ni bibliotecas gráficas externas.

## Capas
- Activity: crea la superficie OpenGL ES 2.0 y conecta su ciclo de vida con Android.
- Renderizador: implementa GLSurfaceView.Renderer y mantiene cámara, matrices, buffers y shaders.
- Geometría: cubo de prueba definido por vértices con posición y color.
- Bucle gráfico: actualiza la rotación usando el tiempo transcurrido entre cuadros, sin depender de una tasa fija de FPS.

## Siguiente trabajo
Sustituir la geometría de prueba por el mundo y las entidades de Vernasta; después incorporar entrada táctil, cámara de juego y lógica de simulación cuando sus reglas estén definidas.
