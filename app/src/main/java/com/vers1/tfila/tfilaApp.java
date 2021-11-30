package com.vers1.tfila;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.Build;
import android.preference.PreferenceManager;
import android.util.Log;

import androidx.annotation.RequiresApi;

import org.jsoup.Jsoup;
import org.shredzone.commons.suncalc.SunTimes;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.time.ZoneId;
import java.util.Date;
import java.util.Locale;

import javax.net.ssl.HttpsURLConnection;

public class tfilaApp extends Application {
    public UserInfoStore info;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onCreate() {
        super.onCreate();
        info = new UserInfoStore(this);
        CalcSunriseSunset();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void CalcSunriseSunset(){
        Date date = new Date();
        double lat = 31.78873306995603;
        double lng =     35.19855913869649;      // geolocation
        final ZoneId ALERT_TZ = ZoneId.of("Asia/Jerusalem");


        SunTimes times = SunTimes.compute()
                .on(date)       // set a date
                .at(lat, lng)   // set a location
                .timezone(ALERT_TZ)
                .execute();     // get the results
//        Log.i("Sunrise: ", String.valueOf(times.getRise()));
//        Log.i("Sunset: ", String.valueOf(times.getSet()));
        info.SetZmanim(times.getRise(), times.getSet());

    }


    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
    public void setLocale(Activity activity) {
        Locale locale = new Locale(info.sp.getString("lng", "IL"));
        Locale.setDefault(locale);
        Resources resources = activity.getResources();
        Configuration config = resources.getConfiguration();
        config.setLocale(locale);
        resources.updateConfiguration(config, resources.getDisplayMetrics());
    }
}
