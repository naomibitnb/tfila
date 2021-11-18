package com.vers1.tfila;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;

public class ChangeLanguage extends ActivityAncester {

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_language);
        setTitle(R.string.choose_language);
        centerTitle();

        tfilaApp app = (tfilaApp) getApplication();

        findViewById(R.id.engButton).setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
            public void onClick(View v) {

                app.info.sp.edit().putString("lng", "en").apply();
                app.setLocale(ChangeLanguage.this);
                Intent intent = new Intent(ChangeLanguage.this, MainActivity7.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.hebButton).setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
            public void onClick(View v) {

                app.info.sp.edit().putString("lng", "IL").apply();
                app.setLocale(ChangeLanguage.this);
                Intent intent = new Intent(ChangeLanguage.this, MainActivity7.class);
                startActivity(intent);

            }
        });
    }
}