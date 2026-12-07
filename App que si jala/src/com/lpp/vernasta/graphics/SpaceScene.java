package com.lpp.vernasta.graphics;

import java.util.Random;

/**
 * Escenario espacial reutilizable. La geometría no depende de OpenGL:
 * el renderer decide cómo subirla y dibujarla.
 */
public final class SpaceScene {
    private final float[] ship;
    private final float[] stars;

    public SpaceScene() {
        ship = createShip();
        stars = createStars(180, 0x56455241);
    }

    public float[] getShipVertices() {
        return ship;
    }

    public float[] getStarVertices() {
        return stars;
    }

    private float[] createShip() {
        // Formato por vértice: X, Y, Z, R, G, B, A.
        return new float[] {
            // Fuselaje superior
             0.00f, 0.16f,-1.65f, 0.18f,0.92f,0.76f,1,
            -0.38f, 0.10f, 0.55f, 0.08f,0.48f,0.43f,1,
             0.38f, 0.10f, 0.55f, 0.08f,0.48f,0.43f,1,

            // Fuselaje inferior
             0.00f,-0.16f,-1.35f, 0.06f,0.34f,0.34f,1,
             0.38f, 0.10f, 0.55f, 0.08f,0.48f,0.43f,1,
            -0.38f, 0.10f, 0.55f, 0.08f,0.48f,0.43f,1,

            // Ala izquierda
            -0.30f, 0.02f,-0.10f, 0.12f,0.58f,0.95f,1,
            -1.42f, 0.00f, 0.82f, 0.08f,0.30f,0.70f,1,
            -0.38f, 0.02f, 0.55f, 0.12f,0.58f,0.95f,1,

            // Ala derecha
             0.30f, 0.02f,-0.10f, 0.12f,0.58f,0.95f,1,
             0.38f, 0.02f, 0.55f, 0.12f,0.58f,0.95f,1,
             1.42f, 0.00f, 0.82f, 0.08f,0.30f,0.70f,1,

            // Estabilizador trasero izquierdo
            -0.25f, 0.04f, 0.42f, 0.95f,0.48f,0.16f,1,
            -0.78f, 0.02f, 1.12f, 0.72f,0.25f,0.12f,1,
            -0.18f, 0.02f, 0.72f, 0.95f,0.48f,0.16f,1,

            // Estabilizador trasero derecho
             0.25f, 0.04f, 0.42f, 0.95f,0.48f,0.16f,1,
             0.18f, 0.02f, 0.72f, 0.95f,0.48f,0.16f,1,
             0.78f, 0.02f, 1.12f, 0.72f,0.25f,0.12f,1,

            // Cabina
             0.00f, 0.20f,-0.95f, 0.72f,0.94f,1.00f,1,
            -0.17f, 0.14f,-0.18f, 0.18f,0.72f,0.92f,1,
             0.17f, 0.14f,-0.18f, 0.18f,0.72f,0.92f,1
        };
    }

    private float[] createStars(int count, long seed) {
        Random random = new Random(seed);
        float[] data = new float[count * 7];
        for (int i = 0; i < count; i++) {
            int p = i * 7;
            data[p] = (random.nextFloat() - 0.5f) * 22f;
            data[p + 1] = (random.nextFloat() - 0.5f) * 14f;
            data[p + 2] = -3f - random.nextFloat() * 17f;
            float brightness = 0.55f + random.nextFloat() * 0.45f;
            data[p + 3] = brightness * 0.78f;
            data[p + 4] = brightness * 0.88f;
            data[p + 5] = brightness;
            data[p + 6] = 1f;
        }
        return data;
    }
}