package com.vers1.tfila.Ashkenaz;

import android.content.Intent;

import androidx.annotation.RequiresApi;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.vers1.tfila.ActivityAncester;
import com.vers1.tfila.ChooseBrachot;
import com.vers1.tfila.ChooseMinyanYahid;
import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;
import com.vers1.tfila.tfilaApp;

public class Ashkenaz extends ActivityAncester {

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main5);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("אשכנז");
        centerTitle();
        tfilaApp app = (tfilaApp) getApplication();
        OpeningMenu.wich_nosach = "אשכנז";
        findViewById(R.id.שחרית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "שחרית";
                OpeningMenu.wich_nosach = "אשכנז";
                Toast.makeText(getApplicationContext(), "סוף זמן תפילת שחרית-"+ app.info.zmanim.sof_tfila_hour +":"+app.info.zmanim.getSof_tfila_minuteString()+"\n"+
                        ",סוף זמן קריאת שמע-"  + app.info.zmanim.sof_shma_hour +":"+app.info.zmanim.getSof_shma_minuteString()
                        , Toast.LENGTH_LONG).show();
                Intent intent = new Intent(Ashkenaz.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.מנחה).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "מנחה";
                OpeningMenu.wich_nosach = "אשכנז";
                Toast.makeText(getApplicationContext(), "ניתן להתחיל להתפלל מנחה: עד לשקיעה בשעה-" +app.info.zmanim.sunset_hour +":"+ app.info.zmanim.getSunset_minuteString() +"\n"+
                                "ובדיעבד עוד 13 וחצי דקות אחר כך",
                        Toast.LENGTH_LONG).show();
                Intent intent = new Intent(Ashkenaz.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.ערבית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "ערבית";
                OpeningMenu.wich_nosach = "אשכנז";
                Toast.makeText(getApplicationContext(), "צאת הכוכבים בשעה-"  +app.info.zmanim.tzet_hakohavim_hour +":"+ app.info.zmanim.getTzet_hakohavim_minuteString()
                        ,Toast.LENGTH_LONG).show();
                Intent intent = new Intent(Ashkenaz.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.ברכות).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "ברכות";
                OpeningMenu.wich_nosach = "אשכנז";
                Intent intent = new Intent(Ashkenaz.this, ChooseBrachot.class);
                startActivity(intent);
            }
        });
    }
}