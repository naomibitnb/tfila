package com.vers1.tfila.Introduction;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.vers1.tfila.Ashkenaz.Ashkenaz;
import com.vers1.tfila.EdotMizrach.EdotMizrach;
import com.vers1.tfila.Morocco.Maroco;
import com.vers1.tfila.NosachMenu;
import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;
import com.vers1.tfila.Sfard.Sfard;


public class ChooseNoosach extends BaseFrag {


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);




    }

    @Override
    void next() {
        addToProgressBar();
        navController.navigate(R.id.action_chooseNoosach_to_chooseTfilaTypeFrag);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_choose_noosach, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        view.findViewById(R.id.ספרד).setOnClickListener(v -> {
            sp.edit().putString("shortcut_noosach","ספרד" ).apply();
            next();
        });
        view.findViewById(R.id.אשכנז).setOnClickListener(v -> {
            sp.edit().putString("shortcut_noosach","אשכנז" ).apply();
            next();
        });
        view.findViewById(R.id.עדות_המזרח).setOnClickListener(v -> {
            sp.edit().putString("shortcut_noosach","עדות_המזרח" ).apply();
            next();
        });
        view.findViewById(R.id.מרוקו).setOnClickListener(v -> {
            sp.edit().putString("shortcut_noosach","מרוקו" ).apply();
            next();
        });
    }
}