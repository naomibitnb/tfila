package com.vers1.tfila;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class PartialTfilaChooseNoosach extends ActivityAncester {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.partial_tfila_choose_noosach);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("בחרית נוסח");
        centerTitle();
        findViewById(R.id.ספרד).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(PartialTfilaChooseNoosach.this, PartialTfilaChooseTfila.class);
                intent.putExtra("noosach", "ספרד");
                startActivity(intent);
            }
        });
        findViewById(R.id.אשכנז).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(PartialTfilaChooseNoosach.this, PartialTfilaChooseTfila.class);
                intent.putExtra("noosach", "אשכנז");
                startActivity(intent);
            }
        });
        findViewById(R.id.עדות_המזרח).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(PartialTfilaChooseNoosach.this, PartialTfilaChooseTfila.class);
                intent.putExtra("noosach", "עדות המזרח");
                startActivity(intent);
            }
        });
        findViewById(R.id.מרוקאי).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(PartialTfilaChooseNoosach.this, PartialTfilaChooseTfila.class);
                intent.putExtra("noosach", "מרוקו");
                startActivity(intent);
            }
        });
    }
}
