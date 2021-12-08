package com.vers1.tfila;

        import android.annotation.SuppressLint;
        import android.content.Intent;

        import androidx.annotation.RequiresApi;
        import androidx.appcompat.app.AppCompatActivity;

        import android.os.Build;
        import android.os.Bundle;
        import android.view.Menu;
        import android.view.MenuInflater;
        import android.view.MenuItem;
        import android.view.View;
        import android.widget.Toast;

public class EdotMizrach extends ActivityAncester {



    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edot_mizrach);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        tfilaApp app = (tfilaApp) getApplication();
        setTitle("עדות המזרח");
        centerTitle();
        OpeningMenu.wich_nosach = "עדות המזרח";
        findViewById(R.id.שחרית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "שחרית";
                Toast.makeText(getApplicationContext(), "סוף זמן תפילת שחרית-"+ app.info.zmanim.sof_tfila_hour +":"+app.info.zmanim.sof_tfila_minute+"\n"+
                                ",סוף זמן קריאת שמע-"  + app.info.zmanim.sof_shma_hour +":"+app.info.zmanim.sof_shma_minute
                        , Toast.LENGTH_LONG).show();                Intent intent = new Intent(EdotMizrach.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.מנחה).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "מנחה";
                Toast.makeText(getApplicationContext(), "ניתן להתחיל להתפלל מנחה: עד לשקיעה בשעה-" +app.info.zmanim.sunset_hour +":"+ app.info.zmanim.sunset_minute +"\n"+
                                "ובדיעבד עוד 13 וחצי דקות אחר כך",
                        Toast.LENGTH_LONG).show();
                Intent intent = new Intent(EdotMizrach.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.ערבית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "ערבית";
                Toast.makeText(getApplicationContext(), "צאת הכוכבים בשעה-"  +app.info.zmanim.tzet_hakohavim_hour +":"+ app.info.zmanim.tzet_hakohavim_minute
                                ,Toast.LENGTH_LONG).show();
                Intent intent = new Intent(EdotMizrach.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.ברכות).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "ברכות";
                Intent intent = new Intent(EdotMizrach.this, ChooseBrachot.class);
                startActivity(intent);
            }
        });
    }
}