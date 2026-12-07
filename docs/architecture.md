# Arquitectura de Vernasta

Vernasta usa Java nativo y APIs incluidas en Android. No requiere un motor ni bibliotecas gráficas externas.

## Capas actuales
- **Activity:** administra la superficie OpenGL y el ciclo de vida de Android.
- **graphics/SpaceScene:** contiene la geometría del escenario espacial y genera un campo de estrellas reproducible.
- **VernastaRenderer:** carga buffers y shaders, mantiene cámara/proyección y dibuja escenario y nave.

## Capas previstas
- **simulation:** reloj y estado del mundo.
- **agents:** entidades y comportamiento de naves.
- **evolution:** herencia, mutaciones, generaciones y selección.
- **storage:** persistencia del ecosistema cuando la aplicación no está activa.

Las reglas de simulación no deben vivir dentro del renderer. Los agentes no deben depender de OpenGL.
