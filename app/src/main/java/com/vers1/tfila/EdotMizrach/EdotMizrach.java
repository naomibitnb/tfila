package com.vers1.tfila.EdotMizrach;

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

        import com.vers1.tfila.ActivityAncester;
        import com.vers1.tfila.ChooseBrachot;
        import com.vers1.tfila.ChooseMinyanYahid;
        import com.vers1.tfila.OpeningMenu;
        import com.vers1.tfila.R;
        import com.vers1.tfila.tfilaApp;

public class EdotMizrach extends ActivityAncester {



    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edot_mizrach);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        tfilaApp app = (tfilaApp) getApplication();
        centerTitle();setTitle("עדות המזרח");

        OpeningMenu.wich_nosach = "עדות המזרח";
        findViewById(R.id.שחרית).setOnClickListener(v -> {
            OpeningMenu.wich_tfila = "שחרית";
            Toast.makeText(getApplicationContext(), "סוף זמן תפילת שחרית-"+ app.info.zmanim.sof_tfila_hour +":"+app.info.zmanim.getSof_tfila_minuteString()+"\n"+
                            ",סוף זמן קריאת שמע-"  + app.info.zmanim.sof_shma_hour +":"+app.info.zmanim.getSof_shma_minuteString()
                    , Toast.LENGTH_LONG).show();
            Intent intent = new Intent(this, ChooseMinyanYahid.class);
            startActivity(intent);
        });
        findViewById(R.id.מנחה).setOnClickListener(v -> {
            OpeningMenu.wich_tfila = "מנחה";
            Toast.makeText(getApplicationContext(), "ניתן להתחיל להתפלל מנחה: עד לשקיעה בשעה-" +app.info.zmanim.sunset_hour +":"+ app.info.zmanim.getSunset_minuteString() +"\n"+
                            "ובדיעבד עוד 13 וחצי דקות אחר כך",
                    Toast.LENGTH_LONG).show();
            Intent intent = new Intent(this, ChooseMinyanYahid.class);
            startActivity(intent);
        });
        findViewById(R.id.ערבית).setOnClickListener(v -> {
            OpeningMenu.wich_tfila = "ערבית";
            Toast.makeText(getApplicationContext(), "צאת הכוכבים בשעה-"  +app.info.zmanim.tzet_hakohavim_hour +":"+ app.info.zmanim.getTzet_hakohavim_minuteString()
                            ,Toast.LENGTH_LONG).show();
            Intent intent = new Intent(this, ChooseMinyanYahid.class);
            startActivity(intent);
        });
        findViewById(R.id.ברכות).setOnClickListener(v -> {
            OpeningMenu.wich_tfila = "ברכות";
            Intent intent = new Intent(this, ChooseBrachot.class);
            startActivity(intent);
        });
    }


}