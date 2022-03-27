package com.vers1.tfila.Morocco;

        import android.annotation.SuppressLint;
        import android.os.Build;
        import android.os.Bundle;
        import android.view.View;
        import android.widget.LinearLayout;
        import android.widget.ScrollView;
        import androidx.annotation.RequiresApi;

        import com.vers1.tfila.ChooseMinyanYahid;
        import com.vers1.tfila.R;
        import com.vers1.tfila.TfilaText;

        import java.io.ByteArrayOutputStream;
        import java.io.IOException;

public class MarocoMincha extends TfilaText {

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
            this.fillText(R.raw.m_mincha_cut, byteArrayOutputStream, ll);

        } else {
            this.fillText(R.raw.m_mincha_yahid, byteArrayOutputStream, ll);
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
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, MarocoMincha.this);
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
            case "e_shachrit_hechi_kadish":
                fillText(R.raw.e_shachrit_hechi_kadish, byteArrayOutputStream, ll);
                break;
            case "e_shachrit_kaich_morid_hatal":
                if (!datesFromTable.mashiv_haroach) {
                    fillText(R.raw.e_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
                }
                break;
            case "e_shachrit_horef_mashiv":
                if (datesFromTable.mashiv_haroach) {
                    fillText(R.raw.e_shachrit_horef_mashiv, byteArrayOutputStream, ll);
                }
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
                    //audio_id_list.add(R.raw.e_shachrit_ragil_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ragil_hashiva_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_mincha_birkat_yerushalaim_tisha_beav":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_mincha_birkat_yerushalaim_tisha_beav, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_mincha_birkat_yerushalaim_tisha_beav_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_mincha_birkat_yerushalaim_tisha_beav_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_mincha_birkat_yerushalaim_ragil":
                if (!datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    fillText(R.raw.e_mincha_birkat_yerushalaim_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_mincha_birkat_yerushalaim_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_mincha_birkat_yerushalaim_ragil_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_tanit_chibor_aneno":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)|| datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_tanit_chibor_aneno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_tanit_chibor_aneno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_tanit_chibor_aneno_" + ".mp3"));
                    audio_index++;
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
            case "m_mincha_hol_hamoed_pessach_vayeromemoho":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    fillText(R.raw.m_mincha_hol_hamoed_pessach_vayeromemoho,
                            byteArrayOutputStream, ll);
                    //todo:add
                    //audio_id_list.add(R.raw.blank_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_mincha_hol_hamoed_sukkot_shafteni":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_mincha_hol_hamoed_sukkot_shafteni,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.blank_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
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
            case "e_shachrit_tanit_chibor_aneno_shliachchibor"://in tisha beav also in arvit
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)|| datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_tanit_chibor_aneno_shliachchibor,
                            byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_ayt_avino_malkeno":
                if (datesFromTable.aseret_yemei_tshova&&(!datesFromTable.day_of_week.equals("friday"))) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_ayt_avino_malkeno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.m_shachrit_ayt_avino_malkeno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_shachrit_ayt_avino_malkeno_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_yehi_shaem_no_tahanoon":
                if (!datesFromTable.mincha_no_tachanoon.equals("")) {
                    fillText(R.raw.e_shachrit_yehi_shaem_no_tahanoon, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_shachrit_yehi_shaem_no_tahanoon_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_yehi_shaem_no_tahanoon_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_mincha_tahanoon":
                if (datesFromTable.mincha_no_tachanoon.equals("")) {
                    fillText(R.raw.m_mincha_tahanoon, byteArrayOutputStream, ll);
                }
                break;
            case "m_mincha_tahanoon_1":
                if(datesFromTable.mincha_no_tachanoon.equals("")){
                    //todo: missing sound
                    fillText(R.raw.m_mincha_tahanoon_1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.blank_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_mincha_tahanoon_1_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_mincha_tahanoon_2":
                if(datesFromTable.mincha_no_tachanoon.equals("")){
                    //todo: missing sound
                    fillText(R.raw.m_mincha_tahanoon_2, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.blank_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_mincha_tahanoon_2_" + ".mp3"));
                    audio_index++;
                }
                break;

            case "m_mincha_tzum_gedalya_ad_matai":
                if(datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA)){
                    //todo: missing text and sound
                    fillText(R.raw.m_mincha_tzum_gedalya_ad_matai, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.blank_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_mincha_asara_betevet_yegonai":
                if(datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)){
                    fillText(R.raw.m_mincha_asara_betevet_yegonai, byteArrayOutputStream, ll);
                    //todo: missing text and sound
                    //audio_id_list.add(R.raw.blank_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_mincha_tzum_ester_oyev_gavar":
                if(datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER)){
                    fillText(R.raw.m_mincha_tzum_ester_oyev_gavar, byteArrayOutputStream, ll);
                    //todo: missing text and sound
                    //audio_id_list.add(R.raw.blank_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_mincha_17_tamuz_shtoofa_hatoofa":
                if(datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)){
                    fillText(R.raw.m_mincha_17_tamuz_shtoofa_hatoofa, byteArrayOutputStream, ll);
                    //todo: missing text and sound
                    //audio_id_list.add(R.raw.blank_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                    audio_index++;
                }
                break;

            case "e_shachrit_titkabal_kadish_no_tachanoon":
                if (!datesFromTable.mincha_no_tachanoon.equals("")) {
                    if(!datesFromTable.aseret_yemei_tshova){
                        fillText(R.raw.m_shachrit_titkabal_kadish, byteArrayOutputStream, ll);
                    }else{
                        fillText(R.raw.m_shachrit_titkabal_kadish_ayt, byteArrayOutputStream, ll);
                    }
                }
                break;
            case "m_shachrit_titkabal_kadish":
                if(!datesFromTable.aseret_yemei_tshova){
                    fillText(R.raw.m_shachrit_titkabal_kadish, byteArrayOutputStream, ll);
                }else{
                    fillText(R.raw.m_shachrit_titkabal_kadish_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "m_kadish_al_israel":
                if(!datesFromTable.aseret_yemei_tshova){
                    fillText(R.raw.m_kadish_al_israel, byteArrayOutputStream, ll);
                }else{
                    fillText(R.raw.m_kadish_al_israel_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "aseret_yemei_tshova_ha":
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.aseret_yemei_tshova_ha, byteArrayOutputStream, ll);
                }
                break;
            case "e_mincha_no_friday_lamenacheach_benginot":
                if((!(datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)|| datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)))&&!datesFromTable.day_of_week.equals("friday")){
                    fillText(R.raw.e_mincha_no_friday_lamenacheach_benginot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_mincha_no_friday_lamenacheach_benginot_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_mincha_no_friday_lamenacheach_benginot_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_mincha_friday_geot_lavesh":
                if((!(datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)|| datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)))&&datesFromTable.day_of_week.equals("friday")){
                    fillText(R.raw.e_mincha_friday_geot_lavesh, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_mincha_friday_geot_lavesh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_mincha_friday_geot_lavesh_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_mincha_shoov_meharon_apecha_sheni_hamishi_tzumot":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)  || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)|| datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)||datesFromTable.day_of_week.equals("monday")||datesFromTable.day_of_week.equals("thursday")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_mincha_shoov_meharon_apecha_sheni_hamishi_tzumot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.blank_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_mincha_tanit_chibor_no_ester_tfila_leani":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)  || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || (datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)&&(!datesFromTable.day_of_week.equals("friday")))|| datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_mincha_tanit_chibor_no_ester_tfila_leani, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_mincha_tanit_chibor_no_ester_tfila_leani_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_mincha_tanit_chibor_no_ester_tfila_leani_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_mincha_mizmor_ayelet_tzum_ester":
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER)||datesFromTable.special_day.equals(SpecialDays.PURIM)){
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_mincha_mizmor_ayelet_tzum_ester, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.e_mincha_mizmor_ayelet_tzum_ester_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_mincha_mizmor_ayelet_tzum_ester_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_kadish_yehe_shlama":
                if(!datesFromTable.aseret_yemei_tshova){
                    fillText(R.raw.e_shachrit_kadish_yehe_shlama, byteArrayOutputStream, ll);
                }else{
                    fillText(R.raw.e_shachrit_kadish_yehe_shlama_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "m_mincha_tanit_chibor_kria_batora":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)||datesFromTable.special_day.equals(
                        SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)|| datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
                    fillText(R.raw.m_mincha_tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                }
                break;
            case "m_mincha_erech_apaim":
                if (!(datesFromTable.special_day.equals(
                        SpecialDays.TAANIT_ESTHER) || (datesFromTable.day_of_week.equals("friday") && datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)))) {
                    fillText(R.raw.e_shachrit_erech_apaim, byteArrayOutputStream, ll);
                }
                break;
            case "m_mincha_yancha":
                if (!(datesFromTable.special_day.equals(
                        SpecialDays.TAANIT_ESTHER) || (datesFromTable.day_of_week.equals("friday") && datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)))) {
                    fillText(R.raw.a_shachrit_lamenacheach_yancha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_lamenacheach_yancha_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_lamenacheach_yancha_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_mincha_asara_betevet_friday_shir_hamalot":
                if (datesFromTable.day_of_week.equals("friday") && datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)) {
                    fillText(R.raw.shir_hamalot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.shir_hamalot_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "shir_hamalot_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "m_mincha_tanit_ester_lole_hashem":
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER)) {
                    fillText(R.raw.m_mincha_tanit_ester_lole_hashem, byteArrayOutputStream, ll);
                    // todo: add
                    //audio_id_list.add(R.raw.blank_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_hachzarat_sefer_tora":
                fillText(R.raw.e_shachrit_hachzarat_sefer_tora, byteArrayOutputStream, ll);
                break;
            case "e_mincha_which_kria_batora":
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)|| datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    fillText(R.raw.tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                }
                else if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)){
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.mincha_tisha_beav_kria_batora_everyone, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_mincha_wich_haftara":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)||datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA)){
                    fillText(R.raw.e_mincha_tisha_beav_haftara_kria_batora, byteArrayOutputStream, ll);
                }
                break;
            case "e_patach_eliyahoo":
                fillText(R.raw.e_patach_eliyahoo, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_patach_eliyahoo_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_patach_eliyahoo_" + ".mp3"));
                audio_index++;
                break;


            case "e_mincha_korbanot":
                fillText(R.raw.e_mincha_korbanot, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_mincha_korbanot_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_mincha_korbanot_" + ".mp3"));
                audio_index++;
                break;
            case "e_ashrey":
                fillText(R.raw.e_ashrey, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_ashrey_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_ashrey_" + ".mp3"));
                audio_index++;
                break;
            case "e_tikon_tefilati":
                fillText(R.raw.e_tikon_tefilati, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_tikon_tefilati_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_tikon_tefilati_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_1":
                fillText(R.raw.e_amida_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_1_" + ".mp3"));
                audio_index++;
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
            case "e_amida_2":
                fillText(R.raw.e_amida_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_2_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_4":
                fillText(R.raw.e_amida_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_4_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_4_" + ".mp3"));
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
            case "e_amida_7":
                fillText(R.raw.e_amida_7, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_amida_7_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_7_" + ".mp3"));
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
            case "m_birkat_minim":
                fillText(R.raw.m_birkat_minim, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.m_birkat_minim_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "m_birkat_minim_" + ".mp3"));
                audio_index++;
                break;
            case "e_aleynoo":
                fillText(R.raw.e_aleynoo, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.e_aleynoo_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_aleynoo_" + ".mp3"));
                audio_index++;
                break;

            default:
                if(func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, MarocoMincha.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if ((begining_audio_index != audio_index)) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, MarocoMincha.this);
            byteArrayOutputStream.reset();
        }
    }
}