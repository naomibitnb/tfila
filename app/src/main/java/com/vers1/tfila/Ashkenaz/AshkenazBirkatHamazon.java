
package com.vers1.tfila.Ashkenaz;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import androidx.annotation.RequiresApi;

import com.vers1.tfila.ChooseMinyanYahid;
import com.vers1.tfila.Enums.Noosach;
import com.vers1.tfila.FileDownloader;
import com.vers1.tfila.OpeningMenu;
import com.vers1.tfila.R;
import com.vers1.tfila.TfilaText;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;


public class AshkenazBirkatHamazon extends TfilaText {

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ashkenaz_birkat_hamazon);

        findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        findViewById(R.id.Play).setVisibility(View.VISIBLE);
        findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
        findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);

        hazan = "ittai";

        text_views_title_list = new ArrayList<>();
        text_views_list_titles_views = new ArrayList<>();
        text_views_list = new ArrayList<>();
        audio_id_list = new ArrayList<>();
        audio_id_list2 = new ArrayList<>();
        audio_index_jump_list = new ArrayList<>();
        audio_file_list = new ArrayList<>();

        LinearLayout rl = (LinearLayout) findViewById(R.id.ab);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ChooseMinyanYahid.minyan = true; // to make strudels parts have heigth

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.fillText(R.raw.a_birkat_hamazon, byteArrayOutputStream, ll);
        //audio_id_list.add(R.raw.a_shachrit_birkot_hashaher_);
        try {
            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
            addToFileList(Noosach.ASHKENAZ, "blank_");

        } catch (IOException e) {
            e.printStackTrace();
        }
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
                if (OpeningMenu.special_day.equals("chanoka") || OpeningMenu.next_day_special_day.equals("chanoka")) {
                    if (!OpeningMenu.next_day_special_day.equals("chanoka")) {
                        fillText(R.raw.message_special_day_until_dark, byteArrayOutputStream, ll);
                    }
                    if (OpeningMenu.next_day_special_day.equals("chanoka") && (!OpeningMenu.special_day.equals("chanoka"))) {
                        fillText(R.raw.special_day_from_dark, byteArrayOutputStream, ll);
                    }
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_chanoka_al_hanisim_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_chanoka_al_hanisim_" + ".mp3"));
                    addToFileList(Noosach.ASHKENAZ, "a_shachrit_chanoka_al_hanisim_");
                    audio_index++;
                }
                break;
            case "a_shachrit_purim_al_hanisim":
                if (OpeningMenu.special_day.equals("purim") || OpeningMenu.next_day_special_day.equals("purim")) {
                    if (!OpeningMenu.next_day_special_day.equals("purim")) {
                        fillText(R.raw.message_special_day_until_dark, byteArrayOutputStream, ll);
                    }
                    if (OpeningMenu.next_day_special_day.equals("purim") && (!OpeningMenu.special_day.equals("purim"))) {
                        fillText(R.raw.special_day_from_dark, byteArrayOutputStream, ll);
                    }
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_purim_al_hanisim_);
                    addToFileList(Noosach.ASHKENAZ, "a_shachrit_purim_al_hanisim_");
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_purim_al_hanisim_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_rosh_hodesh_yale_veyavo":
                if (OpeningMenu.rosh_hodesh || OpeningMenu.hebrew_date == 29) {
                    if (OpeningMenu.hebrew_date == 29) {
                        if (app.info.zmanim.is_before_shkia()) {
                            break;
                        }
                    }
                    if (OpeningMenu.hebrew_date == 1) {
                        if (!app.info.zmanim.is_before_shkia()) {
                            break;
                        }
                    }
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_rosh_hodesh_yale_veyavo_" + ".mp3"));
                    addToFileList(Noosach.ASHKENAZ, "a_shachrit_rosh_hodesh_yale_veyavo_");
                    audio_index++;
                }
                break;
            case "a_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo_);
                    addToFileList(Noosach.ASHKENAZ, "a_shachrit_hol_hamoed_pesach_yale_veyavo_");

                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_hol_hamoed_pesach_yale_veyavo_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_hol_hamoed_sukkot_yale_veyavo_" + ".mp3"));
                    addToFileList(Noosach.ASHKENAZ, "a_shachrit_hol_hamoed_sukkot_yale_veyavo_");

                    audio_index++;
                }
                break;
            case "neharot_bavel":
                if (OpeningMenu.no_tachanoon.equals("")) {
                    fillText(R.raw.neharot_bavel, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.neharot_bavel_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "neharot_bavel_" + ".mp3"));
                    addToFileList(Noosach.ASHKENAZ, "neharot_bavel_");

                    audio_index++;
                    fillText(R.raw.a_zimoon, byteArrayOutputStream, ll);

                }
                break;
            case "shir_hamalot"://the night before dont suits
                if (!OpeningMenu.no_tachanoon.equals("")) {
                    fillText(R.raw.shir_hamalot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.shir_hamalot_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "shir_hamalot_" + ".mp3"));
                    addToFileList(Noosach.ASHKENAZ, "shir_hamalot_");

                    audio_index++;
                    fillText(R.raw.a_zimoon, byteArrayOutputStream, ll);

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
                    fillText(R.raw.a_rosh_hodesh_harachaman, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_rosh_hodesh_harachaman_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_rosh_hodesh_harachaman_" + ".mp3"));
                    addToFileList(Noosach.ASHKENAZ, "a_rosh_hodesh_harachaman_");
                    audio_index++;
                }
                break;
            case "a_sukkot_harachaman":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_sukkot_harachaman, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_sukkot_harachaman_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_sukkot_harachaman_" + ".mp3"));
                    addToFileList(Noosach.ASHKENAZ, "a_sukkot_harachaman_");

                    audio_index++;
                }
                break;
            case "a_magdil":
                if (!(OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("hol " +
                        "hamoed pessach") || OpeningMenu.special_day.equals("hol hamoed sukkot"))) {
                    fillText(R.raw.a_magdil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_magdil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_magdil_" + ".mp3"));
                    addToFileList(Noosach.ASHKENAZ, "a_magdil_");
                    audio_index++;
                }
                break;
            case "a_yesh_mosaf_migdol"://the night before dont suits
                if (OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("hol " +
                        "hamoed pessach") || OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    fillText(R.raw.a_yesh_mosaf_migdol, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_yesh_mosaf_migdol_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_yesh_mosaf_migdol_" + ".mp3"));
                    addToFileList(Noosach.ASHKENAZ, "a_yesh_mosaf_migdol_");
                    audio_index++;
                }
                break;
            case "a_birkat_hamazon_1":
                if (getIntent().getStringExtra("nosach").equals("אשכנז")) {
                    fillText(R.raw.a_birkat_hamazon_1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_birkat_hamazon_1_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_birkat_hamazon_1_" + ".mp3"));
                    addToFileList(Noosach.ASHKENAZ, "a_birkat_hamazon_1_");

                    audio_index++;
                } else {
                    fillText(R.raw.s_birkat_hamazon_1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_birkat_hamazon_1_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "s_birkat_hamazon_1_" + ".mp3"));
                    addToFileList(Noosach.ASHKENAZ, "s_birkat_hamazon_1_");
                    audio_index++;
                }
                break;
            case "a_birkat_hamazon_2":
                fillText(R.raw.a_birkat_hamazon_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_birkat_hamazon_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_birkat_hamazon_2_" + ".mp3"));
                addToFileList(Noosach.ASHKENAZ, "a_birkat_hamazon_2_");
                audio_index++;
                break;
            case "a_birkat_hamazon_3":
                fillText(R.raw.a_birkat_hamazon_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_birkat_hamazon_3_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_birkat_hamazon_3_" + ".mp3"));
                addToFileList(Noosach.ASHKENAZ, "a_birkat_hamazon_3_");
                audio_index++;
                break;
            case "a_birkat_yerushalayim":
                fillText(R.raw.a_birkat_yerushalayim, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_birkat_hamazon_4_);
                addToFileList(Noosach.ASHKENAZ, "a_birkat_hamazon_4_");
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_birkat_hamazon_4_" + ".mp3"));
                audio_index++;
                break;
            case "a_birkat_hamazon_4":
                fillText(R.raw.a_birkat_hamazon_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.blank_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                addToFileList(Noosach.ASHKENAZ, "blank_");
                audio_index++;
                break;
            case "a_birkat_hamazon_5":
                fillText(R.raw.a_birkat_hamazon_5, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_birkat_hamazon_5_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_birkat_hamazon_5_" + ".mp3"));
                addToFileList(Noosach.ASHKENAZ, "a_birkat_hamazon_5_");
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