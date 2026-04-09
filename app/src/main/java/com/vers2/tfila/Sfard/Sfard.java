package com.vers2.tfilati.Sfard;

import android.os.Bundle;

import com.vers2.tfilati.ChooseWhichTfila;

public class Sfard extends ChooseWhichTfila {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("ספרד");
        datesFromTable.wich_nosach = "ספרד";
    }
}