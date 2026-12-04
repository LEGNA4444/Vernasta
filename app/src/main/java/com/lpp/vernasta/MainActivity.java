package com.lpp.vernasta;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public final class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView message = new TextView(this);
        message.setText("HOLA MUNDO\n\nVernasta está vivo.");
        message.setTextColor(Color.WHITE);
        message.setTextSize(28);
        message.setGravity(Gravity.CENTER);
        message.setBackgroundColor(Color.rgb(18, 24, 22));
        setContentView(message);
    }
}
