package com.vers1.tfila;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

public class NosachMenu extends ActivityAncester {


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nosach_menu);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle(R.string.noosach);
        centerTitle();
        findViewById(R.id.ספרד).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                OpeningMenu.wich_nosach = "ספרד";
                Intent intent = new Intent(NosachMenu.this, Sfard.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.אשכנז).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                OpeningMenu.wich_nosach = "אשכנז";
                Intent intent = new Intent(NosachMenu.this, Ashkenaz.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.עדות_המזרח).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                OpeningMenu.wich_nosach = "עדות המזרח";
                Intent intent = new Intent(NosachMenu.this, EdotMizrach.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.מרוקו).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                OpeningMenu.wich_nosach = "מרוקו";
                Intent intent = new Intent(NosachMenu.this, Maroco.class);
                startActivity(intent);
            }
        });
    }

}