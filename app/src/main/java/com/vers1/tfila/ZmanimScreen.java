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
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        TextView zrichaTime = findViewById(R.id.zrichaTime);
        zrichaTime.setText(app.info.zmanim.sunrise_hour+":"+app.info.zmanim.getSunrise_minuteString());
        TextView sofShmaTime = findViewById(R.id.sofShmaTime);
        sofShmaTime.setText(app.info.zmanim.sof_shma_hour+":"+app.info.zmanim.getSof_shma_minuteString());
        TextView sofTfilaTime = findViewById(R.id.sofTfilaTime);
        sofTfilaTime.setText(app.info.zmanim.sof_tfila_hour+":"+app.info.zmanim.getSof_tfila_minuteString());
        TextView hazotTime = findViewById(R.id.hazotTime);
        hazotTime.setText(app.info.zmanim.hazot_hayom_hour+":"+app.info.zmanim.getHazot_hayom_minuteString());
        TextView shkiaTime = findViewById(R.id.shkiaTime);
        shkiaTime.setText(app.info.zmanim.sunset_hour+":"+app.info.zmanim.getSunset_minuteString());
        TextView tzetHakochavimTime = findViewById(R.id.tzetHakochavimTime);
        tzetHakochavimTime.setText(app.info.zmanim.tzet_hakohavim_hour+":"+app.info.zmanim.getTzet_hakohavim_minuteString());




    }
}