package com.vers1.tfila;

import static java.lang.Character.isDigit;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class CustomChooseTfilot extends ActivityAncester {
    String noosach;
    String tfila;
    int textFile;
    List<String> headers = new ArrayList<>();
    List<Boolean> checked = new ArrayList<>();
    tfilaApp app;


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
        app = (tfilaApp) getApplication();
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        Bundle extras = getIntent().getExtras();
        noosach = extras.getString("noosach");
        tfila = extras.getString("tfila");
        setTitle(noosach+" "+tfila);
        centerTitle();
        textFile = getTfilaTextFile();
        readText();
        setCurrentTfilaText();
        addCheckboxes();
        setButtonCallback();
    }

    public void setButtonCallback(){
        findViewById(R.id.saveCustomTfila).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                for(String header: headers){
                    app.info.sp.edit().putBoolean(noosach+tfila+header, checked.get(headers.indexOf(header))).apply();
                    Intent intent = new Intent(CustomChooseTfilot.this,
                            OpeningMenu.class);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }

    public void setCurrentTfilaText(){
        TextView textView = findViewById(R.id.currentTfila);
        String text = "כעת התפילה שלך תכלול:\n";
        for(int i=0; i<headers.size();i++){
            if(checked.get(i)){
                text += headers.get(i)+"-";
            }
        }
        text = text.substring(0, text.length()-1);
        textView.setText(text);
    }

    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN_MR1)
    public void addCheckboxes(){
        int id = R.id.textView2;
        for (final String header:headers) {
            ConstraintLayout myLayout = findViewById(R.id.checkboxes);
            CheckBox newCheckbox = new CheckBox(this);
            myLayout.addView(newCheckbox);
            newCheckbox.setLayoutParams(new ConstraintLayout.LayoutParams(
                    ConstraintLayout.LayoutParams.WRAP_CONTENT,
                    ConstraintLayout.LayoutParams.WRAP_CONTENT));
            setMargins(newCheckbox);
            newCheckbox.setText(header);
            newCheckbox.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
            int newId = View.generateViewId();
            newCheckbox.setId(newId);
            newCheckbox.setChecked(checked.get(headers.indexOf(header)));

            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(myLayout);
            if(id == R.id.checkboxes){
                constraintSet.connect(newId,ConstraintSet.TOP,id,ConstraintSet.TOP,5);
            }
            else{
                constraintSet.connect(newId,ConstraintSet.TOP,id,ConstraintSet.BOTTOM,5);
            }
            constraintSet.connect(newId,ConstraintSet.RIGHT,myLayout.getId(),ConstraintSet.RIGHT,5);
            constraintSet.applyTo(myLayout);
            id = newId;

            newCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
//                      line bellow will save without needing to press the button
//                    app.info.sp.edit().putBoolean(noosach+tfila+header, isChecked).apply();
                    checked.set(headers.indexOf(header), isChecked);
                    setCurrentTfilaText();
                }
            });
        }
    }

    private void setMargins(View view) {
        if (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams p = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            p.setMargins(10, 10, 10, 10);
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
                if (c == '~') {
                    readHeader(inputStream);
                }
                i = inputStream.read();

            }
            inputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void readHeader(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        char c = (char)inputStream.read();
        while(c!='~'){
            byteArrayOutputStream.write(c);
            c = (char)inputStream.read();
        }
        String header = byteArrayOutputStream.toString();
        headers.add(header);
        checked.add(app.info.sp.getBoolean(noosach+tfila+header, true));
    }


}