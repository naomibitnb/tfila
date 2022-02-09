package com.vers1.tfila.Introduction;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.vers1.tfila.R;


public class IntroExplanationFrag extends BaseFrag {


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_intro_explanation, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        view.findViewById(R.id.continue_btn).setOnClickListener(v -> next());
    }


    @Override
    void next() {
        if (ContextCompat.checkSelfPermission(app, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            navController.navigate(R.id.action_introExplanationFrag_to_locationPermission);
        }
        else{
            addToProgressBar();
            navController.navigate(R.id.action_introExplanationFrag_to_fontSizeFrag);
        }
    }
}