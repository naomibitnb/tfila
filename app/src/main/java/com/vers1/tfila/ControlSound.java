package com.vers1.tfila;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class ControlSound extends AppCompatActivity {
    static float speed = 1.0f;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_control_sound);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        findViewById(R.id.button1).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                speed = 1.45f;
                Intent intent = new Intent(ControlSound.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                speed = 1.0f;
                Intent intent = new Intent(ControlSound.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button3).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                speed = 0.75f;
                Intent intent = new Intent(ControlSound.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
    }
}