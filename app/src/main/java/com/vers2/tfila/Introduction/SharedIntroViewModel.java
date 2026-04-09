package com.vers2.tfilati.Introduction;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.vers2.tfilati.tfilaApp;

public class SharedIntroViewModel extends AndroidViewModel {
    tfilaApp app;
    public MutableLiveData<Integer> progress = new MutableLiveData<>(0);

    public SharedIntroViewModel(@NonNull Application application) {
        super(application);
        app = (tfilaApp) application;

    }
}
