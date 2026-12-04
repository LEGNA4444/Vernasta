# Vernasta architecture

## Separation of responsibilities

- **graphics**: OpenGL ES rendering and camera.
- **simulation**: world state and simulation time.
- **agents**: individual autonomous entities and decision logic.
- **evolution**: genomes, inheritance, mutation, and population management.
- **storage**: persistence and lineage records.

The simulation must not depend on OpenGL. Rendering reads simulation state but does not own it.

## First milestone

Render a minimal OpenGL ES 2.0 scene on Android. Then introduce a 3D mesh, camera controls, and a simulation update loop.
