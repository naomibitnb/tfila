package com.vers1.tfila;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class ControlLettersSize extends AppCompatActivity {
    static int size = 30;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_control_letters_size);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        findViewById(R.id.button0).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                size = 20;
                Intent intent = new Intent(ControlLettersSize.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button1).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                size = 30;
                Intent intent = new Intent(ControlLettersSize.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                size = 40;
                Intent intent = new Intent(ControlLettersSize.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button3).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                size = 55;
                Intent intent = new Intent(ControlLettersSize.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
    }
}