package com.vers1.tfila.Sfard;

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


public class SfardShachrit extends TfilaText {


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
        if (minyanYahidSound.minyan) {
            this.fillText(R.raw.s_shachrit_cut, byteArrayOutputStream, ll);
        } else {
            this.fillText(R.raw.s_shachrit_yahid, byteArrayOutputStream, ll);
            if (minyanYahidSound.sound) {
                initNextPrevCallbacks();
                try {
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"blank_"+".mp3"));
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
        int begining_audio_index =  audio_index;
        switch (func) {

            case "סיום התפילה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, SfardShachrit.this);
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
            case "a_mincha_amida_1":
                fillText(R.raw.a_mincha_amida_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_mincha_amida_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_mincha_amida_1_"+".mp3"));
                audio_index++;
                break;
            case "s_hashkamat_haboker":
                fillText(R.raw.s_hashkamat_haboker, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_hashkamat_haboker_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_hashkamat_haboker_"+".mp3"));
                audio_index++;
                break;
            case "s_talit_tfilin":
                fillText(R.raw.s_talit_tfilin, byteArrayOutputStream, ll);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"blank_"+".mp3"));
                audio_index++;
                break;
            case "s_birkot_hashachar_piyootim":
                fillText(R.raw.s_birkot_hashachar_piyootim, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_birkot_hashachar_piyootim_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_birkot_hashachar_piyootim_"+".mp3"));
                audio_index++;
                break;
            case "s_shacharit_birkot_hashachar_2":
                fillText(R.raw.s_shacharit_birkot_hashachar_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_birkot_hashachar_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_birkot_hashachar_2_"+".mp3"));
                audio_index++;
                break;
            case "s_akeda":
                fillText(R.raw.s_akeda, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_akeda_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_akeda_"+".mp3"));
                audio_index++;
                break;
            case "s_malchoot_shamaim":
                fillText(R.raw.s_malchoot_shamaim, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_malchoot_shamaim_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_malchoot_shamaim_"+".mp3"));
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
            case "s_shacharit_birkot_hashachar_4":
                fillText(R.raw.s_shacharit_birkot_hashachar_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_birkot_hashachar_4_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_birkot_hashachar_4_"+".mp3"));
                audio_index++;
                break;
            case "s_shacharit_psookey_dezimra_1":
                fillText(R.raw.s_shacharit_psookey_dezimra_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_psookey_dezimra_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_psookey_dezimra_1_"+".mp3"));
                audio_index++;
                break;
            case "s_shacharit_psookey_dezimra_2":
                fillText(R.raw.s_shacharit_psookey_dezimra_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_psookey_dezimra_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_psookey_dezimra_2_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_2":
                fillText(R.raw.s_amida_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_2_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_3":
                fillText(R.raw.s_amida_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_3_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_3_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_4_summer":
                fillText(R.raw.s_amida_4_summer, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_4_summer_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_4_summer_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_4_winter":
                fillText(R.raw.s_amida_4_winter, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_4_winter_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_4_winter_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_5":
                fillText(R.raw.s_amida_5, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_5_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_5_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_6":
                fillText(R.raw.s_amida_6, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_6_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_6_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_7":
                fillText(R.raw.s_amida_7, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_7_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_7_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_8":
                fillText(R.raw.s_amida_8, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_8_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_8_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_9":
                fillText(R.raw.s_amida_9, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_9_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_9_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_10":
                fillText(R.raw.s_amida_10, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_10_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_10_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_11":
                fillText(R.raw.s_amida_11, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_11_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_11_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_12":
                fillText(R.raw.s_amida_12, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_12_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_12_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_13":
                fillText(R.raw.s_amida_13, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_13_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_13_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_14":
                fillText(R.raw.s_amida_14, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_14_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_14_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_15":
                fillText(R.raw.s_amida_15, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_15_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_15_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_16":
                fillText(R.raw.s_amida_16, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_16_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_16_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_17":
                fillText(R.raw.s_amida_17, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_17_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_17_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_18":
                fillText(R.raw.s_amida_18, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_amida_18_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_18_"+".mp3"));
                audio_index++;
                break;



            case "s_shacharit_end_1":
                fillText(R.raw.s_shacharit_end_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_ashrey_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_ashrey_"+".mp3"));
                audio_index++;
                break;
            case "s_shacharit_end_2":
                fillText(R.raw.s_shacharit_end_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_end_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_end_2_"+".mp3"));
                audio_index++;
                break;
            case "s_shacharit_end_3":
                fillText(R.raw.s_shacharit_end_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_end_3_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_end_3_"+".mp3"));
                audio_index++;
                break;
            case "s_shacharit_end_4":
                fillText(R.raw.s_shacharit_end_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shachrit_sound_30_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_sound_30_"+".mp3"));
                audio_index++;
                break;
            case "s_shachrit_shir_shelyom_hoshieino":
                fillText(R.raw.s_shachrit_shir_shelyom_hoshieino, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shachrit_shir_shelyom_hoshieino_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_shir_shelyom_hoshieino_"+".mp3"));
                audio_index++;
                break;


            case "s_shacharit_birkot_shma_yahid_1":
                fillText(R.raw.s_shacharit_birkot_shma_yahid_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_birkot_shma_yahid_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_birkot_shma_yahid_1_"+".mp3"));
                audio_index++;
                break;
            case "s_shacharit_birkot_shma_yahid_2":
                fillText(R.raw.s_shacharit_birkot_shma_yahid_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_birkot_shma_yahid_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_birkot_shma_yahid_2_"+".mp3"));
                audio_index++;
                break;
            case "s_shacharit_birkot_shma_yahid_3":
                fillText(R.raw.s_shacharit_birkot_shma_yahid_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_shacharit_birkot_shma_yahid_3_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_birkot_shma_yahid_3_"+".mp3"));
                audio_index++;
                break;
            case "a_ashrey":
                fillText(R.raw.a_ashrey, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_ashrey_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_ashrey_"+".mp3"));
                audio_index++;
                break;
            case "a_haleluyah1":
                fillText(R.raw.a_haleluyah1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_haleluyah1_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_haleluyah1_"+".mp3"));
                audio_index++;
                break;
            case "a_haleluyah2":
                fillText(R.raw.a_haleluyah2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_haleluyah2_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_haleluyah2_"+".mp3"));
                audio_index++;
                break;
            case "s_barooch_veyivarech_david":
                fillText(R.raw.s_barooch_veyivarech_david, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_barooch_veyivarech_david_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_barooch_veyivarech_david_"+".mp3"));
                audio_index++;
                break;
            case "a_shirat_hayam":
                fillText(R.raw.a_shirat_hayam, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_shirat_hayam_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shirat_hayam_"+".mp3"));
                audio_index++;
                break;

            case "s_shachrit_hol_hamoed_tfilin":
                if (!datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) && !datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    fillText(R.raw.s_shachrit_hol_hamoed_tfilin, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw.a_shachrit_hol_hamoed_tfilin_);
                    //audio_index++;
                }
                break;
            case "s_shachrit_tisha_beav_aheasa_licolchorki":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_tisha_beav_aheasa_licolchorki, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "shachrit_rosh_hodesh_krobanot":
                if (datesFromTable.rosh_hodesh) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.shachrit_rosh_hodesh_krobanot, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"shachrit_rosh_hodesh_krobanot_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_mizmor_letoda":
                if ((!datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH))&&(!datesFromTable.special_day.equals(SpecialDays.EREV_PESSACH)) && (!datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR))) {
                    fillText(R.raw.a_shachrit_mizmor_letoda, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_mizmor_letoda_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_mizmor_letoda_"+".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_yehi_cvod_4":
                if ((!datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH))&&(!datesFromTable.special_day.equals(SpecialDays.EREV_PESSACH)) && (!datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR))) {
                    fillText(R.raw.a_shachrit_yehi_cvod_4, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_yehi_cvod_4_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_yehi_cvod_4_"+".mp3"));
                    audio_index++;
                }
                break;

            case "a_shachrit_shir_hamalot_mimamakim":
                if (datesFromTable.aseret_yemei_tshova || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_shir_hamalot_mimamakim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_shir_hamalot_mimamakim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_hamalot_mimamakim_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;

            case "s_shacharit_psookey_dezimra_lamnatseach_binginot":
                if (!(datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA))) {
                    fillText(R.raw.s_shacharit_psookey_dezimra_lamnatseach_binginot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shacharit_psookey_dezimra_lamnatseach_binginot_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_psookey_dezimra_lamnatseach_binginot_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_nishmat_ishtabash":
                if ((datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.next_day_special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA))) {
                    fillText(R.raw.s_nishmat_ishtabash, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_nishmat_ishtabash_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_nishmat_ishtabash_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_ishtabach_ragil":
                if (!(datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.next_day_special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA))) {
                    fillText(R.raw.s_ishtabach_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_ishtabach_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_ishtabach_ragil_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shacharit_psookey_dezimra_shabbat":
                if ((datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA))) {
                    fillText(R.raw.s_shacharit_psookey_dezimra_shabbat, byteArrayOutputStream, ll);

                }
                break;
            case "s_shacharit_psookey_dezimra_shabbat1":
                if (datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.s_shacharit_psookey_dezimra_shabbat1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shacharit_psookey_dezimra_shabbat1_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_psookey_dezimra_shabbat1_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shacharit_psookey_dezimra_shabbat2":
                if ((datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA))) {
                    fillText(R.raw.s_shacharit_psookey_dezimra_shabbat2, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shacharit_psookey_dezimra_shabbat2_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_psookey_dezimra_shabbat2_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shacharit_psookey_dezimra_shabbat3":
                if ((datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA))) {
                    fillText(R.raw.s_shacharit_psookey_dezimra_shabbat3, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shacharit_psookey_dezimra_shabbat3_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_psookey_dezimra_shabbat3_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shacharit_psookey_dezimra_shabbat4":
                if ((datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA))) {
                    fillText(R.raw.s_shacharit_psookey_dezimra_shabbat4, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shacharit_psookey_dezimra_shabbat4_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_psookey_dezimra_shabbat4_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shacharit_psookey_dezimra_shabbat5":
                if ((datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA))) {
                    fillText(R.raw.s_shacharit_psookey_dezimra_shabbat5, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shacharit_psookey_dezimra_shabbat5_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_psookey_dezimra_shabbat5_"+".mp3"));
                    audio_index++;
                }
                break;


            case "a_shachrit_ayt_zochreno":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_zochreno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_zochreno_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_kaich_morid_hatal":
                if (!datesFromTable.mashiv_haroach) {
                    fillText(R.raw.s_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_horef_mashiv":
                if (datesFromTable.mashiv_haroach) {
                    fillText(R.raw.s_shachrit_horef_mashiv, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_ayt_mi_camocha":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_ayt_mi_camocha_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_ayt_mi_camocha_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_regular_ata_kadosh":
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_regular_ata_kadosh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_regular_ata_kadosh_"+".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_ata_kadosh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_ata_kadosh_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_kaich_birkat_hashanim":
                if (!datesFromTable.tal_matar) {
                    fillText(R.raw.s_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_kaich_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_kaich_birkat_hashanim_"+".mp3"));
                    audio_index++;                }
                break;
            case "s_shachrit_horef_birkat_hashanim":
                if (datesFromTable.tal_matar) {
                    fillText(R.raw.s_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_horef_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_horef_birkat_hashanim_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_ayt_hashiva":
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.s_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_ayt_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_ayt_hashiva_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_ragil_hashiva":
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.s_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_ragil_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_ragil_hashiva_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_tanit_chibor_aneno_shliachchibor":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)|| datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_tanit_chibor_aneno_shliachchibor, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_rosh_hodesh_yale_veyavo":
                if (datesFromTable.rosh_hodesh) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_rosh_hodesh_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_rosh_hodesh_yale_veyavo_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_hol_hamoed_pesach_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_hol_hamoed_pesach_yale_veyavo_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_hol_hamoed_sukkot_yale_veyavo_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_chanoka_al_hanisim":
                if (datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_chanoka_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_chanoka_al_hanisim_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_purim_al_hanisim":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_purim_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_purim_al_hanisim_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_ochtov":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_ochtov_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_ochtov_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_ayt_besefer_haim":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_ayt_besefer_haim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_ayt_besefer_haim_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ayt":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ayt_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_elokai_nechor_ayt_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ragil":
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_elokai_nechor_ragil_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_hol_hamoed_sukkot_netilat_lolav":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)|| datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {//what with other days
                    // in sukkot and hoshanaraba
                    fillText(R.raw.s_shachrit_hol_hamoed_sukkot_netilat_lolav, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_halel_half_part1":
                if ((datesFromTable.rosh_hodesh|| datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.SHVII_SHEL_PESSACH))
                && !((datesFromTable.special_day.equals(
                        SpecialDays.YOM_HAATZMAUT)|| datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM)||
                        datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER)||
                        datesFromTable.special_day.equals(SpecialDays.SHAVUOT)||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)||
                        datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)||
                        datesFromTable.special_day.equals(SpecialDays.SIMCHAT_TORA)||
                        datesFromTable.special_day.equals(SpecialDays.CHANUKA)))
                ) {
                    fillText(R.raw.a_shachrit_halel_half_part1, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_halel_half_part1_"+".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_halel_shalem_part1":
                if (datesFromTable.special_day.equals(
                        SpecialDays.YOM_HAATZMAUT)|| datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM)||
                        datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER)||
                        datesFromTable.special_day.equals(SpecialDays.SHAVUOT)||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)||
                        datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)||
                        datesFromTable.special_day.equals(SpecialDays.SIMCHAT_TORA)||
                        datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    fillText(R.raw.a_shachrit_halel_shalem_part1, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_halel_shalem_part1_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_halel_half_part2":
                if (datesFromTable.special_day.equals(
                        SpecialDays.YOM_HAATZMAUT)|| datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM)|| datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER)|| datesFromTable.special_day.equals(SpecialDays.SHAVUOT)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)|| datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)|| datesFromTable.special_day.equals(SpecialDays.SIMCHAT_TORA)|| datesFromTable.special_day.equals(SpecialDays.CHANUKA)
                ||(datesFromTable.rosh_hodesh|| datesFromTable.special_day.equals(
                    SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.SHVII_SHEL_PESSACH))){
                    fillText(R.raw.s_shachrit_halel_half_part2, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_halel_half_part2_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_tachanoon_nefilat_apaim":
                if (datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.s_shachrit_tachanoon_nefilat_apaim, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_tachanoon_nefilat_apaim_"+".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_tanit_chibor_avino_malkeno":
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)|| datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_tanit_chibor_avino_malkeno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_tanit_chibor_avino_malkeno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_tanit_chibor_avino_malkeno_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;


            case "a_shachrit_ayt_avino_malkeno":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_avino_malkeno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ayt_avino_malkeno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_avino_malkeno_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_tachanoon_sheni_hamishi":
                if ((datesFromTable.day_of_week.equals("monday")|| datesFromTable.day_of_week.equals(
                        "thursday"))&& datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.s_shachrit_tachanoon_sheni_hamishi, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_tachanoon_sheni_hamishi_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_tachanoon_sheni_hamishi_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_tachanoon_end_everyday":
                if (datesFromTable.no_tachanoon.equals("")) {
                    fillText(R.raw.s_shachrit_tachanoon_end_everyday, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_tachanoon_end_everyday_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_tachanoon_end_everyday_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_bet_avel_tahanoon":
                if(minyanYahidSound.minyan){
                    if (datesFromTable.no_tachanoon.equals("")) {
                        fillText(R.raw.s_bet_avel_tahanoon, byteArrayOutputStream, ll);
                    }
                    else{
                        fillText(R.raw.s_bet_avel_no_tahanoon, byteArrayOutputStream, ll);
                    }
                }
                break;

//            case "a_shachrit_erech_apaim"://should check
//                if (!(datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(SpecialDays.CHANUKA) ||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.NISSAN) && datesFromTable.hebrew_date==14)|| datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.PURIM)|| datesFromTable.special_day.equals(SpecialDays.PURIM_KATAN)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT))) {
//                    fillText(R.raw.a_shachrit_erech_apaim, byteArrayOutputStream, ll);
//                    ////audio_id_list.add(R.raw._);
//                    //audio_index++;
//                }
//                break;
            case "a_shachrit_erech_apaim"://to check
                if (!(datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(SpecialDays.CHANUKA) || datesFromTable.special_day.equals(SpecialDays.TU_BEAV)||
                        datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.PURIM)||
                        datesFromTable.special_day.equals(SpecialDays.PURIM_KATAN)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)
                        || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM)|| datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)||
                        datesFromTable.special_day.equals(SpecialDays.YOM_KIPPUR) || datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR)||
                        datesFromTable.special_day.equals(SpecialDays.EREV_ROSH_HASHANA)|| datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_SUKKOT)||
                        datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.EREV_PESSACH) || datesFromTable.special_day.equals(    SpecialDays.MEGILAT_ESTER)|| datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_SHAVUOT))) {
                    fillText(R.raw.a_shachrit_erech_apaim, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_lamenacheach_yancha"://to check
                if  (!(datesFromTable.rosh_hodesh ||
                        datesFromTable.special_day.equals(SpecialDays.CHANUKA) ||
                        datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) ||
                        ((datesFromTable.hebrew_month_enum.equals(HebrewMonths.ADAR)||datesFromTable.hebrew_month_enum.equals(HebrewMonths.ADAR_A)||
                                datesFromTable.hebrew_month_enum.equals(HebrewMonths.ADAR_B))&&(datesFromTable.hebrew_date==14 || datesFromTable.hebrew_date==15)) ||
                        datesFromTable.special_day.equals(SpecialDays.PURIM) ||
                        datesFromTable.special_day.equals(SpecialDays.PURIM_KATAN) ||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) ||
                        datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)
                        || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM) ||
                        datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT) ||
                        datesFromTable.special_day.equals(SpecialDays.YOM_KIPPUR) ||
                        datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR) ||
                        datesFromTable.special_day.equals(SpecialDays.EREV_ROSH_HASHANA) ||
                        datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_SUKKOT) ||
                        datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_PESSACH) ||
                        datesFromTable.special_day.equals(SpecialDays.EREV_PESSACH)))  {
                    fillText(R.raw.a_shachrit_lamenacheach_yancha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_lamenacheach_yancha_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_lamenacheach_yancha_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_hechi_kadish_no_ayt":
                if(!minyanYahidSound.minyan) break;
                if (!(datesFromTable.aseret_yemei_tshova)) {
                    fillText(R.raw.s_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_ayt_hechi_kadish":
                if(!minyanYahidSound.minyan) break;
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.s_shachrit_ayt_hechi_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_yatom_kadish_ragil":
                if(!minyanYahidSound.minyan) break;
                if (!(datesFromTable.aseret_yemei_tshova)) {
                    fillText(R.raw.s_shachrit_yatom_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_ayt_yatom_kadish":
                if(!minyanYahidSound.minyan) break;
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.s_shachrit_ayt_yatom_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_titkabal_kadish_ragil_achrei_amida":
                if(!minyanYahidSound.minyan) break;
                if (datesFromTable.rosh_hodesh|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    fillText(R.raw.s_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_hechi_kadish_ragil_achrei_amida":
                if(!minyanYahidSound.minyan) break;
                if (!(datesFromTable.rosh_hodesh|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)|| datesFromTable.aseret_yemei_tshova)) {
                    fillText(R.raw.s_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_ayt_titkabal_kadish":
                if(!minyanYahidSound.minyan) break;
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.s_shachrit_ayt_titkabal_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_titkabal_kadish_ragil":
                if(!minyanYahidSound.minyan) break;
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.s_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_ayt_derabanan_kadish":
                if(!minyanYahidSound.minyan) break;
                if (datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.s_shachrit_ayt_derabanan_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_derabanan_kadish_ragil":
                if(!minyanYahidSound.minyan) break;
                if (!datesFromTable.aseret_yemei_tshova) {
                    fillText(R.raw.s_shachrit_derabanan_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_no_mosaf_kadish_titkabal":
                if(!minyanYahidSound.minyan) break;
                if (!(datesFromTable.rosh_hodesh|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)||datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA))) {
                    if (!datesFromTable.aseret_yemei_tshova)
                    {
                        fillText(R.raw.s_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                    }
                    else {
                        fillText(R.raw.s_shachrit_ayt_titkabal_kadish, byteArrayOutputStream, ll);
                    }

                }
                break;
            case "s_shachrit_kria_batora":
                if (datesFromTable.day_of_week.equals("monday")|| datesFromTable.day_of_week.equals(
                        "thursday")|| datesFromTable.rosh_hodesh|| datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)|| datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) ||
                        datesFromTable.special_day.equals(SpecialDays.PURIM) || datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) ||
                        datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)||
                        datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ) ||datesFromTable.special_day.equals(SpecialDays.CHANUKA)) {
                    fillText(R.raw.s_shachrit_kria_batora, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_wich_maftir":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)){
                    fillText(R.raw.shachrit_pessach_kria_batora_maftir, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_which_kria_batora":
                if (datesFromTable.hebrew_date == 30 || datesFromTable.hebrew_date == 1) {
                    fillText(R.raw.kria_batora_rosh_hodesh, byteArrayOutputStream, ll);
                    break;
                }
                switch (datesFromTable.special_day) {
                    case CHANUKA:
                        if (datesFromTable.kriat_hatora.equals("ner1")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_1, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.kriat_hatora.equals("ner2")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_2, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.kriat_hatora.equals("ner3")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_3, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.kriat_hatora.equals("ner4")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_4, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.kriat_hatora.equals("ner5")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_5, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.kriat_hatora.equals("ner6")) {
                            fillText(R.raw.kria_batora_rosh_hodesh, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                            fillText(R.raw.shachrit_kria_batora_chanoka_6, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.kriat_hatora.equals("ner7")) {
                            if (datesFromTable.hebrew_date == 1) {
                                fillText(R.raw.kria_batora_rosh_hodesh, byteArrayOutputStream, ll);
                                //a udio_id_list.add(R.raw._);
                                //audio_index++;
                            }
                            fillText(R.raw.shachrit_kria_batora_chanoka_7, byteArrayOutputStream,
                                    ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.kriat_hatora.equals("ner8")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_8, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        break;
                    case PURIM:
                        fillText(R.raw.shachrit_kria_batora_purim, byteArrayOutputStream, ll);
                        //a udio_id_list.add(R.raw._);
                        //audio_index++;
                        break;
                    case HOL_HAMOED_PESSACH:
                        if (datesFromTable.hebrew_date == 16) {
                            fillText(R.raw.shachrit_pessach_kria_batora_shor_o_keves, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.hebrew_date == 17) {
                            fillText(R.raw.shachrit_pessach_kria_batora_kadesh_li, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.hebrew_date == 18) {
                            if (datesFromTable.day_of_week.equals("sunday")) {
                                fillText(R.raw.shachrit_pessach_kria_batora_kadesh_li, byteArrayOutputStream, ll);
                                ////audio_id_list.add(R.raw._);
                                //audio_index++;
                            } else {
                                fillText(R.raw.shachrit_pessach_kria_batora_im_kesef, byteArrayOutputStream, ll);
                                ////audio_id_list.add(R.raw._);
                                //audio_index++;
                            }
                        }
                        if (datesFromTable.hebrew_date == 19) {
                            if (datesFromTable.day_of_week.equals("monday")) {
                                fillText(R.raw.shachrit_pessach_kria_batora_im_kesef, byteArrayOutputStream, ll);
                                ////audio_id_list.add(R.raw._);
                                //audio_index++;
                            } else {
                                fillText(R.raw.shachrit_pessach_kria_batora_psol_leha, byteArrayOutputStream, ll);
                                ////audio_id_list.add(R.raw._);
                                //audio_index++;
                            }
                        }
                        if (datesFromTable.hebrew_date == 20) {
                            fillText(R.raw.shachrit_pessach_kria_batora_vayedaber_hashem, byteArrayOutputStream, ll);
                            ////audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        break;
                    case HOL_HAMOED_SUCCOT:
                        if (datesFromTable.hebrew_date == 16) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_2, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.hebrew_date == 17) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_3,
                                    byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.hebrew_date == 18) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_4,
                                    byteArrayOutputStream, ll);
                            ////audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.hebrew_date == 19) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_5,
                                    byteArrayOutputStream, ll);
                            ////audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.hebrew_date == 20) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_6,
                                    byteArrayOutputStream, ll);
                            ////audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (datesFromTable.hebrew_date == 21) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_7,
                                    byteArrayOutputStream, ll);
                            ////audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        break;
                }
                if (datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)|| datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    fillText(R.raw.tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                else if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)){
                    fillText(R.raw.shachrit_tisha_beav_kria_batora_everyone, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                else if (datesFromTable.day_of_week.equals("monday")||datesFromTable.day_of_week.equals("thursday")){
                    switch (datesFromTable.kriat_hatora){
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
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)){
                    fillText(R.raw.a_before_haftara, byteArrayOutputStream, ll);
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.shachrit_tisha_beav_haftara_everyone, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                    fillText(R.raw.a_after_haftara, byteArrayOutputStream, ll);
                }
                if (datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)){
                    fillText(R.raw.shachrit_yom_hazmaut_haftara_everyone, byteArrayOutputStream, ll);
                    fillText(R.raw.shachrit_yom_hazmaut_after_hatara_tosafot, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_hachzarat_sefer_tora":
                if (datesFromTable.day_of_week.equals("monday")|| datesFromTable.day_of_week.equals(
                        "thursday")|| datesFromTable.rosh_hodesh|| datesFromTable.special_day.equals(
                        SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)|| datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.PURIM) ||datesFromTable.special_day.equals(SpecialDays.TAANIT_ESTHER) || datesFromTable.special_day.equals(SpecialDays.TZOM_GEDALYA) || datesFromTable.special_day.equals(SpecialDays.ASARA_BETEVET)|| datesFromTable.special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {
                    fillText(R.raw.s_shachrit_hachzarat_sefer_tora, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "megilat_ester":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM)||datesFromTable.special_day.equals(
                        SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.megilat_ester, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "brachot_before_megilat_esther":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM)||datesFromTable.special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.brachot_before_megilat_esther, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"blank_"+".mp3"));
                    audio_index++;
                }
                break;
            case "brachot_after_megilat_esther":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM)||datesFromTable.special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.brachot_after_megilat_esther, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"blank_"+".mp3"));
                    audio_index++;
                }
                break;
            case "megilat_ester_just_megila":
                if (datesFromTable.special_day.equals(SpecialDays.PURIM)||datesFromTable.special_day.equals(SpecialDays.MEGILAT_ESTER)) {
                    fillText(R.raw.megilat_ester_just_megila, byteArrayOutputStream, ll);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"blank_"+".mp3"));
                    audio_index++;
                }
                break;
            case "a_s_mizmorim_achrei_megila":
                fillText(R.raw.a_s_mizmorim_achrei_megila, byteArrayOutputStream, ll);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"blank_"+".mp3"));
                audio_index++;
                break;
            case "s_shachrit_rosh_hodesh_mosaf":
                if (datesFromTable.rosh_hodesh) {
                    fillText(R.raw.s_shachrit_rosh_hodesh_mosaf, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;


            case "s_shachrit_rosh_hodesh_mosaf_yahid":
                if (datesFromTable.rosh_hodesh) {
                    fillText(R.raw.s_shachrit_rosh_hodesh_mosaf_yahid, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "take_of_tfilin":
                if (datesFromTable.rosh_hodesh) {
                    fillText(R.raw.take_of_tfilin, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_rosh_hodesh_mosaf_yahid_part1":
                if (datesFromTable.rosh_hodesh) {
                    fillText(R.raw.s_shachrit_rosh_hodesh_mosaf_yahid_part1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_rosh_hodesh_mosaf_yahid_part1_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_rosh_hodesh_mosaf_yahid_part1_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_hol_hamoed_pessach_mosaf":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)){
                    fillText(R.raw.s_shachrit_hol_hamoed_pessach_mosaf, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_hh_pessach_mosaf_yahid":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)){
                    fillText(R.raw.s_shachrit_hh_pessach_mosaf_yahid, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_hh_pessach_mosaf_hazara":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)){
                    fillText(R.raw.s_shachrit_hh_pessach_mosaf_hazara, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_hol_hamoed_sukkot_mosaf":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.s_shachrit_hol_hamoed_sukkot_mosaf, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_hh_succot_mosaf_yahid":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.s_shachrit_hh_succot_mosaf_yahid, byteArrayOutputStream, ll);
                }
                break;
            case "s_hh_succot_moosaf_amida_part":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.s_hh_succot_moosaf_amida_part, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_hh_succot_moosaf_amida_part_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_hh_succot_moosaf_amida_part_"+".mp3"));
                    audio_index++;
                }
                break;

            case "s_hh_pesach_moosaf_amida_part":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)){
                    fillText(R.raw.s_hh_pesach_moosaf_amida_part, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_hh_pesach_moosaf_amida_part_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_hh_pesach_moosaf_amida_part_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_retse":
                    fillText(R.raw.s_retse, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.s_retse_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_retse_"+".mp3"));
                audio_index++;
                break;
            case "s_shachrit_no_shabat_yomtov_hol_hamoed_mosaf_ata_bahartano":
                if (!datesFromTable.special_day.equals(SpecialDays.SHABBAT)) {
                    fillText(R.raw.s_shachrit_no_shabat_yomtov_hol_hamoed_mosaf_ata_bahartano, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_no_shabat_yomtov_hol_hamoed_mosaf_ata_bahartano_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_no_shabat_yomtov_hol_hamoed_mosaf_ata_bahartano_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_shabat_yomtov_hol_hamoed_mosaf_ata_bahartano":
                if (datesFromTable.special_day.equals(SpecialDays.SHABBAT)) {
                    fillText(R.raw.s_shachrit_shabat_yomtov_hol_hamoed_mosaf_ata_bahartano, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_no_shabat_yomtov_hol_hamoed_mosaf_elokeino_velokei":
                if (!datesFromTable.special_day.equals(SpecialDays.SHABBAT)) {
                    fillText(R.raw.s_shachrit_no_shabat_yomtov_hol_hamoed_mosaf_elokeino_velokei, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_no_shabat_yomtov_hol_hamoed_mosaf_elokeino_velokei_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_no_shabat_yomtov_hol_hamoed_mosaf_elokeino_velokei_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_shabat_yomtov_hol_hamoed_mosaf_elokeino_velokei":
                if (datesFromTable.special_day.equals(SpecialDays.SHABBAT)) {
                    fillText(R.raw.s_shachrit_shabat_yomtov_hol_hamoed_mosaf_elokeino_velokei, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_mosaf_korbanot_hol_hamoed_1":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) &&  datesFromTable.hebrew_date==16) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_1, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_1_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_mosaf_korbanot_hol_hamoed_1_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_mosaf_korbanot_hol_hamoed_2":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) &&  datesFromTable.hebrew_date==17) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_2, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_2_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_mosaf_korbanot_hol_hamoed_2_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_mosaf_korbanot_hol_hamoed_3":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) &&  datesFromTable.hebrew_date==18) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_3, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_3_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_mosaf_korbanot_hol_hamoed_3_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_mosaf_korbanot_hol_hamoed_4":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) &&  datesFromTable.hebrew_date==19) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_4, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_4_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_mosaf_korbanot_hol_hamoed_4_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_mosaf_korbanot_hol_hamoed_5":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) &&  datesFromTable.hebrew_date==20) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_5, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_5_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_mosaf_korbanot_hol_hamoed_5_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba":
                if (datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_yomtov_hoshanaraba_kdosha_mosaf":
                if (datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    fillText(R.raw.s_shachrit_yomtov_hoshanaraba_kdosha_mosaf, byteArrayOutputStream, ll);
                }
                break;
            case "s_shachrit_hol_hamoed_kdosha_mosaf":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) || datesFromTable.rosh_hodesh) {
                    fillText(R.raw.s_shachrit_hol_hamoed_kdosha_mosaf, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_sukkot_hoshanot":
                if (datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_sukkot_hoshanot_leman_amitecha":
                if ((datesFromTable.special_day.equals(SpecialDays.SUKKOT_CHAG_RISHON) && (datesFromTable.day_of_week.equals("monday")|| datesFromTable.day_of_week.equals("tuesday")|| datesFromTable.day_of_week.equals("thursday")))||(datesFromTable.hebrew_date==16&& datesFromTable.day_of_week.equals("sunday"))) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_leman_amitecha, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_om_nechora":
                if ((datesFromTable.special_day.equals(SpecialDays.SUKKOT_CHAG_RISHON) && datesFromTable.day_of_week.equals("saturday"))
                        ||(datesFromTable.hebrew_date==17&& datesFromTable.day_of_week.equals(
                        "saturday"))||(datesFromTable.hebrew_date==19&& datesFromTable.day_of_week.equals("saturday"))||(datesFromTable.hebrew_date==20&& datesFromTable.day_of_week.equals("saturday"))) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_om_nechora, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_even_shtia":
                if ((datesFromTable.hebrew_date==16&&(datesFromTable.day_of_week.equals("tuesday")|| datesFromTable.day_of_week.equals("wednesday")|| datesFromTable.day_of_week.equals("friday")))||(datesFromTable.hebrew_date==18&& datesFromTable.day_of_week.equals("tuesday"))){
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_even_shtia, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_eeroch_shavi":
                if ((datesFromTable.hebrew_date==17&&(datesFromTable.day_of_week.equals("monday")|| datesFromTable.day_of_week.equals("wednesday")||
                        datesFromTable.day_of_week.equals("thursday")))||
                        (datesFromTable.hebrew_date==18&& datesFromTable.day_of_week.equals("sunday"))) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_eeroch_shavi, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_om_ani_homa":
                if ((datesFromTable.hebrew_date==18&& datesFromTable.day_of_week.equals("thursday"))){
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_om_ani_homa, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_el_lamosheot":
                if ((datesFromTable.hebrew_date==18&& datesFromTable.day_of_week.equals("friday"))||(datesFromTable.hebrew_date==19&&(datesFromTable.day_of_week.equals("monday")|| datesFromTable.day_of_week.equals("wednesday")|| datesFromTable.day_of_week.equals("friday")))) {
                    fillText(R.raw.a_shachrit_sukkot_hoshanot_el_lamosheot, byteArrayOutputStream, ll);
                    ////audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_sukkot_hoshanot_adon_hamoshia":
                if (datesFromTable.hebrew_date==20&&(datesFromTable.day_of_week.equals("sunday")|| datesFromTable.day_of_week.equals("tuesday")|| datesFromTable.day_of_week.equals("thursday"))) {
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

            case "s_shachrit_after_shir_shel_yom1":
                if (!(datesFromTable.rosh_hodesh|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT))) {
                    break;
                }
                fillText(R.raw.s_shachrit_after_shir_shel_yom, byteArrayOutputStream, ll);
                break;
            case "s_shachrit_after_shir_shel_yom2":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)||datesFromTable.rosh_hodesh|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)||datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    break;
                }
                fillText(R.raw.s_shachrit_after_shir_shel_yom, byteArrayOutputStream, ll);
                break;

            case "s_shachrit_shir_shel_yom_mosaf":
                if (!(datesFromTable.rosh_hodesh|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT))) {
                        break;
                }
                    switch (datesFromTable.day_of_week) {
                        case "sunday":
                            fillText(R.raw.a_shachrit_shir_shelyom_sunday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_sunday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_sunday_"+".mp3"));
                            audio_index++;

                            break;
                        case "monday":
                            fillText(R.raw.a_shachrit_shir_shelyom_monday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_monday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_monday_"+".mp3"));
                            audio_index++;
                            break;
                        case "tuesday":
                            fillText(R.raw.a_shachrit_shir_shelyom_tuesday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_tuesday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_tuesday_"+".mp3"));
                            audio_index++;
                            break;
                        case "wednesday":
                            fillText(R.raw.a_shachrit_shir_shelyom_wednesday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_wednesday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_wednesday_"+".mp3"));
                            audio_index++;
                            break;
                        case "thursday":
                            fillText(R.raw.a_shachrit_shir_shelyom_thursday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_thursday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_thursday_"+".mp3"));
                            audio_index++;
                            break;
                        case "friday":
                            fillText(R.raw.a_shachrit_shir_shelyom_friday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_friday_);
                            audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_friday_"+".mp3"));
                            audio_index++;
                            break;
                    }
                if (datesFromTable.rosh_hodesh) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_rosh_hodesh_barchi_nafshi_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;

            case "s_shachrit_shir_shel_yom_no_mosaf":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)||datesFromTable.rosh_hodesh|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)||datesFromTable.special_day.equals(SpecialDays.HOSHANA_RABA)) {
                    break;
                }
                switch (datesFromTable.day_of_week) {
                    case "sunday":
                        fillText(R.raw.a_shachrit_shir_shelyom_sunday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_sunday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_sunday_"+".mp3"));
                        audio_index++;
                        break;
                    case "monday":
                        fillText(R.raw.a_shachrit_shir_shelyom_monday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_monday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_monday_"+".mp3"));
                        audio_index++;
                        break;
                    case "tuesday":
                        fillText(R.raw.a_shachrit_shir_shelyom_tuesday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_tuesday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_tuesday_"+".mp3"));
                        audio_index++;
                        break;
                    case "wednesday":
                        fillText(R.raw.a_shachrit_shir_shelyom_wednesday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_wednesday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_wednesday_"+".mp3"));
                        audio_index++;
                        break;
                    case "thursday":
                        fillText(R.raw.a_shachrit_shir_shelyom_thursday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_thursday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_thursday_"+".mp3"));
                        audio_index++;
                        break;
                    case "friday":
                        fillText(R.raw.a_shachrit_shir_shelyom_friday, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_shir_shelyom_friday_);
                        audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_shir_shelyom_friday_"+".mp3"));
                        audio_index++;
                        break;
                }

                break;
            case "s_shachrit_ledavid_ori":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) || (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) &&  datesFromTable.hebrew_date<=21)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ledavid_ori, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw.a_shachrit_ledavid_ori_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ledavid_ori_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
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
            case "s_shachrit_end_mizmorim"://to check
                if (datesFromTable.no_tachanoon.equals("")) {
                    if (!(datesFromTable.rosh_hodesh || datesFromTable.special_day.equals(SpecialDays.CHANUKA) || datesFromTable.special_day.equals(SpecialDays.TU_BEAV)||
                            datesFromTable.special_day.equals(SpecialDays.TISHA_BAV) || datesFromTable.special_day.equals(SpecialDays.PURIM)||
                            datesFromTable.special_day.equals(SpecialDays.PURIM_KATAN)|| datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)||
                            datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)
                            || datesFromTable.special_day.equals(SpecialDays.YOM_YERUSHALAYIM)|| datesFromTable.special_day.equals(SpecialDays.YOM_HAATZMAUT)||
                            datesFromTable.special_day.equals(SpecialDays.SUKKOT_CHAG_RISHON) || datesFromTable.special_day.equals(SpecialDays.EREV_YOM_KIPPUR)||
                            datesFromTable.special_day.equals(SpecialDays.EREV_ROSH_HASHANA)|| datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_SUKKOT)||
                            datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_PESSACH)|| datesFromTable.special_day.equals(SpecialDays.EREV_PESSACH) || datesFromTable.special_day.equals(    SpecialDays.MEGILAT_ESTER)|| datesFromTable.special_day.equals(SpecialDays.ISROO_CHAG_SHAVUOT))) {
                        fillText(R.raw.s_shachrit_only_2_mizmorim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.s_shachrit_only_2_mizmorim_);
                        audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_only_2_mizmorim_"+".mp3"));
                        audio_index++;
                    }
                    else {
                        fillText(R.raw.s_shachrit_all_3_mizmorim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.s_shachrit_all_3_mizmorim_);
                        audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_all_3_mizmorim_"+".mp3"));
                        audio_index++;
                    }
                }
                break;
            default:
                if(func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, SfardShachrit.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if ((begining_audio_index != audio_index)) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, SfardShachrit.this);
            byteArrayOutputStream.reset();
        }
    }
}