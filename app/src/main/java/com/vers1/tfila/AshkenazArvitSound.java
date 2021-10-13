
package com.vers1.tfila;

        import android.annotation.SuppressLint;
        import android.os.Build;
        import android.os.Bundle;
        import android.view.View;
        import android.widget.LinearLayout;
        import android.widget.ScrollView;

        import androidx.annotation.RequiresApi;

        import java.io.ByteArrayOutputStream;
        import java.util.ArrayList;


public class AshkenazArvitSound extends TfilaSound {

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


        setTitle(title);
        text_views_title_list = new ArrayList<>();
        text_views_list = new ArrayList<>();
        audio_id_list = new ArrayList<>();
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
                             LinearLayout ll) {
        switch (func) {
            case "סיום התפילה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazArvitSound.this);
                byteArrayOutputStream.reset();
                break;
            case "התחלת התפילה":
            case "שמע ישראל":
            case "עמידה":
            case "ויהי נעם":
            case "עלינו לשבח":
            case "לדוד ה' אורי וישעי":
            case "ספירת העומר":
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazArvitSound.this);
                byteArrayOutputStream.reset();
                break;
            case "חצי קדיש":
            case "קדיש תתקבל":
            case "קדיש":
            case "תיבת טקסט חדשה":
                audio_index_jump_list.remove(audio_index_jump_list.size()-1);
                audio_index_jump_list.add(audio_index);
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
                audio_index++;
                audio_id_list.add(R.raw.a_arvit_shma_1_);
                fillText(R.raw.a_arvit_shma_1, byteArrayOutputStream, ll);
                break;

            case "s_shacharit_birkot_shma_yahid_2":
                audio_index++;
                audio_id_list.add(R.raw.s_shacharit_birkot_shma_yahid_2_);
                fillText(R.raw.s_shacharit_birkot_shma_yahid_2, byteArrayOutputStream, ll);
                break;
            case "a_arvit_shma_3":
                audio_index++;
                audio_id_list.add(R.raw.a_arvit_shma_3_);
                fillText(R.raw.a_arvit_shma_3, byteArrayOutputStream, ll);
                break;
            case "a_arvit_kriat_shma_1_minyan":
                audio_index++;
                audio_id_list.add(R.raw.a_arvit_kriat_shma_1_);
                fillText(R.raw.a_arvit_kriat_shma_1_minyan, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_hechi_kadish_no_ayt":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "a_shachrit_ayt_hechi_kadish":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_hechi_kadish, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_amida_7":
                audio_index++;
                fillText(R.raw.a_shachrit_amida_7, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_shachrit_amida_7_);
                break;
            case "a_shachrit_amida_8":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_8_);
                fillText(R.raw.a_shachrit_amida_8, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_amida_9":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_9_);
                fillText(R.raw.a_shachrit_amida_9, byteArrayOutputStream, ll);

                break;
            case "a_shachrit_amida_10":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_10_);
                fillText(R.raw.a_shachrit_amida_10, byteArrayOutputStream, ll);

                break;
            case "a_shachrit_amida_11":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_11_);
                fillText(R.raw.a_shachrit_amida_11, byteArrayOutputStream, ll);

                break;
            case "a_shachrit_amida_12":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_12_);
                fillText(R.raw.a_shachrit_amida_12, byteArrayOutputStream, ll);

                break;
            case "a_shachrit_amida_13":
                audio_index++;
                fillText(R.raw.a_shachrit_amida_13, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_shachrit_amida_13_);
                break;
            case "a_shachrit_amida_14":
                audio_index++;
                fillText(R.raw.a_shachrit_amida_14, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_shachrit_amida_14_);
                break;
            case "a_shachrit_amida_15":
                audio_index++;
                fillText(R.raw.a_shachrit_amida_15, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_shachrit_amida_15_);
                break;
            case "a_shachrit_amida_16":
                audio_index++;
                fillText(R.raw.a_shachrit_amida_16, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_shachrit_amida_16_);
                break;
            case "a_shachrit_amida_17":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_17_);
                fillText(R.raw.a_shachrit_amida_17, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_amida_18":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_18_);
                fillText(R.raw.a_shachrit_amida_18, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_amida_19":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_19_);
                fillText(R.raw.a_shachrit_amida_19, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_amida_20":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_20_);
                fillText(R.raw.a_shachrit_amida_20, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_amida_21":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_21_);
                fillText(R.raw.a_shachrit_amida_21, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_amida_22":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_22_);
                fillText(R.raw.a_shachrit_amida_22, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_amida_23":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_23_);
                fillText(R.raw.a_shachrit_amida_23, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_amida_24":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_24_);
                fillText(R.raw.a_shachrit_amida_24, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_amida_25":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_25_);
                fillText(R.raw.a_shachrit_amida_25, byteArrayOutputStream, ll);
                break;

            case "a_shachrit_ayt_zochreno":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_zochreno_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_kaich_morid_hatal":
                if (!OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.a_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_horef_mashiv":
                if (OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.a_shachrit_horef_mashiv, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_ayt_mi_camocha":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_mi_camocha_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_regular_ata_kadosh":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_regular_ata_kadosh_);
                    audio_index++;
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_ata_kadosh_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_kaich_birkat_hashanim":
                if (!OpeningMenu.arvit_tal_matar) {
                    fillText(R.raw.a_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_kaich_birkat_hashanim_);
                    audio_index++;
                }
                break;
            case "a_shachrit_horef_birkat_hashanim":
                if (OpeningMenu.arvit_tal_matar) {
                    fillText(R.raw.a_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_horef_birkat_hashanim_);
                    audio_index++;
                }
                break;
            case "a_shachrit_ayt_hashiva":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_hashiva_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ragil_hashiva":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ragil_hashiva_);
                    audio_index++;
                }
                break;
            case "a_shachrit_rosh_hodesh_yale_veyavo":
                if (OpeningMenu.hebrew_date==29) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_yale_veyavo_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);

                }
                break;
            case "a_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_chanoka_al_hanisim":
                if ((OpeningMenu.special_day.equals("chanoka")&& (!OpeningMenu.next_day_special_day.equals("")))||(OpeningMenu.next_day_special_day.equals("chanoka"))) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_chanoka_al_hanisim_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_purim_al_hanisim":
                if (OpeningMenu.next_day_special_day.equals("purim")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_purim_al_hanisim_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_ochtov":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_ochtov_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_besefer_haim":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_besefer_haim_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ayt":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ayt_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_arvit_atachonantano_mochei_shabat_yomtov":
                if (OpeningMenu.day_of_week.equals("saturday")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_arvit_atachonantano_mochei_shabat_yomtov, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_arvit_atachonantano_mochei_shabat_yomtov_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ragil":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ragil_);
                    audio_index++;
                }
                break;
            case "a_arvit_mochash_vihi_noam"://i should also check it is not in 6 days before yomtov
                if (OpeningMenu.day_of_week.equals("saturday")&&!OpeningMenu.yom_tov&&!OpeningMenu.special_day.equals("hol hamoed pessach")&&!OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_arvit_mochash_vihi_noam, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_arvit_mochash_vihi_noam_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_sound_30":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_sound_30_);
                fillText(R.raw.a_shachrit_sound_30, byteArrayOutputStream, ll);
                break;
            case "a_shachrit_ledavid_ori":
                if (OpeningMenu.hebrew_month.equals("elul")||(OpeningMenu.hebrew_month.equals("av") && OpeningMenu.hebrew_date == 29) || (OpeningMenu.hebrew_month.equals(
                        "tishrei") &&  OpeningMenu.hebrew_date<=20)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ledavid_ori, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ledavid_ori_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_sfirat_haomer":
                if (OpeningMenu.sfirat_haomer>0)
                {
                    fillText(R.raw.a_sfirat_haomer, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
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
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "arvit_ptichat_aron_leil_yom_hazmaut":
                if (OpeningMenu.next_day_special_day.equals("yom hazmaut")||OpeningMenu.next_day_special_day.equals("yom yerushalem")) {
                    fillText(R.raw.arvit_ptichat_aron_leil_yom_hazmaut, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_ayt_titkabal_kadish":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_titkabal_kadish, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "megilat_ester":
                if (OpeningMenu.next_day_special_day.equals("purim")||OpeningMenu.next_day_special_day.equals("megilat ester")) {
                    fillText(R.raw.megilat_ester, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_ayt_yatom_kadish":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_yatom_kadish, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_yatom_kadish_ragil":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_yatom_kadish_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "arvit_ani_mamin_leil_yom_hazmaut":
                if (OpeningMenu.next_day_special_day.equals("yom hazmaut")||OpeningMenu.next_day_special_day.equals("yom yerushalem")) {
                    fillText(R.raw.arvit_ani_mamin_leil_yom_hazmaut, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            default:
                if(func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazArvitSound.this);
                byteArrayOutputStream.reset();
                break;
        }
    }
}