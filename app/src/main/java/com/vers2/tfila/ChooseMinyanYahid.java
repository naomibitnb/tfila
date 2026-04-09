package com.vers2.tfilati;

import android.content.Intent;
import android.os.Bundle;

import com.vers2.tfilati.SerializableClasses.DatesFromTable;
import com.vers2.tfilati.SerializableClasses.MinyanYahidSound;

public class ChooseMinyanYahid extends ActivityAncester {
    private Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DatesFromTable datesFromTable = (DatesFromTable) getIntent().getSerializableExtra("datesFromTable");
        setContentView(R.layout.activity_choose_minyan_yahid);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        centerTitle();
        setTitle(datesFromTable.wich_nosach+" "+ datesFromTable.wich_tfila);
        String className = getClassName(datesFromTable.wich_nosach, datesFromTable.wich_tfila);

        intent = null;
        try {
            intent = new Intent(ChooseMinyanYahid.this,
                    Class.forName(className));
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        intent.putExtra("datesFromTable", datesFromTable);


        findViewById(R.id.השמעה).setOnClickListener(v -> {
            StartActivityCaller(new MinyanYahidSound(false, true ,true));
        });
        findViewById(R.id.מניין).setOnClickListener(v -> {
            StartActivityCaller(new MinyanYahidSound(true, false ,false));
        });
        findViewById(R.id.יחיד).setOnClickListener(v -> {
            StartActivityCaller(new MinyanYahidSound(false, true ,false));
        });
    }

    private void StartActivityCaller(MinyanYahidSound minyanYahidSound){
        intent.putExtra("minyanYahidSound", minyanYahidSound);
        startActivity(intent);
    }

    public static String getClassName(String noosach, String tfila){
        switch (tfila){
            case "שחרית":
                OpeningMenu.wich_tfila = "שחרית";
                break;
            case "מנחה":
                OpeningMenu.wich_tfila = "מנחה";
                break;
            case "ערבית":
                OpeningMenu.wich_tfila = "ערבית";
                break;
        }

        switch(noosach){
            case "אשכנז":
                switch (tfila) {
                    case "שחרית":
                        return "com.vers2.tfilati.Ashkenaz.AshkenazShachrit";
                    case "מנחה":
                        return "com.vers2.tfilati.Ashkenaz.AshkenazMinchaSound";
                    case "ערבית":
                        return "com.vers2.tfilati.Ashkenaz.AshkenazArvitSound";
                }
            case "ספרד":
                switch (tfila) {
                    case "שחרית":
                        return "com.vers2.tfilati.Sfard.SfardShachrit";
                    case "מנחה":
                        return "com.vers2.tfilati.Sfard.SfardMincha";
                    case "ערבית":
                        return "com.vers2.tfilati.Sfard.SfardArvit";
                }
            case "עדות המזרח":
                switch (tfila) {
                    case "שחרית":
                        return "com.vers2.tfilati.EdotMizrach.EdotMizrachShachrit";
                    case "מנחה":
                        return "com.vers2.tfilati.EdotMizrach.EdotMizrachMincha";
                    case "ערבית":
                        return "com.vers2.tfilati.EdotMizrach.EdotMizrachArvit";
                }
            case "מרוקו":
                switch (tfila) {
                    case "שחרית":
                        return "com.vers2.tfilati.Morocco.MarocoShachrit";
                    case "מנחה":
                        return "com.vers2.tfilati.Morocco.MarocoMincha";
                    case "ערבית":
                        return "com.vers2.tfilati.Morocco.MarocoArvit";
                }
        }
        return "";
    }
}