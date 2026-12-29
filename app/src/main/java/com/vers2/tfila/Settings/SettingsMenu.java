package com.vers2.tfilati.Settings;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;


import com.vers2.tfilati.ActivityAncester;
import com.vers2.tfilati.ChangeDates;
import com.vers2.tfilati.OpeningMenu;

import com.vers2.tfilati.DownloadAudio;
import com.vers2.tfilati.Settings.PartialTfila.PartialTfilaChooseNoosach;
import com.vers2.tfilati.R;
import com.vers2.tfilati.ShortcutDefinition;
import com.vers2.tfilati.ZmanimScreen;

public class SettingsMenu extends ActivityAncester {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_settings);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();setTitle(R.string.settings);

        findViewById(R.id.button1).setOnClickListener(v -> {
            Intent intent = new Intent(SettingsMenu.this, ControlSound.class);
            startActivity(intent);
        });
        findViewById(R.id.button2).setOnClickListener(v -> {
            Intent intent = new Intent(SettingsMenu.this, ControlLettersSize.class);
            startActivity(intent);
        });
        // The choice of Purim is asked on Purim itself; it can be changed here on those days only.
        findViewById(R.id.button3).setVisibility(OpeningMenu.purim_days ? View.VISIBLE : View.GONE);
        findViewById(R.id.button3).setOnClickListener(v -> {
            Intent intent = new Intent(SettingsMenu.this, ChoosePurim.class);
            startActivity(intent);
        });
        findViewById(R.id.button4).setOnClickListener(v -> {
            Intent intent = new Intent(SettingsMenu.this, PartialTfilaChooseNoosach.class);
            startActivity(intent);
        });
        findViewById(R.id.button5).setOnClickListener(v -> {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(SettingsMenu.this, ChangeDates.class);
            startActivity(intent);
        });
        findViewById(R.id.button6).setOnClickListener(v -> {
            Intent intent = new Intent(SettingsMenu.this, ShortcutDefinition.class);
            startActivity(intent);
        });
        findViewById(R.id.language).setOnClickListener(v -> {
            Intent intent = new Intent(SettingsMenu.this, ChangeLanguage.class);
            startActivity(intent);
        });
        findViewById(R.id.times).setOnClickListener(v -> {
            Intent intent = new Intent(SettingsMenu.this, ZmanimScreen.class);
            startActivity(intent);
        });
        findViewById(R.id.audio_download).setOnClickListener(v -> {
            Intent intent = new Intent(SettingsMenu.this, DownloadAudio.class);
            startActivity(intent);
        });

    }
}
