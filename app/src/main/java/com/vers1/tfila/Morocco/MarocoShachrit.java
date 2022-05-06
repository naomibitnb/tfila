package com.vers1.tfila.Morocco;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import com.vers1.tfila.R;
import com.vers1.tfila.TfilaText;
import com.vers1.tfila.enums.HebrewMonths;
import com.vers1.tfila.enums.SpecialDays;

import java.io.ByteArrayOutputStream;
import java.io.IOException;


public class MarocoShachrit extends TfilaText {


    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        hazan = "ziv";

        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (minyanYahidSound.minyan) {
            this.fillText(R.raw.m_shachrit_cut, byteArrayOutputStream, ll);

        } else {
            this.fillText(R.raw.m_shachrit_yahid, byteArrayOutputStream, ll);
            if (minyanYahidSound.sound) {
                initNextPrevCallbacks();
                try {
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                } catch (IOException e) {
                    e.printStackTrace();
                }
                findViewById(R.id.Play).setOnClickListener(v -> {
                    findViewById(R.id.Play).setVisibility(View.GONE);
                    findViewById(R.id.Pause).setVisibility(View.VISIBLE);
                    play(v);
                });
            }
        }

    }

    public void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                             LinearLayout ll) throws IOException {
        int begining_audio_index = audio_index;

        switch (func) {
//            case "התחלת התפילה":
//                //audio_index_jump_list.add(audio_index);
//                TextCreating(byteArrayOutputStream.toString(), func, ll, MarocoShachrit.this);
//                byteArrayOutputStream.reset();
//                break;
            case "תיבת טקסט חדשה":
            case "חצי קדיש":
            case "קדיש תתקבל":
            case "סיום התפילה":
            case "קדיש":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, MarocoShachrit.this);
                byteArrayOutputStream.reset();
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
            case "a_shachrit_shabat_psokei_dezimra":
                if (datesFromTable.special_day.equals(SpecialDays.SHABBAT)) {
                    fillText(R.raw.a_shachrit_shabat_psokei_dezimra, byteArrayOutputStream, ll);
                }
                break;


            case "a_shacharit_shabat_nishmat_ishtabach":
                if (datesFromTable.special_day.equals(SpecialDays.SHABBAT)) {
                    fillText(R.raw.a_shachrit_shabat_nishmat_ishtabach, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_shabat_nishmat_ishtabach_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shabat_nishmat_ishtabach_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_ishtabach_ragil":
                if (!datesFromTable.day_of_week.equals("saturday")) {//theres another days i geuss
                    fillText(R.raw.a_shachrit_ishtabach_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ishtabach_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ishtabach_ragil_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_shir_hamalot_mimamakim":
                if (datesFromTable.aseret_yemei_tshova || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_shir_hamalot_mimamakim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_shir_hamalot_mimamakim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shir_hamalot_mimamakim_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;

            case "e_shachrit_ayt_hoshana_raba_ho_haelokim":
                if (datesFromTable.aseret_yemei_tshova || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.e_shachrit_ayt_hoshana_raba_ho_haelokim, byteArrayOutputStream, ll);
                    //todo: add
//                    //audio_id_list.add(R.raw.e_shachrit_ayt_hoshana_raba_ho_haelokim_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ayt_hoshana_raba_ho_haelokim_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "m_shachrit_hoshana_raba_hol_hamoed_sukkot_hashamaim_mesaprim":
                if (datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    fillText(R.raw.m_shachrit_hoshana_raba_hol_hamoed_sukkot_hashamaim_mesaprim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_shir_hamalot_mimamakim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_shir_hamalot_mimamakim_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_shachrit_lamenacheach_ragil":
                if (!(datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT))) {
                    fillText(R.raw.m_shachrit_lamenacheach_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_lamenacheach_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_lamenacheach_ragil_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_shachrit_nishmat_hoshana_raba":
                if (datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.m_shachrit_nishmat_hoshana_raba, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_nishmat_hoshana_raba_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_nishmat_hoshana_raba_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_mizmor_letoda":
                if ((!datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) && (!datesFromTable.special_day.equals(SpecialDays.EREV_PESSACH)) && (!datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR)) && (!datesFromTable.special_day.equals(SpecialDays.SHABBAT))) {
                    fillText(R.raw.a_shachrit_mizmor_letoda, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_mizmor_letoda_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_mizmor_letoda_" + ".mp3"));
                    audio_index++;
                }
                break;

            case "e_shachrit_ayt_zochreno":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_ayt_zochreno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ayt_zochreno_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_kaich_morid_hatal":
                if (!datesFromTable.mashiv_haroach) {
                    fillText(R.raw.e_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_kaich_morid_hatal_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_kaich_morid_hatal_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "e_shachrit_horef_mashiv":
                if (datesFromTable.mashiv_haroach) {
                    fillText(R.raw.e_shachrit_horef_mashiv, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_horef_mashiv_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_horef_mashiv_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "e_shachrit_ayt_mi_camocha":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_ayt_mi_camocha_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ayt_mi_camocha_" + ".mp3"));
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
            case "e_shachrit_kaich_birkat_hashanim":
                if (!datesFromTable.tal_matar) {
                    fillText(R.raw.e_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_kaich_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_kaich_birkat_hashanim_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_horef_birkat_hashanim":
                if (datesFromTable.tal_matar) {
                    fillText(R.raw.e_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_horef_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_horef_birkat_hashanim_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_ayt_hashiva":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_ayt_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ayt_hashiva_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_ragil_hashiva":
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.e_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_ayt_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ragil_hashiva_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_mincha_birkat_yerushalaim_ragil":
                if (!datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    fillText(R.raw.e_mincha_birkat_yerushalaim_ragil, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_mincha_birkat_yerushalaim_ragil_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_tanit_chibor_aneno":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_tanit_chibor_aneno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_tanit_chibor_aneno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_tanit_chibor_aneno_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_tanit_chibor_aneno_shliachchibor"://in tisha beav also in arvit
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_tanit_chibor_aneno_shliachchibor,
                            byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_rosh_hodesh_yale_veyavo":
                if (datesFromTable.rosh_hodesh) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_rosh_hodesh_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_rosh_hodesh_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_hol_hamoed_pesach_yale_veyavo,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_hol_hamoed_pesach_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_hol_hamoed_pesach_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_hol_hamoed_sukkot_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_chanoka_al_hanisim":
                if (datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_chanoka_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_chanoka_al_hanisim_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_purim_al_hanisim":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_purim_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_purim_al_hanisim_" + ".mp3"));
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
            case "m_shachrit_ayt_besefer_haim":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_ayt_besefer_haim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_ayt_besefer_haim_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_elokai_nechor_ayt":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_elokai_nechor_ayt_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_elokai_nechor_ayt_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_elokai_nechor_ragil":
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.e_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_elokai_nechor_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_elokai_nechor_ragil_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_shachrit_hol_hamoed_sukkot_netilat_lolav":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {//what with other days
                    // in sukkot and hoshanaraba
                    fillText(R.raw.m_shachrit_hol_hamoed_sukkot_netilat_lolav,
                            byteArrayOutputStream, ll);
                }
                break;
            case "m_shachrit_halel_half_bracha":
                if ((datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.SHVII_SHEL_PESSACH))
                        && ((datesFromTable.special_day.equals(
                        SpecialDays.YOM_HAATZMAUT) || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) ||
                        datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER) ||
                        datesFromTable.special_day.equals(SpecialDays.SHAVUOT) ||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) ||
                        datesFromTable.special_day.equals(SpecialDays.SIMCHAT_TORA) ||
                        datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) ||
                        datesFromTable.special_day.equals(SpecialDays.CHANUKA)))) {
                    fillText(R.raw.m_shachrit_halel_half_bracha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_halel_half_bracha_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_halel_half_bracha_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_halel_half":
                if ((datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.SHVII_SHEL_PESSACH))
                        && ((datesFromTable.special_day.equals(
                        SpecialDays.YOM_HAATZMAUT) || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) ||
                        datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER) ||
                        datesFromTable.special_day.equals(SpecialDays.SHAVUOT) ||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) ||
                        datesFromTable.special_day.equals(SpecialDays.SIMCHAT_TORA) ||
                        datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) ||
                        datesFromTable.special_day.equals(SpecialDays.CHANUKA)))) {
                    fillText(R.raw.e_shachrit_halel_half, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_halel_half_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_halel_half_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_halel_shalem":
                if (datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER) ||
                                datesFromTable.special_day.equals(SpecialDays.SHAVUOT) ||
                                datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) ||
                                datesFromTable.special_day.equals(SpecialDays.SIMCHAT_TORA) ||
                                datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) ||
                                datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    fillText(R.raw.e_shachrit_halel_shalem, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_halel_shalem_" + ".mp3"));
                    audio_index++;
                }
                if(datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT) ||
                        datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM)){
                    fillText(R.raw.e_halel_shalem_yom_haatzmaut, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_halel_shalem_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_rosh_hodesh_avraham_zaken":
                if (datesFromTable.rosh_hodesh) {
                    fillText(R.raw.a_shachrit_rosh_hodesh_avraham_zaken, byteArrayOutputStream, ll);
                    //todo:add
//                    //audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_avraham_zaken_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_rosh_hodesh_avraham_zaken_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "m_shachrit_ayt_avino_malkeno":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_ayt_avino_malkeno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_ayt_avino_malkeno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_ayt_avino_malkeno_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_tachanoon":
                if (datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.m_shachrit_tachanoon, byteArrayOutputStream, ll);
                    //todo: figure out what the status is with tachanoon em and moroco
//                    //audio_id_list.add(R.raw.m_shachrit_tachanoon_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_tachanoon_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "e_shachrit_tachanoon_sheni_hamishi_first":
                if ((datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals(
                        "thursday")) && datesFromTable.no_tachanoon.equals("") && (!(datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)))) {
                    fillText(R.raw.e_shachrit_tachanoon_sheni_hamishi_first, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_tachanoon_sheni_hamishi_first_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_tachanoon_sheni_hamishi_first_" + ".mp3"));
                    audio_index++;
                }
                break;

            case "e_shachrit_tachanoon_sheni_hamishi_second_1":
                if ((datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals(
                        "thursday")) && datesFromTable.no_tachanoon.equals("") && (!(datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)))) {
                    fillText(R.raw.e_shachrit_tachanoon_sheni_hamishi_second_1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_tachanoon_sheni_hamishi_second_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_tachanoon_sheni_hamishi_second_1_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_tachanoon_sheni_hamishi_second_2":
                if ((datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals(
                        "thursday")) && datesFromTable.no_tachanoon.equals("") && (!(datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)))) {
                    fillText(R.raw.e_shachrit_tachanoon_sheni_hamishi_second_2, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_tachanoon_sheni_hamishi_second_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_tachanoon_sheni_hamishi_second_2_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_tachanoon_1":
                if (datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.e_shachrit_tachanoon_1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_tachanoon_1_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_tachanoon_1_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_tachanoon_2":
                if (datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.e_shachrit_tachanoon_2, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_tachanoon_2_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_tachanoon_2_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_shachrit_tachanoon_sheni_hamishi":
                if ((datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals(
                        "thursday")) && datesFromTable.no_tachanoon.equals("") && (!(datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)))) {
                    fillText(R.raw.m_shachrit_tachanoon_sheni_hamishi, byteArrayOutputStream, ll);
                    // todo: figure out tachannon story
//                    //audio_id_list.add(R.raw.m_shachrit_tachanoon_sheni_hamishi_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_tachanoon_sheni_hamishi_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "m_mincha_shoov_meharon_apecha_sheni_hamishi_tzumot":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.day_of_week.equals("monday") || datesFromTable.day_of_week.equals("thursday")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_mincha_shoov_meharon_apecha_sheni_hamishi_tzumot, byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw.m_mincha_shoov_meharon_apecha_sheni_hamishi_tzumot_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_mincha_shoov_meharon_apecha_sheni_hamishi_tzumot_" + ".mp3"));
//                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_tzum_gedalya_slihot":
                if (datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_tzum_gedalya_slihot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_tzum_gedalya_slihot_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_tzum_gedalya_slihot_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_asara_betevet_slihot":
                if (datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_asara_betevet_slihot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_asara_betevet_slihot_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_asara_betevet_slihot_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_tzum_ester_slihot":
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_tzum_ester_slihot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_tzum_ester_slihot_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_tzum_ester_slihot_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_17_tamuz_slihot":
                if (datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_17_tamuz_slihot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_17_tamuz_slihot_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_17_tamuz_slihot_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_mincha_tzum_gedalya_ad_matai":
                if (datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA)) {
                    fillText(R.raw.m_mincha_tzum_gedalya_ad_matai, byteArrayOutputStream, ll);
                    //todo: check
//                    //audio_id_list.add(R.raw.m_mincha_tzum_gedalya_ad_matai_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_mincha_tzum_gedalya_ad_matai_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "m_mincha_asara_betevet_yegonai":
                if (datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)) {
                    fillText(R.raw.m_mincha_asara_betevet_yegonai, byteArrayOutputStream, ll);
                    //todo: check

//                    //audio_id_list.add(R.raw.m_mincha_asara_betevet_yegonai_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_mincha_asara_betevet_yegonai_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "m_mincha_tzum_ester_oyev_gavar":
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER)) {
                    fillText(R.raw.m_mincha_tzum_ester_oyev_gavar, byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw.m_mincha_tzum_ester_oyev_gavar_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_mincha_tzum_ester_oyev_gavar_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "m_mincha_17_tamuz_shtoofa_hatoofa":
                if (datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    fillText(R.raw.m_mincha_17_tamuz_shtoofa_hatoofa, byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw.m_mincha_17_tamuz_shtoofa_hatoofa_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_mincha_17_tamuz_shtoofa_hatoofa_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "e_shachrit_erech_apaim":
                if ((datesFromTable.day_of_week.equals("monday") ||
                        datesFromTable.day_of_week.equals("thursday"))&&
                        (!datesFromTable.rosh_hodesh
                                &&!datesFromTable.special_day.equals(SpecialDays.EREV_PESSACH)
                                &&!datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)
                                &&!datesFromTable.special_day.equals(SpecialDays.CHANUKA)
                                &&!datesFromTable.special_day.equals(SpecialDays.PURIM)
                                &&!datesFromTable.special_day.equals(SpecialDays.PURIM_KATAN)
                                &&!datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR))
                ) {
                    fillText(R.raw.e_shachrit_erech_apaim, byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw.e_shachrit_erech_apaim_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_erech_apaim_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "e_shachrit_yehi_elokeino_no_tachanoon":
                if (!datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.e_shachrit_yehi_elokeino_no_tachanoon, byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw.e_shachrit_yehi_elokeino_no_tachanoon_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_yehi_elokeino_no_tachanoon_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "a_shachrit_lamenacheach_yancha":
                if (datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.a_shachrit_lamenacheach_yancha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_lamenacheach_yancha_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_lamenacheach_yancha_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_ba_lezion_no_tisha_beav":
                if (!datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    fillText(R.raw.e_shachrit_ba_lezion_no_tisha_beav, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_ba_lezion_no_tisha_beav_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ba_lezion_no_tisha_beav_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_tfila_ledavid":
                if (datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.e_shachrit_tfila_ledavid, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_tfila_ledavid_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_tfila_ledavid_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_hechi_kadish_mosaf_achrei_hachzarat_sefer_tora":
                if (datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    if (!minyanYahidSound.minyan) break;
                    fillText(R.raw.e_shachrit_hechi_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "e_shachrit_hechi_kadish":
                if (!minyanYahidSound.minyan) break;
                fillText(R.raw.e_shachrit_hechi_kadish, byteArrayOutputStream, ll);

                break;
            case "e_shachrit_kadish_yehe_shlama":
                if (!minyanYahidSound.minyan) break;
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.e_shachrit_kadish_yehe_shlama_ayt, byteArrayOutputStream, ll);
                } else {
                    fillText(R.raw.e_shachrit_kadish_yehe_shlama, byteArrayOutputStream, ll);
                }
                break;
            case "m_kadish_al_israel":
                if (!minyanYahidSound.minyan) break;

                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.m_kadish_al_israel_ayt, byteArrayOutputStream, ll);
                } else {
                    fillText(R.raw.m_kadish_al_israel, byteArrayOutputStream, ll);
                }
                break;
            case "m_shachrit_titkabal_kadish":
                if (!minyanYahidSound.minyan) break;
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.m_shachrit_titkabal_kadish, byteArrayOutputStream, ll);
                } else {
                    fillText(R.raw.m_shachrit_titkabal_kadish_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "m_shachrit_titkabal_kadish_no_mosaf":
                if (!minyanYahidSound.minyan) break;
                if (!(datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT))) {
                    if (!datesFromTable.aseret_yemei_tshova) {
                        fillText(R.raw.m_shachrit_titkabal_kadish, byteArrayOutputStream, ll);
                    } else {
                        fillText(R.raw.m_shachrit_titkabal_kadish_ayt, byteArrayOutputStream, ll);
                    }
                }
                break;
            case "e_shachrit_halel_kadish":
                if (!minyanYahidSound.minyan) break;
                if (datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    fillText(R.raw.e_shachrit_hechi_kadish, byteArrayOutputStream, ll);
                } else {
                    if (!datesFromTable.aseret_yemei_tshova) {
                        fillText(R.raw.m_shachrit_titkabal_kadish, byteArrayOutputStream, ll);
                    } else {
                        fillText(R.raw.m_shachrit_titkabal_kadish_ayt, byteArrayOutputStream, ll);
                    }
                }
                break;

            case "a_shachrit_ayt_derabanan_kadish":
                if (!minyanYahidSound.minyan) break;
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_derabanan_kadish, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_derabanan_kadish_ragil":
                if (!minyanYahidSound.minyan) break;
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_derabanan_kadish_ragil, byteArrayOutputStream, ll);

                }
                break;
            case "em_cohanim":
                fillText(R.raw.e_moosaf_pesach_part2, byteArrayOutputStream, ll);
                break;
            case "e_shachrit_kria_batora":
                if (datesFromTable.special_day.equals(SpecialDays.CHANUKA) || datesFromTable.day_of_week.equals(
                        "monday") || datesFromTable.day_of_week.equals(
                        "thursday") || datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.PURIM) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    fillText(R.raw.e_shachrit_kria_batora, byteArrayOutputStream, ll);
                }
                break;
            case "e_shachrit_wich_maftir":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    fillText(R.raw.shachrit_pessach_kria_batora_maftir, byteArrayOutputStream, ll);
                }
                break;
            case "e_shachrit_which_kria_batora":
                if (!datesFromTable.special_day.equals(SpecialDays.CHANUKA) &&
                        (datesFromTable.hebrew_date == 30 || datesFromTable.hebrew_date == 1)) {
                    fillText(R.raw.kria_batora_rosh_hodesh, byteArrayOutputStream, ll);
                    break;
                }
                switch (datesFromTable.special_day) {
                    case CHANUKA:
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
                        break;
                    case PURIM:
                        fillText(R.raw.shachrit_kria_batora_purim, byteArrayOutputStream, ll);
                        break;
                    case HOL_HAMOED_PESSACH:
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
                        break;
                    case HOL_HAMOED_SUCCOT:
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
                        break;
                }
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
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
            case "e_shachrit_wich_haftara":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    fillText(R.raw.e_before_haftara, byteArrayOutputStream, ll);
                    fillText(R.raw.shachrit_tisha_beav_haftara_everyone, byteArrayOutputStream, ll);
                    fillText(R.raw.e_after_haftara, byteArrayOutputStream, ll);
                }
                if (datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)) {
                    fillText(R.raw.shachrit_yom_hazmaut_haftara_everyone, byteArrayOutputStream, ll);
                    fillText(R.raw.shachrit_yom_hazmaut_after_hatara_tosafot, byteArrayOutputStream, ll);
                }
                break;

            case "e_shachrit_hachzarat_sefer_tora_no_mosaf":
                if (datesFromTable.special_day.equals(SpecialDays.CHANUKA) || datesFromTable.day_of_week.equals(
                        "monday") || datesFromTable.day_of_week.equals(
                        "thursday") || datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.PURIM) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    fillText(R.raw.e_shachrit_hachzarat_sefer_tora, byteArrayOutputStream, ll);
                }
                break;
            case "e_shachrit_hachzarat_sefer_tora_yes_mosaf":
                if (datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    fillText(R.raw.e_shachrit_hachzarat_sefer_tora, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_barcho_no_kria_batora":
                if (!(datesFromTable.special_day.equals(SpecialDays.CHANUKA) || datesFromTable.day_of_week.equals(
                        "monday") || datesFromTable.day_of_week.equals(
                        "thursday") || datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || !(datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)))) {//insert all the taniot
                    fillText(R.raw.a_shachrit_barcho_no_kria_batora, byteArrayOutputStream, ll);
                }
                break;
            case "megilat_ester":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM) || datesFromTable.special_day.equals(
                        SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.megilat_ester, byteArrayOutputStream, ll);
                }
                break;
            case "brachot_before_megilat_esther":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM) || datesFromTable.special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.brachot_before_megilat_esther, byteArrayOutputStream, ll);
                }
                break;
            case "brachot_after_megilat_esther":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM) || datesFromTable.special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.brachot_after_megilat_esther, byteArrayOutputStream, ll);
                }
                break;
            case "megilat_ester_just_megila":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM) || datesFromTable.special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.megilat_ester_just_megila, byteArrayOutputStream, ll);
                }
                break;
            case "e_mizmorim_achrei_megila":
                fillText(R.raw.e_mizmorim_achrei_megila, byteArrayOutputStream, ll);
                break;
            case "m_shachrit_hol_hamoed_pessach_mizmor_hodo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    fillText(R.raw.m_shachrit_hol_hamoed_pessach_mizmor_hodo, byteArrayOutputStream, ll);
                    // todo: add this mizmor
//                    //audio_id_list.add(R.raw.m_shachrit_hol_hamoed_pessach_mizmor_hodo_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_hol_hamoed_pessach_mizmor_hodo_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "m_shachrit_hol_hamoed_sukkot_mizmor_korach":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    fillText(R.raw.m_shachrit_hol_hamoed_sukkot_mizmor_korach, byteArrayOutputStream, ll);
                    // todo: add this mizmor
//                    //audio_id_list.add(R.raw.m_shachrit_hol_hamoed_sukkot_mizmor_korach_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_hol_hamoed_sukkot_mizmor_korach_" + ".mp3"));
//                    audio_index++;
                }
                break;


            case "m_shachrit_rosh_hodesh_mosaf":
                if (datesFromTable.rosh_hodesh) {
                    fillText(R.raw.m_shachrit_rosh_hodesh_mosaf, byteArrayOutputStream, ll);
                }
                break;
            case "m_rosh_hodesh_moosaf_yahid":
                if (datesFromTable.rosh_hodesh) {
                    fillText(R.raw.m_rosh_hodesh_moosaf_yahid, byteArrayOutputStream, ll);
                    fillText(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi, byteArrayOutputStream, ll);
                }
                break;
            case "m_moosaf_rh_part":
                if (datesFromTable.rosh_hodesh) {
                    fillText(R.raw.m_moosaf_rh_part, byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw.m_moosaf_rh_part_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_moosaf_rh_part_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "m_shachrit_hol_hamoed_pessach_mosaf":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    fillText(R.raw.m_shachrit_hol_hamoed_pessach_mosaf, byteArrayOutputStream, ll);
                }
                break;
            case "m_moosaf_pesach_yahid":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    fillText(R.raw.m_moosaf_pesach_yahid, byteArrayOutputStream, ll);
                }
                break;
            case "m_moosaf_pessach_part":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    fillText(R.raw.m_moosaf_pessach_part, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_shachrit_hol_hamoed_sukkot_mosaf":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.m_shachrit_hol_hamoed_sukkot_mosaf, byteArrayOutputStream, ll);
                }
                break;
            case "m_moosaf_shared":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) ||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    fillText(R.raw.m_moosaf_shared, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_moosaf_sukkot_yahid":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.m_moosaf_sukkot_yahid, byteArrayOutputStream, ll);
                }
                break;
            case "m_moosaf_sukkot_part":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.m_moosaf_sukkot_part, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "e_shachrit_mosaf_hol_hamoed_kdosha":
                fillText(R.raw.e_shachrit_mosaf_hol_hamoed_kdosha, byteArrayOutputStream, ll);
                break;
            case "e_shachrit_mizmor_achrei_mosaf_hol_hamoed_pessach":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    fillText(R.raw.e_shachrit_mizmor_achrei_mosaf_hol_hamoed_pessach, byteArrayOutputStream, ll);
                    //todo:add
//                    //audio_id_list.add(R.raw.e_shachrit_mizmor_achrei_mosaf_hol_hamoed_pessach_);
//                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_mizmor_achrei_mosaf_hol_hamoed_pessach_" + ".mp3"));
//                    audio_index++;
                }
                break;
            case "e_shachrit_mizmor_achrei_mosaf_hol_hamoed_sukkot":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA) || datesFromTable.special_day.equals(SpecialDays.SHAVUOT)) {
                    fillText(R.raw.e_shachrit_mizmor_achrei_mosaf_hol_hamoed_sukkot,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_mizmor_achrei_mosaf_hol_hamoed_sukkot_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_mizmor_achrei_mosaf_hol_hamoed_sukkot_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_mizmor_achrei_mosaf_simhat_tora":
                if (datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.e_shachrit_mizmor_achrei_mosaf_simhat_tora,
                            byteArrayOutputStream, ll);
                }
                break;
            case "e_shachrit_mizmor_achrei_mosaf_shavoot":
                if (datesFromTable.special_day.equals(SpecialDays.SHAVUOT)) {
                    fillText(R.raw.e_shachrit_mizmor_achrei_mosaf_shavoot,
                            byteArrayOutputStream, ll);
                }
                break;
            case "e_shachrit_sukkot_hoshanot":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) && datesFromTable.hebrew_date > 14 && datesFromTable.hebrew_date < 22) {
                    fillText(R.raw.m_shachrit_opening_hoshanot, byteArrayOutputStream, ll);
                    if (datesFromTable.hebrew_date == 21) {
                        fillText(R.raw.m_shachrit_hoshana_raba_hoshanot, byteArrayOutputStream, ll);
                        ////audio_id_list.add(R.raw._);
                        //audio_index++;
                        break;
                    } else {
                        switch (datesFromTable.hebrew_date) {
                            case 16:
                                fillText(R.raw.e_shachrit_16_hoshanot, byteArrayOutputStream, ll);
                                ////audio_id_list.add(R.raw._);
                                //audio_index++;
                                break;
                            case 17:
                                fillText(R.raw.e_shachrit_17_hoshanot, byteArrayOutputStream,
                                        ll);
                                ////audio_id_list.add(R.raw._);
                                //audio_index++;
                                break;
                            case 18:
                                fillText(R.raw.e_shachrit_18_hoshanot, byteArrayOutputStream,
                                        ll);
                                ////audio_id_list.add(R.raw._);
                                //audio_index++;
                                break;
                            case 19:
                                fillText(R.raw.e_shachrit_19_hoshanot, byteArrayOutputStream,
                                        ll);
                                ////audio_id_list.add(R.raw._);
                                //audio_index++;
                                break;
                            case 20:
                                fillText(R.raw.e_shachrit_20_hoshanot, byteArrayOutputStream, ll);//to feel
                                ////audio_id_list.add(R.raw._);
                                //audio_index++;
                                break;
                        }
                    }
                    fillText(R.raw.e_shachrit_ending_hoshanot, byteArrayOutputStream, ll);
                }
                break;
            case "m_shachrit_shirshelyom_not_rosh_hodesh_chanuka_purim_shoshanpurim_hol_hamoed_isrohag_sukkot_erev_rosh_hashana_erev_yom_kippur_5tzumot":
                if (!(datesFromTable.special_day.equals(SpecialDays.PURIM_YERUSHALAYIM) ||
                        datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) ||
                        datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) ||
                        datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ) ||
                        datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) ||
                        datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET) ||
                        datesFromTable.special_day.equals(SpecialDays.EREV_ROSH_HASHANA) ||
                        datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR) ||
                        datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_SUKKOT) ||
                        datesFromTable.special_day.equals(SpecialDays.PURIM) ||
                        datesFromTable.special_day.equals(SpecialDays.CHANUKA) ||
                        datesFromTable.special_day.equals(
                                SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.rosh_hodesh)) {
                    fillText(R.raw.m_shachrit_shirshelyom_not_rosh_hodesh_chanuka_purim_shoshanpurim_hol_hamoed_isrohag_sukkot_erev_rosh_hashana_erev_yom_kippur_5tzumot, byteArrayOutputStream, ll);
                }
                break;
            case "e_end_2":
                fillText(R.raw.e_end_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_end_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_end_2_" + ".mp3"));
                audio_index++;
                break;
            case "m_shachrit_mizmor_erev_rosh_hashana":
                if (datesFromTable.special_day.equals(SpecialDays.EREV_ROSH_HASHANA)) {
                    fillText(R.raw.m_shachrit_mizmor_erev_rosh_hashana, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_mizmor_erev_rosh_hashana_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_mizmor_erev_rosh_hashana_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_shachrit_mizmor_erev_yom_kippur":
                if (datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR)) {
                    fillText(R.raw.m_shachrit_mizmor_erev_yom_kippur, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_mizmor_erev_yom_kippur_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_mizmor_erev_yom_kippur_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_shachrit_mizmor_simhat_cohen":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) && datesFromTable.hebrew_date == 11) {
                    fillText(R.raw.m_shachrit_mizmor_simhat_cohen, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_mizmor_simhat_cohen_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_mizmor_simhat_cohen_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_shachrit_mizmor_shooshan_purim":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM_YERUSHALAYIM)) {
                    fillText(R.raw.m_shachrit_mizmor_shooshan_purim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_mizmor_shooshan_purim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_mizmor_shooshan_purim_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_shachrit_shir_shel_yom_opening":
                if (!datesFromTable.rosh_hodesh) {//maybe there is more days without shir shel yom need to check
                    switch (datesFromTable.day_of_week) {
                        case "sunday":
                            fillText(R.raw.m_shachrit_shir_shelyom_sunday_opening, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.m_shachrit_shir_shelyom_sunday_opening_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_shir_shelyom_sunday_opening_" + ".mp3"));
                            audio_index++;
                            break;
                        case "monday":
                            fillText(R.raw.m_shachrit_shir_shelyom_monday_opening, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.m_shachrit_shir_shelyom_monday_opening_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_shir_shelyom_monday_opening_" + ".mp3"));
                            audio_index++;
                            break;
                        case "tuesday":
                            fillText(R.raw.m_shachrit_shir_shelyom_tuesday_opening, byteArrayOutputStream,
                                    ll);
                            //audio_id_list.add(R.raw.m_shachrit_shir_shelyom_tuesday_opening_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_shir_shelyom_tuesday_opening_" + ".mp3"));
                            audio_index++;
                            break;
                        case "wednesday":
                            fillText(R.raw.m_shachrit_shir_shelyom_wednesday_opening, byteArrayOutputStream,
                                    ll);
                            //audio_id_list.add(R.raw.m_shachrit_shir_shelyom_wednesday_opening_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_shir_shelyom_wednesday_opening_" + ".mp3"));
                            audio_index++;
                            break;
                        case "thursday":
                            fillText(R.raw.m_shachrit_shir_shelyom_thursday_opening, byteArrayOutputStream,
                                    ll);
                            //audio_id_list.add(R.raw.m_shachrit_shir_shelyom_thursday_opening_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_shir_shelyom_thursday_opening_" + ".mp3"));
                            audio_index++;
                            break;
                        case "friday":
                            fillText(R.raw.m_shachrit_shir_shelyom_friday_opening, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.m_shachrit_shir_shelyom_friday_opening_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_shir_shelyom_friday_opening_" + ".mp3"));
                            audio_index++;
                            break;
                    }
                }
                break;

            case "e_shachrit_shir_shel_yom":
                if (!datesFromTable.rosh_hodesh) {//maybe there is more days without shir shel yom need to check

                    switch (datesFromTable.day_of_week) {
                        case "sunday":
                            fillText(R.raw.e_shachrit_shir_shelyom_sunday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.e_shachrit_shir_shelyom_sunday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_shir_shelyom_sunday_" + ".mp3"));
                            audio_index++;
                            break;
                        case "monday":
                            fillText(R.raw.e_shachrit_shir_shelyom_monday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.e_shachrit_shir_shelyom_monday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_shir_shelyom_monday_" + ".mp3"));
                            audio_index++;
                            break;
                        case "tuesday":
                            fillText(R.raw.e_shachrit_shir_shelyom_tuesday, byteArrayOutputStream,
                                    ll);
                            //audio_id_list.add(R.raw.e_shachrit_shir_shelyom_tuesday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_shir_shelyom_tuesday_" + ".mp3"));
                            audio_index++;
                            break;
                        case "wednesday":
                            fillText(R.raw.e_shachrit_shir_shelyom_wednesday, byteArrayOutputStream,
                                    ll);
                            //audio_id_list.add(R.raw.e_shachrit_shir_shelyom_wednesday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_shir_shelyom_wednesday_" + ".mp3"));
                            audio_index++;
                            break;
                        case "thursday":
                            fillText(R.raw.e_shachrit_shir_shelyom_thursday, byteArrayOutputStream,
                                    ll);
                            //audio_id_list.add(R.raw.e_shachrit_shir_shelyom_thursday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_shir_shelyom_thursday_" + ".mp3"));
                            audio_index++;
                            break;
                        case "friday":
                            fillText(R.raw.e_shachrit_shir_shelyom_friday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.e_shachrit_shir_shelyom_friday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_shir_shelyom_friday_" + ".mp3"));
                            audio_index++;
                            break;
                    }
                }
                break;

            case "e_end_4":
                fillText(R.raw.e_end_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_end_4_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_end_4_" + ".mp3"));
                audio_index++;
                break;
            case "e_shachrit_korach_lemaharat_yom_kippur":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) && datesFromTable.hebrew_date == 11) {
                    fillText(R.raw.e_shachrit_korach_lemaharat_yom_kippur, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_korach_lemaharat_yom_kippur_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_korach_lemaharat_yom_kippur_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_shachrit_mizmor_leasaf_tzom_gedalya_asara_betevet":
                if (datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)) {
                    fillText(R.raw.m_shachrit_mizmor_leasaf_tzom_gedalya_asara_betevet, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_mizmor_leasaf_tzom_gedalya_asara_betevet_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_mizmor_leasaf_tzom_gedalya_asara_betevet_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_mizmor_chanokat_chanukka":
                if (datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    fillText(R.raw.e_shachrit_mizmor_chanokat_chanukka, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_mizmor_chanokat_chanukka_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_mizmor_chanokat_chanukka_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_shachrit_chanokat_habait_chanukka":
                if (datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    fillText(R.raw.m_shachrit_chanokat_habait_chanukka, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_chanokat_habait_chanukka_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_chanokat_habait_chanukka_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_mizmor_ayelet_purim_tzum_ester":
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER)) {
                    fillText(R.raw.e_shachrit_mizmor_ayelet_purim_tzum_ester, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_mizmor_ayelet_purim_tzum_ester_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_mizmor_ayelet_purim_tzum_ester_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_mizmor_leasaf_yz_tamuz":
                if (datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    fillText(R.raw.e_shachrit_mizmor_leasaf_yz_tamuz, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_mizmor_leasaf_yz_tamuz_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_mizmor_leasaf_yz_tamuz_" + ".mp3"));
                    audio_index++;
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

            case "e_patach_eliyahoo":
                fillText(R.raw.e_patach_eliyahoo, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_patach_eliyahoo_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_patach_eliyahoo_" + ".mp3"));
                audio_index++;
                break;
            case "m_hashkamat_haboker":
                fillText(R.raw.m_hashkamat_haboker, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.blank_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                audio_index++;
                break;
            case "m_birkot_hashachar_1":
                fillText(R.raw.m_birkot_hashachar_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.m_birkot_hashachar_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_birkot_hashachar_1_" + ".mp3"));
                audio_index++;
                break;
            case "m_birkot_hashachar_2":
                fillText(R.raw.m_birkot_hashachar_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.m_birkot_hashachar_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_birkot_hashachar_2_" + ".mp3"));
                audio_index++;
                break;
            case "m_birkot_hashachar_3":
                fillText(R.raw.m_birkot_hashachar_3, byteArrayOutputStream, ll);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_birkot_hashachar_3_" + ".mp3"));
                audio_index++;
                break;
            case "e_birkot_hashachar_4":
                fillText(R.raw.e_birkot_hashachar_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_birkot_hashachar_4_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_birkot_hashachar_4_" + ".mp3"));
                audio_index++;
                break;

            case "e_birkot_hashachar_3":
                fillText(R.raw.e_birkot_hashachar_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.blank_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_birkot_hashachar_3_m_version" + ".mp3"));
                audio_index++;
                break;
            case "koorbanot_intro":
                fillText(R.raw.koorbanot_intro, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.blank_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "koorbanot_intro_" + ".mp3"));
                audio_index++;
                break;
            case "e_psookey_dezimra_1":
                fillText(R.raw.e_psookey_dezimra_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_psookey_dezimra_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_psookey_dezimra_1_" + ".mp3"));
                audio_index++;
                break;
            case "e_aromimcha":
                fillText(R.raw.e_aromimcha, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_aromimcha_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_aromimcha_" + ".mp3"));
                audio_index++;
                break;
            case "m_psookey_dezimra_1":
                fillText(R.raw.m_psookey_dezimra_1, byteArrayOutputStream, ll);
                break;
            case "m_psookey_dezimra_2":
                fillText(R.raw.m_psookey_dezimra_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.m_psookey_dezimra_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_psookey_dezimra_2_" + ".mp3"));
                audio_index++;
                break;
            case "m_psookey_dezimra_3":
                fillText(R.raw.m_psookey_dezimra_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.m_psookey_dezimra_3_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_psookey_dezimra_3_" + ".mp3"));
                audio_index++;
                break;
            case "m_psookey_dezimra_4":
                fillText(R.raw.m_psookey_dezimra_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.m_psookey_dezimra_4_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_psookey_dezimra_4_" + ".mp3"));
                audio_index++;
                break;
            case "e_shirat_hayam":
                fillText(R.raw.e_shirat_hayam, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_shirat_hayam_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shirat_hayam_" + ".mp3"));
                audio_index++;
                break;
            case "e_ashrey":
                fillText(R.raw.e_ashrey, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_ashrey_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_ashrey_" + ".mp3"));
                audio_index++;
                break;
            case "e_ashrey_no_heading":
                fillText(R.raw.e_ashrey_no_heading, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_ashrey_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_ashrey_" + ".mp3"));
                audio_index++;
                break;
            case "e_psookey_dezimra_3":
                fillText(R.raw.e_psookey_dezimra_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_psookey_dezimra_3_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_psookey_dezimra_3_" + ".mp3"));
                audio_index++;
                break;
            case "e_psookey_dezimra_4":
                fillText(R.raw.e_psookey_dezimra_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_psookey_dezimra_4_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_psookey_dezimra_4_" + ".mp3"));
                audio_index++;
                break;
            case "e_yishtabach":
                fillText(R.raw.e_yishtabach, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_yishtabach_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_yishtabach_" + ".mp3"));
                audio_index++;
                break;
            case "m_shacharit_birkot_shma_1":
                fillText(R.raw.m_shacharit_birkot_shma_1, byteArrayOutputStream, ll);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shacharit_birkot_shma_1_" + ".mp3"));
                // need to change audio to m file once i have the recording.
                audio_index++;
                break;
            case "e_shma":
                fillText(R.raw.e_shma, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_shma_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shma_" + ".mp3"));
                audio_index++;
                break;
            case "e_shacharit_birkot_shma_2":
                fillText(R.raw.e_shacharit_birkot_shma_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_shacharit_birkot_shma_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shacharit_birkot_shma_2_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_1":
                fillText(R.raw.e_amida_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_1_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_2":
                fillText(R.raw.e_amida_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_2_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_5":
                fillText(R.raw.e_amida_5, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_5_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_5_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_5_1":
                fillText(R.raw.e_amida_5_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_5_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_5_1_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_6":
                fillText(R.raw.e_amida_6, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_6_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_6_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_3_kaitz":
                if (!datesFromTable.mashiv_haroach) {
                    fillText(R.raw.e_amida_3_kaitz, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_amida_3_kaitz_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_3_kaitz_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_amida_3_horef":
                if (datesFromTable.mashiv_haroach) {
                    fillText(R.raw.e_amida_3_horef, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_amida_3_horef_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_3_horef_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_amida_4":
                fillText(R.raw.e_amida_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_4_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_4_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_7":
                fillText(R.raw.e_amida_7, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_7_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_7_" + ".mp3"));
                audio_index++;
                break;
            case "m_birkat_minim":
                fillText(R.raw.m_birkat_minim, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.m_birkat_minim_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_birkat_minim_" + ".mp3"));
                audio_index++;
                break;
            case "m_amida_1":
                fillText(R.raw.m_amida_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.m_amida_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_amida_1_" + ".mp3"));
                audio_index++;
                break;
            case "m_amida_2":
                fillText(R.raw.m_amida_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.m_amida_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_amida_2_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_9":
                fillText(R.raw.e_amida_9, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_9_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_9_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_10":
                fillText(R.raw.e_amida_10, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_10_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_10_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_11":
                fillText(R.raw.e_amida_11, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_11_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_11_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_12":
                fillText(R.raw.e_amida_12, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_12_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_12_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_13":
                fillText(R.raw.e_amida_13, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_13_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_13_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_14":
                fillText(R.raw.e_amida_14, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_14_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_14_" + ".mp3"));
                audio_index++;
                break;
            case "e_yehi_chasdecha":
                fillText(R.raw.e_yehi_chasdecha, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_yehi_chasdecha_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_yehi_chasdecha_" + ".mp3"));
                audio_index++;
                break;
            case "e_end_1":
                fillText(R.raw.e_end_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_end_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_end_1_" + ".mp3"));
                audio_index++;
                break;
            case "e_end_5":
                fillText(R.raw.e_end_5, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_end_5_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_end_5_" + ".mp3"));
                audio_index++;
                break;
            case "e_aleynoo":
                fillText(R.raw.e_aleynoo, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_aleynoo_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_aleynoo_" + ".mp3"));
                audio_index++;
                break;
            case "e_end_6":
                fillText(R.raw.e_end_6, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_end_6_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_end_6_" + ".mp3"));
                audio_index++;
                break;
            case "e_end_8":
                fillText(R.raw.e_end_8, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_end_8_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_end_8_" + ".mp3"));
                audio_index++;
                break;
            default:
                if (func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, MarocoShachrit.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if ((begining_audio_index != audio_index)) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, MarocoShachrit.this);
            byteArrayOutputStream.reset();
        }
    }
}