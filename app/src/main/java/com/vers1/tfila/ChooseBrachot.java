package com.vers1.tfila;

        import android.content.Intent;
        import android.os.Bundle;
        import android.view.View;
        import android.widget.Toast;

        import com.vers1.tfila.Ashkenaz.AshkenazBirkatHamazon;
        import com.vers1.tfila.Ashkenaz.AshkenazMenShalosh;
        import com.vers1.tfila.EdotMizrach.EdotMizrachBirkatHamazon;
        import com.vers1.tfila.EdotMizrach.EdotMizrachMenShalosh;

public class ChooseBrachot extends ActivityAncester {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_brachot);
        centerTitle();setTitle(OpeningMenu.wich_nosach+" "+OpeningMenu.wich_tfila);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        ChooseMinyanYahid.sound = true;

        findViewById(R.id.ברכת_המזון).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                if (OpeningMenu.wich_nosach.equals("אשכנז"))
                {
                    Intent intent = new Intent(ChooseBrachot.this, AshkenazBirkatHamazon.class);
                    intent.putExtra("nosach",OpeningMenu.wich_nosach);
                    startActivity(intent);
                }
                else if (OpeningMenu.wich_nosach.equals("ספרד"))
                {
                        Intent intent = new Intent(ChooseBrachot.this, AshkenazBirkatHamazon.class);
                        intent.putExtra("nosach",OpeningMenu.wich_nosach);
                        startActivity(intent);
                }
                else if (OpeningMenu.wich_nosach.equals("עדות המזרח"))
                {
                    Intent intent = new Intent(ChooseBrachot.this, EdotMizrachBirkatHamazon.class);
                    startActivity(intent);
                }
                else if (OpeningMenu.wich_nosach.equals("מרוקו"))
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
                else if (OpeningMenu.wich_nosach.equals("מרוקו"))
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