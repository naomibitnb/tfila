package com.vers1.tfila;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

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
        setTitle(R.string.sound_speed);
        centerTitle();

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