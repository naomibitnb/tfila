package com.vers1.tfila.Ashkenaz;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import androidx.annotation.RequiresApi;

import com.vers1.tfila.R;
import com.vers1.tfila.TfilaText;
import com.vers1.tfila.enums.HebrewMonths;
import com.vers1.tfila.enums.SpecialDays;

import java.io.ByteArrayOutputStream;
import java.io.IOException;


public class AshkenazShachrit extends TfilaText {

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.general_tfila_layout);
        LinearLayout rl = (LinearLayout) findViewById(R.id.tl);

        setLayoutVisibilty();
        hazan = "ittai";

        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (minyanYahidSound.minyan) {
            this.fillText(R.raw.a_a_shachrit_cut, byteArrayOutputStream, ll);
        } else {
            this.fillText(R.raw.a_a_shachrit_sound_cut, byteArrayOutputStream, ll);
            if (minyanYahidSound.sound) {
                initNextPrevCallbacks();
                try {
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                } catch (IOException e) {
                    e.printStackTrace();
                }
                findViewById(R.id.Play).setOnClickListener(new View.OnClickListener() {

                    public void onClick(View v) {
                        findViewById(R.id.Play).setVisibility(View.GONE);
                        findViewById(R.id.Pause).setVisibility(View.VISIBLE);
                        play(v);
                        text_views_list.get(text_views_list.size()-1).addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                            @Override
                            public void onLayoutChange(View v, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                                double scrollViewHeight = oldBottom - sv.getHeight();
                                double getScrollY = sv.getScrollY();
                                double scrollPosition = (getScrollY / scrollViewHeight);

                                double newSVHeigth = bottom - sv.getHeight();

                                sv.smoothScrollTo(0, (int) (scrollPosition*newSVHeigth));
                            }
                        });
                    }
                });
            }
        }

    }


    public void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                             LinearLayout ll) throws IOException {
        int begining_audio_index =  audio_index;
        switch (func) {
            case "סיום התפילה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazShachrit.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
            case "a_shachrit_wich_maftir":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    fillText(R.raw.shachrit_pessach_kria_batora_maftir, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_which_kria_batora":
                if (datesFromTable.hebrew_date == 30 || datesFromTable.hebrew_date == 1) {
                    fillText(R.raw.kria_batora_rosh_hodesh, byteArrayOutputStream, ll);
                } else if (datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    if (datesFromTable.kriat_hatora.equals("ner1")) {
                        fillText(R.raw.shachrit_kria_batora_chanoka_1, byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.kriat_hatora.equals("ner2")) {
                        fillText(R.raw.shachrit_kria_batora_chanoka_2, byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.kriat_hatora.equals("ner3")) {
                        fillText(R.raw.shachrit_kria_batora_chanoka_3, byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.kriat_hatora.equals("ner4")) {
                        fillText(R.raw.shachrit_kria_batora_chanoka_4, byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.kriat_hatora.equals("ner5")) {
                        fillText(R.raw.shachrit_kria_batora_chanoka_5, byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.kriat_hatora.equals("ner6")) {
                        fillText(R.raw.kria_batora_rosh_hodesh, byteArrayOutputStream, ll);
                        fillText(R.raw.shachrit_kria_batora_chanoka_6, byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.kriat_hatora.equals("ner7")) {
                        if (datesFromTable.hebrew_date == 1) {
                            fillText(R.raw.kria_batora_rosh_hodesh, byteArrayOutputStream, ll);
                        }
                        fillText(R.raw.shachrit_kria_batora_chanoka_7, byteArrayOutputStream,
                                ll);
                    }
                    if (datesFromTable.kriat_hatora.equals("ner8")) {
                        fillText(R.raw.shachrit_kria_batora_chanoka_8, byteArrayOutputStream, ll);
                    }
                } else if (datesFromTable.special_day.equals(SpecialDays.PURIM)) {
                    fillText(R.raw.shachrit_kria_batora_purim, byteArrayOutputStream, ll);
                } else if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    if (datesFromTable.hebrew_date == 16) {
                        fillText(R.raw.shachrit_pessach_kria_batora_shor_o_keves, byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.hebrew_date == 17) {
                        fillText(R.raw.shachrit_pessach_kria_batora_kadesh_li, byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.hebrew_date == 18) {
                        if (datesFromTable.day_of_week.equals("sunday")) {
                            fillText(R.raw.shachrit_pessach_kria_batora_kadesh_li, byteArrayOutputStream, ll);
                        } else {
                            fillText(R.raw.shachrit_pessach_kria_batora_im_kesef, byteArrayOutputStream, ll);
                        }
                    }
                    if (datesFromTable.hebrew_date == 19) {
                        if (datesFromTable.day_of_week.equals("monday")) {
                            fillText(R.raw.shachrit_pessach_kria_batora_im_kesef, byteArrayOutputStream, ll);
                        } else {
                            fillText(R.raw.shachrit_pessach_kria_batora_psol_leha, byteArrayOutputStream, ll);
                        }
                    }
                    if (datesFromTable.hebrew_date == 20) {
                        fillText(R.raw.shachrit_pessach_kria_batora_vayedaber_hashem, byteArrayOutputStream, ll);
                    }
                } else if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    if (datesFromTable.hebrew_date == 16) {
                        fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_2, byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.hebrew_date == 17) {
                        fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_3,
                                byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.hebrew_date == 18) {
                        fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_4,
                                byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.hebrew_date == 19) {
                        fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_5,
                                byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.hebrew_date == 20) {
                        fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_6,
                                byteArrayOutputStream, ll);
                    }
                    if (datesFromTable.hebrew_date == 21) {
                        fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_7,
                                byteArrayOutputStream, ll);
                    }
                } else if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    fillText(R.raw.tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                } else if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    fillText(R.raw.shachrit_tisha_beav_kria_batora_everyone, byteArrayOutputStream, ll);
                } else if (datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals("thursday")) {
                    switch (datesFromTable.kriat_hatora) {
                        case "bereshit":
                            fillText(R.raw.bereshit, byteArrayOutputStream, ll);
                            break;
                        case "noah":
                            fillText(R.raw.noah, byteArrayOutputStream, ll);
                            break;
                        case "lech_lecha":
                            fillText(R.raw.lech_lecha, byteArrayOutputStream, ll);
                            break;
                        case "vayera":
                            fillText(R.raw.vayera, byteArrayOutputStream, ll);
                            break;
                        case "hayi_sara":
                            fillText(R.raw.hayi_sara, byteArrayOutputStream, ll);
                            break;
                        case "toldot":
                            fillText(R.raw.toldot, byteArrayOutputStream, ll);
                            break;
                        case "vayeche":
                            fillText(R.raw.vayeche, byteArrayOutputStream, ll);
                            break;
                        case "vaishlach":
                            fillText(R.raw.vaishlach, byteArrayOutputStream, ll);
                            break;
                        case "vayeshev":
                            fillText(R.raw.vayeshev, byteArrayOutputStream, ll);
                            break;
                        case "vaigash":
                            fillText(R.raw.vaigash, byteArrayOutputStream, ll);
                            break;
                        case "vayehi":
                            fillText(R.raw.vayehi, byteArrayOutputStream, ll);
                            break;
                        case "shmot":
                            fillText(R.raw.shmot, byteArrayOutputStream, ll);
                            break;
                        case "vaera":
                            fillText(R.raw.vaera, byteArrayOutputStream, ll);
                            break;
                        case "bo":
                            fillText(R.raw.bo, byteArrayOutputStream, ll);
                            break;
                        case "beshalach":
                            fillText(R.raw.beshalach, byteArrayOutputStream, ll);
                            break;
                        case "itro":
                            fillText(R.raw.itro, byteArrayOutputStream, ll);
                            break;
                        case "mishpatim":
                            fillText(R.raw.mishpatim, byteArrayOutputStream, ll);
                            break;
                        case "troma":
                            fillText(R.raw.troma, byteArrayOutputStream, ll);
                            break;
                        case "techave":
                            fillText(R.raw.techave, byteArrayOutputStream, ll);
                            break;
                        case "ki_tisa":
                            fillText(R.raw.ki_tisa, byteArrayOutputStream, ll);
                            break;
                        case "vayakhel":
                            fillText(R.raw.vayakhel, byteArrayOutputStream, ll);
                            break;
                        case "pekodei":
                            fillText(R.raw.pekodei, byteArrayOutputStream, ll);
                            break;
                        case "vaikra":
                            fillText(R.raw.vaikra, byteArrayOutputStream, ll);
                            break;
                        case "chav":
                            fillText(R.raw.chav, byteArrayOutputStream, ll);
                            break;
                        case "shmini":
                            fillText(R.raw.shmini, byteArrayOutputStream, ll);
                            break;
                        case "tazria":
                            fillText(R.raw.tazria, byteArrayOutputStream, ll);
                            break;
                        case "mechora":
                            fillText(R.raw.mechora, byteArrayOutputStream, ll);
                            break;
                        case "achrei_mot":
                            fillText(R.raw.achrei_mot, byteArrayOutputStream, ll);
                            break;
                        case "kdoshim":
                            fillText(R.raw.kdoshim, byteArrayOutputStream, ll);
                            break;
                        case "amor":
                            fillText(R.raw.amor, byteArrayOutputStream, ll);
                            break;
                        case "behar":
                            fillText(R.raw.behar, byteArrayOutputStream, ll);
                            break;
                        case "behokotai":
                            fillText(R.raw.behokotai, byteArrayOutputStream, ll);
                            break;
                        case "bamidbar":
                            fillText(R.raw.bamidbar, byteArrayOutputStream, ll);
                            break;
                        case "neso":
                            fillText(R.raw.neso, byteArrayOutputStream, ll);
                            break;
                        case "behalotcha":
                            fillText(R.raw.behalotcha, byteArrayOutputStream, ll);
                            break;
                        case "shlach":
                            fillText(R.raw.shlach, byteArrayOutputStream, ll);
                            break;
                        case "korach":
                            fillText(R.raw.korach, byteArrayOutputStream, ll);
                            break;
                        case "hokat":
                            fillText(R.raw.hokat, byteArrayOutputStream, ll);
                            break;
                        case "balak":
                            fillText(R.raw.balak, byteArrayOutputStream, ll);
                            break;
                        case "pinhas":
                            fillText(R.raw.pinhas, byteArrayOutputStream, ll);
                            break;
                        case "matot":
                            fillText(R.raw.matot, byteArrayOutputStream, ll);
                            break;
                        case "masei":
                            fillText(R.raw.masei, byteArrayOutputStream, ll);
                            break;
                        case "dvarim":
                            fillText(R.raw.dvarim, byteArrayOutputStream, ll);
                            break;
                        case "vaethanan":
                            fillText(R.raw.vaethanan, byteArrayOutputStream, ll);
                            break;
                        case "ekev":
                            fillText(R.raw.ekev, byteArrayOutputStream, ll);
                            break;
                        case "reeh":
                            fillText(R.raw.reeh, byteArrayOutputStream, ll);
                            break;
                        case "shoftim":
                            fillText(R.raw.shoftim, byteArrayOutputStream, ll);
                            break;
                        case "ki_teche":
                            fillText(R.raw.ki_teche, byteArrayOutputStream, ll);
                            break;
                        case "ki_tavo":
                            fillText(R.raw.ki_tavo, byteArrayOutputStream, ll);
                            break;
                        case "nichavim":
                            fillText(R.raw.nichavim, byteArrayOutputStream, ll);
                            break;
                        case "vayelech":
                            fillText(R.raw.vayelech, byteArrayOutputStream, ll);
                            break;
                        case "vezot_habracha":
                            fillText(R.raw.vezot_habracha, byteArrayOutputStream, ll);
                            break;
                    }
                }
                break;
            case "a_shachrit_wich_haftara":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    fillText(R.raw.a_before_haftara, byteArrayOutputStream, ll);
                    fillText(R.raw.shachrit_tisha_beav_haftara_everyone, byteArrayOutputStream, ll);
                    fillText(R.raw.a_after_haftara, byteArrayOutputStream, ll);
                }
                if (datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)) {
                    fillText(R.raw.shachrit_yom_hazmaut_haftara_everyone, byteArrayOutputStream, ll);
                    fillText(R.raw.shachrit_yom_hazmaut_after_hatara_tosafot, byteArrayOutputStream, ll);
                }
                break;
            case "megilat_ester":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM) || datesFromTable.special_day.equals(
                        "megilat ester")) {
                    fillText(R.raw.megilat_ester, byteArrayOutputStream, ll);
                }
                break;
            case "brachot_before_megilat_esther":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM)||datesFromTable.special_day.equals("megilat ester")) {
                    fillText(R.raw.brachot_before_megilat_esther, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "brachot_after_megilat_esther":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM)||datesFromTable.special_day.equals("megilat ester")) {
                    fillText(R.raw.brachot_after_megilat_esther, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "megilat_ester_just_megila":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM)||datesFromTable.special_day.equals("megilat ester")) {
                    fillText(R.raw.megilat_ester_just_megila, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_s_mizmorim_achrei_megila":
                fillText(R.raw.a_s_mizmorim_achrei_megila, byteArrayOutputStream, ll);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                audio_index++;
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
            case "a_birkat_talit_tfilin":
                fillText(R.raw.a_birkat_talit_tfilin, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_birkat_talit_tfilin_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_birkat_talit_tfilin_" + ".mp3"));
                audio_index++;
                break;
            case "a_shachrit_tfilin_tishabeav_msg":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_tfilin_tishabeav_msg, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_hol_hamoed_tfilin":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_tfilin, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_tisha_beav_aheasa_licolchorki":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_tisha_beav_aheasa_licolchorki, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "shachrit_rosh_hodesh_krobanot":
                if (datesFromTable.rosh_hodesh) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.shachrit_rosh_hodesh_krobanot, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "shachrit_rosh_hodesh_krobanot_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;


            case "a_shachrit_tachanoon_no_sheni_hamishi":
                if ((!datesFromTable.day_of_week.equals("monday") && !datesFromTable.day_of_week.equals(
                        "thursday") && !datesFromTable.day_of_week.equals("saturday")) && datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.a_shachrit_tachanoon_no_sheni_hamishi, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_hechi_kadish_no_ayt":
                if (!(datesFromTable.aseret_yemei_tshova)) {
                    fillText(R.raw.a_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_ayt_hechi_kadish":
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_ayt_hechi_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_yatom_kadish_ragil":
                if (!(datesFromTable.aseret_yemei_tshova)) {
                    fillText(R.raw.a_shachrit_yatom_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_ayt_yatom_kadish":
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_ayt_yatom_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_titkabal_kadish_ragil_achrei_amida":
                if (datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    fillText(R.raw.a_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_hechi_kadish_ragil_achrei_amida":
                if (!(datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.aseret_yemei_tshova)) {
                    fillText(R.raw.a_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_ayt_titkabal_kadish":
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_ayt_titkabal_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_titkabal_kadish_ragil":
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_ayt_derabanan_kadish":
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_ayt_derabanan_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_derabanan_kadish_ragil":
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_derabanan_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_rosh_hodesh_mosaf":
                if (datesFromTable.rosh_hodesh) {
                    fillText(R.raw.a_shachrit_rosh_hodesh_mosaf, byteArrayOutputStream, ll);
                }
                break;

            case "a_shachrit_birkot_hashahar_1_1":
                fillText(R.raw.a_shachrit_birkot_hashahar_1_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_birkot_hashahar_1_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_birkot_hashahar_1_1_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_birkot_hashahar_1_2":
                fillText(R.raw.a_shachrit_birkot_hashahar_1_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_birkot_hashahar_1_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_birkot_hashahar_1_2_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_birkot_hashahar_2":
                fillText(R.raw.a_shachrit_birkot_hashahar_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_birkot_hashahar_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_birkot_hashahar_2_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_birkot_hashahar_3_1":
                fillText(R.raw.a_shachrit_birkot_hashahar_3_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_birkot_hashahar_3_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_birkot_hashahar_3_1_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_birkot_hashahar_3_2":
                fillText(R.raw.a_shachrit_birkot_hashahar_3_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_birkot_hashahar_3_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_birkot_hashahar_3_2_" + ".mp3"));
                audio_index++;
                
                break;
            case "s_akeda":
                fillText(R.raw.s_akeda, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_akeda_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_akeda_"+".mp3"));
                audio_index++;
                break;
            case "s_shacharit_koorbanot_1":
                fillText(R.raw.s_shacharit_koorbanot_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_koorbanot_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_koorbanot_1_"+".mp3"));
                audio_index++;
                break;
            case "s_shacharit_koorbanot_2":
                fillText(R.raw.s_shacharit_koorbanot_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_koorbanot_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_koorbanot_2_"+".mp3"));
                audio_index++;
                break;
            case "a_shachrit_barooch_sheamar_3":
                fillText(R.raw.a_shachrit_barooch_sheamar_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_barooch_sheamar_3_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_barooch_sheamar_3_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_hodu":
                fillText(R.raw.a_shachrit_hodu, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_hodu_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_hodu_" + ".mp3"));
                audio_index++;
                
                break;

            case "a_shachrit_yehi_cvod_4":
                fillText(R.raw.a_shachrit_yehi_cvod_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_yehi_cvod_4_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_yehi_cvod_4_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_haleluyah1":
                fillText(R.raw.a_haleluyah1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_haleluyah1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_haleluyah1_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_haleluyah2":
                fillText(R.raw.a_haleluyah2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_haleluyah2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_haleluyah2_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_barooch_veyivarech_david":
                fillText(R.raw.a_barooch_veyivarech_david, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_barooch_veyivarech_david_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_barooch_veyivarech_david_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shirat_hayam":
                fillText(R.raw.a_shirat_hayam, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shirat_hayam_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shirat_hayam_" + ".mp3"));
                audio_index++;
                
                break;

            case "a_shacharit_birkot_shma_yahid_1":
                fillText(R.raw.a_shacharit_birkot_shma_yahid_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shacharit_birkot_shma_yahid_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shacharit_birkot_shma_yahid_1_" + ".mp3"));
                audio_index++;
                
                break;
            case "s_shacharit_birkot_shma_yahid_2":
                fillText(R.raw.s_shacharit_birkot_shma_yahid_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_birkot_shma_yahid_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "s_shacharit_birkot_shma_yahid_2_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shacharit_birkot_shma_yahid_3":
                fillText(R.raw.a_shacharit_birkot_shma_yahid_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shacharit_birkot_shma_yahid_3_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shacharit_birkot_shma_yahid_3_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_7":
                fillText(R.raw.a_shachrit_amida_7, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_7_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_7_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_8":
                //audio_id_list.add(R.raw.a_shachrit_amida_8_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_8_" + ".mp3"));
                fillText(R.raw.a_shachrit_amida_8, byteArrayOutputStream, ll);
                audio_index++;
                
                break;
            case "a_shachrit_amida_9":
                //audio_id_list.add(R.raw.a_shachrit_amida_9_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_9_" + ".mp3"));
                fillText(R.raw.a_shachrit_amida_9, byteArrayOutputStream, ll);
                audio_index++;
                
                break;
            case "a_shachrit_amida_10":
                //audio_id_list.add(R.raw.a_shachrit_amida_10_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_10_" + ".mp3"));
                fillText(R.raw.a_shachrit_amida_10, byteArrayOutputStream, ll);
                audio_index++;
                
                break;
            case "a_shachrit_amida_11":
                //audio_id_list.add(R.raw.a_shachrit_amida_11_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_11_" + ".mp3"));
                fillText(R.raw.a_shachrit_amida_11, byteArrayOutputStream, ll);
                audio_index++;
                
                break;
            case "a_shachrit_amida_12":
                //audio_id_list.add(R.raw.a_shachrit_amida_12_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_12_" + ".mp3"));
                fillText(R.raw.a_shachrit_amida_12, byteArrayOutputStream, ll);
                audio_index++;
                
                break;
            case "a_shachrit_amida_13":
                fillText(R.raw.a_shachrit_amida_13, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_13_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_13_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_14":
                fillText(R.raw.a_shachrit_amida_14, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_14_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_14_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_15":
                fillText(R.raw.a_shachrit_amida_15, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_15_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_15_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_16":
                fillText(R.raw.a_shachrit_amida_16, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_16_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_16_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_17":
                fillText(R.raw.a_shachrit_amida_17, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_17_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_17_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_18":
                fillText(R.raw.a_shachrit_amida_18, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_18_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_18_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_19":
                fillText(R.raw.a_shachrit_amida_19, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_19_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_19_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_20":
                fillText(R.raw.a_shachrit_amida_20, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_20_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_20_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_21":
                fillText(R.raw.a_shachrit_amida_21, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_21_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_21_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_22":
                fillText(R.raw.a_shachrit_amida_22, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_22_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_22_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_23":
                fillText(R.raw.a_shachrit_amida_23, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_23_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_23_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_24":
                fillText(R.raw.a_shachrit_amida_24, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_24_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_24_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_25":
                fillText(R.raw.a_shachrit_amida_25, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_25_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_25_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_ashrey":
                fillText(R.raw.a_ashrey, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_ashrey_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_ashrey_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_sound_27":
                fillText(R.raw.a_shachrit_sound_27, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_sound_27_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_sound_27_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_sound_29":
                fillText(R.raw.a_shachrit_sound_29, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_sound_29_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_sound_29_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_sound_30":
                fillText(R.raw.a_shachrit_sound_30, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_sound_30_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_sound_30_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_sound_31":
                fillText(R.raw.a_shachrit_sound_31, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_sound_31_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_sound_31_" + ".mp3"));
                audio_index++;
                
                break;

            case "a_shachrit_shabat_psokei_dezimra":
                if (datesFromTable.special_day.equals(SpecialDays.SHABBAT) || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)) {
                    fillText(R.raw.a_shachrit_shabat_psokei_dezimra, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_shabat_psokei_dezimra1":
                if (datesFromTable.special_day.equals(SpecialDays.SHABBAT) || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)) {
                    fillText(R.raw.a_shachrit_shabat_psokei_dezimra1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_shabat_psokei_dezimra1_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shabat_psokei_dezimra1_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_shabat_psokei_dezimra2":
                if (datesFromTable.special_day.equals(SpecialDays.SHABBAT) || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)) {
                    fillText(R.raw.a_shachrit_shabat_psokei_dezimra2, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_shabat_psokei_dezimra2_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shabat_psokei_dezimra2_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_shabat_psokei_dezimra3":
                if (datesFromTable.special_day.equals(SpecialDays.SHABBAT) || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)) {
                    fillText(R.raw.a_shachrit_shabat_psokei_dezimra3, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_shabat_psokei_dezimra3_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shabat_psokei_dezimra3_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_shabat_psokei_dezimra4":
                if (datesFromTable.special_day.equals(SpecialDays.SHABBAT) || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)) {
                    fillText(R.raw.a_shachrit_shabat_psokei_dezimra4, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_shabat_psokei_dezimra4_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shabat_psokei_dezimra4_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_mizmor_letoda":
                if ((!datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) && (!datesFromTable.special_day.equals(SpecialDays.EREV_PESSACH)) && (!datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR)) && (!datesFromTable.special_day.equals(SpecialDays.SHABBAT)) && (!datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH))) {
                    fillText(R.raw.a_shachrit_mizmor_letoda, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_mizmor_letoda_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_mizmor_letoda_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_shabat_nishmat_ishtabach":
                if (datesFromTable.special_day.equals(SpecialDays.SHABBAT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT) || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM)) {
                    fillText(R.raw.a_shachrit_shabat_nishmat_ishtabach, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_shabat_nishmat_ishtabach_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shabat_nishmat_ishtabach_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_ishtabach_ragil":
                fillText(R.raw.a_shachrit_ishtabach_ragil, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_ishtabach_ragil_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ishtabach_ragil_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_shir_hamalot_mimamakim":
                if (datesFromTable.aseret_yemei_tshova || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_shir_hamalot_mimamakim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_shir_hamalot_mimamakim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shir_hamalot_mimamakim_" + ".mp3"));
                    stopRed(byteArrayOutputStream);
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_ayt_zochreno":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_zochreno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_zochreno_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_kaich_morid_hatal":
                if (!datesFromTable.mashiv_haroach) {
                    fillText(R.raw.a_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_horef_mashiv":
                if (datesFromTable.mashiv_haroach) {
                    fillText(R.raw.a_shachrit_horef_mashiv, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_ayt_mi_camocha":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_mi_camocha_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_mi_camocha_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_regular_ata_kadosh":
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_regular_ata_kadosh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_regular_ata_kadosh_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_ata_kadosh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_ata_kadosh_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_kaich_birkat_hashanim":
                if (!datesFromTable.tal_matar) {
                    fillText(R.raw.a_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_kaich_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_kaich_birkat_hashanim_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_horef_birkat_hashanim":
                if (datesFromTable.tal_matar) {
                    fillText(R.raw.a_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_horef_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_horef_birkat_hashanim_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_ayt_hashiva":
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_hashiva_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_ragil_hashiva":
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    audio_index++;
                    
                    //audio_id_list.add(R.raw.a_shachrit_ragil_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ragil_hashiva_" + ".mp3"));
                }
                break;
            case "a_shachrit_tanit_chibor_aneno_shliachchibor":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_tanit_chibor_aneno_shliachchibor, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_rosh_hodesh_yale_veyavo":
                if (datesFromTable.rosh_hodesh) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_rosh_hodesh_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_hol_hamoed_pesach_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_hol_hamoed_sukkot_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_chanoka_al_hanisim":
                if (datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_chanoka_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_chanoka_al_hanisim_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_purim_al_hanisim":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_purim_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_purim_al_hanisim_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_ochtov":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_ochtov_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_ochtov_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_besefer_haim":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_besefer_haim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_besefer_haim_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ayt":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ayt_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_elokai_nechor_ayt_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ragil":
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_elokai_nechor_ragil_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_hol_hamoed_sukkot_netilat_lolav":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {//what with other days
                    // in sukkot and hoshanaraba
                    fillText(R.raw.a_shachrit_hol_hamoed_sukkot_netilat_lolav, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_netilat_lolav_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_hol_hamoed_sukkot_netilat_lolav_" + ".mp3"));
                    audio_index++;
                    
                }
                break;


            case "a_shachrit_halel_half_part1":
                if ((datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.SHVII_SHEL_PESSACH))
                        && !(datesFromTable.special_day.equals(
                        SpecialDays.YOM_HAATZMAUT) || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER) ||
                        datesFromTable.special_day.equals(SpecialDays.SHAVUOT) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) ||
                        datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) ||
                        datesFromTable.special_day.equals(SpecialDays.CHANUKA))
                ) {
                    fillText(R.raw.a_shachrit_halel_half_part1, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_halel_half_part1_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_halel_shalem_part1":
                if (datesFromTable.special_day.equals(
                        SpecialDays.YOM_HAATZMAUT) || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER) ||
                        datesFromTable.special_day.equals(SpecialDays.SHAVUOT) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) ||
                        datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) ||
                        datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    fillText(R.raw.a_shachrit_halel_shalem_part1, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_halel_shalem_part1_" + ".mp3"));
                    audio_index++;
                    
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_halel_half_part2_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_halel_half_part2":
                if ((datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.SHVII_SHEL_PESSACH))||(datesFromTable.special_day.equals(
                        SpecialDays.YOM_HAATZMAUT) || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER) || datesFromTable.special_day.equals(SpecialDays.SHAVUOT) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.CHANUKA))) {
                    fillText(R.raw.a_shachrit_halel_half_part2, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_halel_shalem_part1_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_halel_half_part2_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_tanit_chibor_avino_malkeno":
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_tanit_chibor_avino_malkeno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_tanit_chibor_avino_malkeno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_tanit_chibor_avino_malkeno_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_avino_malkeno":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_avino_malkeno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_avino_malkeno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_avino_malkeno_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_tachanoon_no_sheni_hamishi_yahid":
                if ((!datesFromTable.day_of_week.equals("monday") && !datesFromTable.day_of_week.equals(
                        "thursday") && !datesFromTable.day_of_week.equals("saturday")) && datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.a_shachrit_tachanoon_no_sheni_hamishi_yahid, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_tachanoon_no_sheni_hamishi_yahid_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_tachanoon_no_sheni_hamishi_yahid_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_tachanoon_sheni_hamishi":
                if ((datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals(
                        "thursday")) && datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.a_shachrit_tachanoon_sheni_hamishi, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_tachanoon_sheni_hamishi_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_tachanoon_sheni_hamishi_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_erech_apaim":
                if (!(datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(SpecialDays.CHANUKA) || datesFromTable.special_day.equals(SpecialDays.TU_BEAV) ||
                        datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.PURIM) ||
                        datesFromTable.special_day.equals(SpecialDays.PURIM_KATAN) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) ||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)
                        || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT) ||
                        datesFromTable.special_day.equals(SpecialDays.YOM_KIPPUR) || datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR) ||
                        datesFromTable.special_day.equals(SpecialDays.EREV_ROSH_HASHANA) || datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_SUKKOT) ||
                        datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_PESSACH) || datesFromTable.special_day.equals(SpecialDays.EREV_PESSACH) || datesFromTable.special_day.equals("erev shavoot") || datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_SHAVUOT))) {
                    fillText(R.raw.a_shachrit_erech_apaim, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_lamenacheach_yancha":
                if (!(datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(SpecialDays.TU_BESHVAT) || datesFromTable.special_day.equals(SpecialDays.CHANUKA) ||
                        datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.PURIM) ||
                        datesFromTable.special_day.equals(SpecialDays.PURIM_KATAN) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) ||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)
                        || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT) ||
                        datesFromTable.special_day.equals(SpecialDays.YOM_KIPPUR) || datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR) ||
                        datesFromTable.special_day.equals(SpecialDays.EREV_ROSH_HASHANA) || datesFromTable.special_day.equals(SpecialDays.CHANUKA) ||
                        datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_PESSACH) || datesFromTable.special_day.equals(SpecialDays.EREV_PESSACH))) {
                    fillText(R.raw.a_shachrit_lamenacheach_yancha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_lamenacheach_yancha_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_lamenacheach_yancha_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_kria_batora":
                if (datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals(
                        "thursday") || datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUKKOT) || datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) ||
                        datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) ||
                        datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)
                        ||datesFromTable.special_day.equals(SpecialDays.CHANUKA))
                {
                    fillText(R.raw.a_shachrit_kria_batora, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_barcho_no_kria_batora":
                if (!(datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals(
                        "thursday") || datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUKKOT) || !(datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)))) {//insert all the taniot
                    fillText(R.raw.a_shachrit_barcho_no_kria_batora, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_rosh_hodesh_mosaf_yahid":
                if (datesFromTable.rosh_hodesh) {
                    fillText(R.raw.a_shachrit_rosh_hodesh_mosaf_yahid, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_yomtov_mosaf":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                        fillText(R.raw.a_shachrit_hol_hamoed_pessach_mosaf, byteArrayOutputStream, ll);
                    } else {
                        fillText(R.raw.a_shachrit_hol_hamoed_sukkot_mosaf, byteArrayOutputStream, ll);
                    }
                }
                break;
            case "a_shachrit_hol_hamoed_pessach_mosaf_yahid":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    fillText(R.raw.a_shachrit_hol_hamoed_pessach_mosaf_yahid, byteArrayOutputStream, ll);

                }
                break;
            case "a_mincha_amida_1":
                fillText(R.raw.a_mincha_amida_1, byteArrayOutputStream, ll);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_mincha_amida_1_" + ".mp3"));
                audio_index++;
                break;
            case "a_hh_pesach_moosaf_part1":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    fillText(R.raw.a_hh_pesach_moosaf_part1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_hh_pesach_moosaf_part1_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_hh_pesach_moosaf_part1_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_hol_hamoed_succot_mosaf_yahid":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.a_shachrit_hol_hamoed_succot_mosaf_yahid, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_hh_succot_moosaf_part2":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.a_shachrit_hh_succot_moosaf_part2, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_hh_succot_moosaf_part2_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_hh_succot_moosaf_part2_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_hh_succot_moosaf_part1":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.a_shachrit_hh_succot_moosaf_part1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_hh_succot_moosaf_part1_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_hh_succot_moosaf_part1_" + ".mp3"));
                    audio_index++;
                    
                }
                break;

            case "s_shachrit_mosaf_korbanot_hol_hamoed_1":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) && datesFromTable.hebrew_date == 16) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_1_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "s_shachrit_mosaf_korbanot_hol_hamoed_1_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "s_shachrit_mosaf_korbanot_hol_hamoed_2":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) && datesFromTable.hebrew_date == 17) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_2, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_2_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "s_shachrit_mosaf_korbanot_hol_hamoed_2_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "s_shachrit_mosaf_korbanot_hol_hamoed_3":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) && datesFromTable.hebrew_date == 18) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_3, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_3_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "s_shachrit_mosaf_korbanot_hol_hamoed_3_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "s_shachrit_mosaf_korbanot_hol_hamoed_4":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) && datesFromTable.hebrew_date == 19) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_4, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_4_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "s_shachrit_mosaf_korbanot_hol_hamoed_4_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "s_shachrit_mosaf_korbanot_hol_hamoed_5":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) && datesFromTable.hebrew_date == 20) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_5, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_5_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "s_shachrit_mosaf_korbanot_hol_hamoed_5_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba":
                if (datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_yomtov_hoshanaraba_kdosha_mosaf":
                if (!datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) && !datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_yomtov_hoshanaraba_kdosha_mosaf, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_hol_hamoed_kdosha_mosaf":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)
                || datesFromTable.rosh_hodesh) {
                    fillText(R.raw.a_shachrit_hol_hamoed_kdosha_mosaf, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_sukkot_hoshanot":
                if (datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "hashanot_intro":
                if (datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    fillText(R.raw.hashanot_intro, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_leman_amitecha":
                if ((datesFromTable.special_day.equals(SpecialDays.YOM_KIPPUR) && (datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals("tuesday") || datesFromTable.day_of_week.equals("thursday"))) || (datesFromTable.hebrew_date == 16 && datesFromTable.day_of_week.equals("sunday"))) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_leman_amitecha, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_om_nechora":
                if ((datesFromTable.special_day.equals(SpecialDays.YOM_KIPPUR) && datesFromTable.day_of_week.equals("saturday"))
                        || (datesFromTable.hebrew_date == 17 && datesFromTable.day_of_week.equals(
                        "saturday")) || (datesFromTable.hebrew_date == 19 && datesFromTable.day_of_week.equals("saturday")) || (datesFromTable.hebrew_date == 20 && datesFromTable.day_of_week.equals("saturday"))) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_om_nechora, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_even_shtia":
                if ((datesFromTable.hebrew_date == 16 && (datesFromTable.day_of_week.equals("tuesday") || datesFromTable.day_of_week.equals("wednesday") || datesFromTable.day_of_week.equals("friday"))) || (datesFromTable.hebrew_date == 18 && datesFromTable.day_of_week.equals("tuesday"))) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_even_shtia, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_eeroch_shavi":
                if ((datesFromTable.hebrew_date == 17 && (datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals("wednesday") || datesFromTable.day_of_week.equals("thursday"))) || (datesFromTable.hebrew_date == 18 && datesFromTable.day_of_week.equals("sunday"))) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_eeroch_shavi, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_om_ani_homa":
                if ((datesFromTable.hebrew_date == 18 && datesFromTable.day_of_week.equals("thursday"))) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_om_ani_homa, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_el_lamosheot":
                if ((datesFromTable.hebrew_date == 18 && datesFromTable.day_of_week.equals("friday")) || (datesFromTable.hebrew_date == 19 && (datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals("wednesday") || datesFromTable.day_of_week.equals("friday")))) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_el_lamosheot, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_adon_hamoshia":
                if (datesFromTable.hebrew_date == 20 && (datesFromTable.day_of_week.equals("sunday") || datesFromTable.day_of_week.equals("tuesday") || datesFromTable.day_of_week.equals("thursday"))) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_adon_hamoshia, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_hoshana_raba_sheva_hapiutim":
                if (datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_hoshana_raba_sheva_hapiutim, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_cehoshata_elim":
                if (!datesFromTable.day_of_week.equals("saturday")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_cehoshata_elim, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_sukkot_hoshanot_cehoshata_adam":
                if (datesFromTable.day_of_week.equals("saturday")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_cehoshata_adam, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_sukkot_hoshanot_hoshia_et_amecha":
                if (!datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_hoshia_et_amecha, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_shir_shel_yom":
                fillText(R.raw.shir_shel_yom_heading, byteArrayOutputStream, ll);
                switch (datesFromTable.day_of_week) {
                    case "sunday":
                        fillText(R.raw.a_shachrit_shir_shelyom_sunday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_sunday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shir_shelyom_sunday_" + ".mp3"));
                        audio_index++;
                        break;
                    case "monday":
                        fillText(R.raw.a_shachrit_shir_shelyom_monday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_monday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shir_shelyom_monday_" + ".mp3"));
                        audio_index++;
                        break;
                    case "tuesday":
                        fillText(R.raw.a_shachrit_shir_shelyom_tuesday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_tuesday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shir_shelyom_tuesday_" + ".mp3"));
                        audio_index++;
                        break;
                    case "wednesday":
                        fillText(R.raw.a_shachrit_shir_shelyom_wednesday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_wednesday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shir_shelyom_wednesday_" + ".mp3"));
                        audio_index++;
                        break;
                    case "thursday":
                        fillText(R.raw.a_shachrit_shir_shelyom_thursday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_thursday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shir_shelyom_thursday_" + ".mp3"));
                        audio_index++;
                        break;
                    case "friday":
                        fillText(R.raw.a_shachrit_shir_shelyom_friday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_friday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shir_shelyom_friday_" + ".mp3"));
                        audio_index++;
                        break;
                }
                

                break;
            case "a_shachrit_rosh_hodesh_barchi_nafshi":
                if (datesFromTable.rosh_hodesh) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_rosh_hodesh_barchi_nafshi_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ledavid_ori":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) || (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) && datesFromTable.hebrew_date <= 21)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ledavid_ori, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ledavid_ori_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ledavid_ori_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            default:
                if (func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazShachrit.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                return;

        }
        if ((begining_audio_index != audio_index)) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazShachrit.this);
            byteArrayOutputStream.reset();
        }
    }
}