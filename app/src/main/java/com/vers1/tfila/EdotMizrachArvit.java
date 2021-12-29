
package com.vers1.tfila;

        import android.annotation.SuppressLint;
        import android.media.MediaPlayer;
        import android.os.Build;
        import android.os.Bundle;
        import android.os.Handler;
        import android.text.Html;
        import android.view.ContextMenu;
        import android.view.Menu;
        import android.view.MenuInflater;
        import android.view.MenuItem;
        import android.view.View;
        import android.widget.LinearLayout;
        import android.widget.PopupMenu;
        import android.widget.ScrollView;
        import android.widget.TextView;
        import android.widget.Toast;

        import androidx.annotation.RequiresApi;
        import androidx.appcompat.app.AppCompatActivity;

        import java.io.ByteArrayOutputStream;
        import java.io.IOException;
        import java.io.InputStream;
        import java.util.ArrayList;
        import java.util.Date;
        import java.util.List;


public class EdotMizrachArvit extends TfilaText {

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edot_mizrach_arvit);

        if (ChooseMinyanYahid.sound) {
            findViewById(R.id.sound_lauout).setVisibility(View.GONE);
            findViewById(R.id.Play).setVisibility(View.VISIBLE);
            findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
            findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);
        } else {
            findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        }

        hazan = "ziv";


        setTitle(title);
        centerTitle();
        text_views_title_list = new ArrayList<>();
        text_views_list_titles_views = new ArrayList<>();
        text_views_list = new ArrayList<>();
        audio_id_list = new ArrayList<>();
        audio_id_list2 = new ArrayList<>();

        audio_index_jump_list = new ArrayList<>();
        LinearLayout rl=(LinearLayout) findViewById(R.id.ea);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (ChooseMinyanYahid.minyan) {
            this.fillText(R.raw.e_arvit_cut, byteArrayOutputStream, ll);

        } else {
            this.fillText(R.raw.e_arvit_yahid, byteArrayOutputStream, ll);
            if (ChooseMinyanYahid.sound) {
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
    }
    public void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                             LinearLayout ll) throws IOException {

        int begining_audio_index =  audio_index;

        switch (func) {
//            case "התחלת התפילה":
//            case "שמע ישראל":
//            case "עמידה":
//            case "ויהי נעם":
//            case "עלינו לשבח":
//            case "ספירת העומר":
//            case "מגילת אסתר":
//            case "מזמורים":
//                //audio_index_jump_list.add(audio_index);
//                TextCreating(byteArrayOutputStream.toString(), func, ll, EdotMizrachArvit.this);
//                byteArrayOutputStream.reset();
//                break;
//            case "חצי קדיש":
            case "סיום התפילה":
//            case "קדיש תתקבל":
//            case "קדיש":
//            case "תיבת טקסט חדשה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, EdotMizrachArvit.this);
                byteArrayOutputStream.reset();
                break;
            case "blue":
                OpeningMenu.startBlue(byteArrayOutputStream);
                break;
            case "red":
                startRed(byteArrayOutputStream);
                break;
            case "black":
                stopRed(byteArrayOutputStream);
                break;
            case "a_shachrit_rosh_hodesh_barchi_nafshi":
                if (OpeningMenu.hebrew_date==29||OpeningMenu.hebrew_date==30) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_rosh_hodesh_barchi_nafshi_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_arvit_mizmorim":
                fillText(R.raw.e_arvit_mizmorim, byteArrayOutputStream, ll);
//              audio_id_list.add(R.raw.e_arvit_mizmorim_);
//              audio_index++;
                break;
            case "e_arvit_mizmorim_1":
                fillText(R.raw.e_arvit_mizmorim_1, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_arvit_mizmorim_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_arvit_mizmorim_1_" + ".mp3"));
                audio_index++;
                break;
            case "e_arvit_mizmorim_2":
                fillText(R.raw.e_arvit_mizmorim_2, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_arvit_mizmorim_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_arvit_mizmorim_2_" + ".mp3"));
                audio_index++;
                break;
            case "e_arvit_mochash_mizmorim":
                if (OpeningMenu.day_of_week.equals("saturday")) {
                    fillText(R.raw.e_arvit_mochash_mizmorim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_arvit_mochash_mizmorim);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_arvit_mochash_mizmorim_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_amida_1":
                fillText(R.raw.e_amida_1, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_1_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_2":
                fillText(R.raw.e_amida_2, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_2_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_3_horef":
                fillText(R.raw.e_amida_3_horef, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_3_horef_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_3_horef_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_3_kaitz":
                fillText(R.raw.e_amida_3_kaitz, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_3_kaitz_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_3_kaitz_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_4":
                fillText(R.raw.e_amida_4, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_4_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_4_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_5":
                fillText(R.raw.e_amida_5, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_5_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_arvit_mochash_mizmorim_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_5_1":
                fillText(R.raw.e_amida_5_1, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_5_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_5_1_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_6":
                fillText(R.raw.e_amida_6, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_6_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_6_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_7":
                fillText(R.raw.e_amida_7, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_7_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_7_" + ".mp3"));
                audio_index++;
                break;
            case "e_shachrit_ayt_zochreno":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_ayt_zochreno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ayt_zochreno_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_ayt_mi_camocha":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_ayt_mi_camocha_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ayt_mi_camocha_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_amida_8_1":
                fillText(R.raw.e_amida_8_1, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_8_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_8_1_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_8_2":
                fillText(R.raw.e_amida_8_2, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_8_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_8_2_" + ".mp3"));
                audio_index++;
                break;
            case "e_mincha_birkat_yerushalaim_ragil":
                fillText(R.raw.e_mincha_birkat_yerushalaim_ragil, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_mincha_birkat_yerushalaim_ragil_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_mincha_birkat_yerushalaim_ragil_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_9":
                fillText(R.raw.e_amida_9, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_9_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_9_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_10":
                fillText(R.raw.e_amida_10, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_10_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_10_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_11":
                fillText(R.raw.e_amida_11, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_11_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_11_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_12":
                fillText(R.raw.e_amida_12, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_12_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_12_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_13":
                fillText(R.raw.e_amida_13, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_13_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_13_" + ".mp3"));
                audio_index++;
                break;
            case "e_amida_14":
                fillText(R.raw.e_amida_14, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_14_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_14_" + ".mp3"));
                audio_index++;
                break;

            case "e_arvit_2":
                fillText(R.raw.e_arvit_2, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_arvit_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_arvit_2_" + ".mp3"));
                audio_index++;
                break;
            case "e_arvit_3":
                fillText(R.raw.e_arvit_3, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_arvit_3_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_arvit_3_" + ".mp3"));
                audio_index++;
                break;
            case "e_arvit_4":
                fillText(R.raw.e_arvit_4, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_amida_4_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_amida_4_" + ".mp3"));
                audio_index++;
                break;
            case "e_arvit_5":
                fillText(R.raw.e_arvit_5, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_arvit_5_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_arvit_5_" + ".mp3"));
                audio_index++;
                break;
            case "e_shma":
                fillText(R.raw.e_shma, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_shma_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shma_" + ".mp3"));
                audio_index++;
                break;

            case "e_arvit_leshem":
                fillText(R.raw.e_arvit_leshem, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_arvit_leshem_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_arvit_leshem_" + ".mp3"));
                audio_index++;
                break;
            case "e_aleynoo":
                fillText(R.raw.e_aleynoo, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.e_aleynoo_);
                audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_aleynoo_" + ".mp3"));
                audio_index++;
                break;

            case "e_shachrit_hechi_kadish":
                if(!ChooseMinyanYahid.minyan) break;
                fillText(R.raw.e_shachrit_hechi_kadish, byteArrayOutputStream, ll);
                break;
            case "e_kadish_al_israel":
                if(!OpeningMenu.aseret_yemei_tshova){
                    fillText(R.raw.e_kadish_al_israel, byteArrayOutputStream, ll);
                }
                else{
                    fillText(R.raw.e_kadish_al_israel_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "e_shachrit_kaich_morid_hatal":
                if (!OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.e_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_kaich_morid_hatal_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_kaich_morid_hatal_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_horef_mashiv":
                if (OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.e_shachrit_horef_mashiv, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_horef_mashiv_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_horef_mashiv_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_regular_ata_kadosh":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_regular_ata_kadosh_g_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_regular_ata_kadosh_g_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_ata_kadosh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_ata_kadosh_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_arvit_atachonantano_mochei_shabat_yomtov":
                if (OpeningMenu.day_of_week.equals("saturday")||OpeningMenu.yom_tov) {
                    fillText(R.raw.e_arvit_atachonantano_mochei_shabat_yomtov, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_arvit_atachonantano_mochei_shabat_yomtov_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_arvit_atachonantano_mochei_shabat_yomtov_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_kaich_birkat_hashanim":
                if (!OpeningMenu.arvit_tal_matar) {
                    fillText(R.raw.e_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_kaich_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_kaich_birkat_hashanim_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_horef_birkat_hashanim":
                if (OpeningMenu.arvit_tal_matar) {
                    fillText(R.raw.e_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_horef_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_horef_birkat_hashanim_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_ayt_hashiva":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_ayt_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ayt_hashiva_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_ragil_hashiva":
                if ((!(OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.e_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_ragil_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ragil_hashiva_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_rosh_hodesh_yale_veyavo":
                if (OpeningMenu.hebrew_date==29||OpeningMenu.hebrew_date==30) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_rosh_hodesh_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_rosh_hodesh_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed pessach") || OpeningMenu.special_day.equals("leil haseder")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_hol_hamoed_pesach_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_hol_hamoed_pesach_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_hol_hamoed_pesach_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")||OpeningMenu.special_day.equals("sukkot chag rishon")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_hol_hamoed_sukkot_yale_veyavo_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_chanoka_al_hanisim":
                if (OpeningMenu.next_day_special_day.equals("chanoka")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_chanoka_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_chanoka_al_hanisim_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_purim_al_hanisim":
                if (OpeningMenu.next_day_special_day.equals("purim")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_purim_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_purim_al_hanisim_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_ochtov":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_ochtov_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "a_shachrit_ayt_ochtov_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_ayt_besefer_haim":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_ayt_besefer_haim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_ayt_besefer_haim_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_elokai_nechor_ayt":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_elokai_nechor_ayt_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_elokai_nechor_ayt_" + ".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_elokai_nechor_ragil":
                if ((!(OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.e_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_elokai_nechor_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_shachrit_elokai_nechor_ragil_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_arvit_yehi_shaem":
                fillText(R.raw.e_arvit_yehi_shaem, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_arvit_yehi_shaem_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_arvit_yehi_shaem_" + ".mp3"));
                    audio_index++;
                break;
            case "e_arvit_mochash_tosafot"://i should also check it is not in 6 days before yomtov
                if (OpeningMenu.day_of_week.equals("saturday")) {
                    fillText(R.raw.e_arvit_mochash_tosafot, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_arvit_mochash_tosafot_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "e_arvit_mochash_tosafot_" + ".mp3"));
                    audio_index++;
                }
                break;
            case "e_shachrit_titkabal_kadish":
                if(!OpeningMenu.aseret_yemei_tshova){
                    fillText(R.raw.e_shachrit_titkabal_kadish, byteArrayOutputStream, ll);
                } else{
                    fillText(R.raw.e_shachrit_titkabal_kadish_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "e_shachrit_kadish_yehe_shlama":
                if(!OpeningMenu.aseret_yemei_tshova){
                    fillText(R.raw.e_shachrit_kadish_yehe_shlama, byteArrayOutputStream, ll);
                } else{
                    fillText(R.raw.e_shachrit_kadish_yehe_shlama_ayt, byteArrayOutputStream, ll);
                }
                break;
            case "megilat_ester":
                if (OpeningMenu.next_day_special_day.equals("purim")||OpeningMenu.next_day_special_day.equals("megilat ester")) {
                    fillText(R.raw.megilat_ester, byteArrayOutputStream, ll);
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

            case "arvit_mizmorim_leil_yom_hazmaut":
                if (OpeningMenu.next_day_special_day.equals("yom hazmaut")||OpeningMenu.next_day_special_day.equals("yom yerushalem")) {
                    fillText(R.raw.arvit_mizmorim_leil_yom_hazmaut, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.arvit_mizmorim_leil_yom_hazmaut_);
                    audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "arvit_mizmorim_leil_yom_hazmaut_" + ".mp3"));
                    audio_index++;
                }
                break;

            case "arvit_ptichat_aron_leil_yom_hazmaut":
                if (OpeningMenu.next_day_special_day.equals("yom hazmaut")||OpeningMenu.next_day_special_day.equals("yom yerushalem")) {
                    fillText(R.raw.arvit_ptichat_aron_leil_yom_hazmaut, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;

            case "e_arvit_purim_titkabal_kadish_no_titkabal":
                if(!OpeningMenu.aseret_yemei_tshova){
                    fillText(R.raw.e_shachrit_titkabal_kadish_no_titkabal, byteArrayOutputStream, ll);
                } else{
                    fillText(R.raw.e_shachrit_titkabal_kadish_no_titkabal_ayt, byteArrayOutputStream, ll);
                }                break;
            case "arvit_veata_kadosh_purim_achrei_kriat_megila":
                fillText(R.raw.arvit_veata_kadosh_purim_achrei_kriat_megila, byteArrayOutputStream, ll);
                break;
            case "e_siyomet_vaeata_kadosh":
                fillText(R.raw.e_siyomet_vaeata_kadosh, byteArrayOutputStream, ll);
                break;
            case "e_mizmorim_achrei_megila":
                fillText(R.raw.e_mizmorim_achrei_megila, byteArrayOutputStream, ll);
                break;
            case "e_sfirat_haomer":
                if (OpeningMenu.sfirat_haomer>0)
                {
                    fillText(R.raw.e_sfirat_haomer, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "wich_sfirat_haomer":
                byte[] temp = OpeningMenu.sfirat_haomer_a.getBytes();
                for (byte b : temp) {
                    byteArrayOutputStream.write(b);
                }
                break;

            default:
                if(func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, EdotMizrachArvit.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if ((begining_audio_index != audio_index)&&!ChooseMinyanYahid.minyan) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, EdotMizrachArvit.this);
            byteArrayOutputStream.reset();
        }
    }


}