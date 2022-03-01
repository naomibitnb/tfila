package com.vers1.tfila.Sfard;

import androidx.annotation.RequiresApi;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;

import com.vers1.tfila.ChooseMinyanYahid;
import com.vers1.tfila.ChooseWhichTfila;
import com.vers1.tfila.Enums.Noosach;
import com.vers1.tfila.Morocco.Maroco;
import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;
import com.vers1.tfila.tfilaApp;

public class Sfard extends ChooseWhichTfila {

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("ספרד");
        OpeningMenu.wich_nosach = "ספרד";
        OpeningMenu.current_noosach = Noosach.SFARD;
    }
}