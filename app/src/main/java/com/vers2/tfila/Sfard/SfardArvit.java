package com.vers2.tfila.Sfard;


        import android.os.Bundle;

        import android.annotation.SuppressLint;
        import android.view.View;
        import android.widget.LinearLayout;
        import android.widget.ScrollView;

        import com.vers2.tfila.OpeningMenu;
        import com.vers2.tfila.R;
        import com.vers2.tfila.TfilaText;
        import com.vers2.tfila.enums.HebrewMonths;
        import com.vers2.tfila.enums.SpecialDays;

        import java.io.ByteArrayOutputStream;
        import java.io.IOException;


public class SfardArvit extends TfilaText {


    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        setTextSettings(byteArrayOutputStream);
        if (minyanYahidSound.minyan) {
            this.fillText(R.raw.s_arvit_cut, byteArrayOutputStream, ll);

        } else {
            this.fillText(R.raw.s_arvit_yahid, byteArrayOutputStream, ll);
            if (minyanYahidSound.sound) {
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"blank_"+".mp3");
                initNextPrevCallbacks();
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
        int begining_audio_index =  audio_index;
        switch (func) {
            case "סיום התפילה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, SfardArvit.this);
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
            case "s_amida_2":
                fillText(R.raw.s_amida_2, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_2_"+".mp3");
                audio_index++;
                break;
            case "s_amida_3":
                fillText(R.raw.s_amida_3, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_3_"+".mp3");
                audio_index++;
                break;
            case "s_amida_4_summer":
                fillText(R.raw.s_amida_4_summer, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_4_summer_"+".mp3");
                audio_index++;
                break;
            case "s_amida_4_winter":
                fillText(R.raw.s_amida_4_winter, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_4_winter_"+".mp3");
                audio_index++;
                break;
            case "s_amida_5":
                fillText(R.raw.s_amida_5, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_5_"+".mp3");
                audio_index++;
                break;
            case "s_amida_6":
                fillText(R.raw.s_amida_6, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_6_"+".mp3");
                audio_index++;
                break;
            case "s_amida_7":
                fillText(R.raw.s_amida_7, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_7_"+".mp3");
                audio_index++;
                break;
            case "s_amida_8":
                fillText(R.raw.s_amida_8, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_8_"+".mp3");
                audio_index++;
                break;
            case "s_amida_9":
                fillText(R.raw.s_amida_9, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_9_"+".mp3");
                audio_index++;
                break;
            case "s_amida_10":
                fillText(R.raw.s_amida_10, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_10_"+".mp3");
                audio_index++;
                break;
            case "s_amida_11":
                fillText(R.raw.s_amida_11, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_11_"+".mp3");
                audio_index++;
                break;
            case "s_amida_12":
                fillText(R.raw.s_amida_12, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_12_"+".mp3");
                audio_index++;
                break;
            case "s_amida_13":
                fillText(R.raw.s_amida_13, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_13_"+".mp3");
                audio_index++;
                break;
            case "s_amida_14":
                fillText(R.raw.s_amida_14, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_14_"+".mp3");
                audio_index++;
                break;
            case "s_amida_15":
                fillText(R.raw.s_amida_15, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_15_"+".mp3");
                audio_index++;
                break;
            case "s_amida_16_shalom_rav":
                fillText(R.raw.s_amida_16_shalom_rav, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_16_shalom_rav_"+".mp3");
                audio_index++;
                break;
            case "s_amida_17":
                fillText(R.raw.s_amida_17, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_17_"+".mp3");
                audio_index++;
                break;
            case "s_amida_18":
                fillText(R.raw.s_amida_18, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_amida_18_"+".mp3");
                audio_index++;
                break;
            case "s_arvit_1":
                fillText(R.raw.s_arvit_1, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_arvit_1_"+".mp3");
                audio_index++;
                break;
            case "s_arvit_2":
                fillText(R.raw.s_arvit_2, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_arvit_2_"+".mp3");
                audio_index++;
                break;
            case "s_arvit_3":
                fillText(R.raw.s_arvit_3, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_arvit_3_"+".mp3");
                audio_index++;
                break;
            case "s_arvit_4":
                fillText(R.raw.s_arvit_4, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_arvit_4_"+".mp3");
                audio_index++;
                break;
            case "s_arvit_5":
                fillText(R.raw.s_arvit_5, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_arvit_5_"+".mp3");
                audio_index++;
                break;

            case "s_shacharit_end_4":
                fillText(R.raw.s_shacharit_end_4, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_sound_30_"+".mp3");
                audio_index++;
                break;
            case "s_shacharit_birkot_shma_yahid_2":
                fillText(R.raw.s_shacharit_birkot_shma_yahid_2, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shacharit_birkot_shma_yahid_2_"+".mp3");
                audio_index++;
                break;
            case "a_shachrit_ayt_zochreno":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ayt_zochreno_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_arvit_atachonantano_mochei_shabat_yomtov":
                if (datesFromTable.day_of_week.equals("saturday")||
                        datesFromTable.special_day.equals(SpecialDays.SUKKOT_CHAG_RISHON)||
                        datesFromTable.special_day.equals(SpecialDays.SIMCHAT_TORA)||
                        datesFromTable.special_day.equals(SpecialDays.SHAVUOT)||
                        datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER)||
                        datesFromTable.special_day.equals(SpecialDays.SHVII_SHEL_PESSACH)||
                        datesFromTable.special_day.equals(SpecialDays.YOM_KIPPUR)||
                        datesFromTable.special_day.equals(SpecialDays.ROSH_HASHANA)||
                        datesFromTable.yom_tov
                ) {
                    fillText(R.raw.s_arvit_atachonantano_mochei_shabat_yomtov, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_arvit_atachonantano_mochei_shabat_yomtov_"+".mp3");
                    audio_index++;
                }
                break;
            case "s_shachrit_kaich_morid_hatal":
                if (!datesFromTable.mashiv_haroach) {
                    fillText(R.raw.s_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_horef_mashiv":
                if (datesFromTable.mashiv_haroach) {
                    fillText(R.raw.s_shachrit_horef_mashiv, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_ayt_mi_camocha":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_ayt_mi_camocha_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_ayt_mi_camocha_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_regular_ata_kadosh":
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_regular_ata_kadosh_"+".mp3");
                    audio_index++;
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ayt_ata_kadosh_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_kaich_birkat_hashanim":
                if (!datesFromTable.arvit_tal_matar) {
                    fillText(R.raw.s_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_kaich_birkat_hashanim_"+".mp3");
                    audio_index++;
                }
                break;
            case "s_shachrit_horef_birkat_hashanim":
                if (datesFromTable.arvit_tal_matar) {
                    fillText(R.raw.s_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_horef_birkat_hashanim_"+".mp3");
                    audio_index++;
                }
                break;
            case "s_shachrit_ayt_hashiva":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    fillText(R.raw.s_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_ayt_hashiva_"+".mp3");
                    audio_index++;
                }
                break;
            case "s_shachrit_ragil_hashiva":
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.s_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_ragil_hashiva_"+".mp3");
                    audio_index++;
                }
                break;
            case "s_shachrit_rosh_hodesh_yale_veyavo":
                if (datesFromTable.hebrew_date==29||datesFromTable.hebrew_date==30) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_rosh_hodesh_yale_veyavo_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) ||
                        datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_hol_hamoed_pesach_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_hol_hamoed_pesach_yale_veyavo_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);

                }
                break;
            case "s_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) ||
                        datesFromTable.special_day.equals(SpecialDays.SUKKOT_CHAG_RISHON)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_hol_hamoed_sukkot_yale_veyavo_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_chanoka_al_hanisim":
                if ((datesFromTable.special_day.equals(SpecialDays.CHANUKA)&&
                        (datesFromTable.next_day_special_day!= SpecialDays.NONE))||
                        (datesFromTable.next_day_special_day.equals(SpecialDays.CHANUKA))) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_chanoka_al_hanisim_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_purim_al_hanisim":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_purim_al_hanisim_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_ochtov":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ayt_ochtov_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_ayt_besefer_haim":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_ayt_besefer_haim_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ayt":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_elokai_nechor_ayt_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ragil":
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_elokai_nechor_ragil_"+".mp3");
                    audio_index++;
                }
                break;
            case "s_arvit_mochash_vihi_noam":
                if (datesFromTable.day_of_week.equals("saturday") && OpeningMenu.CheckVayehiNoam(datesFromTable)) {
                    fillText(R.raw.s_arvit_mochash_vihi_noam, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_arvit_mochash_vihi_noam_"+".mp3");
                    audio_index++;
                }
                break;
            case "s_shachrit_hechi_kadish_no_ayt":
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) &&
                        datesFromTable.hebrew_date == 29))&&minyanYahidSound.minyan) {
                    fillText(R.raw.s_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_ayt_hechi_kadish":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) &&
                        datesFromTable.hebrew_date == 29)&&minyanYahidSound.minyan) {
                    fillText(R.raw.s_shachrit_ayt_hechi_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_ayt_titkabal_kadish":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    fillText(R.raw.s_shachrit_ayt_titkabal_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_titkabal_kadish_ragil":
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.s_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_yatom_kadish_ragil":
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.s_shachrit_yatom_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_ayt_yatom_kadish":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    fillText(R.raw.s_shachrit_ayt_yatom_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "megilat_ester":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)||datesFromTable.next_day_special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.megilat_ester, byteArrayOutputStream, ll);
                }
                break;
            case "brachot_before_megilat_esther":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)||datesFromTable.next_day_special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.brachot_before_megilat_esther, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"blank_"+".mp3");
                    audio_index++;
                }
                break;
            case "brachot_after_megilat_esther":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)||datesFromTable.next_day_special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.brachot_after_megilat_esther, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"blank_"+".mp3");
                    audio_index++;
                }
                break;
            case "megilat_ester_just_megila":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)||datesFromTable.next_day_special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.megilat_ester_just_megila, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"blank_"+".mp3");
                    audio_index++;
                }
                break;
            case "arvit_ani_mamin_leil_yom_hazmaut":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)||
                        datesFromTable.next_day_special_day.equals(SpecialDays.YOM_YERUSHALAYIM)) {
                    fillText(R.raw.arvit_ani_mamin_leil_yom_hazmaut, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"arvit_ani_mamin_leil_yom_hazmaut_"+".mp3");
                    audio_index++;
                }
                break;

            case "arvit_mizmorim_leil_yom_hazmaut":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)||
                        datesFromTable.next_day_special_day.equals(SpecialDays.YOM_YERUSHALAYIM)) {
                    fillText(R.raw.arvit_mizmorim_leil_yom_hazmaut, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"arvit_mizmorim_leil_yom_hazmaut_"+".mp3");
                    audio_index++;
                }
                break;
            case "a_shachrit_halel_shalem_part1":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)) {
                    fillText(R.raw.a_shachrit_halel_shalem_part1, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_halel_shalem_part1_"+".mp3");
                    audio_index++;
                }
                break;
            case "s_shachrit_halel_half_part2":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)){
                    fillText(R.raw.s_shachrit_halel_half_part2, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shachrit_halel_half_part2_"+".mp3");
                    audio_index++;
                }
                break;

            case "arvit_ptichat_aron_leil_yom_hazmaut":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)||
                        datesFromTable.next_day_special_day.equals(SpecialDays.YOM_YERUSHALAYIM)) {
                    fillText(R.raw.arvit_ptichat_aron_leil_yom_hazmaut, byteArrayOutputStream, ll);
                }
                break;
            case "s_arvit_purim_titkabal_kadish_no_titkabal":
                fillText(R.raw.s_shachrit_titkabal_kadish_no_titkabal, byteArrayOutputStream, ll);
                break;
            case "arvit_veata_kadosh_purim_achrei_kriat_megila":
                fillText(R.raw.arvit_veata_kadosh_purim_achrei_kriat_megila, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"arvit_veata_kadosh_purim_achrei_kriat_megila_"+".mp3");
                audio_index++;
                break;
            case "a_s_mizmorim_achrei_megila":
                fillText(R.raw.a_s_mizmorim_achrei_megila, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"blank_"+".mp3");
                audio_index++;
                break;
            case "s_sfirat_haomer":
                if (datesFromTable.sfirat_haomer>0)
                {
                    fillText(R.raw.s_sfirat_haomer, byteArrayOutputStream, ll);
                }
                break;
            case "a_sfirat_haomer_0":
                if (datesFromTable.sfirat_haomer>0)
                {
                    fillText(R.raw.a_sfirat_haomer_0, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_sfirat_haomer_0_"+".mp3");
                    this.audio_index++;
                }
                break;
            case "a_sfirat_haomer_1":
                if (datesFromTable.sfirat_haomer>0)
                {
                    fillText(R.raw.a_sfirat_haomer_1, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_sfirat_haomer_1_"+".mp3");
                    this.audio_index++;
                }
                break;
            case "a_sfirat_haomer_2":
                if (datesFromTable.sfirat_haomer>0)
                {
                    fillText(R.raw.a_sfirat_haomer_2, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_sfirat_haomer_2_"+".mp3");
                    this.audio_index++;
                }
                break;
            case "a_sfirat_haomer_3":
                if (datesFromTable.sfirat_haomer>0)
                {
                    fillText(R.raw.a_sfirat_haomer_3, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_sfirat_haomer_3_"+".mp3");
                    this.audio_index++;
                }
                break;
            case "wich_sfirat_haomer":
                switch (datesFromTable.sfirat_haomer){
                    case 1:
                        fillText(R.raw.a1, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a1_"+".mp3");
                        break;
                    case 2:
                        fillText(R.raw.a2, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a2_"+".mp3");
                        break;
                    case 3:
                        fillText(R.raw.a3, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a3_"+".mp3");
                        break;
                    case 4:
                        fillText(R.raw.a4, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a4_"+".mp3");
                        break;
                    case 5:
                        fillText(R.raw.a5, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a5_"+".mp3");
                        break;
                    case 6:
                        fillText(R.raw.a6, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a6_"+".mp3");
                        break;
                    case 7:
                        fillText(R.raw.a7, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a7_"+".mp3");
                        break;
                    case 8:
                        fillText(R.raw.a8, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a8_"+".mp3");
                        break;
                    case 9:
                        fillText(R.raw.a9, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a9_"+".mp3");
                        break;
                    case 10:
                        fillText(R.raw.a10, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a10_"+".mp3");
                        break;
                    case 11:
                        fillText(R.raw.a11, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a11_"+".mp3");
                        break;
                    case 12:
                        fillText(R.raw.a12, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a12_"+".mp3");
                        break;
                    case 13:
                        fillText(R.raw.a13, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a13_"+".mp3");
                        break;
                    case 14:
                        fillText(R.raw.a14, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a14_"+".mp3");
                        break;
                    case 15:
                        fillText(R.raw.a15, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a15_"+".mp3");
                        break;
                    case 16:
                        fillText(R.raw.a16, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a16_"+".mp3");
                        break;
                    case 17:
                        fillText(R.raw.a17, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a17_"+".mp3");
                        break;
                    case 18:
                        fillText(R.raw.a18, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a18_"+".mp3");
                        break;
                    case 19:
                        fillText(R.raw.a19, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a19_"+".mp3");
                        break;
                    case 20:
                        fillText(R.raw.a20, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a20_"+".mp3");
                        break;
                    case 21:
                        fillText(R.raw.a21, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a21_"+".mp3");
                        break;
                    case 22:
                        fillText(R.raw.a22, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a22_"+".mp3");
                        break;
                    case 23:
                        fillText(R.raw.a23, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a23_"+".mp3");
                        break;
                    case 24:
                        fillText(R.raw.a24, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a24_"+".mp3");
                        break;
                    case 25:
                        fillText(R.raw.a25, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a25_"+".mp3");
                        break;
                    case 26:
                        fillText(R.raw.a26, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a26_"+".mp3");
                        break;
                    case 27:
                        fillText(R.raw.a27, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a27_"+".mp3");
                        break;
                    case 28:
                        fillText(R.raw.a28, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a28_"+".mp3");
                        break;
                    case 29:
                        fillText(R.raw.a29, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a29_"+".mp3");
                        break;
                    case 30:
                        fillText(R.raw.a30, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a30_"+".mp3");
                        break;
                    case 31:
                        fillText(R.raw.a31, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a31_"+".mp3");
                        break;
                    case 32:
                        fillText(R.raw.a32, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a32_"+".mp3");
                        break;
                    case 33:
                        fillText(R.raw.a33, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a33_"+".mp3");
                        break;
                    case 34:
                        fillText(R.raw.a34, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a34_"+".mp3");
                        break;
                    case 35:
                        fillText(R.raw.a35, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a35_"+".mp3");
                        break;
                    case 36:
                        fillText(R.raw.a36, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a36_"+".mp3");
                        break;
                    case 37:
                        fillText(R.raw.a37, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a37_"+".mp3");
                        break;
                    case 38:
                        fillText(R.raw.a38, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a38_"+".mp3");
                        break;
                    case 39:
                        fillText(R.raw.a39, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a39_"+".mp3");
                        break;
                    case 40:
                        fillText(R.raw.a40, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a40_"+".mp3");
                        break;
                    case 41:
                        fillText(R.raw.a41, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a41_"+".mp3");
                        break;
                    case 42:
                        fillText(R.raw.a42, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a42_"+".mp3");
                        break;
                    case 43:
                        fillText(R.raw.a43, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a43_"+".mp3");
                        break;
                    case 44:
                        fillText(R.raw.a44, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a44_"+".mp3");
                        break;
                    case 45:
                        fillText(R.raw.a45, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a45_"+".mp3");
                        break;
                    case 46:
                        fillText(R.raw.a46, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a46_"+".mp3");
                        break;
                    case 47:
                        fillText(R.raw.a47, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a47_"+".mp3");
                        break;
                    case 48:
                        fillText(R.raw.a48, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a48_"+".mp3");
                        break;
                    case 49:
                        fillText(R.raw.a49, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a49_"+".mp3");
                        break;

                }
                audio_index++;
                break;
            default:
                if(func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, SfardArvit.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if ((begining_audio_index != audio_index)) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, SfardArvit.this);
            byteArrayOutputStream.reset();
        }
    }
}