package com.vers1.tfila.Introduction;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;
import com.vers1.tfila.Settings.ControlLettersSize;

import org.jsoup.Connection;


public class FontSizeFrag extends BaseFrag {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_font_size, container, false);
    }


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        OnBackPressedCallback callback = new OnBackPressedCallback(
                true // default to enabled
        ) {
            @Override
            public void handleOnBackPressed() {
                svm.progress.setValue(svm.progress.getValue()-1);
                NavHostFragment navHostFragment =(NavHostFragment) requireActivity().getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
                NavController navController = navHostFragment.getNavController();
                navController.navigate(R.id.action_fontSizeFrag_to_locationPermission);
            }
        };
        requireActivity().getOnBackPressedDispatcher().addCallback(
                this, // LifecycleOwner
                callback);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        view.findViewById(R.id.button0).setOnClickListener(v -> {
            int size = 20;
            SharedPreferences.Editor editor = app.info.sp.edit();
            editor.putInt("text_size", 20);
            editor.apply();
            next();
        });
        view.findViewById(R.id.button1).setOnClickListener(v -> {
            int size = 30;
            SharedPreferences.Editor editor = app.info.sp.edit();
            editor.putInt("text_size", 30);
            editor.apply();
            next();
        });
        view.findViewById(R.id.button2).setOnClickListener(v -> {
            int size = 40;
            SharedPreferences.Editor editor = app.info.sp.edit();
            editor.putInt("text_size", 40);
            editor.apply();
            next();

        });
        view.findViewById(R.id.button3).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                int size = 55;
                SharedPreferences.Editor editor = app.info.sp.edit();
                editor.putInt("text_size", 55);
                editor.apply();
                next();
            }
        });
    }

    @Override
    protected void next(){
        super.next();
        NavHostFragment navHostFragment =(NavHostFragment) requireActivity().getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
        NavController navController = navHostFragment.getNavController();
        navController.navigate(R.id.action_fontSizeFrag_to_soundSpeedFrag);
    }
}