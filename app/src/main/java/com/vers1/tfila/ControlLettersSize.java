package com.vers1.tfila;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

public class ControlLettersSize extends ActivityAncester {
//     ADDED BY ITTAI
//    static SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(OpeningMenu);
//    static int size = sp.getInt("font_size", 30);

    static int size = 30;


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home){
            onBackPressed();
            return true;
        }
        else if(id == R.id.MainMenubutton){
            Intent intent = new Intent(ControlLettersSize.this,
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
        setContentView(R.layout.activity_control_letters_size);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("בחירת גודל כתב");
        centerTitle();

        tfilaApp app = (tfilaApp) getApplicationContext();
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);

        int sssize = sp.getInt("text_size", 30);

        findViewById(R.id.button0).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                size = 20;
                SharedPreferences.Editor editor = sp.edit();
                editor.putInt("text_size", 20);
                editor.apply();
                Intent intent = new Intent(ControlLettersSize.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button1).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                size = 30;
                SharedPreferences.Editor editor = sp.edit();
                editor.putInt("text_size", 30);
                editor.apply();
                Intent intent = new Intent(ControlLettersSize.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                size = 40;
                SharedPreferences.Editor editor = sp.edit();
                editor.putInt("text_size", 40);
                editor.apply();
                Intent intent = new Intent(ControlLettersSize.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button3).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                size = 55;
                SharedPreferences.Editor editor = sp.edit();
                editor.putInt("text_size", 55);
                editor.apply();
                Intent intent = new Intent(ControlLettersSize.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
    }
}