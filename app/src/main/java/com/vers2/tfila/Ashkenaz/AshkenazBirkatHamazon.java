
package com.vers2.tfila.Ashkenaz;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import androidx.annotation.RequiresApi;

import com.vers2.tfila.R;
import com.vers2.tfila.TfilaText;
import com.vers2.tfila.enums.SpecialDays;

import java.io.ByteArrayOutputStream;
import java.io.IOException;


public class AshkenazBirkatHamazon extends TfilaText {

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        hazan = "ittai";
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        minyanYahidSound.minyan = true; // to make strudels parts have heigth

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.fillText(R.raw.a_birkat_hamazon, byteArrayOutputStream, ll);
        initNextPrevCallbacks();
        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "blank_" + ".mp3");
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
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazBirkatHamazon.this);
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
                break;
            case "a_shachrit_chanoka_al_hanisim":
                if (datesFromTable.special_day.equals(SpecialDays.CHANUKA) || datesFromTable.next_day_special_day.equals(SpecialDays.CHANUKA)) {
                    if (!datesFromTable.next_day_special_day.equals(SpecialDays.CHANUKA)) {
                        fillText(R.raw.message_special_day_until_dark, byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.next_day_special_day.equals(SpecialDays.CHANUKA) && (!datesFromTable.special_day.equals(SpecialDays.CHANUKA))) {
                        fillText(R.raw.special_day_from_dark, byteArrayOutputStream, ll);
                    }
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_chanoka_al_hanisim_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_shachrit_chanoka_al_hanisim_" + ".mp3");
                    audio_index++;
                }
                break;
            case "a_shachrit_purim_al_hanisim":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM) || datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)) {
                    if (!datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)) {
                        fillText(R.raw.message_special_day_until_dark, byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM) && (!datesFromTable.special_day.equals(SpecialDays.PURIM))) {
                        fillText(R.raw.special_day_from_dark, byteArrayOutputStream, ll);
                    }
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_purim_al_hanisim_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_shachrit_purim_al_hanisim_" + ".mp3");
                    audio_index++;
                }
                break;
            case "a_shachrit_rosh_hodesh_yale_veyavo":
                if (datesFromTable.rosh_hodesh || datesFromTable.hebrew_date == 29) {
                    if (datesFromTable.hebrew_date == 29) {
                        if (app.info.zmanim.is_before_shkia()) {
                            break;
                        }
                    }
                    if (datesFromTable.hebrew_date == 1) {
                        if (!app.info.zmanim.is_before_shkia()) {
                            break;
                        }
                    }
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_yale_veyavo_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_shachrit_rosh_hodesh_yale_veyavo_" + ".mp3");
                    audio_index++;
                }
                break;
            case "a_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_shachrit_hol_hamoed_pesach_yale_veyavo_" + ".mp3");
                    audio_index++;
                }
                break;
            case "a_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)||
                        datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_shachrit_hol_hamoed_sukkot_yale_veyavo_" + ".mp3");
                    audio_index++;
                }
                break;
            case "neharot_bavel":
                if (datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.neharot_bavel, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.neharot_bavel_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "neharot_bavel_" + ".mp3");
                    audio_index++;
                    fillText(R.raw.a_zimoon, byteArrayOutputStream, ll);

                }
                break;
            case "shir_hamalot"://the night before dont suits
                if (!datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.shir_hamalot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.shir_hamalot_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "shir_hamalot_" + ".mp3");
                    audio_index++;
                    fillText(R.raw.a_zimoon, byteArrayOutputStream, ll);

                }
                break;
            case "a_rosh_hodesh_harachaman":
                if (datesFromTable.rosh_hodesh || datesFromTable.hebrew_date == 29) {
                    if (datesFromTable.hebrew_date == 29) {
                        if (app.info.zmanim.is_before_shkia()) {
                            return;
                        }
                    }
                    if (datesFromTable.hebrew_date == 1) {
                        if (!app.info.zmanim.is_before_shkia()) {
                            return;
                        }
                    }
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_rosh_hodesh_harachaman, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_rosh_hodesh_harachaman_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_rosh_hodesh_harachaman_" + ".mp3");
                    audio_index++;
                }
                break;
            case "a_sukkot_harachaman":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)||
                        datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_sukkot_harachaman, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_sukkot_harachaman_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_sukkot_harachaman_" + ".mp3");
                    audio_index++;
                }
                break;
            case "a_magdil":
                if (!(datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) ||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)||
                        datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA))) {
                    fillText(R.raw.a_magdil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_magdil_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_magdil_" + ".mp3");
                    audio_index++;
                }
                break;
            case "a_yesh_mosaf_migdol"://the night before dont suits
                if (datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) ||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)||
                        datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.a_yesh_mosaf_migdol, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_yesh_mosaf_migdol_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_yesh_mosaf_migdol_" + ".mp3");
                    audio_index++;
                }
                break;
            case "a_birkat_hamazon_1":
                if (getIntent().getStringExtra("nosach").equals("אשכנז")) {
                    fillText(R.raw.a_birkat_hamazon_1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_birkat_hamazon_1_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_birkat_hamazon_1_" + ".mp3");
                    audio_index++;
                } else {
                    fillText(R.raw.s_birkat_hamazon_1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_birkat_hamazon_1_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "s_birkat_hamazon_1_" + ".mp3");
                    audio_index++;
                }
                break;
            case "a_birkat_hamazon_2":
                fillText(R.raw.a_birkat_hamazon_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_birkat_hamazon_2_);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_birkat_hamazon_2_" + ".mp3");
                audio_index++;
                break;
            case "a_birkat_hamazon_3":
                fillText(R.raw.a_birkat_hamazon_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_birkat_hamazon_3_);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_birkat_hamazon_3_" + ".mp3");
                audio_index++;
                break;
            case "a_birkat_yerushalayim":
                fillText(R.raw.a_birkat_yerushalayim, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_birkat_hamazon_4_);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_birkat_yerushalayim_" + ".mp3");
                audio_index++;
                break;
            case "a_birkat_hamazon_4":
                fillText(R.raw.a_birkat_hamazon_4, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_birkat_hamazon_4_" + ".mp3");
                audio_index++;
                break;
            case "a_birkat_hamazon_5":
                fillText(R.raw.a_birkat_hamazon_5, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_birkat_hamazon_5_);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_birkat_hamazon_5_" + ".mp3");
                audio_index++;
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
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazBirkatHamazon.this);
            byteArrayOutputStream.reset();
        }
    }
}