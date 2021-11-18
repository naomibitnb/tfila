package com.vers1.tfila;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ShortcutDefinition extends ActivityAncester {

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shortcut_definition);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle(R.string.partial_tfila);
        centerTitle();

        tfilaApp app = (tfilaApp) getApplicationContext();
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);

        final String[] noosach = {""};
        final String[] tfila = {""};
        final String[] tfilaType = {""};

        final Button ashkenaz = findViewById(R.id.ashkenaz);
        Button sfard = findViewById(R.id.sfard);
        Button edot_mizrach = findViewById(R.id.edot_mizrach);
        Button moroco = findViewById(R.id.moroco);
        Button shacharit = findViewById(R.id.shacharit);
        Button mincha = findViewById(R.id.mincha);
        Button arvit = findViewById(R.id.arvit);
        Button minyan = findViewById(R.id.minyan);
        Button yahid = findViewById(R.id.yahid);
        Button sound = findViewById(R.id.sound);

        final int tempColor = sound.getDrawingCacheBackgroundColor();
        final List<Button> noosachButtons = new ArrayList<>(Arrays.asList(ashkenaz, sfard, edot_mizrach, moroco));
        final List<Button> tfilaButtons = new ArrayList<>(Arrays.asList(shacharit, mincha, arvit));
        final List<Button> tfilaTypeButtons = new ArrayList<>(Arrays.asList(minyan, yahid, sound));

        for(final Button btn:noosachButtons){
            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    for(Button other_btn:noosachButtons){
                        other_btn.setBackgroundColor(Color.parseColor("#C5C5C5"));
                    }
                    btn.setBackgroundColor(Color.parseColor("#FFC107"));
                    noosach[0] = (String) btn.getText();
                    if(!noosach[0].equals("")&&!tfila[0].equals("")&&!tfilaType[0].equals("")){
                        findViewById(R.id.ishoor).setEnabled(true);
                    }
                }
            });
        }
        for(final Button btn:tfilaButtons){
            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    for(Button other_btn:tfilaButtons){
                        other_btn.setBackgroundColor(Color.parseColor("#C5C5C5"));
                    }
                    btn.setBackgroundColor(Color.parseColor("#FFC107"));
                    tfila[0] = (String) btn.getText();
                    if(!noosach[0].equals("")&&!tfila[0].equals("")&&!tfilaType[0].equals("")){
                        findViewById(R.id.ishoor).setEnabled(true);
                    }
                }
            });
        }
        for(final Button btn:tfilaTypeButtons){
            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    for(Button other_btn:tfilaTypeButtons){
                        other_btn.setBackgroundColor(Color.parseColor("#C5C5C5"));
                    }
                    btn.setBackgroundColor(Color.parseColor("#FFC107"));
                    tfilaType[0] = (String) btn.getText();
                    if(!noosach[0].equals("")&&!tfila[0].equals("")&&!tfilaType[0].equals("")){
                        findViewById(R.id.ishoor).setEnabled(true);
                    }
                }
            });
        }

        findViewById(R.id.ishoor).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if(!noosach[0].equals("")&&!tfila[0].equals("")&&!tfilaType[0].equals("")){
                    sp.edit().putString("shortcut_noosach", noosach[0])
                            .putString("shortcut_tfila", tfila[0])
                            .putString("shortcut_tfilaType", tfilaType[0])
                    .apply();
                }



                Intent intent = new Intent(ShortcutDefinition.this, OpeningMenu.class);
                startActivity(intent);
            }
        });










    }
}