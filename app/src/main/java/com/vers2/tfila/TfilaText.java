package com.vers2.tfilati;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.media.PlaybackParams;
import android.os.Bundle;
import android.os.Handler;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.fragment.app.DialogFragment;

import static java.lang.Character.isDigit;


public abstract class TfilaText extends TfilaShared  implements SettingsDialogFragment.SettingsDialogListener{

    private Handler mHandler = new Handler();


    @Override
    protected void onCreate(@Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        findViewById(R.id.MainMenubutton).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TfilaText.this,
                        OpeningMenu.class);
                startActivity(intent);
                finish();
            }
        });
        findViewById(R.id.settings).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                text_views_list.get(text_views_list.size()-1).addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                    @Override
                    public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                        double scrollViewHeight = oldBottom - sv.getHeight();
                        double getScrollY = sv.getScrollY();
                        double scrollPosition = (getScrollY / scrollViewHeight);

                        double newSVHeigth = bottom - sv.getHeight();

                        sv.smoothScrollTo(0,(int) (scrollPosition*newSVHeigth));
                    }
                });
                DialogFragment newFragment = new SettingsDialogFragment();
                newFragment.show(getSupportFragmentManager(), "SettingsDialog");
            }
        });
    }

    @SuppressLint("RestrictedApi")
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        int index = 0, tilda_index = 0;
        for (String text : text_views_title_list) {
            if(tilda_index >= text_views_title_list.size()){
                continue;
            }
            if(text.equals("tilda")){
                index++;
                continue;
            }
            MenuItem item = menu.add(0, index, 0, text_views_title_list.get(index));
            if (minyanYahidSound.sound) {
                item.setIcon(R.drawable.ic_hazan_black);
            }
            item.setShowAsActionFlags(MenuItem.SHOW_AS_ACTION_NEVER);
            index++;
        }
        if (menu instanceof MenuBuilder) {
            MenuBuilder m = (MenuBuilder) menu;
            m.setOptionalIconsVisible(true);
        }
//        MenuInflater inflater = getMenuInflater();
//        inflater.inflate(R.layout.action_bar_tfila, menu);

        return true;
    }


    @SuppressLint("RestrictedApi")
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        IDitemSelected = id;

        if(minyanYahidSound.sound){
            if(player!=null){
                stop(vw);
            }
            player = null;
        }
        if(id == R.id.MainMenubutton){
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
//            if(minyanYahidSound.minyan){
//                if(id==text_views_list.size()-1){
//                    sv.smoothScrollTo(0, (int) text_views_list.get(id).getY());
//                }
//                else{
//                    sv.smoothScrollTo(0, (int) text_views_list.get(id+1).getY());
//                }
//            }
//            else{
                sv.scrollTo(0, (int) text_views_list_titles_views.get(id).getY());
//            }
            IDitemSelected = text_views_list.indexOf(text_views_list_titles_views.get(id));
            if(minyanYahidSound.sound){
                getCurrent_audio_index_live_data().setValue(audio_index_jump_list.get(id));
            }
        }
        return super.onOptionsItemSelected(item);
    }


    public boolean onPrepareOptionsMenu(Menu menu) {
        invalidateOptionsMenu();
        return super.onPrepareOptionsMenu(menu);
    }



    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Choose your option");
        getMenuInflater().inflate(R.menu.example_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        if(item.getItemId() == R.id.option_1){
            Toast.makeText(this, "Option 1 selected", Toast.LENGTH_SHORT).show();
            return true;
        } else if(item.getItemId() == R.id.option_2){
            Toast.makeText(this, "Option Option selected", Toast.LENGTH_SHORT).show();
            return true;
        } else {
            return super.onContextItemSelected(item);
        }
    }


    public void showSettingsDialog(){
        DialogFragment dialog = new SettingsDialogFragment();
        dialog.show(getSupportFragmentManager(), "SettingsDialog");
    }

    @Override
    public void onDialogPlusAudioClick(DialogFragment dialog) {
        // Cast the dialog to the appropriate type
        SettingsDialogFragment settingsDialog = (SettingsDialogFragment) dialog;

        // Increment the current sound speed, but cap it at 3.0f
        if (settingsDialog.currentSoundSpeed <= 3.0f) {
            settingsDialog.currentSoundSpeed += 0.1f;
        }

        if (player == null) {
            // Save the new speed to shared preferences if the player is null
            app.info.sp.edit().putFloat("speed", settingsDialog.currentSoundSpeed).apply();
        } else {
            try {
                // Ensure MediaPlayer is in a valid state before modifying playback parameters
                PlaybackParams params = player.getPlaybackParams().setSpeed(settingsDialog.currentSoundSpeed);
                player.setPlaybackParams(params);
            } catch (IllegalStateException e) {
            }
        }
    }

    @Override
    public void onDialogMinusAudioClick(DialogFragment dialog) {
        SettingsDialogFragment settingsDialog = (SettingsDialogFragment) dialog;

        if (settingsDialog.currentSoundSpeed >= 0.1f) {
            settingsDialog.currentSoundSpeed -= 0.1f;
        }

        if (player == null) {
            // Save the speed to shared preferences if the player is not initialized
            app.info.sp.edit().putFloat("speed", settingsDialog.currentSoundSpeed).apply();
        } else {
            try {
                // Ensure the player is in a valid state before setting playback parameters
                if (player.isPlaying()) {
                    player.setPlaybackParams(
                            player.getPlaybackParams().setSpeed(settingsDialog.currentSoundSpeed)
                    );
                }
            } catch (IllegalStateException e) {
            }
        }
    }

    @Override
    public void onDialogPlusTextClick(DialogFragment dialog){
//        double scrollViewHeight = sv.getChildAt(0).getBottom() - sv.getHeight();
//        double getScrollY = sv.getScrollY();
//        double scrollPosition = (getScrollY / scrollViewHeight) * 100d;

        int textSize = ++((SettingsDialogFragment) dialog).currentTextSize;
        if(textSize > 100) --((SettingsDialogFragment) dialog).currentTextSize;
        for(int i=0; i<ll.getChildCount();++i){
            TextView tv = (TextView) ll.getChildAt(i);
            tv.setTextSize(textSize);
        }
//        double newSVHeigth = sv.getChildAt(0).getBottom() - sv.getHeight();

//        sv.smoothScrollTo(0, (int) ((int) scrollPosition*newSVHeigth));
    }
    @Override
    public void onDialogMinusTextClick(DialogFragment dialog){
//        double scrollViewHeight = sv.getChildAt(0).getBottom() - sv.getHeight();
//        double getScrollY = sv.getScrollY();
//        double scrollPosition = (getScrollY / scrollViewHeight) * 100d;
        int textSize = --((SettingsDialogFragment) dialog).currentTextSize;
        if(textSize <5) ++((SettingsDialogFragment) dialog).currentTextSize;

        for(int i=0; i<ll.getChildCount();++i){
            TextView tv = (TextView) ll.getChildAt(i);
            tv.setTextSize(textSize);
        }
//        double newSVHeigth = sv.getChildAt(0).getBottom() - sv.getHeight();

//        sv.smoothScrollTo(0, (int) ((int) scrollPosition*newSVHeigth));

    }


}



