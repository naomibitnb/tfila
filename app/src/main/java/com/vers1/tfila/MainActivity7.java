package com.vers1.tfila;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import android.widget.Toolbar;


import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity7 extends ActivityAncester {

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home){
            onBackPressed();
            return true;
        }
        else if(id == R.id.MainMenubutton){
            Intent intent = new Intent(MainActivity7.this,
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

        setContentView(R.layout.activity_main7);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("הגדרות");
        centerTitle();
        findViewById(R.id.button1).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity7.this, ControlSound.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity7.this, ControlLettersSize.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button3).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity7.this, ChoosePurim.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button4).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity7.this, PartialTfilaChooseNoosach.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button5).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity7.this, ChooseZmanimArea.class);
                startActivity(intent);
            }
        });
//        findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
//            public void onClick(View v) {
////                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
//                Intent intent = new Intent(MainActivity7.this, ChangeDates.class);
//                startActivity(intent);
//            }
//        });
//        findViewById(R.id.button3).setOnClickListener(new View.OnClickListener() {
//            public void onClick(View v) {
////                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
//                Intent intent = new Intent(MainActivity7.this, MainActivity7.class);
//                startActivity(intent);
//            }
//        });
    }
}
