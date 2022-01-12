package com.vers1.tfila.Introduction;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.vers1.tfila.tfilaApp;

public abstract class BaseFrag extends Fragment {
    protected tfilaApp app;
    protected SharedPreferences sp;
    SharedIntroViewModel svm;



    @Override
    public void onCreate(@Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        app = (tfilaApp) getActivity().getApplication();
        sp = app.info.sp;
        svm = new ViewModelProvider(getActivity()).get(SharedIntroViewModel.class);
    }

    void next(){
        svm.progress.setValue(svm.progress.getValue()+1);
    }
}
