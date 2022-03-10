package com.vers1.tfila;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.vers1.tfila.Ashkenaz.AshkenazArvitSound;
import com.vers1.tfila.Ashkenaz.AshkenazMinchaSound;
import com.vers1.tfila.Ashkenaz.AshkenazShachrit;
import com.vers1.tfila.EdotMizrach.EdotMizrachArvit;
import com.vers1.tfila.EdotMizrach.EdotMizrachMincha;
import com.vers1.tfila.EdotMizrach.EdotMizrachShachrit;
import com.vers1.tfila.Morocco.MarocoArvit;
import com.vers1.tfila.Morocco.MarocoMincha;
import com.vers1.tfila.Morocco.MarocoShachrit;
import com.vers1.tfila.Sfard.SfardArvit;
import com.vers1.tfila.Sfard.SfardMincha;
import com.vers1.tfila.Sfard.SfardShachrit;

public class ChooseMinyanYahid extends ActivityAncester {
    public static boolean minyan = false;
    public static boolean yahid = false;
    public static boolean sound = false;
    Intent intent;
    DatesFromTable datesFromTable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        datesFromTable = (DatesFromTable) getIntent().getSerializableExtra("datesFromTable");
        setContentView(R.layout.activity_choose_minyan_yahid);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);



        centerTitle();
        setTitle(datesFromTable.wich_nosach+" "+datesFromTable.wich_tfila);
        findViewById(R.id.השמעה).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                minyan = false;
                yahid = true;
                sound = true;
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                if (datesFromTable.wich_nosach.equals("אשכנז"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazShachrit.class);
                            intent.putExtra("datesFromTable", datesFromTable);
                            startActivity(intent);
                            break;
                        case "מנחה":
                            Intent aintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazMinchaSound.class);
                            aintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazArvitSound.class);
                            sintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(sintent);
                            break;

                    }
                }
                if (datesFromTable.wich_nosach.equals("ספרד"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    SfardShachrit.class);
                            intent.putExtra("datesFromTable", datesFromTable);
                            startActivity(intent);
                            break;
                        case "מנחה":
                            Intent aintent = new Intent(ChooseMinyanYahid.this,
                                    SfardMincha.class);
                            aintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    SfardArvit.class);
                            sintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(sintent);
                            break;

                    }
                }
                if (datesFromTable.wich_nosach.equals("מרוקו"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    MarocoShachrit.class);
                            intent.putExtra("datesFromTable", datesFromTable);
                            startActivity(intent);
                            break;
                        case "מנחה":
                            Intent aintent = new Intent(ChooseMinyanYahid.this,
                                    MarocoMincha.class);
                            aintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    MarocoArvit.class);
                            sintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(sintent);
                            break;

                    }
                }
                else if (datesFromTable.wich_nosach.equals("עדות המזרח"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachShachrit.class);
                            lintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachMincha.class);
                            intent.putExtra("datesFromTable", datesFromTable);
                            startActivity(intent);
                            break;
                        case "ערבית":
                            Intent dintent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachArvit.class);
                            dintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(dintent);
                            break;
                    }
                }
            }
        });
        findViewById(R.id.מניין).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                minyan = true;
                yahid = false;
                sound = false;

                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                if (datesFromTable.wich_nosach.equals("אשכנז"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent intent = new Intent(ChooseMinyanYahid.this, AshkenazShachrit.class);
                            intent.putExtra("datesFromTable", datesFromTable);
                            startActivity(intent);
                            break;
                        case "מנחה":
                            Intent aintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazMinchaSound.class);
                            aintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazArvitSound.class);
                            sintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(sintent);
                            break;

                    }
                }
                else if (datesFromTable.wich_nosach.equals("ספרד"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    SfardShachrit.class);
                            lintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent dintent = new Intent(ChooseMinyanYahid.this, SfardMincha.class);
                            dintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(dintent);
                            break;

                        case "ערבית":
                            Intent fintent = new Intent(ChooseMinyanYahid.this, SfardArvit.class);
                            fintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(fintent);
                            break;

                    }
                }
                else if (datesFromTable.wich_nosach.equals("עדות המזרח"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachShachrit.class);
                            lintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachMincha.class);
                            intent.putExtra("datesFromTable", datesFromTable);
                            startActivity(intent);
                            break;
                        case "ערבית":
                            Intent dintent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachArvit.class);
                            dintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(dintent);
                            break;
                    }
                }
                else if (datesFromTable.wich_nosach.equals("מרוקו"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    MarocoShachrit.class);
                            lintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    MarocoMincha.class);
                            intent.putExtra("datesFromTable", datesFromTable);
                            startActivity(intent);
                            break;
                        case "ערבית":
                            Intent dintent = new Intent(ChooseMinyanYahid.this,
                                    MarocoArvit.class);
                            dintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(dintent);
                            break;
                    }
                }
            }
        });
        findViewById(R.id.יחיד).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                yahid = true;
                minyan = false;
                sound = false;
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                if (datesFromTable.wich_nosach.equals("אשכנז"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent intent = new Intent(ChooseMinyanYahid.this, AshkenazShachrit.class);
                            intent.putExtra("datesFromTable", datesFromTable);
                            startActivity(intent);
                            break;
                        case "מנחה":
                            Intent aintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazMinchaSound.class);
                            aintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazArvitSound.class);
                            sintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(sintent);
                            break;

                    }
                }
                else if (datesFromTable.wich_nosach.equals("ספרד"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    SfardShachrit.class);
                            lintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent dintent = new Intent(ChooseMinyanYahid.this, SfardMincha.class);
                            dintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(dintent);
                            break;

                        case "ערבית":
                            Intent fintent = new Intent(ChooseMinyanYahid.this, SfardArvit.class);
                            fintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(fintent);
                            break;

                    }
                }
                else if (datesFromTable.wich_nosach.equals("עדות המזרח"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachShachrit.class);
                            lintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent dintent = new Intent(ChooseMinyanYahid.this, EdotMizrachMincha.class);
                            dintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(dintent);
                            break;

                        case "ערבית":
                            Intent fintent = new Intent(ChooseMinyanYahid.this, EdotMizrachArvit.class);
                            fintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(fintent);
                            break;

                    }
                }
                else if (datesFromTable.wich_nosach.equals("מרוקו"))
                {
                    switch (datesFromTable.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    MarocoShachrit.class);
                            lintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent dintent = new Intent(ChooseMinyanYahid.this, MarocoMincha.class);
                            dintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(dintent);
                            break;

                        case "ערבית":
                            Intent fintent = new Intent(ChooseMinyanYahid.this, MarocoArvit.class);
                            fintent.putExtra("datesFromTable", datesFromTable);
                            startActivity(fintent);
                            break;

                    }
                }
            }
        });
    }
}