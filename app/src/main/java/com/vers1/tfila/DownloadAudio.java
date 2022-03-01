package com.vers1.tfila;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;

import com.vers1.tfila.Enums.Noosach;

public class DownloadAudio extends ActivityAncester {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_download_audio);
        tfilaApp tfilaApp = (tfilaApp) getApplication();
        SharedPreferences sp = tfilaApp.info.sp;

        CheckBox ashkenaz_sfard_checkbox = findViewById(R.id.ashkenaz_sfard);
        CheckBox em_moroco_checkbox = findViewById(R.id.em_moroco);





        findViewById(R.id.accept_button).setOnClickListener(v -> {
            FileDownloader fileDownloader = FileDownloader.getInstance();
            if(ashkenaz_sfard_checkbox.isChecked()){
                fileDownloader.downloadAshkenazAndSfard(this);
            }
            if(em_moroco_checkbox.isChecked()){
                if(!fileDownloader.checkIfDirectoryExists(this, Noosach.EM)){
                    fileDownloader.donwloadEMAndMoroco(this);
                }
            }

            Intent intent = new Intent(this, OpeningMenu.class);

            startActivity(intent);
            finish();
        });
    }


}