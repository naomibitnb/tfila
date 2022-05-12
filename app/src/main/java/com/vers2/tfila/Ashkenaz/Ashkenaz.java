package com.vers2.tfila.Ashkenaz;

import android.os.Bundle;

import com.vers2.tfila.ChooseWhichTfila;

public class Ashkenaz extends ChooseWhichTfila {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setTitle("אשכנז");
        datesFromTable.wich_nosach = "אשכנז";
    }
}