package com.vers1.tfila.Settings;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;

import com.vers1.tfila.ActivityAncester;

import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;
import com.vers1.tfila.tfilaApp;

import java.util.Objects;

public class ControlSound extends ActivityAncester {
    static float speed = 0f;
    static boolean with_sound;


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_control_sound);
        tfilaApp app = (tfilaApp) getApplicationContext();
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);

        if(savedInstanceState!= null){
            speed= savedInstanceState.getFloat("speed", 0f);
            with_sound = savedInstanceState.getBoolean("sound", Objects.equals(sp.getString("shortcut_tfilaType", "השמעה"), "השמעה"));
        }
        else{
            with_sound = Objects.equals(sp.getString("shortcut_tfilaType", "השמעה"), "השמעה");
        }

        CheckBox withSoundCheckbox = findViewById(R.id.check_with_sound);
        CheckBox withoutSoundCheckBox = findViewById(R.id.check_without_sound);

        if(with_sound){
            withSoundCheckbox.setChecked(true);
            withoutSoundCheckBox.setChecked(false);
        }else{
            withSoundCheckbox.setChecked(false);
            withoutSoundCheckBox.setChecked(true);
        }



        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();
        setTitle(R.string.sound_speed);

        findViewById(R.id.button1).setOnClickListener(v -> {
            speed = 1.45f;
        });
        findViewById(R.id.button2).setOnClickListener(v -> {
            speed = 1.0f;
        });
        findViewById(R.id.button3).setOnClickListener(v -> {
            speed = 0.75f;
        });
        findViewById(R.id.button4).setOnClickListener(v -> {
            speed = 3f;
        });
        withSoundCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                withoutSoundCheckBox.setChecked(!isChecked);
                with_sound = isChecked;
            }
        });
        withoutSoundCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                withSoundCheckbox.setChecked(!isChecked);
                with_sound = !isChecked;
            }
        });
        findViewById(R.id.accept).setOnClickListener(v->{
            SharedPreferences.Editor editor = sp.edit();
            if(speed != 0f){
                editor.putFloat("speed", speed);
            }
            if(with_sound){
                editor.putString("shortcut_tfilaType", "השמעה");
            }
            else{
                editor.putString("shortcut_tfilaType", "יחיד");
            }
            editor.apply();

            Intent intent = new Intent(ControlSound.this, OpeningMenu.class);
            startActivity(intent);
            finish();
        });
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState, @NonNull PersistableBundle outPersistentState) {
        super.onSaveInstanceState(outState, outPersistentState);
        outState.putFloat("speed", speed);
        outState.putBoolean("sound", with_sound);
    }
}