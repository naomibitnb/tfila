package com.vers1.tfila;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

public class ControlSound extends ActivityAncester {
    static float speed = 1.0f;


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home){
            onBackPressed();
            return true;
        }
        else if(id == R.id.MainMenubutton){
            Intent intent = new Intent(ControlSound.this,
                    OpeningMenu.class);
            super.onOptionsItemSelected(item);
            startActivity(intent);
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    @SuppressLint("RestrictedApi")
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.simple_action_bar, menu);
        return true;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_control_sound);

        tfilaApp app = (tfilaApp) getApplicationContext();
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("בחירת מהירות השמעה");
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
    }
}