package com.vers1.tfila;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

public class UserInfoStore {
    public int textSize;
    public float speed;
    public SharedPreferences sp;
    private String[] zmanim;

    public UserInfoStore(Context context){
        sp = PreferenceManager.getDefaultSharedPreferences(context);
        textSize = sp.getInt("text_size", 30);
        speed = sp.getFloat("speed", 1.0f);
    }

    public void SetZmanim(String[] newZmanim){
        zmanim = newZmanim;
    }
}
