package com.vers2.tfila.Introduction;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.Window;
import android.view.WindowManager;


import com.vers2.tfila.OpeningMenu;
import com.vers2.tfila.R;
import com.vers2.tfila.tfilaApp;

public class SplashScreen extends Activity {
    tfilaApp app;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //Remove title bar
        this.requestWindowFeature(Window.FEATURE_NO_TITLE);

//Remove notification bar
        this.getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_splash_screen);
        app = (tfilaApp) getApplication();

        new CountDownTimer(1000, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {

            }

            public void onFinish() {
                CheckIfFirstTime();
            }
        }.start();

    }


    private void CheckIfFirstTime(){
//        app.info.sp.edit().clear().apply();

        if(!app.info.sp.getBoolean("first", true)){
            Intent intent = new Intent(this, OpeningMenu.class);
            startActivity(intent);
            finish();
        }
        else{
            Intent intent = new Intent(this, Intro.class);
            startActivity(intent);
            finish();
        }
    }
}