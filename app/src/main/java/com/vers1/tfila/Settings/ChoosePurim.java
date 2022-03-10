package com.vers1.tfila.Settings;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.vers1.tfila.ActivityAncester;

import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;

public class ChoosePurim extends ActivityAncester {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_purim);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();setTitle(R.string.which_purim);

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