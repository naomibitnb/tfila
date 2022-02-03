package com.vers1.tfila;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.RequiresApi;

public abstract class ChooseWhichTfila extends ActivityAncester{
    protected Intent intent;
    protected tfilaApp app;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_which_tfila);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();
        app = (tfilaApp) getApplication();
        intent = new Intent(this, ChooseMinyanYahid.class);
        setButtons();
    }


    protected void setButtons(){
        findViewById(R.id.שחרית).setOnClickListener(v -> {
            OpeningMenu.wich_tfila = "שחרית";
            Toast.makeText(getApplicationContext(), "סוף זמן תפילת שחרית-"+ app.info.zmanim.sof_tfila_hour +":"+app.info.zmanim.getSof_tfila_minuteString()+"\n"+
                            ",סוף זמן קריאת שמע-"  + app.info.zmanim.sof_shma_hour +":"+app.info.zmanim.getSof_shma_minuteString()
                    , Toast.LENGTH_LONG).show();
            startActivity(intent);
        });
        findViewById(R.id.מנחה).setOnClickListener(v -> {
            OpeningMenu.wich_tfila = "מנחה";
            Toast.makeText(getApplicationContext(), "ניתן להתחיל להתפלל מנחה: עד לשקיעה בשעה-" +app.info.zmanim.sunset_hour +":"+ app.info.zmanim.getSunset_minuteString() +"\n"+
                            "ובדיעבד עוד 13 וחצי דקות אחר כך",
                    Toast.LENGTH_LONG).show();
            startActivity(intent);
        });
        findViewById(R.id.ערבית).setOnClickListener(v -> {
            OpeningMenu.wich_tfila = "ערבית";
            Toast.makeText(getApplicationContext(), "צאת הכוכבים בשעה-"  +app.info.zmanim.tzet_hakohavim_hour +":"+ app.info.zmanim.getTzet_hakohavim_minuteString()
                    ,Toast.LENGTH_LONG).show();
            startActivity(intent);
        });
        findViewById(R.id.ברכות).setOnClickListener(v -> {
            OpeningMenu.wich_tfila = "ברכות";
            startActivity(new Intent(this, ChooseBrachot.class));
        });
    }
}
