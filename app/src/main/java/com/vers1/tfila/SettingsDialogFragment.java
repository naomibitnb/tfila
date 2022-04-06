package com.vers1.tfila;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import java.util.Objects;

public class SettingsDialogFragment extends DialogFragment {

    View dialogView;
    public int currentTextSize;
    public Float currentSoundSpeed;
    SharedPreferences sp;


    public interface SettingsDialogListener {
        public void onDialogPlusAudioClick(DialogFragment dialog);
        public void onDialogMinusAudioClick(DialogFragment dialog);
        public void onDialogPlusTextClick(DialogFragment dialog);
        public void onDialogMinusTextClick(DialogFragment dialog);
    }

    SettingsDialogListener listener;

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        sp = ((tfilaApp)getActivity().getApplication()).info.sp;

        currentSoundSpeed = sp.getFloat("speed", 1.0f);
        currentTextSize = sp.getInt("text_size", 30);
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        LayoutInflater inflater = requireActivity().getLayoutInflater();
        dialogView = inflater.inflate(R.layout.dialog_settings, null);
        TextView title = new TextView(getContext());
        title.setText(R.string.setting_only);
        title.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        title.setTextSize(28);
        title.setTextColor(getResources().getColor(R.color.colorAccent));
        builder.setView(dialogView)
                .setCustomTitle(title)
                .setPositiveButton(R.string.accept_and_save, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        SharedPreferences.Editor editor = sp.edit();
                        editor.putFloat("speed", currentSoundSpeed);
                        editor.putInt("text_size", currentTextSize);
                        editor.apply();

                    }
                });

        return builder.create();
    }



    @Nullable
    @org.jetbrains.annotations.Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable @org.jetbrains.annotations.Nullable ViewGroup container, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        ((tfilaApp) Objects.requireNonNull(getActivity()).getApplication()).setLocale(getActivity());
        return dialogView;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable @org.jetbrains.annotations.Nullable Bundle savedInstanceState) {
        Button audioPlusBtn = view.findViewById(R.id.audio_speed_plus);
        Button audioMinusBtn = view.findViewById(R.id.audio_speed_minus);
        Button textPlusBtn = view.findViewById(R.id.text_size_plus);
        Button textMinusBtn = view.findViewById(R.id.text_size_minus);

        audioPlusBtn.setOnClickListener(v -> listener.onDialogPlusAudioClick(this));
        audioMinusBtn.setOnClickListener(v -> listener.onDialogMinusAudioClick(this));
        textPlusBtn.setOnClickListener(v -> listener.onDialogPlusTextClick(this));
        textMinusBtn.setOnClickListener(v -> listener.onDialogMinusTextClick(this));
        super.onViewCreated(view, savedInstanceState);

    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try{
            listener = (SettingsDialogListener) context;
        } catch (ClassCastException e){
            throw new ClassCastException((getActivity().toString()+"must implement DIalog Listener"));
        }

    }
}
