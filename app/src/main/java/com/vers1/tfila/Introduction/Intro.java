package com.vers1.tfila.Introduction;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;

import com.vers1.tfila.ActivityAncesterDiffActionBar;
import com.vers1.tfila.NosachMenu;
import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;
import com.vers1.tfila.tfilaApp;

public class Intro extends ActivityAncesterDiffActionBar {
    FragmentManager supportFragManager;
    SharedIntroViewModel svm;
    tfilaApp app;
    HeaderFrag headerFrag;
    private FragmentContainerView mainFrame;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        app = (tfilaApp) getApplication();

        CheckIfFirstTime();
        setContentView(R.layout.activity_intro);
        centerTitle();
        setTitle("אני תפילתי");

        svm = new ViewModelProvider(this).get(SharedIntroViewModel.class);

        if(savedInstanceState!= null && savedInstanceState.getInt("progress")!= 0){
            svm.progress.setValue(savedInstanceState.getInt("progress"));
        }

        FragmentContainerView topFrame = findViewById(R.id.top_frame);
        mainFrame = findViewById(R.id.nav_host_fragment);

        headerFrag = new HeaderFrag();
//        welcomeFrag = new WelcomeInfoFrag();
//        doneFragment = new DoneFragment();

        supportFragManager = getSupportFragmentManager();
        supportFragManager.beginTransaction()
                .replace(topFrame.getId(), headerFrag)
                .commit();

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState, @NonNull PersistableBundle outPersistentState) {
        super.onSaveInstanceState(outState, outPersistentState);
        outState.putInt("progress", svm.progress.getValue());
    }

    private void CheckIfFirstTime(){
//        app.info.sp.edit().clear().apply();

        if(!app.info.sp.getBoolean("first", true)){
            Intent intent = new Intent(this, OpeningMenu.class);
            startActivity(intent);
            finish();
        };
    }
}