package com.vers2.tfilati.Settings;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;

import com.vers2.tfilati.ActivityAncester;

import com.vers2.tfilati.OpeningMenu;
import com.vers2.tfilati.R;
import com.vers2.tfilati.tfilaApp;

public class ControlLettersSize extends ActivityAncester {
//     ADDED BY ITTAI
//    static SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(OpeningMenu);
//    static int size = sp.getInt("font_size", 30);

    int size = 30;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_control_letters_size);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();setTitle(R.string.font_size);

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