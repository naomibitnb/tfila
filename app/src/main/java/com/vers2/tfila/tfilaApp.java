package com.vers2.tfilati;

import android.app.Activity;
import android.app.Application;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;

import androidx.annotation.RequiresApi;

import java.util.Locale;

public class tfilaApp extends Application {
    public UserInfoStore info;
    public Location location;
    private PackageManager manager;
    public int versionCode;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onCreate() {
        super.onCreate();
        location = new Location(this);
        info = new UserInfoStore(this);
        manager = this.getPackageManager();
        try {
            versionCode = manager.getPackageInfo(this.getPackageName(), PackageManager.GET_ACTIVITIES).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void setLocale(Activity activity) {
        Locale locale = new Locale(info.sp.getString("lng", "IL"));
        Locale.setDefault(locale);
        Resources resources = activity.getResources();
        Configuration config = resources.getConfiguration();
        config.setLocale(locale);
        resources.updateConfiguration(config, resources.getDisplayMetrics());
    }
}
