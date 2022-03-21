package com.vers1.tfila;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;

import androidx.annotation.RequiresApi;

import org.shredzone.commons.suncalc.SunTimes;

import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.TimeZone;

public class UserInfoStore {
    public int textSize;
    public float speed;
    public SharedPreferences sp;
    public Zmanim zmanim;
    private tfilaApp app;




    @RequiresApi(api = Build.VERSION_CODES.O)
    public UserInfoStore(Context context){
        app = (tfilaApp) context;
        sp = PreferenceManager.getDefaultSharedPreferences(context);
//        sp.edit().clear().apply();
        textSize = sp.getInt("text_size", 30);
        speed = sp.getFloat("speed", 1.0f);
        zmanim = new Zmanim();
        CalcSunriseSunset();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void updateLocation(float latitude, float longitude){
        CalcSunriseSunset();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void CalcSunriseSunset(){
        Date date = new Date();
        final ZoneId ALERT_TZ = TimeZone.getDefault().toZoneId();


        SunTimes times = SunTimes.compute()
                .on(date)       // set a date
                .at(app.location.getLatitude(), app.location.getLongitude())   // set a location
                .timezone(ALERT_TZ)
                .execute();     // get the results
        zmanim.SetZmanim(times.getRise(), times.getSet());
    }


}
