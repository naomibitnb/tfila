package com.vers2.tfilati.Settings.PartialTfila;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;

import com.vers2.tfilati.ActivityAncester;

import com.vers2.tfilati.OpeningMenu;
import com.vers2.tfilati.R;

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
            centerTitle();
            setTitle(noosach);
            OpeningMenu.wich_nosach = noosach;

        }

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();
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
