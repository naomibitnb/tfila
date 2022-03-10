package com.vers1.tfila;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.RequiresApi;

import com.vers1.tfila.Ashkenaz.Ashkenaz;
import com.vers1.tfila.EdotMizrach.EdotMizrach;
import com.vers1.tfila.Morocco.Maroco;
import com.vers1.tfila.SerializableClasses.DatesFromTable;
import com.vers1.tfila.Sfard.Sfard;

public class NosachMenu extends ActivityAncester {

    DatesFromTable datesFromTable;


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        datesFromTable = (DatesFromTable) getIntent().getSerializableExtra("datesFromTable");
        setContentView(R.layout.activity_nosach_menu);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();setTitle(R.string.noosach);

        findViewById(R.id.ספרד).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                datesFromTable.wich_nosach = "ספרד";
                Intent intent = new Intent(NosachMenu.this, Sfard.class);
                intent.putExtra("datesFromTable", datesFromTable);
                startActivity(intent);
            }
        });
        findViewById(R.id.אשכנז).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                datesFromTable.wich_nosach = "אשכנז";
                Intent intent = new Intent(NosachMenu.this, Ashkenaz.class);
                intent.putExtra("datesFromTable", datesFromTable);
                startActivity(intent);
            }
        });
        findViewById(R.id.עדות_המזרח).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                datesFromTable.wich_nosach = "עדות המזרח";
                Intent intent = new Intent(NosachMenu.this, EdotMizrach.class);
                intent.putExtra("datesFromTable", datesFromTable);
                startActivity(intent);
            }
        });
        findViewById(R.id.מרוקו).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                datesFromTable.wich_nosach = "מרוקו";
                Intent intent = new Intent(NosachMenu.this, Maroco.class);
                intent.putExtra("datesFromTable", datesFromTable);
                startActivity(intent);
            }
        });
    }

}