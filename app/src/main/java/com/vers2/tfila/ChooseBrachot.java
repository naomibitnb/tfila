package com.vers2.tfilati;

        import android.content.Intent;
        import android.os.Bundle;
        import android.view.View;
        import android.widget.Toast;

        import com.vers2.tfilati.Ashkenaz.AshkenazBirkatHamazon;
        import com.vers2.tfilati.Ashkenaz.AshkenazMenShalosh;
        import com.vers2.tfilati.EdotMizrach.EdotMizrachBirkatHamazon;
        import com.vers2.tfilati.EdotMizrach.EdotMizrachMenShalosh;
        import com.vers2.tfilati.SerializableClasses.DatesFromTable;
        import com.vers2.tfilati.SerializableClasses.MinyanYahidSound;

public class ChooseBrachot extends ActivityAncester {


    DatesFromTable datesFromTable;
    MinyanYahidSound minyanYahidSound;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose_brachot);
        datesFromTable = (DatesFromTable) getIntent().getSerializableExtra("datesFromTable");

        centerTitle();
        setTitle(datesFromTable.wich_nosach+" "+datesFromTable.wich_tfila);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        MinyanYahidSound minyanYahidSound = new MinyanYahidSound(false, true, true);


        findViewById(R.id.ברכת_המזון).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                switch (datesFromTable.wich_nosach) {
                    case "אשכנז": {
                        Intent intent = new Intent(ChooseBrachot.this, AshkenazBirkatHamazon.class);
                        intent.putExtra("nosach", datesFromTable.wich_nosach);
                        intent.putExtra("datesFromTable", datesFromTable);
                        intent.putExtra("minyanYahidSound", minyanYahidSound);

                        startActivity(intent);
                        break;
                    }
                    case "ספרד": {
                        Intent intent = new Intent(ChooseBrachot.this, AshkenazBirkatHamazon.class);
                        intent.putExtra("nosach", datesFromTable.wich_nosach);
                        intent.putExtra("datesFromTable", datesFromTable);
                        intent.putExtra("minyanYahidSound", minyanYahidSound);

                        startActivity(intent);
                        break;
                    }
                    case "עדות המזרח": {
                        Intent intent = new Intent(ChooseBrachot.this, EdotMizrachBirkatHamazon.class);
                        intent.putExtra("datesFromTable", datesFromTable);
                        intent.putExtra("minyanYahidSound", minyanYahidSound);

                        startActivity(intent);
                        break;
                    }
                    case "מרוקו": {
                        Intent intent = new Intent(ChooseBrachot.this, EdotMizrachBirkatHamazon.class);
                        intent.putExtra("datesFromTable", datesFromTable);
                        intent.putExtra("minyanYahidSound", minyanYahidSound);
                        startActivity(intent);
                        break;
                    }
                }
            }
        });
        findViewById(R.id.מעין_שלוש).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
                switch (datesFromTable.wich_nosach) {
                    case "אשכנז": {
                        Intent intent = new Intent(ChooseBrachot.this, AshkenazMenShalosh.class);
                        intent.putExtra("datesFromTable", datesFromTable);
                        intent.putExtra("minyanYahidSound", minyanYahidSound);
                        startActivity(intent);
                        break;
                    }
                    case "ספרד": {
                        Intent intent = new Intent(ChooseBrachot.this, AshkenazMenShalosh.class);
                        intent.putExtra("datesFromTable", datesFromTable);
                        intent.putExtra("minyanYahidSound", minyanYahidSound);
                        startActivity(intent);
                        break;
                    }
                    case "עדות המזרח": {
                        Intent intent = new Intent(ChooseBrachot.this, EdotMizrachMenShalosh.class);
                        intent.putExtra("datesFromTable", datesFromTable);
                        // No recording of this blessing yet in this version: text only.
                        intent.putExtra("minyanYahidSound", new MinyanYahidSound(false, true, false));
                        startActivity(intent);
                        break;
                    }
                    case "מרוקו": {
                        Intent intent = new Intent(ChooseBrachot.this, EdotMizrachMenShalosh.class);
                        intent.putExtra("datesFromTable", datesFromTable);
                        // No recording of this blessing yet in this version: text only.
                        intent.putExtra("minyanYahidSound", new MinyanYahidSound(false, true, false));
                        startActivity(intent);
                        break;
                    }
                }
            }
        });
        findViewById(R.id.בורא_נפשות).setOnClickListener(v -> {
            Intent intent = new Intent(ChooseBrachot.this, BoreNefashot.class);
            intent.putExtra("datesFromTable", datesFromTable);
            intent.putExtra("minyanYahidSound", minyanYahidSound);
            startActivity(intent);
        });
    }
}