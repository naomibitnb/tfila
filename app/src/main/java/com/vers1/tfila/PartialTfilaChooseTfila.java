package com.vers1.tfila;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class PartialTfilaChooseTfila  extends AppCompatActivity {
    String noosach;

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home){
            onBackPressed();
            return true;
        }
        else if(id == R.id.MainMenubutton){
            Intent intent = new Intent(PartialTfilaChooseTfila.this,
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
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.partial_tfila_choose_tfila);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("אני תפילתי                                ");
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            noosach = extras.getString("noosach");
            //The key argument here must match that used in the other activity
        }

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("אשכנז                                   ");
        OpeningMenu.wich_nosach = "אשכנז";
        findViewById(R.id.שחרית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(PartialTfilaChooseTfila.this, CustomChooseTfilot.class);
                intent.putExtra("tfila", "שחרית");
                intent.putExtra("noosach", noosach);
                startActivity(intent);
            }
        });
        findViewById(R.id.מנחה).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {

                Intent intent = new Intent(PartialTfilaChooseTfila.this, CustomChooseTfilot.class);
                intent.putExtra("tfila", "מנחה");
                intent.putExtra("noosach", noosach);
                startActivity(intent);
            }
        });
        findViewById(R.id.ערבית).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(PartialTfilaChooseTfila.this, CustomChooseTfilot.class);
                intent.putExtra("tfila", "ערבית");
                intent.putExtra("noosach", noosach);
                startActivity(intent);
            }
        });
    }
}
