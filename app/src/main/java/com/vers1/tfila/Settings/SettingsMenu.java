package com.vers1.tfila.Settings;
import android.content.Intent;
import android.os.Bundle;


import com.vers1.tfila.ActivityAncester;
import com.vers1.tfila.ChangeDates;
import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.Settings.PartialTfila.PartialTfilaChooseNoosach;
import com.vers1.tfila.R;
import com.vers1.tfila.ShortcutDefinition;
import com.vers1.tfila.ZmanimScreen;

public class SettingsMenu extends ActivityAncester {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_settings);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();setTitle(R.string.settings);

        findViewById(R.id.button1).setOnClickListener(v -> {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(SettingsMenu.this, ControlSound.class);
            startActivity(intent);
        });
        findViewById(R.id.button2).setOnClickListener(v -> {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(SettingsMenu.this, ControlLettersSize.class);
            startActivity(intent);
        });
        findViewById(R.id.button3).setOnClickListener(v -> {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(SettingsMenu.this, ChoosePurim.class);
            startActivity(intent);
        });
        findViewById(R.id.button4).setOnClickListener(v -> {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(SettingsMenu.this, PartialTfilaChooseNoosach.class);
            startActivity(intent);
        });
        findViewById(R.id.button5).setOnClickListener(v -> {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(SettingsMenu.this, ChangeDates.class);
            startActivity(intent);
        });
        findViewById(R.id.button6).setOnClickListener(v -> {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(SettingsMenu.this, ShortcutDefinition.class);
            startActivity(intent);
        });
        findViewById(R.id.language).setOnClickListener(v -> {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(SettingsMenu.this, ChangeLanguage.class);
            startActivity(intent);
        });
        findViewById(R.id.times).setOnClickListener(v -> {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(SettingsMenu.this, ZmanimScreen.class);
            startActivity(intent);
//        findViewById(R.id.button3).setOnClickListener(new View.OnClickListener() {
//            public void onClick(View v) {
////                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
//                Intent intent = new Intent(MainActivity7.this, MainActivity7.class);
//                startActivity(intent);
//            }
        });

    }
}
