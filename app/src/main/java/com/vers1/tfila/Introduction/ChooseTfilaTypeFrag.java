package com.vers1.tfila.Introduction;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;

public class ChooseTfilaTypeFrag extends BaseFrag {


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);




    }

    @Override
    void next() {
        navController.navigate(R.id.action_chooseTfilaTypeFrag_to_soundSpeedFrag);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_choose_tfila_type, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        view.findViewById(R.id.yes_btn).setOnClickListener(v -> {
            sp.edit().putString("shortcut_tfilaType","השמעה" ).apply();
            next();
        });
        view.findViewById(R.id.no_btn).setOnClickListener(v -> {
            sp.edit().putString("shortcut_tfilaType","יחיד" ).apply();
            sp.edit().putBoolean("first", false).apply();
            Intent intent = new Intent(getActivity(), OpeningMenu.class);
            startActivity(intent);
            getActivity().finish();
        });

    }
}