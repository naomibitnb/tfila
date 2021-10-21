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

public class Maroco extends ActivityAncester {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maroco);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("מרוקו");
        centerTitle();
        OpeningMenu.wich_nosach = "מרוקאי";
        findViewById(R.id.שחרית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "שחרית";
                Toast.makeText(getApplicationContext(), "סוף זמן תפילת שחרית:11:30,סוף זמן קריאת שמע:9:16", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Maroco.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.מנחה).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "מנחה";

                Toast.makeText(getApplicationContext(), "ניתן להתחיל להתפלל מנחה: עד לשקיעה: " +
                                "ובדיעבד עוד 13 וחצי דקות אחר כך",
                        Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Maroco.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.ערבית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "ערבית";
                Toast.makeText(getApplicationContext(), "ניתן להתחיל להתפלל ערבית מ: עד ל: " +
                                "ובדיעבד עד",
                        Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Maroco.this, ChooseMinyanYahid.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.ברכות).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                OpeningMenu.wich_tfila = "ברכות";
                Intent intent = new Intent(Maroco.this, ChooseBrachot.class);
                startActivity(intent);
            }
        });
    }
}