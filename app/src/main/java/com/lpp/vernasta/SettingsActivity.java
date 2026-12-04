package com.lpp.vernasta;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.SeekBar;

public final class SettingsActivity extends Activity {
    private static final String PREFS = "vernasta_settings";

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_settings);

        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        CheckBox sound = findViewById(R.id.check_sound);
        SeekBar sensitivity = findViewById(R.id.seek_sensitivity);
        Button save = findViewById(R.id.button_save);

        sound.setChecked(prefs.getBoolean("sound_enabled", true));
        sensitivity.setProgress(prefs.getInt("sensitivity", 50));

        save.setOnClickListener(v -> {
            prefs.edit()
                .putBoolean("sound_enabled", sound.isChecked())
                .putInt("sensitivity", sensitivity.getProgress())
                .apply();
            finish();
        });
    }
}