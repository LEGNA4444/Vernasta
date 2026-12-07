# Vernasta

Juego/simulación Android nativo escrito en Java, sin bibliotecas de terceros.

## Estado actual
- Superficie gráfica OpenGL ES 2.0.
- Escenario espacial reutilizable en `graphics/SpaceScene.java`.
- Nave del jugador de geometría propia.
- Campo de estrellas determinista.
- Renderizado con shaders, buffers, cámara y matrices.
- Animación suave independiente de los FPS.

## Arquitectura prevista
La simulación de agentes, evolución y persistencia se mantendrá separada del renderizador. El renderizador solo dibuja el estado que recibe; no contiene reglas de IA.
