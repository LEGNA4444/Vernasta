package com.lpp.vernasta;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.util.Log;

import com.lpp.vernasta.graphics.SpaceScene;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public final class VernastaRenderer implements GLSurfaceView.Renderer {
    private static final String TAG = "Vernasta";
    private static final int STRIDE = 7 * 4;
    private static final String VS =
        "uniform mat4 uMVPMatrix;" +
        "attribute vec4 aPosition;" +
        "attribute vec4 aColor;" +
        "varying vec4 vColor;" +
        "void main(){ gl_Position=uMVPMatrix*aPosition; vColor=aColor; gl_PointSize=2.2; }";
    private static final String FS =
        "precision mediump float;" +
        "varying vec4 vColor;" +
        "void main(){ gl_FragColor=vColor; }";

    private final float[] projection = new float[16];
    private final float[] view = new float[16];
    private final float[] model = new float[16];
    private final float[] viewModel = new float[16];
    private final float[] mvp = new float[16];

    private SpaceScene scene;
    private FloatBuffer shipBuffer;
    private FloatBuffer starBuffer;
    private int program;
    private int positionHandle;
    private int colorHandle;
    private int matrixHandle;
    private long lastFrame;
    private float shipAngle;

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        GLES20.glClearColor(0.008f, 0.014f, 0.035f, 1f);
        GLES20.glEnable(GLES20.GL_DEPTH_TEST);

        scene = new SpaceScene();
        shipBuffer = makeBuffer(scene.getShipVertices());
        starBuffer = makeBuffer(scene.getStarVertices());

        int vertex = compile(GLES20.GL_VERTEX_SHADER, VS);
        int fragment = compile(GLES20.GL_FRAGMENT_SHADER, FS);
        if (vertex == 0 || fragment == 0) return;

        program = GLES20.glCreateProgram();
        GLES20.glAttachShader(program, vertex);
        GLES20.glAttachShader(program, fragment);
        GLES20.glLinkProgram(program);

        int[] status = new int[1];
        GLES20.glGetProgramiv(program, GLES20.GL_LINK_STATUS, status, 0);
        GLES20.glDeleteShader(vertex);
        GLES20.glDeleteShader(fragment);

        if (status[0] == 0) {
            Log.e(TAG, "Error enlazando shaders: " + GLES20.glGetProgramInfoLog(program));
            GLES20.glDeleteProgram(program);
            program = 0;
            return;
        }

        positionHandle = GLES20.glGetAttribLocation(program, "aPosition");
        colorHandle = GLES20.glGetAttribLocation(program, "aColor");
        matrixHandle = GLES20.glGetUniformLocation(program, "uMVPMatrix");

        Matrix.setLookAtM(view, 0, 0f, 2.8f, 7.2f, 0f, 0f, 0f, 0f, 1f, 0f);
        lastFrame = System.nanoTime();
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int width, int height) {
        GLES20.glViewport(0, 0, width, height);
        float ratio = (float) width / (float) Math.max(height, 1);
        Matrix.frustumM(projection, 0, -ratio, ratio, -1f, 1f, 2f, 35f);
    }

    @Override
    public void onDrawFrame(GL10 gl) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT | GLES20.GL_DEPTH_BUFFER_BIT);
        if (program == 0 || shipBuffer == null || starBuffer == null) return;

        long now = System.nanoTime();
        float delta = Math.min((now - lastFrame) / 1000000000.0f, 0.05f);
        lastFrame = now;
        shipAngle += 5f * delta;

        GLES20.glUseProgram(program);

        // Fondo estelar: permanece fijo mientras la nave gira.
        Matrix.setIdentityM(model, 0);
        draw(starBuffer, scene.getStarVertices().length / 7,
             GLES20.GL_POINTS, model);

        // Nave del jugador.
        Matrix.setIdentityM(model, 0);
        Matrix.rotateM(model, 0, (float) Math.sin(shipAngle) * 3f, 0f, 0f, 1f);
        Matrix.rotateM(model, 0, (float) Math.sin(shipAngle * 0.7f) * 5f, 0f, 1f, 0f);
        draw(shipBuffer, scene.getShipVertices().length / 7,
             GLES20.GL_TRIANGLES, model);
    }

    private void draw(FloatBuffer buffer, int count, int mode, float[] transform) {
        Matrix.multiplyMM(viewModel, 0, view, 0, transform, 0);
        Matrix.multiplyMM(mvp, 0, projection, 0, viewModel, 0);
        GLES20.glUniformMatrix4fv(matrixHandle, 1, false, mvp, 0);

        buffer.position(0);
        GLES20.glEnableVertexAttribArray(positionHandle);
        GLES20.glVertexAttribPointer(positionHandle, 3, GLES20.GL_FLOAT, false, STRIDE, buffer);

        buffer.position(3);
        GLES20.glEnableVertexAttribArray(colorHandle);
        GLES20.glVertexAttribPointer(colorHandle, 4, GLES20.GL_FLOAT, false, STRIDE, buffer);

        GLES20.glDrawArrays(mode, 0, count);
        GLES20.glDisableVertexAttribArray(positionHandle);
        GLES20.glDisableVertexAttribArray(colorHandle);
    }

    private FloatBuffer makeBuffer(float[] values) {
        ByteBuffer bytes = ByteBuffer.allocateDirect(values.length * 4);
        bytes.order(ByteOrder.nativeOrder());
        FloatBuffer buffer = bytes.asFloatBuffer();
        buffer.put(values);
        buffer.position(0);
        return buffer;
    }

    private int compile(int type, String source) {
        int shader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(shader, source);
        GLES20.glCompileShader(shader);
        int[] status = new int[1];
        GLES20.glGetShaderiv(shader, GLES20.GL_COMPILE_STATUS, status, 0);
        if (status[0] == 0) {
            Log.e(TAG, "Error compilando shader: " + GLES20.glGetShaderInfoLog(shader));
            GLES20.glDeleteShader(shader);
            return 0;
        }
        return shader;
    }
}