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

        CheckBox ashkenaz_sfard_checkbox = findViewById(R.id.ashkenaz_sfard);
        CheckBox em_moroco_checkbox = findViewById(R.id.em_moroco);

        if(savedInstanceState!= null){
            ashkenaz_sfard_checkbox.setChecked(savedInstanceState.getBoolean("a_s_checked", false));
            em_moroco_checkbox.setChecked(savedInstanceState.getBoolean("a_s_checked", false));

        }


        findViewById(R.id.accept_button).setOnClickListener(v -> {
            FileDownloader fileDownloader = FileDownloader.getInstance();
            if(ashkenaz_sfard_checkbox.isChecked()){
                // todo: add check that hasn't been already downloaded before release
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