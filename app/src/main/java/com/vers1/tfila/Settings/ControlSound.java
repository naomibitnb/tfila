package com.vers1.tfila.Settings;

import androidx.annotation.RequiresApi;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;

import com.vers1.tfila.ActivityAncester;
import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;
import com.vers1.tfila.tfilaApp;

public class ControlSound extends ActivityAncester {
    static float speed = 1.0f;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_control_sound);

        tfilaApp app = (tfilaApp) getApplicationContext();
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();setTitle(R.string.sound_speed);

        findViewById(R.id.button1).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                speed = 1.45f;
                SharedPreferences.Editor editor = sp.edit();
                editor.putFloat("speed", 1.45f);
                editor.apply();
                Intent intent = new Intent(ControlSound.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                speed = 1.0f;
                SharedPreferences.Editor editor = sp.edit();
                editor.putFloat("speed", 1.0f);
                editor.apply();
                Intent intent = new Intent(ControlSound.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button3).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                speed = 0.75f;
                SharedPreferences.Editor editor = sp.edit();
                editor.putFloat("speed", 0.75f);
                editor.apply();
                Intent intent = new Intent(ControlSound.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
//        findViewById(R.id.button4).setOnClickListener(new View.OnClickListener() {
//            public void onClick(View v) {
//                speed = 5f;
//                SharedPreferences.Editor editor = sp.edit();
//                editor.putFloat("speed", 5f);
//                editor.apply();
//                Intent intent = new Intent(ControlSound.this, OpeningMenu.class);
//                startActivity(intent);
//            }
//        });
    }
}