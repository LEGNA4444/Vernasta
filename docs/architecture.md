# Arquitectura inicial

Vernasta se organiza en capas para que la simulación pueda evolucionar sin quedar acoplada a Android ni al renderizador.

## Capas

- **Activity:** ciclo de vida Android y superficie de dibujo.
- **Graphics:** OpenGL ES 2.0, cámara, shaders y representación visual.
- **Simulation:** estado del mundo y avance temporal.
- **Agents:** identidad y estado individual de cada habitante.
- **Evolution:** genética, herencia, mutación y selección (por implementar).
- **Storage:** partidas, memoria persistente y linajes (por implementar).

## Reglas de dependencia

1. `simulation`, `agents` y `evolution` no deben importar clases Android ni OpenGL.
2. `GameRenderer` representa el estado; no contiene reglas de decisión de los NPC.
3. El avance de la simulación debe poder probarse sin crear una Activity.
4. La persistencia debe versionar sus datos para permitir cambios futuros del modelo.

## Estado

El renderizador actual dibuja una geometría de prueba. `World` y `Agent` son esqueletos mínimos. La siguiente etapa es definir el estado espacial y el ciclo de actualización antes de introducir memoria, aprendizaje o evolución.
