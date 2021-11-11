
package com.vers1.tfila;

        import android.annotation.SuppressLint;
        import android.os.Build;
        import android.os.Bundle;
        import android.view.View;
        import android.widget.LinearLayout;
        import android.widget.ScrollView;

        import androidx.annotation.RequiresApi;

        import java.io.ByteArrayOutputStream;
        import java.io.IOException;
        import java.util.ArrayList;


public class AshkenazArvitSound extends TfilaText {

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ashkenaz_arvit_sound);

        if(ChooseMinyanYahid.sound){
            findViewById(R.id.sound_lauout).setVisibility(View.GONE);
            findViewById(R.id.Play).setVisibility(View.VISIBLE);
            findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
            findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);
        }
        else{
            findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        }


        hazan = "ittai";
        setTitle(title);
        centerTitle();
        text_views_title_list = new ArrayList<>();
        text_views_list_titles_views = new ArrayList<>();
        text_views_list = new ArrayList<>();
        audio_id_list = new ArrayList<>();
        audio_id_list2 = new ArrayList<>();
        audio_index_jump_list = new ArrayList<>();
        LinearLayout rl=(LinearLayout) findViewById(R.id.ashkenaz_arvit);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        if(ChooseMinyanYahid.minyan){
            this.fillText(R.raw.a_arvit_cut, byteArrayOutputStream, ll);
        }
        else{
            this.fillText(R.raw.a_arvit_sound_cut, byteArrayOutputStream, ll);
            audio_id_list.add(R.raw.a_shachrit_birkot_hashaher_);
            try {
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_birkot_hashaher_"+".mp3"));
            } catch (IOException e) {
                e.printStackTrace();
            }
            findViewById(R.id.Play).setOnClickListener(new View.OnClickListener() {
                @RequiresApi(api = Build.VERSION_CODES.M)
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
            case "סיום התפילה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazArvitSound.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
//            case "התחלת התפילה":
//            case "שמע ישראל":
//            case "עמידה":
//            case "ויהי נעם":
//            case "עלינו לשבח":
//            case "לדוד ה' אורי וישעי":
//            case "ספירת העומר":
//                audio_index_jump_list.add(audio_index);
//                TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazArvitSound.this);
//                byteArrayOutputStream.reset();
//                break;
            case "חצי קדיש":
            case "קדיש תתקבל":
            case "קדיש":
            case "תיבת טקסט חדשה":
//                audio_index_jump_list.remove(audio_index_jump_list.size()-1);
//                audio_index_jump_list.add(audio_index);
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
            case "a_arvit_shma_1":
                fillText(R.raw.a_arvit_shma_1, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_arvit_shma_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_arvit_shma_1_"+".mp3"));
                break;

            case "s_shacharit_birkot_shma_yahid_2":
                fillText(R.raw.s_shacharit_birkot_shma_yahid_2, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.s_shacharit_birkot_shma_yahid_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shacharit_birkot_shma_yahid_2_"+".mp3"));

                break;
            case "a_arvit_shma_3":
                fillText(R.raw.a_arvit_shma_3, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_arvit_shma_3_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_arvit_shma_3_"+".mp3"));

                break;
            case "a_arvit_kriat_shma_1_minyan":
                fillText(R.raw.a_arvit_kriat_shma_1_minyan, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_arvit_kriat_shma_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_arvit_kriat_shma_1_"+".mp3"));

                break;
            case "a_shachrit_hechi_kadish_no_ayt":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") &&
                        OpeningMenu.hebrew_date == 29))&&ChooseMinyanYahid.minyan) {
                    fillText(R.raw.a_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_ayt_hechi_kadish":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") &&
                        OpeningMenu.hebrew_date == 29)&&ChooseMinyanYahid.minyan) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_hechi_kadish, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_amida_7":
                fillText(R.raw.a_shachrit_amida_7, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_shachrit_amida_7_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_7_"+".mp3"));
                this.audio_index++;
                break;
            case "a_shachrit_amida_8":
                fillText(R.raw.a_shachrit_amida_8, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_8_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_8_"+".mp3"));
                break;
            case "a_shachrit_amida_9":
                fillText(R.raw.a_shachrit_amida_9, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_9_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_9_"+".mp3"));
                break;
            case "a_shachrit_amida_10":
                fillText(R.raw.a_shachrit_amida_10, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_10_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_10_"+".mp3"));
                break;
            case "a_shachrit_amida_11":
                fillText(R.raw.a_shachrit_amida_11, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_11_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_11_"+".mp3"));
                break;
            case "a_shachrit_amida_12":
                fillText(R.raw.a_shachrit_amida_12, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_12_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_12_"+".mp3"));
                break;
            case "a_shachrit_amida_13":
                fillText(R.raw.a_shachrit_amida_13, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_shachrit_amida_13_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_13_"+".mp3"));
                this.audio_index++;
                break;
            case "a_shachrit_amida_14":
                fillText(R.raw.a_shachrit_amida_14, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_shachrit_amida_14_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_14_"+".mp3"));
                this.audio_index++;
                break;
            case "a_shachrit_amida_15":
                fillText(R.raw.a_shachrit_amida_15, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_shachrit_amida_15_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_15_"+".mp3"));
                this.audio_index++;
                break;
            case "a_shachrit_amida_16":
                fillText(R.raw.a_shachrit_amida_16, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_shachrit_amida_16_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_16_"+".mp3"));
                this.audio_index++;
                break;
            case "a_shachrit_amida_17":
                fillText(R.raw.a_shachrit_amida_17, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_17_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_17_"+".mp3"));
                break;
            case "a_shachrit_amida_18":
                fillText(R.raw.a_shachrit_amida_18, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_18_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_18_"+".mp3"));
                break;
            case "a_shachrit_amida_19":
                fillText(R.raw.a_shachrit_amida_19, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_19_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_19_"+".mp3"));
                break;
            case "a_shachrit_amida_20":
                fillText(R.raw.a_shachrit_amida_20, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_20_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_20_"+".mp3"));
                break;
            case "a_shachrit_amida_21":
                fillText(R.raw.a_shachrit_amida_21, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_21_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_21_"+".mp3"));
                break;
            case "a_shachrit_amida_22":
                fillText(R.raw.a_shachrit_amida_22, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_22_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_22_"+".mp3"));
                break;
            case "a_shachrit_amida_23":
                fillText(R.raw.a_shachrit_amida_23, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_23_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_23_"+".mp3"));
                break;
            case "a_shachrit_amida_24":
                fillText(R.raw.a_shachrit_amida_24, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_24_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_24_"+".mp3"));
                break;
            case "a_shachrit_amida_25":
                fillText(R.raw.a_shachrit_amida_25, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_25_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_amida_25_"+".mp3"));
                break;
            case "a_shachrit_ayt_zochreno":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_zochreno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_zochreno_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_kaich_morid_hatal":
                if (!OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.a_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_horef_mashiv":
                if (OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.a_shachrit_horef_mashiv, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_ayt_mi_camocha":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_mi_camocha_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_mi_camocha_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_regular_ata_kadosh":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_regular_ata_kadosh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_regular_ata_kadosh_"+".mp3"));
                    this.audio_index++;
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_ata_kadosh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_ata_kadosh_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_kaich_birkat_hashanim":
                if (!OpeningMenu.arvit_tal_matar) {
                    fillText(R.raw.a_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_kaich_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_kaich_birkat_hashanim_"+".mp3"));
                    this.audio_index++;
                }
                break;
            case "a_shachrit_horef_birkat_hashanim":
                if (OpeningMenu.arvit_tal_matar) {
                    fillText(R.raw.a_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_horef_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_horef_birkat_hashanim_"+".mp3"));
                    this.audio_index++;
                }
                break;
            case "a_shachrit_ayt_hashiva":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_hashiva_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ragil_hashiva":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ragil_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ragil_hashiva_"+".mp3"));
                    this.audio_index++;
                }
                break;
            case "a_shachrit_rosh_hodesh_yale_veyavo":
                if (OpeningMenu.hebrew_date==29) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_rosh_hodesh_yale_veyavo_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_hol_hamoed_pesach_yale_veyavo_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_hol_hamoed_sukkot_yale_veyavo_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_chanoka_al_hanisim":
                if ((OpeningMenu.special_day.equals("chanoka")&& (!OpeningMenu.next_day_special_day.equals("")))||(OpeningMenu.next_day_special_day.equals("chanoka"))) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_chanoka_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_chanoka_al_hanisim_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_purim_al_hanisim":
                if (OpeningMenu.next_day_special_day.equals("purim")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_purim_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_purim_al_hanisim_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_ochtov":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_ochtov_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_ochtov_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_besefer_haim":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_besefer_haim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_besefer_haim_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ayt":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ayt_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_elokai_nechor_ayt_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_arvit_atachonantano_mochei_shabat_yomtov":
                if (OpeningMenu.day_of_week.equals("saturday")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_arvit_atachonantano_mochei_shabat_yomtov, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_arvit_atachonantano_mochei_shabat_yomtov_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_arvit_atachonantano_mochei_shabat_yomtov_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ragil":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_elokai_nechor_ragil_"+".mp3"));
                    this.audio_index++;
                }
                break;
            case "a_arvit_mochash_vihi_noam"://i should also check it is not in 6 days before yomtov
                if (OpeningMenu.day_of_week.equals("saturday")&&!OpeningMenu.yom_tov&&!OpeningMenu.special_day.equals("hol hamoed pessach")&&!OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_arvit_mochash_vihi_noam, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_arvit_mochash_vihi_noam_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_arvit_mochash_vihi_noam_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_sound_30":
                fillText(R.raw.a_shachrit_sound_30, byteArrayOutputStream, ll);
                this.audio_index++;
                audio_id_list.add(R.raw.a_shachrit_sound_30_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_sound_30_"+".mp3"));
                break;
            case "a_shachrit_ledavid_ori":
                if (OpeningMenu.hebrew_month.equals("elul")||(OpeningMenu.hebrew_month.equals("av") && OpeningMenu.hebrew_date == 29) || (OpeningMenu.hebrew_month.equals(
                        "tishrei") &&  OpeningMenu.hebrew_date<=20)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ledavid_ori, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ledavid_ori_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ledavid_ori_"+".mp3"));
                    this.audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_sfirat_haomer":
                if (OpeningMenu.sfirat_haomer>0)
                {
                    fillText(R.raw.a_sfirat_haomer, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
//                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"_"+".mp3"));

                }
                break;
            case "wich_sfirat_haomer":
                byte[] temp = OpeningMenu.sfirat_haomer_a.getBytes();
                for (byte b : temp) {
                    byteArrayOutputStream.write(b);
                }
//                for (int i = 0; i < OpeningMenu.sfirat_haomer_a.length(); i++) {
//                    char c = (char) OpeningMenu.sfirat_haomer_a.charAt(i);
//                    byte [] vOut = new byte[]{(byte)c};
////                    byte[] d = (byte[])c;  // d = 0x0000FFFF
//                    byteArrayOutputStream.write(vOut,0,vOut.length);
//                }
                break;
            case "a_shachrit_titkabal_kadish_ragil":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "arvit_ptichat_aron_leil_yom_hazmaut":
                if (OpeningMenu.next_day_special_day.equals("yom hazmaut")||OpeningMenu.next_day_special_day.equals("yom yerushalem")) {
                    fillText(R.raw.arvit_ptichat_aron_leil_yom_hazmaut, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_ayt_titkabal_kadish":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_titkabal_kadish, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "megilat_ester":
                if (OpeningMenu.next_day_special_day.equals("purim")||OpeningMenu.next_day_special_day.equals("megilat ester")) {
                    fillText(R.raw.megilat_ester, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_ayt_yatom_kadish":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_yatom_kadish, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_yatom_kadish_ragil":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_yatom_kadish_ragil, byteArrayOutputStream, ll);
                }
                break;
            case "arvit_ani_mamin_leil_yom_hazmaut":
                if (OpeningMenu.next_day_special_day.equals("yom hazmaut")||OpeningMenu.next_day_special_day.equals("yom yerushalem")) {
                    fillText(R.raw.arvit_ani_mamin_leil_yom_hazmaut, byteArrayOutputStream, ll);
                }
                break;
            default:
                if(func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(this.audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazArvitSound.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if ((begining_audio_index != audio_index)&&!ChooseMinyanYahid.minyan) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazArvitSound.this);
            byteArrayOutputStream.reset();
        }
    }
}