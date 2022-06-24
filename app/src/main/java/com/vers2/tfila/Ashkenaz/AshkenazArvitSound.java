
package com.vers2.tfila.Ashkenaz;

        import android.annotation.SuppressLint;
        import android.os.Bundle;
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


public class AshkenazArvitSound extends TfilaText {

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
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        if(minyanYahidSound.minyan){
            this.fillText(R.raw.a_arvit_cut, byteArrayOutputStream, ll);
        }
        else{
            this.fillText(R.raw.a_arvit_sound_cut, byteArrayOutputStream, ll);
            initNextPrevCallbacks();
            audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"blank_"+".mp3");
            findViewById(R.id.Play).setOnClickListener(v -> {
                findViewById(R.id.Play).setVisibility(View.GONE);
                findViewById(R.id.Pause).setVisibility(View.VISIBLE);
                play(v);
            });
        }

    }

    public void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                             LinearLayout ll) throws IOException {
        int begining_audio_index =  audio_index;
        switch (func) {
            case "סיום התפילה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazArvitSound.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
            case "חצי קדיש":
            case "קדיש תתקבל":
            case "קדיש":
            case "תיבת טקסט חדשה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazArvitSound.this);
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
            case "arvit_mizmorim_leil_yom_hazmaut":
                if(datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)||
                        datesFromTable.next_day_special_day.equals(SpecialDays.YOM_YERUSHALAYIM)) {
                    fillText(R.raw.arvit_mizmorim_leil_yom_hazmaut, byteArrayOutputStream, ll);
                    this.audio_index++;
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "arvit_mizmorim_leil_yom_hazmaut_" + ".mp3");
                }
                break;
            case "a_arvit_shma_1":
                fillText(R.raw.a_arvit_shma_1, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_arvit_shma_1_"+".mp3");
                break;
            case "s_shacharit_birkot_shma_yahid_2":
                fillText(R.raw.s_shacharit_birkot_shma_yahid_2, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"s_shacharit_birkot_shma_yahid_2_"+".mp3");
                break;
            case "a_arvit_shma_3":
                fillText(R.raw.a_arvit_shma_3, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_arvit_shma_3_"+".mp3");
                break;
            case "a_arvit_kriat_shma_1_minyan":
                fillText(R.raw.a_arvit_kriat_shma_1_minyan, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_hechi_kadish_no_ayt":
                if (!minyanYahidSound.minyan) return;
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) &&
                        datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_ayt_hechi_kadish":
                if (!minyanYahidSound.minyan) return;
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) &&
                        datesFromTable.hebrew_date == 29)) {
                    fillText(R.raw.a_shachrit_ayt_hechi_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_amida_7":
                fillText(R.raw.a_shachrit_amida_7, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_7_"+".mp3");
                this.audio_index++;
                break;
            case "a_shachrit_amida_8":
                fillText(R.raw.a_shachrit_amida_8, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_8_"+".mp3");
                break;
            case "a_shachrit_amida_9":
                fillText(R.raw.a_shachrit_amida_9, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_9_"+".mp3");
                break;
            case "a_shachrit_amida_10":
                fillText(R.raw.a_shachrit_amida_10, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_10_"+".mp3");
                break;
            case "a_shachrit_amida_11":
                fillText(R.raw.a_shachrit_amida_11, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_11_"+".mp3");
                break;
            case "a_shachrit_amida_12":
                fillText(R.raw.a_shachrit_amida_12, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_12_"+".mp3");
                break;
            case "a_shachrit_amida_13":
                fillText(R.raw.a_shachrit_amida_13, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_13_"+".mp3");
                this.audio_index++;
                break;
            case "a_shachrit_amida_14":
                fillText(R.raw.a_shachrit_amida_14, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_14_"+".mp3");
                this.audio_index++;
                break;
            case "a_shachrit_amida_15":
                fillText(R.raw.a_shachrit_amida_15, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_15_"+".mp3");
                this.audio_index++;
                break;
            case "a_shachrit_amida_16":
                fillText(R.raw.a_shachrit_amida_16, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_16_"+".mp3");
                this.audio_index++;
                break;
            case "a_shachrit_amida_17":
                fillText(R.raw.a_shachrit_amida_17, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_17_"+".mp3");
                break;
            case "a_shachrit_amida_18":
                fillText(R.raw.a_shachrit_amida_18, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_18_"+".mp3");
                break;
            case "a_shachrit_amida_19":
                fillText(R.raw.a_shachrit_amida_19, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_19_"+".mp3");
                break;
            case "a_shachrit_amida_20":
                fillText(R.raw.a_shachrit_amida_20, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_20_"+".mp3");
                break;
            case "a_shachrit_amida_21":
                fillText(R.raw.a_shachrit_amida_21, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_21_"+".mp3");
                break;
            case "a_shachrit_amida_22":
                fillText(R.raw.a_shachrit_amida_22, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_22_"+".mp3");
                break;
            case "a_shachrit_amida_23_shalom_rav":
                fillText(R.raw.a_shachrit_amida_23_shalom_rav, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_23_shalom_rav_"+".mp3");
                break;
            case "a_shachrit_amida_24":
                fillText(R.raw.a_shachrit_amida_24, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_24_"+".mp3");
                break;
            case "a_shachrit_amida_25":
                fillText(R.raw.a_shachrit_amida_25, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_amida_25_"+".mp3");
                break;
            case "a_shachrit_ayt_zochreno":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ayt_zochreno_"+".mp3");
                    this.audio_index++;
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
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ayt_mi_camocha_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_regular_ata_kadosh":
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_regular_ata_kadosh_"+".mp3");
                    this.audio_index++;
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ayt_ata_kadosh_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_kaich_birkat_hashanim":
                if (!datesFromTable.arvit_tal_matar) {
                    fillText(R.raw.a_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_kaich_birkat_hashanim_"+".mp3");
                    this.audio_index++;
                }
                break;
            case "a_shachrit_horef_birkat_hashanim":
                if (datesFromTable.arvit_tal_matar) {
                    fillText(R.raw.a_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_horef_birkat_hashanim_"+".mp3");
                    this.audio_index++;
                }
                break;
            case "a_shachrit_ayt_hashiva":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    fillText(R.raw.a_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ayt_hashiva_"+".mp3");
                    this.audio_index++;
                }
                break;
            case "a_shachrit_ragil_hashiva":
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ragil_hashiva_"+".mp3");
                    this.audio_index++;
                }
                break;
            case "a_shachrit_rosh_hodesh_yale_veyavo":
                if (datesFromTable.hebrew_date==29|| datesFromTable.hebrew_date==30) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_rosh_hodesh_yale_veyavo_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_hol_hamoed_pesach_yale_veyavo_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.SUKKOT_CHAG_RISHON)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_hol_hamoed_sukkot_yale_veyavo_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_chanoka_al_hanisim":
                if ((datesFromTable.special_day.equals(SpecialDays.CHANUKA)&&
                        (!datesFromTable.next_day_special_day.equals(SpecialDays.NONE)))||
                        (datesFromTable.next_day_special_day.equals(SpecialDays.CHANUKA))) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_chanoka_al_hanisim_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_purim_al_hanisim":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_purim_al_hanisim_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_ochtov":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ayt_ochtov_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_besefer_haim":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ayt_besefer_haim_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ayt":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_elokai_nechor_ayt_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_arvit_atachonantano_mochei_shabat_yomtov":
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
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_arvit_atachonantano_mochei_shabat_yomtov, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_arvit_atachonantano_mochei_shabat_yomtov_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ragil":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) return;
                    fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_elokai_nechor_ragil_"+".mp3");
                    this.audio_index++;
                break;
            case "a_arvit_mochash_vihi_noam"://i should also check it is not in 6 days before yomtov
                if (datesFromTable.day_of_week.equals("saturday")&&OpeningMenu.CheckVayehiNoam(datesFromTable)) {
                    fillText(R.raw.a_arvit_mochash_vihi_noam, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_arvit_mochash_vihi_noam_"+".mp3");
                    this.audio_index++;
                }
                break;
            case "a_shachrit_sound_30":
                fillText(R.raw.a_shachrit_sound_30, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_sound_30_"+".mp3");
                break;
            case "a_shachrit_ledavid_ori":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.AV) && datesFromTable.hebrew_date == 30) ||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) &&  datesFromTable.hebrew_date<=21)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ledavid_ori, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ledavid_ori_"+".mp3");
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_sfirat_haomer":
                if (datesFromTable.sfirat_haomer>0)
                {
                    fillText(R.raw.a_sfirat_haomer, byteArrayOutputStream, ll);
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
            case "a_shachrit_titkabal_kadish_ragil":
                if (!minyanYahidSound.minyan) return;
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "arvit_ptichat_aron_leil_yom_hazmaut":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)||
                        datesFromTable.next_day_special_day.equals(SpecialDays.YOM_YERUSHALAYIM)) {
                    fillText(R.raw.arvit_ptichat_aron_leil_yom_hazmaut, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_halel_shalem_part1":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT) ) {
                    fillText(R.raw.a_shachrit_halel_shalem_part1, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_shachrit_halel_shalem_part1_" + ".mp3");
                    this.audio_index++;
                }
                break;
            case "a_shachrit_halel_half_part2":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT) ) {
                    fillText(R.raw.a_shachrit_halel_half_part2, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "a_shachrit_halel_half_part2_" + ".mp3");
                    this.audio_index++;
                }
                break;
            case "a_shachrit_ayt_titkabal_kadish":
                if (!minyanYahidSound.minyan) return;
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    fillText(R.raw.a_shachrit_ayt_titkabal_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "megilat_ester":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)||
                        datesFromTable.next_day_special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.megilat_ester, byteArrayOutputStream, ll);
                }
                break;
            case "arvit_veata_kadosh_purim_achrei_kriat_megila":
                fillText(R.raw.arvit_veata_kadosh_purim_achrei_kriat_megila, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"arvit_veata_kadosh_purim_achrei_kriat_megila_"+".mp3");
                audio_index++;
                break;
            case "brachot_before_megilat_esther":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)||
                        datesFromTable.next_day_special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.brachot_before_megilat_esther, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"blank_"+".mp3");
                    audio_index++;
                }
                break;
            case "brachot_after_megilat_esther":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)||
                        datesFromTable.next_day_special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.brachot_after_megilat_esther, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"blank_"+".mp3");
                    audio_index++;
                }
                break;
            case "megilat_ester_just_megila":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)||
                        datesFromTable.next_day_special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.megilat_ester_just_megila, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"blank_"+".mp3");
                    audio_index++;
                }
                break;
            case "a_shachrit_ayt_yatom_kadish":
                if (!minyanYahidSound.minyan) return;
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    fillText(R.raw.a_shachrit_ayt_yatom_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_yatom_kadish_ragil":
                if (!minyanYahidSound.minyan) return;
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_yatom_kadish_ragil, byteArrayOutputStream, ll);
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
            case "wich_sfirat_haomer":
                switch (datesFromTable.sfirat_haomer){
                    case 1:
                        fillText(R.raw.aa1, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa1_"+".mp3");
                        break;
                    case 2:
                        fillText(R.raw.aa2, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa2_"+".mp3");
                        break;
                    case 3:
                        fillText(R.raw.aa3, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa3_"+".mp3");
                        break;
                    case 4:
                        fillText(R.raw.aa4, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa4_"+".mp3");
                        break;
                    case 5:
                        fillText(R.raw.aa5, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa5_"+".mp3");
                        break;
                    case 6:
                        fillText(R.raw.aa6, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa6_"+".mp3");
                        break;
                    case 7:
                        fillText(R.raw.aa7, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa7_"+".mp3");
                        break;
                    case 8:
                        fillText(R.raw.aa8, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa8_"+".mp3");
                        break;
                    case 9:
                        fillText(R.raw.aa9, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa9_"+".mp3");
                        break;
                    case 10:
                        fillText(R.raw.aa10, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa10_"+".mp3");
                        break;
                    case 11:
                        fillText(R.raw.aa11, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa11_"+".mp3");
                        break;
                    case 12:
                        fillText(R.raw.aa12, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa12_"+".mp3");
                        break;
                    case 13:
                        fillText(R.raw.aa13, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa13_"+".mp3");
                        break;
                    case 14:
                        fillText(R.raw.aa14, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa14_"+".mp3");
                        break;
                    case 15:
                        fillText(R.raw.aa15, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa15_"+".mp3");
                        break;
                    case 16:
                        fillText(R.raw.aa16, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa16_"+".mp3");
                        break;
                    case 17:
                        fillText(R.raw.aa17, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa17_"+".mp3");
                        break;
                    case 18:
                        fillText(R.raw.aa18, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa18_"+".mp3");
                        break;
                    case 19:
                        fillText(R.raw.aa19, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa19_"+".mp3");
                        break;
                    case 20:
                        fillText(R.raw.aa20, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa20_"+".mp3");
                        break;
                    case 21:
                        fillText(R.raw.aa21, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa21_"+".mp3");
                        break;
                    case 22:
                        fillText(R.raw.aa22, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa22_"+".mp3");
                        break;
                    case 23:
                        fillText(R.raw.aa23, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa23_"+".mp3");
                        break;
                    case 24:
                        fillText(R.raw.aa24, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa24_"+".mp3");
                        break;
                    case 25:
                        fillText(R.raw.aa25, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa25_"+".mp3");
                        break;
                    case 26:
                        fillText(R.raw.aa26, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa26_"+".mp3");
                        break;
                    case 27:
                        fillText(R.raw.aa27, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa27_"+".mp3");
                        break;
                    case 28:
                        fillText(R.raw.aa28, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa28_"+".mp3");
                        break;
                    case 29:
                        fillText(R.raw.aa29, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa29_"+".mp3");
                        break;
                    case 30:
                        fillText(R.raw.aa30, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa30_"+".mp3");
                        break;
                    case 31:
                        fillText(R.raw.aa31, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa31_"+".mp3");
                        break;
                    case 32:
                        fillText(R.raw.aa32, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa32_"+".mp3");
                        break;
                    case 33:
                        fillText(R.raw.aa33, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa33_"+".mp3");
                        break;
                    case 34:
                        fillText(R.raw.aa34, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa34_"+".mp3");
                        break;
                    case 35:
                        fillText(R.raw.aa35, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa35_"+".mp3");
                        break;
                    case 36:
                        fillText(R.raw.aa36, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa36_"+".mp3");
                        break;
                    case 37:
                        fillText(R.raw.aa37, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa37_"+".mp3");
                        break;
                    case 38:
                        fillText(R.raw.aa38, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa38_"+".mp3");
                        break;
                    case 39:
                        fillText(R.raw.aa39, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa39_"+".mp3");
                        break;
                    case 40:
                        fillText(R.raw.aa40, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa40_"+".mp3");
                        break;
                    case 41:
                        fillText(R.raw.aa41, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa41_"+".mp3");
                        break;
                    case 42:
                        fillText(R.raw.aa42, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa42_"+".mp3");
                        break;
                    case 43:
                        fillText(R.raw.aa43, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa43_"+".mp3");
                        break;
                    case 44:
                        fillText(R.raw.aa44, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa44_"+".mp3");
                        break;
                    case 45:
                        fillText(R.raw.aa45, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa45_"+".mp3");
                        break;
                    case 46:
                        fillText(R.raw.aa46, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa46_"+".mp3");
                        break;
                    case 47:
                        fillText(R.raw.aa47, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa47_"+".mp3");
                        break;
                    case 48:
                        fillText(R.raw.aa48, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa48_"+".mp3");
                        break;
                    case 49:
                        fillText(R.raw.aa49, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"aa49_"+".mp3");
                        break;
                }
                audio_index++;
                break;
            default:
                if(func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(this.audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazArvitSound.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if ((begining_audio_index != audio_index)) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazArvitSound.this);
            byteArrayOutputStream.reset();
        }
    }
}