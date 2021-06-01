package com.vers1.tfila;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;

import androidx.appcompat.app.AppCompatActivity;

public class TfilaSound extends AppCompatActivity {
    tfilaApp app = (tfilaApp) getApplicationContext();
    final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);
    float sound_speed = sp.getFloat("speed", 10.f);
}
