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
import com.vers1.tfila.Settings.ControlSound;

public class SoundSpeedFrag extends BaseFrag {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_sound_speed, container, false);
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
                navController.navigate(R.id.action_soundSpeedFrag_to_fontSizeFrag);
            }
        };
        requireActivity().getOnBackPressedDispatcher().addCallback(
                this, // LifecycleOwner
                callback);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        view.findViewById(R.id.button1).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                SharedPreferences.Editor editor = sp.edit();
                editor.putFloat("speed", 1.45f);
                editor.apply();
next();
            }
        });
        view.findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                SharedPreferences.Editor editor = sp.edit();
                editor.putFloat("speed", 1.0f);
                editor.apply();
next();
            }
        });
        view.findViewById(R.id.button3).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                SharedPreferences.Editor editor = sp.edit();
                editor.putFloat("speed", 0.75f);
                editor.apply();
next();
            }
        });
//        findViewById(R.id.button4).setOnClickListener(new View.OnClickListener() {
//            public void onClick(View v) {
//                speed = 5f;
//                SharedPreferences.Editor editor = sp.edit();
//                editor.putFloat("speed", 5f);
//                editor.apply();
//                Intent intent = new Intent(ControlSound.this, OpeningMenu.class);
//                startActivity(intent);
//            }
//        });
    }

    @Override
    protected void next(){
        Intent intent = new Intent(getActivity(), OpeningMenu.class);
        startActivity(intent);
        getActivity().finish();
        // todo: add next navigaiton
    }
}