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
import com.vers1.tfila.ChooseWhichTfila;
import com.vers1.tfila.Enums.Noosach;
import com.vers1.tfila.Morocco.Maroco;
import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;
import com.vers1.tfila.tfilaApp;

public class Ashkenaz extends ChooseWhichTfila {

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("אשכנז");
        OpeningMenu.wich_nosach = "אשכנז";
        OpeningMenu.current_noosach = Noosach.ASHKENAZ;
    }
}