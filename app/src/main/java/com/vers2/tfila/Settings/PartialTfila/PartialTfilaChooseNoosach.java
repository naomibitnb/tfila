package com.vers2.tfilati.Settings.PartialTfila;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.vers2.tfilati.ActivityAncester;
import com.vers2.tfilati.R;

public class PartialTfilaChooseNoosach extends ActivityAncester {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.partial_tfila_choose_noosach);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();
        setTitle("בחירת נוסח");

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
        findViewById(R.id.מרוקו).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(PartialTfilaChooseNoosach.this, PartialTfilaChooseTfila.class);
                intent.putExtra("noosach", "מרוקו");
                startActivity(intent);
            }
        });
    }
}
