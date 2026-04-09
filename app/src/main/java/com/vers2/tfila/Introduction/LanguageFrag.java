package com.vers2.tfilati.Introduction;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.vers2.tfilati.R;

import java.util.Objects;

public class LanguageFrag extends BaseFrag {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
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

    @Override
    void next(){
        navController.navigate(R.id.action_languageFrag_to_introExplanationFrag);
    }

}