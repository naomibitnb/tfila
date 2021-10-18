package com.vers1.tfila;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.preference.PreferenceManager;
import android.util.Log;

import org.jsoup.Jsoup;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

import javax.net.ssl.HttpsURLConnection;

public class tfilaApp extends Application {
    public UserInfoStore info;

    @Override
    public void onCreate() {
        super.onCreate();

        info = new UserInfoStore(this);
//        fetchZmanim();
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
}
