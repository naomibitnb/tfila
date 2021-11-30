package com.vers1.tfila;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;

import androidx.annotation.RequiresApi;

import org.shredzone.commons.suncalc.SunTimes;

import java.time.LocalTime;
import java.time.ZonedDateTime;

public class UserInfoStore {
    public int textSize;
    public float speed;
    public SharedPreferences sp;
    private String[] zmanim;

    private LocalTime sunrise;
    private LocalTime sunset;
    private int sunrise_hour;
    private int sunrise_minute;
    private int sunset_hour;
    private int sunset_minute;


    public UserInfoStore(Context context){
        sp = PreferenceManager.getDefaultSharedPreferences(context);
        textSize = sp.getInt("text_size", 30);
        speed = sp.getFloat("speed", 1.0f);
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void SetZmanim(ZonedDateTime newSunrise, ZonedDateTime newSunset){
        sunrise = newSunrise.toLocalTime();
        sunrise_hour = sunrise.getHour();
        sunrise_minute = sunrise.getMinute();
        sunset = newSunset.toLocalTime();
        sunset_hour = sunset.getHour();
        sunset_minute = sunset.getMinute();
    }
}
