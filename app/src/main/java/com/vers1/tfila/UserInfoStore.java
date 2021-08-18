package com.vers1.tfila;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

public class UserInfoStore {
    public int textSize;
    public float speed;

    public UserInfoStore(Context context){
        SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(context);
        textSize = sp.getInt("text_size", 30);
        speed = sp.getFloat("speed", 1.0f);
    }
}
