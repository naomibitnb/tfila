
package com.vers1.tfila.Ashkenaz;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

import com.vers1.tfila.R;
import com.vers1.tfila.TfilaText;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;


public class AshkenazMinchaSound extends TfilaText {

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        hazan = "ittai";

        audio_index_jump_list = new ArrayList<>();
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        if (minyanYahidSound.minyan) {
            this.fillText(R.raw.a_mincha_cut, byteArrayOutputStream, ll);

        } else {
            this.fillText(R.raw.a_mincha_sound_cut, byteArrayOutputStream, ll);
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
                }
            });
        }
    }

    public void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                             LinearLayout ll) throws IOException {
        int begining_audio_index =  audio_index;
        switch (func) {
//            case "אשרי יושבי":
//            case "קריאת התורה":
//            case "עמידה":
//            case "אבינו מלכינו":
//            case "תחנון":
//            case "עלינו לשבח":
//                audio_index_jump_list.add(audio_index);
//                TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazMinchaSound.this);
//                byteArrayOutputStream.reset();
//                ++IDitemSelected;
//                break;
//            case "חצי קדיש":
//            case "קדיש תתקבל":
//            case "קדיש":
            case "סיום התפילה":
//                audio_index_jump_list.remove(audio_index_jump_list.size() - 1);
//                audio_index_jump_list.add(audio_index);
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazMinchaSound.this);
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
            case "a_ashrey":
                //audio_id_list.add(R.raw.a_ashrey_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_ashrey_.mp3"));
                fillText(R.raw.a_ashrey, byteArrayOutputStream, ll);
                audio_index++;
                break;
            case "a_mincha_amida_1":
                //audio_id_list.add(R.raw.a_mincha_amida_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_mincha_amida_1_" + ".mp3"));
                fillText(R.raw.a_mincha_amida_1, byteArrayOutputStream, ll);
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
                fillText(R.raw.a_shachrit_amida_9, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_9_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_9_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_10":
                fillText(R.raw.a_shachrit_amida_10, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_10_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_10_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_11":
                fillText(R.raw.a_shachrit_amida_11, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_11_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_11_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_12":
                fillText(R.raw.a_shachrit_amida_12, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_12_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_12_" + ".mp3"));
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
            case "a_mincha_amida_18_1":
                fillText(R.raw.a_mincha_amida_18_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_mincha_amida_18_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_mincha_amida_18_1_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_mincha_amida_18_2":
                fillText(R.raw.a_mincha_amida_18_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_mincha_amida_18_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_mincha_amida_18_2_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_shachrit_amida_19":
                fillText(R.raw.a_shachrit_amida_19, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_amida_19_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_19_" + ".mp3"));
                audio_index++;
                
                break;
            case "a_mincha_tishabeav_amida_19":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    fillText(R.raw.a_mincha_tishabeav_amida_19, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_mincha_tishabeav_amida_19_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_mincha_tishabeav_amida_19_" + ".mp3"));
                    audio_index++;
                    
                }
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
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    fillText(R.raw.a_shachrit_amida_23, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_amida_23_" + ".mp3"));
                }
                else{
                    fillText(R.raw.a_shachrit_amida_23_shalom_rav, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_23_shalom_rav_"+".mp3"));
                }
                audio_index++;
                
                break;
            case "a_shachrit_tanit_chibor_aneno_shliachchibor":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_tanit_chibor_aneno_shliachchibor, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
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
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_regular_ata_kadosh_" + ".mp3"));
                    //audio_id_list.add(R.raw.a_shachrit_regular_ata_kadosh_);
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_ata_kadosh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_ata_kadosh_" + ".mp3"));
                    stopRed(byteArrayOutputStream);
                    audio_index++;
                    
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
                    //audio_id_list.add(R.raw.a_shachrit_ayt_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_hashiva_" + ".mp3"));
                    fillText(R.raw.a_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_ragil_hashiva":
                if (!datesFromTable.aseret_yemei_tshova) {
                    //audio_id_list.add(R.raw.a_shachrit_ragil_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ragil_hashiva_" + ".mp3"));
                    fillText(R.raw.a_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_rosh_hodesh_yale_veyavo":
                if (datesFromTable.rosh_hodesh) {
                    startRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_rosh_hodesh_yale_veyavo_" + ".mp3"));
                    fillText(R.raw.a_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_hol_hamoed_pesach_yale_veyavo_" + ".mp3"));
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    startRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_hol_hamoed_sukkot_yale_veyavo_" + ".mp3"));
                    fillText(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_chanoka_al_hanisim":
                if (datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    //audio_id_list.add(R.raw.a_shachrit_chanoka_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_chanoka_al_hanisim_" + ".mp3"));
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_purim_al_hanisim":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM)) {
                    //audio_id_list.add(R.raw.a_shachrit_purim_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_purim_al_hanisim_" + ".mp3"));
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_ochtov":
                if (datesFromTable.aseret_yemei_tshova) {
                    //audio_id_list.add(R.raw.a_shachrit_ayt_ochtov_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_ochtov_" + ".mp3"));
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_besefer_haim":
                if (datesFromTable.aseret_yemei_tshova) {
                    //audio_id_list.add(R.raw.a_shachrit_ayt_besefer_haim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_besefer_haim_" + ".mp3"));
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ayt":
                if (datesFromTable.aseret_yemei_tshova) {
                    //audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ayt_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_elokai_nechor_ayt_" + ".mp3"));
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ragil":
                if (!datesFromTable.aseret_yemei_tshova) {
                    //audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_elokai_nechor_ragil_" + ".mp3"));
                    fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    audio_index++;
                    
                }
                break;
            case "a_shachrit_birkat_yerushalaim_tisha_beav":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_birkat_yerushalaim_tisha_beav, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_birkat_yerushalaim_tisha_beav_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_birkat_yerushalaim_tisha_beav_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_birkat_yerushalaim_ragil":
                if (!datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    fillText(R.raw.a_shachrit_birkat_yerushalaim_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_birkat_yerushalaim_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_birkat_yerushalaim_ragil_" + ".mp3"));
                    audio_index++;
                    
                }
                break;
            case "a_mincha_tanit_chibor_aneno":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_mincha_tanit_chibor_aneno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_mincha_tanit_chibor_aneno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_mincha_tanit_chibor_aneno_" + ".mp3"));
                    audio_index++;
                    
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_tanit_chibor_avino_malkeno":
                if ((datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER)&&datesFromTable.mincha_no_tachanoon.equals("")) || datesFromTable.special_day.equals(ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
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
                if (datesFromTable.mincha_no_tachanoon.equals("")) {
                    fillText(R.raw.a_shachrit_tachanoon_no_sheni_hamishi_yahid, byteArrayOutputStream,
                            ll);
                    //audio_id_list.add(R.raw.a_shachrit_tachanoon_no_sheni_hamishi_yahid_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_tachanoon_no_sheni_hamishi_yahid_" + ".mp3"));
                    audio_index++;
                    
                }
                break;

            case "a_shachrit_sound_30":
                fillText(R.raw.a_shachrit_sound_30, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_sound_30_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_sound_30_" + ".mp3"));
                audio_index++;
                
                break;

            case "a_mincha_tanit_chibor_kria_batora":
                if (datesFromTable.special_day.equals(
                        SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
                    fillText(R.raw.tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                }
                else if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    fillText(R.raw.mincha_tisha_beav_kria_batora_everyone, byteArrayOutputStream, ll);
                }
                break;
            case "e_shachrit_hachzarat_sefer_tora":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    fillText(R.raw.e_shachrit_hachzarat_sefer_tora, byteArrayOutputStream, ll);

                }
                break;
            case "a_mincha_which_kria_batora":
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) ||
                        datesFromTable.special_day.equals(ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)
                        || datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    fillText(R.raw.a_mincha_tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                }
                break;
            case "a_birkat_talit_tfilin":
                if(datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)){
                    fillText(R.raw.a_birkat_talit_tfilin, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_birkat_talit_tfilin_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_birkat_talit_tfilin_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_tfilin_tishabeav_msg":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_tfilin_tishabeav_msg, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_mincha_wich_haftara":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    fillText(R.raw.a_before_haftara, byteArrayOutputStream, ll);
                    fillText(R.raw.a_mincha_tisha_beav_haftara_kria_batora, byteArrayOutputStream, ll);
                    fillText(R.raw.a_after_haftara, byteArrayOutputStream, ll);
                } else if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    fillText(R.raw.tanit_chibor_haftara, byteArrayOutputStream, ll);
                }
                break;

            case "a_mincha_tanit_chibor_birkat_cohanim":
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check no tushabeav
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_mincha_tanit_chibor_birkat_cohanim, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_mincha_tishabeav_birkat_cohanim":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_mincha_tishabeav_birkat_cohanim, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
//            case "a_mincha_tahanoon":
//                if (datesFromTable.mincha_no_tachanoon.equals("")) {
//                    fillText(R.raw.a_mincha_tahanoon, byteArrayOutputStream, ll);
//                }
//                break;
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
            default:
                if (func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazMinchaSound.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if ((begining_audio_index != audio_index)) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazMinchaSound.this);
            byteArrayOutputStream.reset();
        }
    }
}