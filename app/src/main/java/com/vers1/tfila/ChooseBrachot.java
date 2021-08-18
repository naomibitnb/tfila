package com.vers1.tfila;

        import androidx.appcompat.app.AppCompatActivity;

        import android.annotation.SuppressLint;
        import android.content.Intent;
        import android.os.Bundle;
        import android.view.Menu;
        import android.view.MenuInflater;
        import android.view.MenuItem;
        import android.view.View;
        import android.widget.Toast;

public class ChooseBrachot extends AppCompatActivity {


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home){
            onBackPressed();
            return true;
        }
        else if(id == R.id.MainMenubutton){
            Intent intent = new Intent(ChooseBrachot.this,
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
        setContentView(R.layout.activity_choose_brachot);
        setTitle(OpeningMenu.wich_nosach+" "+OpeningMenu.wich_tfila+"                      " +
                "       ");
        findViewById(R.id.ברכת_המזון).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                if (OpeningMenu.wich_nosach.equals("אשכנז"))
                {
                    Intent intent = new Intent(ChooseBrachot.this, AshkenazBirkatHamazon.class);
                    startActivity(intent);
                }
                else if (OpeningMenu.wich_nosach.equals("ספרד"))
                {
                        Intent intent = new Intent(ChooseBrachot.this, AshkenazBirkatHamazon.class);
                        startActivity(intent);
                }
                else if (OpeningMenu.wich_nosach.equals("עדות המזרח"))
                {
                    Intent intent = new Intent(ChooseBrachot.this, EdotMizrachBirkatHamazon.class);
                    startActivity(intent);
                }
                else if (OpeningMenu.wich_nosach.equals("מרוקאי"))
                {
                    Intent intent = new Intent(ChooseBrachot.this, EdotMizrachBirkatHamazon.class);
                    startActivity(intent);
                }
            }
        });
        findViewById(R.id.מעין_שלוש).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                if (OpeningMenu.wich_nosach.equals("אשכנז"))
                {
                    Intent intent = new Intent(ChooseBrachot.this, AshkenazMenShalosh.class);
                    startActivity(intent);
                }
                else if (OpeningMenu.wich_nosach.equals("ספרד"))
                {
                    Intent intent = new Intent(ChooseBrachot.this, AshkenazMenShalosh.class);
                    startActivity(intent);
                }
                else if (OpeningMenu.wich_nosach.equals("עדות המזרח"))
                {
                    Intent intent = new Intent(ChooseBrachot.this, EdotMizrachMenShalosh.class);
                    startActivity(intent);
                }
                else if (OpeningMenu.wich_nosach.equals("מרוקאי"))
                {
                    Intent intent = new Intent(ChooseBrachot.this, EdotMizrachMenShalosh.class);
                    startActivity(intent);
                }
            }
        });
        findViewById(R.id.בורא_נפשות).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(ChooseBrachot.this, BoreNefashot.class);
                startActivity(intent);
            }
        });
    }
}