package com.vers1.tfila.Introduction;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;

import com.vers1.tfila.NosachMenu;
import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;
import com.vers1.tfila.tfilaApp;

public class Intro extends AppCompatActivity {
    FragmentManager supportFragManager;
    SharedIntroViewModel svm;
    tfilaApp app;
    HeaderFrag headerFrag;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);
        app = (tfilaApp) getApplication();
        if(app.info.sp.getBoolean("done", false)){
            Intent intent = new Intent(this, OpeningMenu.class);
            startActivity(intent);
            finish();
        };
        svm = new ViewModelProvider(this).get(SharedIntroViewModel.class);
        FragmentContainerView topFrame = findViewById(R.id.top_frame);
        FragmentContainerView mainFrame = findViewById(R.id.nav_host_fragment);

        headerFrag = new HeaderFrag();
//        welcomeFrag = new WelcomeInfoFrag();
//        doneFragment = new DoneFragment();

        supportFragManager = getSupportFragmentManager();

        supportFragManager.beginTransaction()
                .replace(topFrame.getId(), headerFrag)
                .commit();

    }

    @Override
    public void onBackPressed(){
        super.onBackPressed();
//        if(!done){
//            svm.progress.setValue(svm.progress.getValue()-1);
//            if(svm.progress.getValue()==0){
//                headerFrag.textView.setText(WELCOME_MESSAGE);
//            }
        }



}