package com.vers2.tfilati.Introduction;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import com.vers2.tfilati.R;


public class LocationPermission extends BaseFrag {



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_location_permission, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        view.findViewById(R.id.button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                app.location.locationRequest(getActivity());
                next();

            }
        });
    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
    }

    @Override
    void next() {
        addToProgressBar();
        navController.navigate(R.id.action_locationPermission_to_fontSizeFrag);
    }

}