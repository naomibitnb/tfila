package com.vers2.tfilati.Settings;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.vers2.tfilati.ActivityAncester;

import com.vers2.tfilati.OpeningMenu;
import com.vers2.tfilati.R;
import com.vers2.tfilati.tfilaApp;

public class ChoosePurim extends ActivityAncester {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_purim);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();setTitle(R.string.which_purim);
        tfilaApp app = (tfilaApp) getApplication();


        findViewById(R.id.button1).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_purim = "purim_yerushalaim";
                app.info.sp.edit().putString("Purim", "purim_yerushalaim").apply();
                Intent intent = new Intent(ChoosePurim.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_purim = "purim_non_yerushalaim";
                app.info.sp.edit().putString("Purim", "purim_non_yerushalaim").apply();
                Intent intent = new Intent(ChoosePurim.this, OpeningMenu.class);
                startActivity(intent);
            }
        });
    }
}