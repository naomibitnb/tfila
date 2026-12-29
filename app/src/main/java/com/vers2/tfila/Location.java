package com.vers2.tfilati;

import android.Manifest;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.SharedPreferences;
import android.location.Criteria;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.util.Log;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;


public class Location {
    LocationManager locationManager;
    LocationListener locationListener;
    Criteria criteria;
    final Looper looper = null;
    tfilaApp app;

    // Jerusalem, used until the phone's location is known.
    static final float DEFAULT_LATITUDE = 31.78873306995603f;
    static final float DEFAULT_LONGITUDE = 35.19855913869649f;
    private static final String PREF_LATITUDE = "last_latitude";
    private static final String PREF_LONGITUDE = "last_longitude";
    // About one kilometre; smaller moves do not change the times of day.
    private static final float MIN_CHANGE_DEGREES = 0.01f;

    private float latitude = DEFAULT_LATITUDE;
    private float longitude = DEFAULT_LONGITUDE;
    /** Called on the main thread after the times of day were recalculated for a new place. */
    public Runnable onLocationChanged;




    public Location(Application context){
        app = (tfilaApp) context;
        SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(context);
        latitude = sp.getFloat(PREF_LATITUDE, DEFAULT_LATITUDE);
        longitude = sp.getFloat(PREF_LONGITUDE, DEFAULT_LONGITUDE);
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
        locationListener = this::useLocation;
    }

    /** Stores a new place and recalculates the times of day for it. */
    private void useLocation(android.location.Location location) {
        if (location == null) return;
        float newLatitude = (float) location.getLatitude();
        float newLongitude = (float) location.getLongitude();
        if (Math.abs(newLatitude - latitude) < MIN_CHANGE_DEGREES
                && Math.abs(newLongitude - longitude) < MIN_CHANGE_DEGREES) {
            return;
        }
        setLatitude(newLatitude);
        setLongitude(newLongitude);
        PreferenceManager.getDefaultSharedPreferences(app).edit()
                .putFloat(PREF_LATITUDE, newLatitude)
                .putFloat(PREF_LONGITUDE, newLongitude)
                .apply();
        if (app.info != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            app.info.updateLocation(newLatitude, newLongitude);
        }
        if (onLocationChanged != null) {
            onLocationChanged.run();
        }
    }


    public void locationRequest(Activity activity) {
        if (ContextCompat.checkSelfPermission(app, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(activity, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        } else {
            try {
                // The last place the phone knows is available at once; a fresh fix may take a while.
                for (String provider : locationManager.getProviders(true)) {
                    useLocation(locationManager.getLastKnownLocation(provider));
                }
                locationManager.requestSingleUpdate(criteria, locationListener, looper);
            } catch (SecurityException | IllegalArgumentException e) {
                e.printStackTrace();
            }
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
