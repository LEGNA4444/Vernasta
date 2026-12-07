package com.lpp.vernasta;
import android.app.Activity;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
public class MainActivity extends Activity {
    private GLSurfaceView surfaceView;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        surfaceView = new GLSurfaceView(this);
        surfaceView.setEGLContextClientVersion(2);
        surfaceView.setRenderer(new VernastaRenderer());
        surfaceView.setRenderMode(GLSurfaceView.RENDERMODE_CONTINUOUSLY);
        setContentView(surfaceView);
    }
    @Override protected void onPause() {
        super.onPause();
        if (surfaceView != null) surfaceView.onPause();
    }
    @Override protected void onResume() {
        super.onResume();
        if (surfaceView != null) surfaceView.onResume();
    }
}