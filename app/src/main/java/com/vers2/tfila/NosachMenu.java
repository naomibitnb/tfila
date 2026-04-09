package com.vers2.tfilati;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.vers2.tfilati.Ashkenaz.Ashkenaz;
import com.vers2.tfilati.EdotMizrach.EdotMizrach;
import com.vers2.tfilati.Morocco.Maroco;
import com.vers2.tfilati.SerializableClasses.DatesFromTable;
import com.vers2.tfilati.Sfard.Sfard;

public class NosachMenu extends ActivityAncester {

    DatesFromTable datesFromTable;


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