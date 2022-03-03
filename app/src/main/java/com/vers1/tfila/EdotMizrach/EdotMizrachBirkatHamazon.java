package com.vers1.tfila.EdotMizrach;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import androidx.annotation.RequiresApi;

import com.vers1.tfila.Ashkenaz.AshkenazBirkatHamazon;
import com.vers1.tfila.ChooseMinyanYahid;
import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;
import com.vers1.tfila.TfilaText;

import java.io.ByteArrayOutputStream;
import java.io.IOException;


public class EdotMizrachBirkatHamazon extends TfilaText {

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edot_mizrach_birkat_hamazon);

        findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        findViewById(R.id.Play).setVisibility(View.VISIBLE);
        findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
        findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);

        hazan = "ziv";

        LinearLayout rl = (LinearLayout) findViewById(R.id.eb);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ChooseMinyanYahid.minyan = true; // to make strudels parts have heigth

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.fillText(R.raw.e_birkat_hamazon, byteArrayOutputStream, ll);
        findViewById(R.id.Play).setOnClickListener(v -> {
            findViewById(R.id.Play).setVisibility(View.GONE);
            findViewById(R.id.Pause).setVisibility(View.VISIBLE);
            play(v);
        });
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                             LinearLayout ll) throws IOException {
        int begining_audio_index = audio_index;

        switch (func) {
            case "סיום התפילה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, EdotMizrachBirkatHamazon.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
            case "blue":
                startBlue(byteArrayOutputStream);
                break;
            case "red":
                startRed(byteArrayOutputStream);
                break;
            case "black":
                stopRed(byteArrayOutputStream);
            case "e_shachrit_chanoka_al_hanisim":
                if (OpeningMenu.special_day.equals("chanoka") || OpeningMenu.next_day_special_day.equals("chanoka")) {
                    if (!OpeningMenu.next_day_special_day.equals("chanoka")) {
                        fillText(R.raw.message_special_day_until_dark, byteArrayOutputStream, ll);
                    }
                    if (OpeningMenu.next_day_special_day.equals("chanoka") && (!OpeningMenu.special_day.equals("chanoka"))) {
                        fillText(R.raw.special_day_from_dark, byteArrayOutputStream, ll);
                    }
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_chanoka_al_hanisim_" + ".mp3"));
                    audio_index++;
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_purim_al_hanisim":
                if (OpeningMenu.special_day.equals("purim") || OpeningMenu.next_day_special_day.equals("purim")) {
                    if (!OpeningMenu.next_day_special_day.equals("purim")) {
                        fillText(R.raw.message_special_day_until_dark, byteArrayOutputStream, ll);
                    }
                    if (OpeningMenu.next_day_special_day.equals("purim") && (!OpeningMenu.special_day.equals("purim"))) {
                        fillText(R.raw.special_day_from_dark, byteArrayOutputStream, ll);
                    }
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_purim_al_hanisim_" + ".mp3"));
                    audio_index++;
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);

                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_rosh_hodesh_yale_veyavo":
                if (OpeningMenu.rosh_hodesh || OpeningMenu.hebrew_date == 29) {
                    if (OpeningMenu.hebrew_date == 29) {
                        if (app.info.zmanim.is_before_shkia()) {
                            return;
                        }
                    }
                    if (OpeningMenu.hebrew_date == 1) {
                        if (!app.info.zmanim.is_before_shkia()) {
                            return;
                        }
                    }
                    startRed(byteArrayOutputStream);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_rosh_hodesh_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    fillText(R.raw.e_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_hol_hamoed_pesach_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_hol_hamoed_sukkot_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    fillText(R.raw.e_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);

                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_rosh_hodesh_harachaman":
                if (OpeningMenu.rosh_hodesh || OpeningMenu.hebrew_date == 29) {
                    if (OpeningMenu.hebrew_date == 29) {
                        if (app.info.zmanim.is_before_shkia()) {
                            return;
                        }
                    }
                    if (OpeningMenu.hebrew_date == 1) {
                        if (!app.info.zmanim.is_before_shkia()) {
                            return;
                        }
                    }
                    startRed(byteArrayOutputStream);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_rosh_hodesh_harachaman_" + ".mp3"));
                    audio_index++;
                    fillText(R.raw.a_rosh_hodesh_harachaman, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_sukkot_harachaman":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_sukkot_harachaman_" + ".mp3"));
                    audio_index++;
                    fillText(R.raw.e_sukkot_harachaman, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "magdil_migdol":
                if(OpeningMenu.special_day.equals("hol " +
                        "hamoed pessach") || OpeningMenu.special_day.equals("hol hamoed sukkot")){
                    fillText(R.raw.e_migdol, byteArrayOutputStream, ll);
                    break;
                }
                else if (OpeningMenu.rosh_hodesh || OpeningMenu.hebrew_date == 29){
                    if (OpeningMenu.hebrew_date == 29) {
                        if (app.info.zmanim.is_before_shkia()) {
                            fillText(R.raw.e_magdil, byteArrayOutputStream, ll);
                            break;
                        }
                    }
                    if (OpeningMenu.hebrew_date == 1) {
                        if (!app.info.zmanim.is_before_shkia()) {
                            fillText(R.raw.e_magdil, byteArrayOutputStream, ll);
                            break;
                        }
                    }
                    fillText(R.raw.e_migdol, byteArrayOutputStream, ll);
                    break;
                }
                else{
                    fillText(R.raw.e_magdil, byteArrayOutputStream, ll);
                    break;
                }
            case "e_magdil":
                if (!(OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("hol " +
                        "hamoed pessach") || OpeningMenu.special_day.equals("hol hamoed sukkot"))) {
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_magdil_" + ".mp3"));
                    audio_index++;
                    fillText(R.raw.a_magdil, byteArrayOutputStream, ll);
                }
                break;
            case "e_migdol"://the night before dont suits
                if (OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("hol " +
                        "hamoed pessach") || OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_migdol_" + ".mp3"));
                    audio_index++;
                    fillText(R.raw.a_yesh_mosaf_migdol, byteArrayOutputStream, ll);
                }
                break;
            case "e_zimoon":
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                audio_index++;
                fillText(R.raw.e_zimoon, byteArrayOutputStream, ll);
                break;
            case "e_birkat_hamazon_1":
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_birkat_hamazon_1_" + ".mp3"));
                audio_index++;
                fillText(R.raw.e_birkat_hamazon_1, byteArrayOutputStream, ll);
                break;
            case "e_birkat_hamazon_2":
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_birkat_hamazon_2_" + ".mp3"));
                audio_index++;
                fillText(R.raw.e_birkat_hamazon_2, byteArrayOutputStream, ll);
                break;
            case "e_birkat_hamazon_3":
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_birkat_hamazon_3_" + ".mp3"));
                audio_index++;
                fillText(R.raw.e_birkat_hamazon_3, byteArrayOutputStream, ll);
                break;
            case "e_birkat_hamazon_4":
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_birkat_hamazon_4_" + ".mp3"));
                audio_index++;
                fillText(R.raw.e_birkat_hamazon_4, byteArrayOutputStream, ll);
                break;
            case "e_birkat_hamazon_5":
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_birkat_hamazon_5_" + ".mp3"));
                audio_index++;
                fillText(R.raw.e_birkat_hamazon_5, byteArrayOutputStream, ll);
                break;
            default:
                if (func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if (begining_audio_index != audio_index) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, EdotMizrachBirkatHamazon.this);
            byteArrayOutputStream.reset();
        }
    }
}