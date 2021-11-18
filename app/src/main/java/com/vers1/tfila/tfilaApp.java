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

    @Override
    public void onCreate() {
        super.onCreate();

        info = new UserInfoStore(this);
//        fetchZmanim();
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
        Log.i("Sunrise: ", String.valueOf(times.getRise()));
        Log.i("Sunset: ", String.valueOf(times.getSet()));
    }

    private void fetchZmanim() {
        DownloadTask task = new DownloadTask();
        String result;
        try {
            result = task.execute("https://www.yeshiva.org.il/calendar/YeshivaTimes.aspx?bgcolor=EFEFEF&place=156").get();
            info.SetZmanim(result.split(" "));
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public static class DownloadTask extends AsyncTask<String, Void, String> {
        @Override
        protected String doInBackground(String... urls) {
            String result = "";
            URL url;
            HttpsURLConnection urlConnection = null;
            try{
                url = new URL(urls[0]);
                urlConnection = (HttpsURLConnection) url.openConnection();
                InputStream in = urlConnection.getInputStream();
                InputStreamReader reader = new InputStreamReader(in);
                int data = reader.read();
                while(data!= -1){
                    char current = (char)data;
                    result+=current;
                    data = reader.read();
                }
                org.jsoup.nodes.Document doc = Jsoup.parse(result);
                org.jsoup.nodes.Element content = doc.getElementById("times5");
                assert content != null;
                return content.text();
            } catch (Exception e){
                e.printStackTrace();
                return "Failed";
            }
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
    public static void setLocale(Activity activity, String languageCode) {
        Locale locale = new Locale(languageCode);
        Locale.setDefault(locale);
        Resources resources = activity.getResources();
        Configuration config = resources.getConfiguration();
        config.setLocale(locale);
        resources.updateConfiguration(config, resources.getDisplayMetrics());
    }
}
