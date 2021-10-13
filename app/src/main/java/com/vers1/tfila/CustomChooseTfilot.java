package com.vers1.tfila;

import static java.lang.Character.isDigit;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;

import java.io.Console;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class CustomChooseTfilot extends AppCompatActivity {
    String noosach;
    String tfila;
    int textFile;
    List<String> headers = new ArrayList<>();


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home){
            onBackPressed();
            return true;
        }
        else if(id == R.id.MainMenubutton){
            Intent intent = new Intent(CustomChooseTfilot.this,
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



    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_custom_choose_tfilot);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle("אני תפילתי                                ");

        Bundle extras = getIntent().getExtras();
        noosach = extras.getString("noosach");
        tfila = extras.getString("tfila");
        textFile = getTfilaTextFile();
        readText();

        for (String header:headers) {
            ConstraintLayout myLayout = findViewById(R.id.checkboxes);

            CheckBox newCheckbox = new CheckBox(this);
            newCheckbox.setLayoutParams(new ConstraintLayout.LayoutParams(
                    ConstraintLayout.LayoutParams.MATCH_PARENT,
                    ConstraintLayout.LayoutParams.MATCH_PARENT));
            setMargins(newCheckbox, 0, 10, 0 , 0);
            newCheckbox.setText(header);
            newCheckbox.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
            myLayout.addView(newCheckbox);
        }

    }

    private void setMargins (View view, int left, int top, int right, int bottom) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams p = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            p.setMargins(left, top, right, bottom);
            view.requestLayout();
        }
    }

    private int getTfilaTextFile(){
        switch(noosach){
            case "אשכנז":
                switch(tfila){
                    case "שחרית":
                        return R.raw.a_a_shachrit_sound_cut;
                    case "מנחה":
                        return R.raw.a_mincha_sound_cut;
                    case "ערבית":
                        return R.raw.a_arvit_sound_cut;
                }
                break;
            case "ספרד":
                switch(tfila){
                    case "שחרית":
                        return R.raw.s_shachrit_yahid;
                    case "מנחה":
                        return R.raw.s_mincha_yahid;
                    case "ערבית":
                        return R.raw.s_arvit_yahid;
                }
                break;
            case "עדות המזרח":
                switch(tfila){
                    case "שחרית":
                        return R.raw.e_shacharit_yahid;
                    case "מנחה":
                        return R.raw.e_mincha_yahid;
                    case "ערבית":
                        return R.raw.e_arvit_yahid;
                }
                break;
            case "מרוקו":
                switch(tfila){
                    case "שחרית":
                        return R.raw.m_shachrit_yahid;
                    case "מנחה":
                        return R.raw.m_mincha_yahid;
                    case "ערבית":
                        return R.raw.m_arvit_yahid;
                }
                break;

        }
        return -1;
    }

    private void readText(){
        InputStream inputStream = getResources().openRawResource(textFile);
        try {
            int i = inputStream.read();
            while (i != -1) {
                char c = (char) i;
                if (c == '@') {
                    readHeader(inputStream);
                    continue;
                }

            }
            inputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void readHeader(InputStream inputStream) throws IOException {
        StringBuilder header = new StringBuilder();
        char c = (char)inputStream.read();
        while(c!='@'){
            header.append(c);
            c = (char)inputStream.read();
        }
        headers.add(header.toString());
    }

}