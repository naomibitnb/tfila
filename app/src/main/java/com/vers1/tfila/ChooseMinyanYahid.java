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
import com.vers1.tfila.Morocco.MarocoArvitSound;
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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_minyan_yahid);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);



        centerTitle();setTitle(OpeningMenu.wich_nosach+" "+OpeningMenu.wich_tfila);
        findViewById(R.id.השמעה).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                minyan = false;
                yahid = true;
                sound = true;
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                if (OpeningMenu.wich_nosach.equals("אשכנז"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazShachrit.class);
                            startActivity(intent);
                            break;
                        case "מנחה":
                            Intent aintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazMinchaSound.class);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazArvitSound.class);
                            startActivity(sintent);
                            break;

                    }
                }
                if (OpeningMenu.wich_nosach.equals("ספרד"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    SfardShachrit.class);
                            startActivity(intent);
                            break;
                        case "מנחה":
                            Intent aintent = new Intent(ChooseMinyanYahid.this,
                                    SfardMincha.class);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    SfardArvit.class);
                            startActivity(sintent);
                            break;

                    }
                }
                if (OpeningMenu.wich_nosach.equals("מרוקו"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    MarocoShachrit.class);
                            startActivity(intent);
                            break;
                        case "מנחה":
                            Intent aintent = new Intent(ChooseMinyanYahid.this,
                                    MarocoMincha.class);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    MarocoArvitSound.class);
                            startActivity(sintent);
                            break;

                    }
                }
                else if (OpeningMenu.wich_nosach.equals("עדות המזרח"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachShachrit.class);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachMincha.class);
                            startActivity(intent);
                            break;
                        case "ערבית":
                            Intent dintent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachArvit.class);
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
                if (OpeningMenu.wich_nosach.equals("אשכנז"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent intent = new Intent(ChooseMinyanYahid.this, AshkenazShachrit.class);
                            startActivity(intent);
                            break;
                        case "מנחה":
                            Intent aintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazMinchaSound.class);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazArvitSound.class);
                            startActivity(sintent);
                            break;

                    }
                }
                else if (OpeningMenu.wich_nosach.equals("ספרד"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    SfardShachrit.class);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent dintent = new Intent(ChooseMinyanYahid.this, SfardMincha.class);
                            startActivity(dintent);
                            break;

                        case "ערבית":
                            Intent fintent = new Intent(ChooseMinyanYahid.this, SfardArvit.class);
                            startActivity(fintent);
                            break;

                    }
                }
                else if (OpeningMenu.wich_nosach.equals("עדות המזרח"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachShachrit.class);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachMincha.class);
                            startActivity(intent);
                            break;
                        case "ערבית":
                            Intent dintent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachArvit.class);
                            startActivity(dintent);
                            break;
                    }
                }
                else if (OpeningMenu.wich_nosach.equals("מרוקו"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    MarocoShachrit.class);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    MarocoMincha.class);
                            startActivity(intent);
                            break;
                        case "ערבית":
                            Intent dintent = new Intent(ChooseMinyanYahid.this,
                                    MarocoArvit.class);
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
                if (OpeningMenu.wich_nosach.equals("אשכנז"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent intent = new Intent(ChooseMinyanYahid.this, AshkenazShachrit.class);
                            startActivity(intent);
                            break;
                        case "מנחה":
                            Intent aintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazMinchaSound.class);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazArvitSound.class);
                            startActivity(sintent);
                            break;

                    }
                }
                else if (OpeningMenu.wich_nosach.equals("ספרד"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    SfardShachrit.class);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent dintent = new Intent(ChooseMinyanYahid.this, SfardMincha.class);
                            startActivity(dintent);
                            break;

                        case "ערבית":
                            Intent fintent = new Intent(ChooseMinyanYahid.this, SfardArvit.class);
                            startActivity(fintent);
                            break;

                    }
                }
                else if (OpeningMenu.wich_nosach.equals("עדות המזרח"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    EdotMizrachShachrit.class);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent dintent = new Intent(ChooseMinyanYahid.this, EdotMizrachMincha.class);
                            startActivity(dintent);
                            break;

                        case "ערבית":
                            Intent fintent = new Intent(ChooseMinyanYahid.this, EdotMizrachArvit.class);
                            startActivity(fintent);
                            break;

                    }
                }
                else if (OpeningMenu.wich_nosach.equals("מרוקו"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent lintent = new Intent(ChooseMinyanYahid.this,
                                    MarocoShachrit.class);
                            startActivity(lintent);
                            break;
                        case "מנחה":
                            Intent dintent = new Intent(ChooseMinyanYahid.this, MarocoMincha.class);
                            startActivity(dintent);
                            break;

                        case "ערבית":
                            Intent fintent = new Intent(ChooseMinyanYahid.this, MarocoArvit.class);
                            startActivity(fintent);
                            break;

                    }
                }
            }
        });
    }
}