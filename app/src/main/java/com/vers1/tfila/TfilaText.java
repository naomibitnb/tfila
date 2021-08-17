package com.vers1.tfila;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.Html;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.text.HtmlCompat;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import static java.lang.Character.isDigit;


public abstract class TfilaText extends TfilaShared {



    private Handler mHandler = new Handler();




    @SuppressLint("RestrictedApi")
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        int index = 0;
        for (TextView text : text_views_list) {
            MenuItem item = menu.add(0, index, 0, text_views_title_list.get(index));
            item.setIcon(R.drawable.ic_hazan_black);
            item.setShowAsActionFlags(MenuItem.SHOW_AS_ACTION_NEVER);
            index++;
        }
        if(menu instanceof MenuBuilder){
            MenuBuilder m = (MenuBuilder) menu;
            m.setOptionalIconsVisible(ChooseMinyanYahid.yahid);
        }
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.app_bar_menu, menu);
        return true;
    }
    @SuppressLint("RestrictedApi")
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id==R.id.hazan_icon)
        {
            findViewById(R.id.Play).setVisibility(View.VISIBLE);
            findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
            findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);

        } else if(id == R.id.MainMenubutton){
            Intent intent = new Intent(TfilaText.this,
                    OpeningMenu.class);
            super.onOptionsItemSelected(item);
            startActivity(intent);
            finish();
        }
        else if (id == android.R.id.home){
            onBackPressed();
            return true;
        }
        else {
            sv.scrollTo(0, (int) text_views_list.get(id).getY());
        }
        return super.onOptionsItemSelected(item);
    }
    public boolean onPrepareOptionsMenu(Menu menu) {
        invalidateOptionsMenu();
        if (ChooseMinyanYahid.minyan)
        {
            menu.findItem(R.id.hazan_icon).setVisible(false);
        }
        return super.onPrepareOptionsMenu(menu);
    }

}



