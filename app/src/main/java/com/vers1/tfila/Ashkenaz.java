package com.vers1.tfila;

import android.annotation.SuppressLint;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

public class Ashkenaz extends AppCompatActivity {

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home){
            onBackPressed();
            return true;
        }
        else if(id == R.id.MainMenubutton){
            Intent intent = new Intent(Ashkenaz.this,
                    OpeningMenu.class);
            super.onOptionsItemSelected(item);
            startActivity(intent);
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    @SuppressLint("RestrictedApi")
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.simple_action_bar, menu);
        return true;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main5);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("אשכנז                                   ");
        OpeningMenu.wich_nosach = "אשכנז";
        findViewById(R.id.שחרית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "שחרית";
                OpeningMenu.wich_nosach = "אשכנז";

                Toast.makeText(getApplicationContext(), "סוף זמן תפילת שחרית:11:30,סוף זמן קריאת שמע:9:16", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Ashkenaz.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.מנחה).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "מנחה";
                OpeningMenu.wich_nosach = "אשכנז";

                Toast.makeText(getApplicationContext(), "ניתן להתחיל להתפלל מנחה: עד לשקיעה: " +
                                "ובדיעבד עוד 13 וחצי דקות אחר כך",
                        Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Ashkenaz.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.ערבית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "ערבית";
                OpeningMenu.wich_nosach = "אשכנז";

                Toast.makeText(getApplicationContext(), "ניתן להתחיל להתפלל ערבית מ: עד ל: " +
                                "ובדיעבד עד",
                        Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Ashkenaz.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.ברכות).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "ברכות";
                OpeningMenu.wich_nosach = "אשכנז";
                Intent intent = new Intent(Ashkenaz.this, ChooseBrachot.class);
                startActivity(intent);
            }
        });
    }
}