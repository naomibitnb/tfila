package com.vers2.tfila.Sfard;

import android.os.Bundle;

import com.vers2.tfila.ChooseWhichTfila;

public class Sfard extends ChooseWhichTfila {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("ספרד");
        datesFromTable.wich_nosach = "ספרד";
    }
}