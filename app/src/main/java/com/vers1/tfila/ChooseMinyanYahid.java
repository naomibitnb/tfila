package com.vers1.tfila;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

public class ChooseMinyanYahid extends AppCompatActivity {
    static boolean minyan = false;
    static boolean yahid = false;
    Intent intent;


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home){
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_minyan_yahid);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);






        setTitle(OpeningMenu.wich_nosach+" "+OpeningMenu.wich_tfila+"                      " +
                "       ");
        findViewById(R.id.השמעה).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                minyan = false;
                yahid = true;
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                if (OpeningMenu.wich_nosach.equals("אשכנז"))
                {
                    switch (OpeningMenu.wich_tfila) {
                        case "שחרית":
                            Intent intent = new Intent(ChooseMinyanYahid.this,
                                    AshakenazShachritSound.class);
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
                if (OpeningMenu.wich_nosach.equals("מרוקאי"))
                {
                    switch (OpeningMenu.wich_tfila) {
//                        case "שחרית":
//                            Intent intent = new Intent(ChooseMinyanYahid.this,
//                                    .class);
//                            startActivity(intent);
//                            break;
//                        case "מנחה":
//                            Intent aintent = new Intent(ChooseMinyanYahid.this,
//                                    .class);
//                            startActivity(aintent);
//                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    MarocoArvitSound.class);
                            startActivity(sintent);
                            break;

                    }
                }
            }
        });
        findViewById(R.id.מניין).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                minyan = true;
                yahid = false;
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
                                    AshkenazMincha.class);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazArvit.class);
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
                else if (OpeningMenu.wich_nosach.equals("מרוקאי"))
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
                                    AshkenazMincha.class);
                            startActivity(aintent);
                            break;

                        case "ערבית":
                            Intent sintent = new Intent(ChooseMinyanYahid.this,
                                    AshkenazArvit.class);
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
            }
        });
    }
}