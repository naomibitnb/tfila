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

public class PartialTfilaChooseTfila  extends ActivityAncester {
    String noosach;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.partial_tfila_choose_tfila);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            noosach = extras.getString("noosach");
            setTitle(noosach);
        }
        centerTitle();
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("אשכנז                                   ");
        OpeningMenu.wich_nosach = "אשכנז";
        findViewById(R.id.שחרית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(PartialTfilaChooseTfila.this, CustomChooseTfilot.class);
                intent.putExtra("tfila", "שחרית");
                intent.putExtra("noosach", noosach);
                startActivity(intent);
            }
        });
        findViewById(R.id.מנחה).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                Intent intent = new Intent(PartialTfilaChooseTfila.this, CustomChooseTfilot.class);
                intent.putExtra("tfila", "מנחה");
                intent.putExtra("noosach", noosach);
                startActivity(intent);
            }
        });
        findViewById(R.id.ערבית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(PartialTfilaChooseTfila.this, CustomChooseTfilot.class);
                intent.putExtra("tfila", "ערבית");
                intent.putExtra("noosach", noosach);
                startActivity(intent);
            }
        });
    }
}
