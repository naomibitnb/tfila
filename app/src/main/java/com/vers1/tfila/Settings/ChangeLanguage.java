package com.vers1.tfila.Settings;

import androidx.annotation.RequiresApi;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;

import com.vers1.tfila.ActivityAncester;
import com.vers1.tfila.R;
import com.vers1.tfila.tfilaApp;

public class ChangeLanguage extends ActivityAncester {
    tfilaApp app;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_language);
        centerTitle();setTitle(R.string.choose_language);


        app = (tfilaApp) getApplication();

        findViewById(R.id.engButton).setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
            public void onClick(View v) {

                app.info.sp.edit().putString("lng", "en").apply();
                app.setLocale(ChangeLanguage.this);
                Intent intent = new Intent(ChangeLanguage.this, SettingsMenu.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.hebButton).setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
            public void onClick(View v) {

                app.info.sp.edit().putString("lng", "IL").apply();
                app.setLocale(ChangeLanguage.this);
                Intent intent = new Intent(ChangeLanguage.this, SettingsMenu.class);
                startActivity(intent);

            }
        });
    }

    private void CheckIfLanguageDefined(){
        if(app.info.sp.getString("lng", "").equals("")){

        };
    }
}