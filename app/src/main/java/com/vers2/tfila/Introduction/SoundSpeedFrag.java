package com.vers2.tfilati.Introduction;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import com.vers2.tfilati.OpeningMenu;
import com.vers2.tfilati.R;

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
    }

    @Override
    protected void next() {
        sp.edit().putBoolean("first", false).apply();
        Intent intent = new Intent(getActivity(), OpeningMenu.class);
        startActivity(intent);
        getActivity().finish();

    }

}