package com.vers1.tfila.Introduction;

import android.app.Application;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.vers1.tfila.tfilaApp;

public class SharedIntroViewModel extends AndroidViewModel {
    tfilaApp app;



    public MutableLiveData<Integer> progress = new MutableLiveData<>(0);

    public SharedIntroViewModel(@NonNull Application application) {
        super(application);
        app = (tfilaApp) application;

    }
}
