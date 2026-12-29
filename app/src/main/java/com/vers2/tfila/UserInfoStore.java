package com.vers2.tfilati;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;

import androidx.annotation.RequiresApi;

import org.shredzone.commons.suncalc.SunTimes;

import java.time.ZoneId;
import java.util.Calendar;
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
        SunTimes times = sunTimes(app.location.getLatitude(), app.location.getLongitude());
        if (times.getRise() == null || times.getSet() == null) {
            // No sunrise or sunset today at this place (far north or south): use the default place.
            times = sunTimes(Location.DEFAULT_LATITUDE, Location.DEFAULT_LONGITUDE);
        }
        zmanim.SetZmanim(times.getRise(), times.getSet());
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private SunTimes sunTimes(double latitude, double longitude){
        // SunTimes looks for the first sunrise and sunset after the given moment,
        // so start from the beginning of today to get today's times.
        Calendar startOfDay = Calendar.getInstance();
        startOfDay.set(Calendar.HOUR_OF_DAY, 0);
        startOfDay.set(Calendar.MINUTE, 0);
        startOfDay.set(Calendar.SECOND, 0);
        startOfDay.set(Calendar.MILLISECOND, 0);
        final ZoneId ALERT_TZ = TimeZone.getDefault().toZoneId();
        return SunTimes.compute()
                .on(startOfDay.getTime())       // set a date
                .at(latitude, longitude)   // set a location
                .timezone(ALERT_TZ)
                .execute();     // get the results
    }

}
