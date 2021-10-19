package com.vers1.tfila;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.Html;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.MenuBuilder;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.Html;
import android.util.Log;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.MenuBuilder;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static java.lang.Character.isDigit;

public abstract class TfilaSound extends TfilaShared {


//    @Override
//    protected void onPause() {
//        super.onPause();
//        if (player != null) {
//            player.pause();
//        }
//    }

//    @Override
//    protected void onResume() {
//        super.onResume();
//        if (player != null) {
//            player.start();
//        }
//    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Choose your option");
        getMenuInflater().inflate(R.menu.example_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.option_1:
                Toast.makeText(this, "Option 1 selected", Toast.LENGTH_SHORT).show();
                return true;
            case R.id.option_2:
                Toast.makeText(this, "Option 2 selected", Toast.LENGTH_SHORT).show();
                return true;
            default:
                return super.onContextItemSelected(item);
        }
    }







    @SuppressLint("RestrictedApi")
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        int index = 0;
        for (String text : text_views_title_list) {
            if(index >= text_views_title_list.size()){
                continue;
            }
            if(text.equals("tilda")){
                index++;
                continue;
            }
            MenuItem item = menu.add(0, index, 0, text_views_title_list.get(index));
            item.setIcon(R.drawable.ic_hazan_black);
            item.setShowAsActionFlags(MenuItem.SHOW_AS_ACTION_NEVER);
            index++;
        }
        if (menu instanceof MenuBuilder) {
            MenuBuilder m = (MenuBuilder) menu;
            m.setOptionalIconsVisible(true);
        }
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.app_bar_menu, menu);
        return true;
    }

    @SuppressLint("RestrictedApi")
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if(player!=null){
            stop(vw);
        }
        player = null;
//        if (id==R.id.hazan_icon)
//        {
//            findViewById(R.id.Play).setVisibility(View.VISIBLE);
//            findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
//            findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);
//
//        }
        if(id == R.id.MainMenubutton){
            Intent intent = new Intent(TfilaSound.this,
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
            if(id==text_views_list.size()-1){
                sv.scrollTo(0, (int) text_views_list.get(id).getY());
            }
            else{
                sv.scrollTo(0, (int) text_views_list.get(id+1).getY());
            }
            current_audio_index = audio_index_jump_list.get(id);
        }
        return super.onOptionsItemSelected(item);
//
//        if (id != R.id.hazan_icon) {
//            stop(vw);
//            sv.scrollTo(0, (int) text_views_list.get(id).getY());
//            if (id == 0) {
//                current_audio_index = 0;
//            }else if(id == R.id.MainMenubutton){
//                Intent intent = new Intent(TfilaSound.this,
//                        OpeningMenu.class);
//                super.onOptionsItemSelected(item);
//                startActivity(intent);
//                finish();
//            }
//            else if (id == android.R.id.home){
//                onBackPressed();
//                return true;
//            }
//            else {
//                current_audio_index = audio_index_jump_list.get(id - 1);
//            }
//            findViewById(R.id.Pause).setVisibility(View.GONE);
//            findViewById(R.id.Play).setVisibility(View.VISIBLE);
//        }
//        return super.onOptionsItemSelected(item);
    }


    public boolean onPrepareOptionsMenu(Menu menu) {
        invalidateOptionsMenu();
        return super.onPrepareOptionsMenu(menu);
    }

}