package com.vers1.tfila;

import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class About extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);




        setContentView(R.layout.about);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

    }
}
