package com.lpp.vernasta;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public final class VernastaRenderer implements GLSurfaceView.Renderer {
    private static final String TAG = "Vernasta";
    private static final int STRIDE = 7 * 4;
    private static final float[] CUBE = {
        -1,-1,1, .10f,.75f,.55f,1,  1,-1,1, .10f,.75f,.55f,1,  1,1,1, .10f,.75f,.55f,1,
        -1,-1,1, .10f,.75f,.55f,1,  1,1,1, .10f,.75f,.55f,1, -1,1,1, .10f,.75f,.55f,1,
        1,-1,-1, .75f,.25f,.20f,1, -1,-1,-1, .75f,.25f,.20f,1, -1,1,-1, .75f,.25f,.20f,1,
        1,-1,-1, .75f,.25f,.20f,1, -1,1,-1, .75f,.25f,.20f,1, 1,1,-1, .75f,.25f,.20f,1,
        -1,-1,-1, .20f,.40f,.95f,1, -1,-1,1, .20f,.40f,.95f,1, -1,1,1, .20f,.40f,.95f,1,
        -1,-1,-1, .20f,.40f,.95f,1, -1,1,1, .20f,.40f,.95f,1, -1,1,-1, .20f,.40f,.95f,1,
        1,-1,1, .95f,.65f,.15f,1, 1,-1,-1, .95f,.65f,.15f,1, 1,1,-1, .95f,.65f,.15f,1,
        1,-1,1, .95f,.65f,.15f,1, 1,1,-1, .95f,.65f,.15f,1, 1,1,1, .95f,.65f,.15f,1,
        -1,1,1, .70f,.30f,.85f,1, 1,1,1, .70f,.30f,.85f,1, 1,1,-1, .70f,.30f,.85f,1,
        -1,1,1, .70f,.30f,.85f,1, 1,1,-1, .70f,.30f,.85f,1, -1,1,-1, .70f,.30f,.85f,1,
        -1,-1,-1, .15f,.70f,.85f,1, 1,-1,-1, .15f,.70f,.85f,1, 1,-1,1, .15f,.70f,.85f,1,
        -1,-1,-1, .15f,.70f,.85f,1, 1,-1,1, .15f,.70f,.85f,1, -1,-1,1, .15f,.70f,.85f,1
    };
    private static final String VS =
        "uniform mat4 uMVPMatrix; attribute vec4 aPosition; attribute vec4 aColor;" +
        "varying vec4 vColor; void main(){ gl_Position=uMVPMatrix*aPosition; vColor=aColor; }";
    private static final String FS =
        "precision mediump float; varying vec4 vColor; void main(){ gl_FragColor=vColor; }";
    private final float[] projection=new float[16], view=new float[16], model=new float[16];
    private final float[] viewModel=new float[16], mvp=new float[16];
    private FloatBuffer vertices;
    private int program, positionHandle, colorHandle, matrixHandle;
    private long lastFrame;
    private float angle;

    @Override public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        GLES20.glClearColor(.035f,.055f,.05f,1f);
        GLES20.glEnable(GLES20.GL_DEPTH_TEST);
        ByteBuffer bb=ByteBuffer.allocateDirect(CUBE.length*4).order(ByteOrder.nativeOrder());
        vertices=bb.asFloatBuffer(); vertices.put(CUBE); vertices.position(0);
        int vertex=compile(GLES20.GL_VERTEX_SHADER,VS);
        int fragment=compile(GLES20.GL_FRAGMENT_SHADER,FS);
        if(vertex==0 || fragment==0) return;
        program=GLES20.glCreateProgram();
        GLES20.glAttachShader(program,vertex); GLES20.glAttachShader(program,fragment);
        GLES20.glLinkProgram(program);
        int[] status=new int[1]; GLES20.glGetProgramiv(program,GLES20.GL_LINK_STATUS,status,0);
        GLES20.glDeleteShader(vertex); GLES20.glDeleteShader(fragment);
        if(status[0]==0) {
            Log.e(TAG,"Error enlazando shaders: "+GLES20.glGetProgramInfoLog(program));
            GLES20.glDeleteProgram(program); program=0; return;
        }
        positionHandle=GLES20.glGetAttribLocation(program,"aPosition");
        colorHandle=GLES20.glGetAttribLocation(program,"aColor");
        matrixHandle=GLES20.glGetUniformLocation(program,"uMVPMatrix");
        Matrix.setLookAtM(view,0,0,0,5.5f,0,0,0,0,1,0);
        lastFrame=System.nanoTime();
    }
    @Override public void onSurfaceChanged(GL10 gl,int width,int height) {
        GLES20.glViewport(0,0,width,height);
        float ratio=(float)width/(float)Math.max(height,1);
        Matrix.frustumM(projection,0,-ratio,ratio,-1,1,2,20);
    }
    @Override public void onDrawFrame(GL10 gl) {
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT|GLES20.GL_DEPTH_BUFFER_BIT);
        if(program==0 || vertices==null) return;
        long now=System.nanoTime();
        float dt=Math.min((now-lastFrame)/1000000000.0f,.05f);
        lastFrame=now; angle+=42f*dt;
        Matrix.setIdentityM(model,0);
        Matrix.rotateM(model,0,angle,.7f,1f,.25f);
        Matrix.multiplyMM(viewModel,0,view,0,model,0);
        Matrix.multiplyMM(mvp,0,projection,0,viewModel,0);
        GLES20.glUseProgram(program);
        GLES20.glUniformMatrix4fv(matrixHandle,1,false,mvp,0);
        vertices.position(0);
        GLES20.glEnableVertexAttribArray(positionHandle);
        GLES20.glVertexAttribPointer(positionHandle,3,GLES20.GL_FLOAT,false,STRIDE,vertices);
        vertices.position(3);
        GLES20.glEnableVertexAttribArray(colorHandle);
        GLES20.glVertexAttribPointer(colorHandle,4,GLES20.GL_FLOAT,false,STRIDE,vertices);
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES,0,36);
        GLES20.glDisableVertexAttribArray(positionHandle);
        GLES20.glDisableVertexAttribArray(colorHandle);
    }
    private int compile(int type,String source) {
        int shader=GLES20.glCreateShader(type);
        GLES20.glShaderSource(shader,source); GLES20.glCompileShader(shader);
        int[] status=new int[1]; GLES20.glGetShaderiv(shader,GLES20.GL_COMPILE_STATUS,status,0);
        if(status[0]==0) {
            Log.e(TAG,"Error compilando shader: "+GLES20.glGetShaderInfoLog(shader));
            GLES20.glDeleteShader(shader); return 0;
        }
        return shader;
    }
}