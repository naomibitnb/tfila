package com.vers1.tfila.Introduction;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.vers1.tfila.R;
import com.vers1.tfila.Settings.ChangeLanguage;
import com.vers1.tfila.Settings.SettingsMenu;

import java.util.Objects;

public class LanguageFrag extends Fragment {
    SharedIntroViewModel svm;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        svm = new ViewModelProvider(getActivity()).get(SharedIntroViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_language, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        view.findViewById(R.id.engButton).setOnClickListener(v -> {
            svm.app.info.sp.edit().putString("lng", "en").apply();
            svm.app.setLocale(Objects.requireNonNull(getActivity()));
            next();
        });
        view.findViewById(R.id.hebButton).setOnClickListener(v -> {
            svm.app.info.sp.edit().putString("lng", "IL").apply();
            svm.app.setLocale(Objects.requireNonNull(getActivity()));
            next();
        });
    }

    private void next(){
        NavHostFragment navHostFragment =(NavHostFragment) requireActivity().getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        NavController navController = navHostFragment.getNavController();
        navController.navigate(R.id.action_languageFrag_to_fontSizeFrag);
    }
}