package com.vers1.tfila;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

public class ChoosePurim extends ActivityAncester {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_purim);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("בחירת פורים שאתה חוגג");
        centerTitle();
        findViewById(R.id.button1).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_purim = "purim_yerushalaim";
                Intent intent = new Intent(ChoosePurim.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_purim = "purim_non_yerushalaim";
                Intent intent = new Intent(ChoosePurim.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
    }
}