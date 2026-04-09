package com.vers2.tfilati;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;

public abstract class ActivityAncester extends ActivityAncesterDiffActionBar {

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home){
            onBackPressed();
            return true;
        }
        else if(id == R.id.MainMenubutton){
            Intent intent = new Intent(this,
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
    protected void onResume() {
        super.onResume();
        centerTitle();
    }
}