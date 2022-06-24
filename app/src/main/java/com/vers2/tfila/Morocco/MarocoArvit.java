package com.vers2.tfila.Morocco;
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


public class MarocoArvit extends TfilaText {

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
            this.fillText(R.raw.m_arvit_cut, byteArrayOutputStream, ll);

        } else {
            this.fillText(R.raw.m_arvit_yahid, byteArrayOutputStream, ll);
            if (minyanYahidSound.sound) {
                initNextPrevCallbacks();
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "blank_" + ".mp3");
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
            case "התחלת התפילה":
                TextCreating(byteArrayOutputStream.toString(), func, ll, MarocoArvit.this);
                byteArrayOutputStream.reset();
                break;
            case "חצי קדיש":
            case "קדיש תתקבל":
            case "סיום התפילה":
            case "קדיש":
            case "תיבת טקסט חדשה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, MarocoArvit.this);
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
            case "a_shachrit_rosh_hodesh_barchi_nafshi":
                if (datesFromTable.hebrew_date==29||datesFromTable.hebrew_date==30) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_arvit_brachi_nafshi_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_arvit_no_yom_meuhad_ori_vishi":
                if (!((datesFromTable.hebrew_date==29||datesFromTable.hebrew_date==30)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) ||
                                (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) &&  datesFromTable.hebrew_date<=21))
                        ||(datesFromTable.next_day_special_day.equals(SpecialDays.PURIM))||
                        (datesFromTable.next_day_special_day.equals(SpecialDays.TAANIT_ESTHER))||
                        (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT))||
                        (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_YERUSHALAYIM))||
                        (datesFromTable.next_day_special_day.equals(SpecialDays.HOL_HAMOED_PESSACH))
                        ||(datesFromTable.next_day_special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT))
                        ||(datesFromTable.next_day_special_day.equals(SpecialDays.CHANUKA)))) {
                    fillText(R.raw.m_arvit_no_rosh_hodesh_ori_vishi, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_arvit_no_rosh_hodesh_ori_vishi_"+".mp3");
                    audio_index++;
                }
                break;
            case "m_arvit_mochash_mizmorim":
                if (datesFromTable.day_of_week.equals("saturday")) {
                    fillText(R.raw.m_arvit_mochash_mizmorim, byteArrayOutputStream, ll);
                    // todo: probably said before shabbat goes out so don't need recording. (need to check that that's the case)
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"blank_"+".mp3");
                    audio_index++;
                }
                break;
            case "e_arvit_mizmorim_2":
                fillText(R.raw.e_arvit_mizmorim_2, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "e_arvit_mizmorim_2_" + ".mp3");
                audio_index++;
                break;
            case "m_arvit_elul_ayt_hoshanaraba_ledavid_maskil":
                if (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) ||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.TISHREY) &&  datesFromTable.hebrew_date<=21)) {
                    fillText(R.raw.m_arvit_elul_ayt_hoshanaraba_ledavid_maskil, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_arvit_elul_ayt_hoshanaraba_ledavid_maskil_"+".mp3");
                    audio_index++;
                }
                break;
            case "m_arvit_mizmorim_no_mochash":
                if (!datesFromTable.day_of_week.equals("saturday")) {
                    fillText(R.raw.m_arvit_mizmorim_no_mochash, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_arvit_mizmorim_no_mochash_"+".mp3");
                    audio_index++;
                }
                break;
            case "m_arvit_purim_ayelet":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)
                ||datesFromTable.next_day_special_day.equals(SpecialDays.TAANIT_ESTHER)
                ){
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_mincha_mizmor_ayelet_tzum_ester, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_mincha_mizmor_ayelet_tzum_ester_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_arvit_pessach_hodo":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)){
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_hol_hamoed_pessach_mizmor_hodo, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_shachrit_hol_hamoed_pessach_mizmor_hodo_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_arvit_sukkot_korach_maskil":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)){
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_arvit_sukkot_korach_maskil, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_shachrit_hol_hamoed_sukkot_mizmor_korach_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_arvit_chanuka_mizmor_hanukat":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.CHANUKA)) {
                    startRed(byteArrayOutputStream);
                    cases_switch("m_shachrit_chanokat_habait_chanukka", byteArrayOutputStream, ll);
                    cases_switch("e_aromimcha", byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_chanokat_habait_chanukka":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.CHANUKA)) {
                    fillText(R.raw.m_shachrit_chanokat_habait_chanukka, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "m_shachrit_chanokat_habait_chanukka_" + ".mp3");
                    audio_index++;
                }
                break;
            case "e_aromimcha":
                fillText(R.raw.e_aromimcha, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "e_aromimcha_" + ".mp3");
                audio_index++;
                break;
            case "e_shachrit_hechi_kadish":
                fillText(R.raw.e_shachrit_hechi_kadish, byteArrayOutputStream, ll);
                break;
            case "m_kadish_al_israel":
                if(datesFromTable.aseret_yemei_tshova){
                    fillText(R.raw.m_kadish_al_israel_ayt, byteArrayOutputStream, ll);
                }else{
                    fillText(R.raw.m_kadish_al_israel, byteArrayOutputStream, ll);
                }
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
            case "a_shachrit_regular_ata_kadosh":
                if (!((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||
                        (datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_regular_ata_kadosh_"+".mp3");
                    audio_index++;
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_shachrit_ayt_ata_kadosh_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_arvit_atachonantano_mochei_shabat_yomtov":
                if (datesFromTable.day_of_week.equals("saturday")||
                        datesFromTable.special_day.equals(SpecialDays.SUKKOT_CHAG_RISHON)||
                        datesFromTable.special_day.equals(SpecialDays.SIMCHAT_TORA)||
                        datesFromTable.special_day.equals(SpecialDays.SHAVUOT)||
                        datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER)||
                        datesFromTable.special_day.equals(SpecialDays.SHVII_SHEL_PESSACH)||
                        datesFromTable.special_day.equals(SpecialDays.YOM_KIPPUR)||
                        datesFromTable.special_day.equals(SpecialDays.ROSH_HASHANA)||
                        datesFromTable.yom_tov

                )  {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_arvit_atachonantano_mochei_shabat_yomtov, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_arvit_atachonantano_mochei_shabat_yomtov_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_kaich_birkat_hashanim":
                if (!datesFromTable.arvit_tal_matar) {
                    fillText(R.raw.e_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_shachrit_kaich_birkat_hashanim_"+".mp3");
                    audio_index++;
                }
                break;
            case "e_shachrit_horef_birkat_hashanim":
                if (datesFromTable.arvit_tal_matar) {
                    fillText(R.raw.e_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_shachrit_horef_birkat_hashanim_"+".mp3");
                    audio_index++;
                }
                break;
            case "e_shachrit_ayt_hashiva":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_shachrit_ayt_hashiva_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_ragil_hashiva":
                if ((!(datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.e_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_shachrit_ragil_hashiva_"+".mp3");
                    audio_index++;
                }
                break;
            case "m_shachrit_rosh_hodesh_yale_veyavo":
                if (datesFromTable.hebrew_date==29||datesFromTable.hebrew_date==30) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_shachrit_rosh_hodesh_yale_veyavo_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH) ||
                        datesFromTable.special_day.equals(SpecialDays.LEIL_HASEDER)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_hol_hamoed_pesach_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_shachrit_hol_hamoed_pesach_yale_veyavo_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT) || datesFromTable.special_day.equals(SpecialDays.SUKKOT_CHAG_RISHON)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_shachrit_hol_hamoed_sukkot_yale_veyavo_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_chanoka_al_hanisim":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.CHANUKA)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_shachrit_chanoka_al_hanisim_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_purim_al_hanisim":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.PURIM)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_shachrit_purim_al_hanisim_"+".mp3");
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
            case "m_shachrit_ayt_besefer_haim":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_shachrit_ayt_besefer_haim_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_elokai_nechor_ayt":
                if ((datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_shachrit_elokai_nechor_ayt_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_elokai_nechor_ragil":
                if ((!(datesFromTable.aseret_yemei_tshova&&datesFromTable.hebrew_date!=10)||(datesFromTable.hebrew_month_enum.equals(HebrewMonths.ELUL) && datesFromTable.hebrew_date == 29))) {
                    fillText(R.raw.e_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_shachrit_elokai_nechor_ragil_"+".mp3");
                    audio_index++;
                }
                break;
            case "e_arvit_mochash_tosafot":
                if (datesFromTable.day_of_week.equals("saturday")){
                    if(OpeningMenu.CheckVayehiNoam(datesFromTable)){
                        fillText(R.raw.e_arvit_mochash_tosafot, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_arvit_mochash_tosafot_"+".mp3");
                        audio_index++;
                    }
                    else{
                        fillText(R.raw.e_arvit_mochash_tosafot_from_veata_kadosh_, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_arvit_mochash_tosafot_from_veata_kadosh_"+".mp3");
                        audio_index++;
                    }
                }
                break;
            case "m_shachrit_titkabal_kadish":
                if(datesFromTable.aseret_yemei_tshova){
                    fillText(R.raw.m_shachrit_titkabal_kadish_ayt, byteArrayOutputStream, ll);
                }else{
                    fillText(R.raw.m_shachrit_titkabal_kadish, byteArrayOutputStream, ll);
                }
                break;
            case "e_shachrit_kadish_yehe_shlama":
                if(datesFromTable.aseret_yemei_tshova){
                    fillText(R.raw.e_shachrit_kadish_yehe_shlama_ayt, byteArrayOutputStream, ll);
                }else{
                    fillText(R.raw.e_shachrit_kadish_yehe_shlama, byteArrayOutputStream, ll);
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
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.next_day_special_day.equals(SpecialDays.YOM_YERUSHALAYIM)) {
                    fillText(R.raw.arvit_ani_mamin_leil_yom_hazmaut, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"arvit_ani_mamin_leil_yom_hazmaut_"+".mp3");
                    audio_index++;

                }
                break;

            case "arvit_mizmorim_leil_yom_hazmaut":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.next_day_special_day.equals(SpecialDays.YOM_YERUSHALAYIM)) {
                    fillText(R.raw.arvit_mizmorim_leil_yom_hazmaut, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"arvit_mizmorim_leil_yom_hazmaut"+".mp3");
                    audio_index++;
                }
                break;

            case "arvit_ptichat_aron_leil_yom_hazmaut":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)||datesFromTable.next_day_special_day.equals(SpecialDays.YOM_YERUSHALAYIM)) {
                    fillText(R.raw.arvit_ptichat_aron_leil_yom_hazmaut, byteArrayOutputStream, ll);

                }
                break;
            case "e_arvit_leshem":
                fillText(R.raw.e_arvit_leshem, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_arvit_leshem_"+".mp3");
                audio_index++;
                break;
            case "e_arvit_purim_titkabal_kadish_no_titkabal":
                fillText(R.raw.e_shachrit_hechi_kadish, byteArrayOutputStream, ll);
                break;
            case "arvit_veata_kadosh_purim_achrei_kriat_megila":
                fillText(R.raw.e_arvit_mochash_tosafot_from_veata_kadosh_, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_arvit_mochash_tosafot_from_veata_kadosh_"+".mp3");
                audio_index++;
                break;
            case "e_mizmorim_achrei_megila":
                fillText(R.raw.e_mizmorim_achrei_megila, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"blank_"+".mp3");
                audio_index++;
                break;
            case "e_sfirat_haomer":
                if (datesFromTable.sfirat_haomer>0)
                {
                    fillText(R.raw.e_sfirat_haomer, byteArrayOutputStream, ll);
                    //todo: add
                }
                break;
            case "e_omer_1":
                if (datesFromTable.sfirat_haomer>0)
                {
                    fillText(R.raw.e_omer_1, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "e_omer_1_" + ".mp3");
                    audio_index++;
                }
                break;
            case "e_omer_2":
                if (datesFromTable.sfirat_haomer>0)
                {
                    fillText(R.raw.e_omer_2, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "e_omer_2_" + ".mp3");
                    audio_index++;
                }
                break;
            case "wich_sfirat_haomer":
                switch (datesFromTable.sfirat_haomer){
                    case 1:
                        fillText(R.raw.ea1, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea1_"+".mp3");
                        break;
                    case 2:
                        fillText(R.raw.ea2, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea2_"+".mp3");
                        break;
                    case 3:
                        fillText(R.raw.ea3, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea3_"+".mp3");
                        break;
                    case 4:
                        fillText(R.raw.ea4, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea4_"+".mp3");
                        break;
                    case 5:
                        fillText(R.raw.ea5, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea5_"+".mp3");
                        break;
                    case 6:
                        fillText(R.raw.ea6, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea6_"+".mp3");
                        break;
                    case 7:
                        fillText(R.raw.ea7, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea7_"+".mp3");
                        break;
                    case 8:
                        fillText(R.raw.ea8, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea8_"+".mp3");
                        break;
                    case 9:
                        fillText(R.raw.ea9, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea9_"+".mp3");
                        break;
                    case 10:
                        fillText(R.raw.ea10, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea10_"+".mp3");
                        break;
                    case 11:
                        fillText(R.raw.ea11, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea11_"+".mp3");
                        break;
                    case 12:
                        fillText(R.raw.ea12, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea12_"+".mp3");
                        break;
                    case 13:
                        fillText(R.raw.ea13, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea13_"+".mp3");
                        break;
                    case 14:
                        fillText(R.raw.ea14, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea14_"+".mp3");
                        break;
                    case 15:
                        fillText(R.raw.ea15, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea15_"+".mp3");
                        break;
                    case 16:
                        fillText(R.raw.ea16, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea16_"+".mp3");
                        break;
                    case 17:
                        fillText(R.raw.ea17, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea17_"+".mp3");
                        break;
                    case 18:
                        fillText(R.raw.ea18, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea18_"+".mp3");
                        break;
                    case 19:
                        fillText(R.raw.ea19, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea19_"+".mp3");
                        break;
                    case 20:
                        fillText(R.raw.ea20, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea20_"+".mp3");
                        break;
                    case 21:
                        fillText(R.raw.ea21, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea21_"+".mp3");
                        break;
                    case 22:
                        fillText(R.raw.ea22, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea22_"+".mp3");
                        break;
                    case 23:
                        fillText(R.raw.ea23, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea23_"+".mp3");
                        break;
                    case 24:
                        fillText(R.raw.ea24, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea24_"+".mp3");
                        break;
                    case 25:
                        fillText(R.raw.ea25, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea25_"+".mp3");
                        break;
                    case 26:
                        fillText(R.raw.ea26, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea26_"+".mp3");
                        break;
                    case 27:
                        fillText(R.raw.ea27, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea27_"+".mp3");
                        break;
                    case 28:
                        fillText(R.raw.ea28, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea28_"+".mp3");
                        break;
                    case 29:
                        fillText(R.raw.ea29, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea29_"+".mp3");
                        break;
                    case 30:
                        fillText(R.raw.ea30, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea30_"+".mp3");
                        break;
                    case 31:
                        fillText(R.raw.ea31, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea31_"+".mp3");
                        break;
                    case 32:
                        fillText(R.raw.ea32, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea32_"+".mp3");
                        break;
                    case 33:
                        fillText(R.raw.ea33, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea33_"+".mp3");
                        break;
                    case 34:
                        fillText(R.raw.ea34, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea34_"+".mp3");
                        break;
                    case 35:
                        fillText(R.raw.ea35, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea35_"+".mp3");
                        break;
                    case 36:
                        fillText(R.raw.ea36, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea36_"+".mp3");
                        break;
                    case 37:
                        fillText(R.raw.ea37, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea37_"+".mp3");
                        break;
                    case 38:
                        fillText(R.raw.ea38, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea38_"+".mp3");
                        break;
                    case 39:
                        fillText(R.raw.ea39, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea39_"+".mp3");
                        break;
                    case 40:
                        fillText(R.raw.ea40, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea40_"+".mp3");
                        break;
                    case 41:
                        fillText(R.raw.ea41, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea41_"+".mp3");
                        break;
                    case 42:
                        fillText(R.raw.ea42, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea42_"+".mp3");
                        break;
                    case 43:
                        fillText(R.raw.ea43, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea43_"+".mp3");
                        break;
                    case 44:
                        fillText(R.raw.ea44, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea44_"+".mp3");
                        break;
                    case 45:
                        fillText(R.raw.ea45, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea45_"+".mp3");
                        break;
                    case 46:
                        fillText(R.raw.ea46, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea46_"+".mp3");
                        break;
                    case 47:
                        fillText(R.raw.ea47, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea47_"+".mp3");
                        break;
                    case 48:
                        fillText(R.raw.ea48, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea48_"+".mp3");
                        break;
                    case 49:
                        fillText(R.raw.ea49, byteArrayOutputStream, ll);
                        audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"ea49_"+".mp3");
                        break;
                }
                audio_index++;
                break;
            case "e_amida_1":
                fillText(R.raw.e_amida_1, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_1_"+".mp3");
                audio_index++;
                break;
            case "e_shachrit_ayt_zochreno":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_shachrit_ayt_zochreno_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_ayt_mi_camocha":
                if (datesFromTable.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_shachrit_ayt_mi_camocha_"+".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_amida_2":
                fillText(R.raw.e_amida_2, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_2_"+".mp3");
                audio_index++;
                break;
            case "e_amida_3_horef":
                fillText(R.raw.e_amida_3_horef, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_3_horef_"+".mp3");
                audio_index++;
                break;
            case "e_amida_3_kaitz":
                fillText(R.raw.e_amida_3_kaitz, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_3_kaitz_"+".mp3");
                audio_index++;
                break;
            case "e_amida_4":
                fillText(R.raw.e_amida_4, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_4_"+".mp3");
                audio_index++;
                break;
            case "e_amida_5":
                fillText(R.raw.e_amida_5, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_5_"+".mp3");
                audio_index++;
                break;
            case "e_amida_5_1":
                fillText(R.raw.e_amida_5_1, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_5_1_"+".mp3");
                audio_index++;
                break;
            case "e_amida_6":
                fillText(R.raw.e_amida_6, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_6_"+".mp3");
                audio_index++;
                break;
            case "e_amida_7":
                fillText(R.raw.e_amida_7, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_7_"+".mp3");
                audio_index++;
                break;
            case "e_mincha_birkat_yerushalaim_ragil":
                fillText(R.raw.e_mincha_birkat_yerushalaim_ragil, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_mincha_birkat_yerushalaim_ragil_"+".mp3");
                audio_index++;
                break;
            case "m_amida_1":
                fillText(R.raw.m_amida_1, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_amida_1_"+".mp3");
                audio_index++;
                break;
            case "m_amida_2":
                fillText(R.raw.m_amida_2, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_amida_2_"+".mp3");
                audio_index++;
                break;
            case "e_shachrit_tanit_chibor_aneno":
                if (datesFromTable.special_day.equals(SpecialDays.TISHA_BAV)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_tanit_chibor_aneno, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "e_shachrit_tanit_chibor_aneno_" + ".mp3");
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_amida_9":
                fillText(R.raw.e_amida_9, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_9_"+".mp3");
                audio_index++;
                break;
            case "e_amida_10":
                fillText(R.raw.e_amida_10, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_10_"+".mp3");
                audio_index++;
                break;
            case "e_amida_11":
                fillText(R.raw.e_amida_11, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_11_"+".mp3");
                audio_index++;
                break;
            case "e_amida_12":
                fillText(R.raw.e_amida_12, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_12_"+".mp3");
                audio_index++;
                break;
            case "e_amida_13":
                fillText(R.raw.e_amida_13, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_13_"+".mp3");
                audio_index++;
                break;
            case "e_amida_14":
                fillText(R.raw.e_amida_14, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_amida_14_"+".mp3");
                audio_index++;
                break;
            case "m_birkat_minim":
                fillText(R.raw.m_birkat_minim, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_birkat_minim_"+".mp3");
                audio_index++;
                break;
            case "e_aleynoo":
                fillText(R.raw.e_aleynoo, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_aleynoo_"+".mp3");
                audio_index++;
                break;
            case "e_arvit_2":
                fillText(R.raw.e_arvit_2, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_arvit_2_"+".mp3");
                audio_index++;
                break;
            case "e_arvit_3":
                fillText(R.raw.e_arvit_3, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_arvit_3_"+".mp3");
                audio_index++;
                break;
            case "e_shma":
                fillText(R.raw.e_shma, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_shma_"+".mp3");
                audio_index++;
                break;
            case "e_arvit_4":
                fillText(R.raw.e_arvit_4, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_arvit_4_"+".mp3");
                audio_index++;
                break;
            case "m_yiroo_eynenu":
                fillText(R.raw.m_yiroo_eynenu, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"m_yiroo_eynenu_"+".mp3");
                audio_index++;
                break;
            case "e_arvit_halel_leil_yom_hazmaut":
                if (datesFromTable.next_day_special_day.equals(SpecialDays.YOM_HAATZMAUT)) {
                    fillText(R.raw.e_halel_shalem_yom_haatzmaut, byteArrayOutputStream, ll);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/" + "e_shachrit_halel_shalem_" + ".mp3");
                    audio_index++;
                }
                break;
            case "e_arvit_5":
                fillText(R.raw.e_arvit_5, byteArrayOutputStream, ll);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"e_arvit_5_"+".mp3");
                audio_index++;
                break;
            default:
                if(func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, MarocoArvit.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if ((begining_audio_index != audio_index)) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, MarocoArvit.this);
            byteArrayOutputStream.reset();
        }
    }
}