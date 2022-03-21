package com.vers1.tfila;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

public class ZmanimScreen extends ActivityAncester {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_zmanim_screen);
        tfilaApp app = (tfilaApp) getApplication();
        centerTitle();

        setTitle(R.string.daily_times);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        TextView zricha = findViewById(R.id.zricha);
        zricha.setText(zricha.getText()+""+app.info.zmanim.sunrise_hour+":"+app.info.zmanim.getSunrise_minuteString());
        TextView sofShma = findViewById(R.id.sofShma);
        sofShma.setText(sofShma.getText()+""+app.info.zmanim.sof_shma_hour+":"+app.info.zmanim.getSof_shma_minuteString());
        TextView sofTfila = findViewById(R.id.sofTfila);
        sofTfila.setText(sofTfila.getText()+""+app.info.zmanim.sof_tfila_hour+":"+app.info.zmanim.getSof_tfila_minuteString());
        TextView hazot = findViewById(R.id.hazot);
        hazot.setText(hazot.getText()+""+app.info.zmanim.hazot_hayom_hour+":"+app.info.zmanim.getHazot_hayom_minuteString());
        TextView shkia = findViewById(R.id.shkia);
        shkia.setText(shkia.getText()+""+app.info.zmanim.sunset_hour+":"+app.info.zmanim.getSunset_minuteString());
        TextView tzetHakochavim = findViewById(R.id.tzetHakochavim);
        tzetHakochavim.setText(tzetHakochavim.getText()+""+app.info.zmanim.tzet_hakohavim_hour+":"+app.info.zmanim.getTzet_hakohavim_minuteString());
    }
}