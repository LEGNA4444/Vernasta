package com.lpp.vernasta.simulation;

/**
 * Owns simulation state. It must not depend on Android or OpenGL classes.
 */
public final class World {
    private long tick;

    public void update(double deltaSeconds) {
        // Simulation systems will be updated here.
        tick++;
    }

    public long getTick() {
        return tick;
    }
}
