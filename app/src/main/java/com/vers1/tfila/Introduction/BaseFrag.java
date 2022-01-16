package com.vers1.tfila.Introduction;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.vers1.tfila.R;
import com.vers1.tfila.tfilaApp;

public abstract class BaseFrag extends Fragment {
    protected tfilaApp app;
    protected SharedPreferences sp;
    SharedIntroViewModel svm;
    NavHostFragment navHostFragment;
    NavController navController;



    @Override
    public void onCreate(@Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        app = (tfilaApp) getActivity().getApplication();
        sp = app.info.sp;
        svm = new ViewModelProvider(getActivity()).get(SharedIntroViewModel.class);
        navHostFragment =(NavHostFragment) requireActivity().getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        navController = navHostFragment.getNavController();
    }

    abstract void next();

    abstract void previous();

    void addToProgressBar(){
        svm.progress.setValue(svm.progress.getValue()+1);
    }

    void subtractFromProgressBar(){
        svm.progress.setValue(svm.progress.getValue()-1);

    }
}
