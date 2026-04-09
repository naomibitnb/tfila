package com.vers2.tfilati.Introduction;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.vers2.tfilati.R;
import com.vers2.tfilati.tfilaApp;

import java.util.Objects;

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

    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        ((Intro) Objects.requireNonNull(getActivity())).setLocale(getActivity());
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    abstract void next();

    void addToProgressBar(){
        svm.progress.setValue(svm.progress.getValue()+1);
    }

    void subtractFromProgressBar(){
        svm.progress.setValue(svm.progress.getValue()-1);

    }
}
