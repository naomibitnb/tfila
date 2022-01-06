package com.vers1.tfila;

import android.Manifest;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Criteria;
import android.location.Geocoder;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Looper;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class Location {
    LocationManager locationManager;
    LocationListener locationListener;
    Criteria criteria;
    final Looper looper = null;
    tfilaApp app;

    private float latitude = 31.78873306995603f;
    private float longitude = 35.19855913869649f;




    public Location(Application context){
        app = (tfilaApp) context;
        criteria = new Criteria();
        criteria.setAccuracy(Criteria.ACCURACY_FINE);
        criteria.setAltitudeRequired(false);
        criteria.setBearingRequired(false);
        criteria.setSpeedRequired(false);
        criteria.setCostAllowed(true);
        criteria.setHorizontalAccuracy(Criteria.ACCURACY_HIGH);
        criteria.setVerticalAccuracy(Criteria.ACCURACY_HIGH);
        locationInit();
    }

    private void locationInit() {
        locationManager = (LocationManager) app.getSystemService(Context.LOCATION_SERVICE);
        locationListener = location -> {
            Log.d("GGG", String.valueOf(location));

            Geocoder geocoder = new Geocoder(app, Locale.getDefault());
            try {
                List<Address> listAddresses = geocoder.getFromLocation(location.getLatitude(), location.getLongitude(), 1);

                if (listAddresses != null && listAddresses.size() > 0) {
                    float latitude = (float)listAddresses.get(0).getLatitude();
                    float longitude = (float)listAddresses.get(0).getLongitude();
                    setLongitude(longitude);
                    setLatitude(latitude);
                    Log.d("latitude", String.valueOf(latitude));
                    Log.d("longitude", String.valueOf(longitude));

                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        };
    }


    public void locationRequest(Activity activity) {
        if (ContextCompat.checkSelfPermission(app, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(activity, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        } else {
            locationManager.requestSingleUpdate(criteria, locationListener, looper);
        }
    }

    public void setLongitude(float longitude) {
        this.longitude = longitude;
    }

    public void setLatitude(float latitude) {
        this.latitude = latitude;
    }

    public float getLatitude() {
        return latitude;
    }

    public float getLongitude() {
        return longitude;
    }


}
