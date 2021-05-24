package com.vers1.tfila;

import android.app.Application;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

public class tfilaApp extends Application {
    public UserInfoStore info;

    @Override
    public void onCreate() {
        super.onCreate();

        info = new UserInfoStore(this);
    }
}
