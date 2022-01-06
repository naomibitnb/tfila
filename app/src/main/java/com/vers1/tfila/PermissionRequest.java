package com.vers1.tfila;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Criteria;
import android.location.Geocoder;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class PermissionRequest extends ActivityAncester {
    tfilaApp app;
    Button button;



    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = new Intent(this, OpeningMenu.class);
        setContentView(R.layout.activity_permission_request);
        app = (tfilaApp) getApplication();
        if(!app.info.sp.getBoolean("first launch", true)){
            startActivity(intent);
            finish();
        }
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();
        button = findViewById(R.id.button);

        button.setOnClickListener(v -> {
            app.info.sp.edit().putBoolean("first launch", false).apply();
            app.location.locationRequest(this);
            startActivity(intent);
            finish();
        });

    }
}