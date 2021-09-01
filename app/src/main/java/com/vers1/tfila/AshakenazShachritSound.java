package com.vers1.tfila;

        import android.annotation.SuppressLint;
        import android.content.SharedPreferences;
        import android.media.MediaPlayer;
        import android.os.Build;
        import android.os.Bundle;
        import android.os.Handler;
        import android.preference.PreferenceManager;
        import android.text.Html;
        import android.util.Log;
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
        import androidx.appcompat.view.menu.MenuBuilder;

        import java.io.ByteArrayOutputStream;
        import java.io.IOException;
        import java.io.InputStream;
        import java.util.ArrayList;
        import java.util.Date;
        import java.util.List;


public class AshakenazShachritSound extends TfilaText{

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ashakenaz_shachrit_sound);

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
        LinearLayout rl=(LinearLayout) findViewById(R.id.as);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if(ChooseMinyanYahid.minyan){
            this.fillText(R.raw.a_a_shachrit_cut, byteArrayOutputStream, ll);
        }
        else{
            this.fillText(R.raw.a_a_shachrit_sound_cut, byteArrayOutputStream, ll);
            if(ChooseMinyanYahid.sound){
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
                             LinearLayout ll) {

        if(ChooseMinyanYahid.minyan)
        {

            switch (func) {
                case "התחלת התפילה":
                case "ברכות השחר":
                case "ברוך שאמר":
                case "אשרי יושבי":
                case "קריאת שמע ובירכותיה":
                case "עמידה":
                case "חזרת השץ":
                case "אבינו מלכינו":
                case "תחנון":
                case "עלינו לשבח":
                case "הלל":
                case "קריאת התורה":
                case "מוסף":
                case "הפטרה":
                case "הושענות":
                case "שיר של יום":
                case "לדוד ה' אורי וישעי":
                case "אשרי ובא לציון":
                case "סיום התפילה":
                case "מגילת אסתר":
                case "חצי קדיש":
                case "קדיש תתקבל":
                case "קדיש":
                case "תיבת טקסט חדשה":
                    TextCreating(byteArrayOutputStream.toString(), func, ll, AshakenazShachritSound.this);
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
                    if (OpeningMenu.special_day.equals("tishaBeav")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_tfilin_tishabeav_msg, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_tfilin_tishabeav_msg_);
//                    audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_birkot_hashahar_1":
                    audio_index++;
                    fillText(R.raw.a_shachrit_birkot_hashahar_1, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_birkot_hashahar_1_);
                    break;
                case "a_shachrit_birkot_hashahar_2":
                    audio_index++;
                    fillText(R.raw.a_shachrit_birkot_hashahar_2, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_birkot_hashahar_2_);
                    break;
                case "a_shachrit_barooch_sheamar_3":
                    audio_index++;
                    fillText(R.raw.a_shachrit_barooch_sheamar_3, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_barooch_sheamar_3_);
                    break;
                case "a_shachrit_yehi_cvod_4":
                    audio_index++;
                    fillText(R.raw.a_shachrit_yehi_cvod_4, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_yehi_cvod_4_);
                    break;
                case "a_shachrit_ashrei_ishtabach_5":
                    audio_index++;
                    fillText(R.raw.a_shachrit_ashrei_ishtabach_5, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ashrei_ishtabach_5_);
                    break;
                case "a_shachrit_kriat_shma_6":
                    audio_index++;
                    fillText(R.raw.a_shachrit_kriat_shma_6, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_kriat_shma_6_);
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
                    fillText(R.raw.a_shachrit_amida_17, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_17_);
                    break;
                case "a_shachrit_amida_18":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_18, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_18_);
                    break;
                case "a_shachrit_amida_19":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_19, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_19_);
                    break;
                case "a_shachrit_amida_20":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_20, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_20_);
                    break;
                case "a_shachrit_amida_21":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_21, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_21_);
                    break;
                case "a_shachrit_amida_22":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_22, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_22_);
                    break;
                case "a_shachrit_amida_23":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_23, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_23_);
                    break;
                case "a_shachrit_amida_24":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_24, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_24_);
                    break;
                case "a_shachrit_amida_25":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_25, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_25_);
                    break;

                case "a_shachrit_sound_26":
                    audio_index++;
                    fillText(R.raw.a_shachrit_sound_26, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_sound_26_);
                    break;

                case "a_shachrit_sound_27":
                    audio_index++;
                    fillText(R.raw.a_shachrit_sound_27, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_sound_27_);
                    break;


//                case "a_shachrit_sound_28_":
//                    audio_index++;
//
//                    audio_id_list.add(R.raw.a_shachrit_sound_28_);
//                    break;


                case "a_shachrit_sound_29":
                    audio_index++;
                    fillText(R.raw.a_shachrit_sound_29, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_sound_29_);
                    break;
                case "a_shachrit_sound_30":
                    audio_index++;
                    fillText(R.raw.a_shachrit_sound_30, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_sound_30_);
                    break;
                case "a_shachrit_sound_31":
                    audio_index++;
                    fillText(R.raw.a_shachrit_sound_31, byteArrayOutputStream, ll);

                    audio_id_list.add(R.raw.a_shachrit_sound_31_);
                    break;
                case "a_shachrit_hol_hamoed_tfilin":
                    if (OpeningMenu.special_day.equals("hol hamoed pessach") || OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_hol_hamoed_tfilin, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_tfilin_);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_tisha_beav_aheasa_licolchorki":
                    if (OpeningMenu.special_day.equals("tishaBeav")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_tisha_beav_aheasa_licolchorki, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "shachrit_rosh_hodesh_krobanot":
                    if (OpeningMenu.rosh_hodesh) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.shachrit_rosh_hodesh_krobanot, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_shabat_psokei_dezimra":
                    if (OpeningMenu.special_day.equals("shabat")) {
                        fillText(R.raw.a_shachrit_shabat_psokei_dezimra, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_mizmor_letoda":
                    if ((!OpeningMenu.special_day.equals("hol hamoed pessach"))&&(!OpeningMenu.special_day.equals("erevPessach")) && (!OpeningMenu.special_day.equals("erevYomKipor")) && (!OpeningMenu.special_day.equals("shabat"))) {
                        fillText(R.raw.a_shachrit_mizmor_letoda, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shacharit_shabat_nishmat_ishtabach":
                    if (OpeningMenu.special_day.equals("shabat")) {
                        fillText(R.raw.a_shachrit_shabat_nishmat_ishtabach, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ishtabach_ragil":
                    if (!OpeningMenu.day_of_week.equals("saturday")) {//theres another days i geuss
                        fillText(R.raw.a_shachrit_ishtabach_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_shir_hamalot_mimamakim":
                    if (OpeningMenu.aseret_yemei_tshova || OpeningMenu.special_day.equals("hoshanaRaba")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_shir_hamalot_mimamakim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ayt_zochreno":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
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
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_regular_ata_kadosh":
                    if (!OpeningMenu.aseret_yemei_tshova) {
                        fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ayt_ata_kadosh":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_kaich_birkat_hashanim":
                    if (!OpeningMenu.tal_matar) {
                        fillText(R.raw.a_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_horef_birkat_hashanim":
                    if (OpeningMenu.tal_matar) {
                        fillText(R.raw.a_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ayt_hashiva":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ragil_hashiva":
                    if (!OpeningMenu.aseret_yemei_tshova) {
                        fillText(R.raw.a_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_tanit_chibor_aneno_shliachchibor":
                    if (OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_tanit_chibor_aneno_shliachchibor, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_rosh_hodesh_yale_veyavo":
                    if (OpeningMenu.rosh_hodesh) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_hol_hamoed_pesach_yale_veyavo":
                    if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_hol_hamoed_sukkot_yale_veyavo":
                    if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo,
                                byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_chanoka_al_hanisim":
                    if (OpeningMenu.special_day.equals("chanoka")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_purim_al_hanisim":
                    if (OpeningMenu.special_day.equals("purim")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ayt_ochtov":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ayt_besefer_haim":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_elokai_nechor_ayt":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_elokai_nechor_ragil":
                    if (!OpeningMenu.aseret_yemei_tshova) {
                        fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_hol_hamoed_sukkot_netilat_lolav":
                    if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {//what with other days
                        // in sukkot and hoshanaraba
                        fillText(R.raw.a_shachrit_hol_hamoed_sukkot_netilat_lolav, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_halel_half":
                    if (OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals(
                            "hol hamoed pessach")|| OpeningMenu.special_day.equals("shvi shelpessach")) {
                        fillText(R.raw.a_shachrit_halel_half, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_halel_shalem":
                    if (OpeningMenu.special_day.equals(
                            "yom hazmaut")|| OpeningMenu.special_day.equals("yom yrushalem")|| OpeningMenu.special_day.equals("leil haseder")|| OpeningMenu.special_day.equals("shavoot")|| OpeningMenu.special_day.equals("hol hamoed sukkot")|| OpeningMenu.special_day.equals("hoshana rba")|| OpeningMenu.special_day.equals("simhat tora")|| OpeningMenu.special_day.equals("chanoka")) {
                        fillText(R.raw.a_shachrit_halel_shalem, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_rosh_hodesh_avraham_zaken":
                    if (OpeningMenu.rosh_hodesh) {
                        fillText(R.raw.a_shachrit_rosh_hodesh_avraham_zaken, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_tanit_chibor_avino_malkeno":
                    if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_tanit_chibor_avino_malkeno, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ayt_avino_malkeno":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_avino_malkeno, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_tachanoon_no_sheni_hamishi":
                    if ((!OpeningMenu.day_of_week.equals("monday")&&!OpeningMenu.day_of_week.equals(
                            "thursday")&&!OpeningMenu.day_of_week.equals("saturday"))&& OpeningMenu.no_tachanoon.equals("")) {
                        fillText(R.raw.a_shachrit_tachanoon_no_sheni_hamishi, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_tachanoon_sheni_hamishi":
                    if ((OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals(
                            "thursday"))&& OpeningMenu.no_tachanoon.equals("")) {
                        fillText(R.raw.a_shachrit_tachanoon_sheni_hamishi, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
//            case "a_shachrit_erech_apaim"://should check
//                if (!(OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("chanoka") ||(OpeningMenu.hebrew_month.equals("nissan") && OpeningMenu.hebrew_date==14)|| OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("purim")|| OpeningMenu.special_day.equals("purim katan")|| OpeningMenu.special_day.equals("hol hamoed pessach")|| OpeningMenu.special_day.equals("hol hamoed sukkot"))) {
//                    fillText(R.raw.a_shachrit_erech_apaim, byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw._);
//                    //audio_index++;
//                }
//                break;
                case "a_shachrit_erech_apaim":
                    if (!(OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("chanoka") || OpeningMenu.special_day.equals("to beav")||
                            OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("purim")||
                            OpeningMenu.special_day.equals("purim katan")|| OpeningMenu.special_day.equals("hol hamoed pessach")||
                            OpeningMenu.special_day.equals("hol hamoed sukkot")
                            || OpeningMenu.special_day.equals("yom yerushalem")|| OpeningMenu.special_day.equals("yom hazmaut")||
                            OpeningMenu.special_day.equals("erev sukkot") || OpeningMenu.special_day.equals("erev yom kippur")||
                            OpeningMenu.special_day.equals("erev rosh hashana")|| OpeningMenu.special_day.equals("isrohag sukkot")||
                            OpeningMenu.special_day.equals("isrochag pessach")|| OpeningMenu.special_day.equals("erev pessach") || OpeningMenu.special_day.equals("erev shavoot")|| OpeningMenu.special_day.equals("isrochag shavoot"))) {
                        fillText(R.raw.a_shachrit_lamenacheach_yancha, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_lamenacheach_yancha":
                    if (!(OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("to beshvat")|| OpeningMenu.special_day.equals("chanoka")||
                            OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("purim")||
                            OpeningMenu.special_day.equals("purim katan")|| OpeningMenu.special_day.equals("hol hamoed pessach")||
                            OpeningMenu.special_day.equals("hol hamoed sukkot")
                            || OpeningMenu.special_day.equals("yom yerushalem")|| OpeningMenu.special_day.equals("yom hazmaut")||
                            OpeningMenu.special_day.equals("erev sukkot") || OpeningMenu.special_day.equals("erev yom kippur")||
                            OpeningMenu.special_day.equals("erev rosh hashana")|| OpeningMenu.special_day.equals("isrohag sukkot")||
                            OpeningMenu.special_day.equals("isrochag pessach")|| OpeningMenu.special_day.equals("erev pessach"))) {
                        fillText(R.raw.a_shachrit_lamenacheach_yancha, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_hechi_kadish_no_ayt":
                    if (!(OpeningMenu.aseret_yemei_tshova)) {
                        fillText(R.raw.a_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ayt_hechi_kadish":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_hechi_kadish, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_yatom_kadish_ragil":
                    if (!(OpeningMenu.aseret_yemei_tshova)) {
                        fillText(R.raw.a_shachrit_yatom_kadish_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ayt_yatom_kadish":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_yatom_kadish, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_titkabal_kadish_ragil_achrei_amida":
                    if (OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals("hol " +
                            "hamoed pessach")|| OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_hechi_kadish_ragil_achrei_amida":
                    if (!(OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals("hol " +
                            "hamoed pessach")|| OpeningMenu.special_day.equals("hol hamoed sukkot")|| OpeningMenu.aseret_yemei_tshova)) {
                        fillText(R.raw.a_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ayt_titkabal_kadish":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_titkabal_kadish, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_titkabal_kadish_ragil":
                    if (!OpeningMenu.aseret_yemei_tshova) {
                        fillText(R.raw.a_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ayt_derabanan_kadish":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_derabanan_kadish, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_derabanan_kadish_ragil":
                    if (!OpeningMenu.aseret_yemei_tshova) {
                        fillText(R.raw.a_shachrit_derabanan_kadish_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_kria_batora":
                    if (OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals(
                            "thursday")|| OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals(
                            "hol hamoed pessach")|| OpeningMenu.special_day.equals("hol " +
                            "hamoed sukkot")|| OpeningMenu.special_day.equals("tisha b'av")|| OpeningMenu.special_day.equals("purim")  || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {
                        fillText(R.raw.a_shachrit_kria_batora, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_wich_maftir":
                    if (OpeningMenu.special_day.equals("hol hamoed pessach")){
                        fillText(R.raw.shachrit_pessach_kria_batora_maftir, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_which_kria_batora":
                    if (OpeningMenu.hebrew_date==30||OpeningMenu.hebrew_date==1)
                    {
                        fillText(R.raw.kria_batora_rosh_hodesh, byteArrayOutputStream, ll);
                        //a udio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    else if(OpeningMenu.special_day.equals("chanoka"))
                    {
                        if (OpeningMenu.kriat_hatora.equals("ner1")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_1, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.kriat_hatora.equals("ner2")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_2, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.kriat_hatora.equals("ner3")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_3, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.kriat_hatora.equals("ner4")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_4, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.kriat_hatora.equals("ner5")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_5, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.kriat_hatora.equals("ner6")) {
                            fillText(R.raw.kria_batora_rosh_hodesh, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                            fillText(R.raw.shachrit_kria_batora_chanoka_6, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.kriat_hatora.equals("ner7")) {
                            if(OpeningMenu.hebrew_date==1)
                            {
                                fillText(R.raw.kria_batora_rosh_hodesh, byteArrayOutputStream, ll);
                                //a udio_id_list.add(R.raw._);
                                //audio_index++;
                            }
                            fillText(R.raw.shachrit_kria_batora_chanoka_7, byteArrayOutputStream,
                                    ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.kriat_hatora.equals("ner8")) {
                            fillText(R.raw.shachrit_kria_batora_chanoka_8, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                    }
                    else if(OpeningMenu.special_day.equals("purim"))
                    {
                        fillText(R.raw.shachrit_kria_batora_purim, byteArrayOutputStream, ll);
                        //a udio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    else if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
                        if (OpeningMenu.hebrew_date==16) {
                            fillText(R.raw.shachrit_pessach_kria_batora_shor_o_keves, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.hebrew_date==17) {
                            fillText(R.raw.shachrit_pessach_kria_batora_kadesh_li, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.hebrew_date==18) {
                            if(OpeningMenu.day_of_week.equals("sunday")) {
                                fillText(R.raw.shachrit_pessach_kria_batora_kadesh_li, byteArrayOutputStream, ll);
                                //audio_id_list.add(R.raw._);
                                //audio_index++;
                            }
                            else{
                                fillText(R.raw.shachrit_pessach_kria_batora_im_kesef, byteArrayOutputStream, ll);
                                //audio_id_list.add(R.raw._);
                                //audio_index++;
                            }
                        }
                        if (OpeningMenu.hebrew_date==19) {
                            if(OpeningMenu.day_of_week.equals("monday")) {
                                fillText(R.raw.shachrit_pessach_kria_batora_im_kesef, byteArrayOutputStream, ll);
                                //audio_id_list.add(R.raw._);
                                //audio_index++;
                            }
                            else{
                                fillText(R.raw.shachrit_pessach_kria_batora_psol_leha, byteArrayOutputStream, ll);
                                //audio_id_list.add(R.raw._);
                                //audio_index++;
                            }
                        }
                        if (OpeningMenu.hebrew_date==20) {
                            fillText(R.raw.shachrit_pessach_kria_batora_vayedaber_hashem, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                    }
                    else if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        if (OpeningMenu.hebrew_date==16) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_2, byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.hebrew_date==17) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_3,
                                    byteArrayOutputStream, ll);
                            //a udio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.hebrew_date==18) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_4,
                                    byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.hebrew_date==19) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_5,
                                    byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.hebrew_date==20) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_6,
                                    byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        if (OpeningMenu.hebrew_date==21) {
                            fillText(R.raw.shachrit_kria_batora_hol_hamoed_sukkot_7,
                                    byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                    }
                    else if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {
                        fillText(R.raw.tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    else if (OpeningMenu.special_day.equals("tisha b'av")){
                        fillText(R.raw.shachrit_tisha_beav_kria_batora_everyone, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    else if (OpeningMenu.day_of_week.equals("monday")||OpeningMenu.day_of_week.equals("thursday")){
                        switch (OpeningMenu.kriat_hatora){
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
                    if (OpeningMenu.special_day.equals("tisha b'av")){
                        fillText(R.raw.a_before_haftara, byteArrayOutputStream, ll);
                        fillText(R.raw.shachrit_tisha_beav_haftara_everyone, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        fillText(R.raw.a_after_haftara, byteArrayOutputStream, ll);
                    }
                    if (OpeningMenu.special_day.equals("yom hazmaut")){
                        fillText(R.raw.shachrit_yom_hazmaut_haftara_everyone, byteArrayOutputStream, ll);
                        fillText(R.raw.shachrit_yom_hazmaut_after_hatara_tosafot, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_barcho_no_kria_batora":
                    if (!(OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals(
                            "thursday")|| OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals(
                            "hol hamoed pessach")|| OpeningMenu.special_day.equals("hol " +
                            "hamoed sukkot")|| !(OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")))) {//insert all the taniot
                        fillText(R.raw.a_shachrit_barcho_no_kria_batora, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "megilat_ester":
                    if (OpeningMenu.special_day.equals("purim")||OpeningMenu.special_day.equals(
                            "megilat ester")) {
                        fillText(R.raw.megilat_ester, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_s_mizmorim_achrei_megila":
                    fillText(R.raw.a_s_mizmorim_achrei_megila, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_rosh_hodesh_mosaf":
                    if (OpeningMenu.rosh_hodesh) {
                        fillText(R.raw.a_shachrit_rosh_hodesh_mosaf, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_rosh_hodesh_mosaf_yahid":
                    if (OpeningMenu.rosh_hodesh) {
                        fillText(R.raw.a_shachrit_rosh_hodesh_mosaf_yahid, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_yomtov_mosaf":
                    if (OpeningMenu.special_day.equals("hol hamoed pessach")||OpeningMenu.special_day.equals("hol hamoed sukkot") || OpeningMenu.special_day.equals("hoshana rba")) {
                        if(OpeningMenu.special_day.equals("hol hamoed pessach")){
                            fillText(R.raw.a_shachrit_hol_hamoed_pessach_mosaf, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        else {
                            fillText(R.raw.a_shachrit_hol_hamoed_sukkot_mosaf, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_1":
                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==16) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_1, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_2":
                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==17) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_2, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_3":
                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==18) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_3, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_4":
                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==19) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_4, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_5":
                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==20) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_5, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba":
                    if (OpeningMenu.special_day.equals("hoshana rba")) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_yomtov_hoshanaraba_kdosha_mosaf":
                    if (!OpeningMenu.special_day.equals("hol hamoed pessach") && !OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_yomtov_hoshanaraba_kdosha_mosaf, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_hol_hamoed_kdosha_mosaf":
                    if (OpeningMenu.special_day.equals("hol hamoed pessach") || OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_hol_hamoed_kdosha_mosaf, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot":
                    if (OpeningMenu.special_day.equals("hoshana rba")|| OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_leman_amitecha":
                    if ((OpeningMenu.special_day.equals("sukkot chag rishon") && (OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals("tuesday")|| OpeningMenu.day_of_week.equals("thursday")))||(OpeningMenu.hebrew_date==16&& OpeningMenu.day_of_week.equals("sunday"))) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_leman_amitecha, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_om_nechora":
                    if ((OpeningMenu.special_day.equals("sukkot chag rishon") && OpeningMenu.day_of_week.equals("saturday"))
                            ||(OpeningMenu.hebrew_date==17&& OpeningMenu.day_of_week.equals(
                            "saturday"))||(OpeningMenu.hebrew_date==19&& OpeningMenu.day_of_week.equals("saturday"))||(OpeningMenu.hebrew_date==20&& OpeningMenu.day_of_week.equals("saturday"))) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_om_nechora, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_even_shtia":
                    if ((OpeningMenu.hebrew_date==16&&(OpeningMenu.day_of_week.equals("tuesday")|| OpeningMenu.day_of_week.equals("wednesday")|| OpeningMenu.day_of_week.equals("friday")))||(OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("tuesday"))){
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_even_shtia, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_eeroch_shavi":
                    if ((OpeningMenu.hebrew_date==17&&(OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals("wednesday")|| OpeningMenu.day_of_week.equals("thursday")))||(OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("sunday"))) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_eeroch_shavi, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_om_ani_homa":
                    if ((OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("thursday"))){
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_om_ani_homa, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_el_lamosheot":
                    if ((OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("friday"))||(OpeningMenu.hebrew_date==19&&(OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals("wednesday")|| OpeningMenu.day_of_week.equals("friday")))) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_el_lamosheot, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_adon_hamoshia":
                    if (OpeningMenu.hebrew_date==20&&(OpeningMenu.day_of_week.equals("sunday")|| OpeningMenu.day_of_week.equals("tuesday")|| OpeningMenu.day_of_week.equals("thursday"))) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_adon_hamoshia, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_hoshana_raba_sheva_hapiutim":
                    if (OpeningMenu.special_day.equals("hoshana rba")) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_hoshana_raba_sheva_hapiutim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_cehoshata_elim":
                    if (!OpeningMenu.day_of_week.equals("saturday")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_cehoshata_elim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_cehoshata_adam":
                    if (OpeningMenu.day_of_week.equals("saturday")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_cehoshata_adam, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_hoshia_et_amecha":
                    if (!OpeningMenu.special_day.equals("hoshana rba")) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_hoshia_et_amecha, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_shir_shel_yom":
                    switch (OpeningMenu.day_of_week) {
                        case "sunday":
                            fillText(R.raw.a_shachrit_shir_shelyom_sunday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                            break;
                        case "monday":
                            fillText(R.raw.a_shachrit_shir_shelyom_monday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                            break;
                        case "tuesday":
                            fillText(R.raw.a_shachrit_shir_shelyom_tuesday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                            break;
                        case "wednesday":
                            fillText(R.raw.a_shachrit_shir_shelyom_wednesday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                            break;
                        case "thursday":
                            fillText(R.raw.a_shachrit_shir_shelyom_thursday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                            break;
                        case "friday":
                            fillText(R.raw.a_shachrit_shir_shelyom_friday, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                            break;
                    }
                    break;
                case "a_shachrit_rosh_hodesh_barchi_nafshi":
                    if (OpeningMenu.rosh_hodesh) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ledavid_ori":
                    if (OpeningMenu.hebrew_month.equals("elul") || (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date<=21)) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ledavid_ori, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                default:
                    if(func.matches("[A-Za-z0-9_]+")) return;
                    TextCreating(byteArrayOutputStream.toString(), func, ll, AshakenazShachritSound.this);
                    byteArrayOutputStream.reset();
                    break;
                //Toast.makeText(getApplicationContext(), func, Toast.LENGTH_SHORT).show();
//                    System.out.println(func);
            }
        }
        else {

            switch (func) {
                case "התחלת התפילה":
                case "ברכות השחר":
                case "ברוך שאמר":
                case "אשרי יושבי":
                case "קריאת שמע ובירכותיה":
                case "עמידה":
                case "אבינו מלכינו":
                case "תחנון":
                case "עלינו לשבח":
                case "הלל בדילוג":
                case "קריאת התורה":
                case "מוסף":
                case "הושענות":
                case "שיר של יום":
                case "לדוד ה' אורי וישעי":
                case "אשרי ובא לציון":
                case "סיום התפילה":
                    audio_index_jump_list.add(audio_index);
                    TextCreating(byteArrayOutputStream.toString(), func, ll, AshakenazShachritSound.this);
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
                    if (OpeningMenu.special_day.equals("tishaBeav")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_tfilin_tishabeav_msg, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_tfilin_tishabeav_msg_);
//                    audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_hol_hamoed_tfilin":
                    if (OpeningMenu.special_day.equals("hol hamoed pessach") || OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_hol_hamoed_tfilin, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw.a_shachrit_hol_hamoed_tfilin_);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_tisha_beav_aheasa_licolchorki":
                    if (OpeningMenu.special_day.equals("tishaBeav")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_tisha_beav_aheasa_licolchorki, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "shachrit_rosh_hodesh_krobanot":
                    if (OpeningMenu.rosh_hodesh) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.shachrit_rosh_hodesh_krobanot, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;


                case "a_shachrit_tachanoon_no_sheni_hamishi":
                    if ((!OpeningMenu.day_of_week.equals("monday")&&!OpeningMenu.day_of_week.equals(
                            "thursday")&&!OpeningMenu.day_of_week.equals("saturday"))&& OpeningMenu.no_tachanoon.equals("")) {
                        fillText(R.raw.a_shachrit_tachanoon_no_sheni_hamishi, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
//            case "a_shachrit_erech_apaim"://should check
//                if (!(OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("chanoka") ||(OpeningMenu.hebrew_month.equals("nissan") && OpeningMenu.hebrew_date==14)|| OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("purim")|| OpeningMenu.special_day.equals("purim katan")|| OpeningMenu.special_day.equals("hol hamoed pessach")|| OpeningMenu.special_day.equals("hol hamoed sukkot"))) {
//                    fillText(R.raw.a_shachrit_erech_apaim, byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw._);
//                    //audio_index++;
//                }
//                break;

                case "a_shachrit_hechi_kadish_no_ayt":
                    if (!(OpeningMenu.aseret_yemei_tshova)) {
                        fillText(R.raw.a_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ayt_hechi_kadish":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_hechi_kadish, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_yatom_kadish_ragil":
                    if (!(OpeningMenu.aseret_yemei_tshova)) {
                        fillText(R.raw.a_shachrit_yatom_kadish_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ayt_yatom_kadish":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_yatom_kadish, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_titkabal_kadish_ragil_achrei_amida":
                    if (OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals("hol " +
                            "hamoed pessach")|| OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_hechi_kadish_ragil_achrei_amida":
                    if (!(OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals("hol " +
                            "hamoed pessach")|| OpeningMenu.special_day.equals("hol hamoed sukkot")|| OpeningMenu.aseret_yemei_tshova)) {
                        fillText(R.raw.a_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ayt_titkabal_kadish":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_titkabal_kadish, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_titkabal_kadish_ragil":
                    if (!OpeningMenu.aseret_yemei_tshova) {
                        fillText(R.raw.a_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ayt_derabanan_kadish":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_derabanan_kadish, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_derabanan_kadish_ragil":
                    if (!OpeningMenu.aseret_yemei_tshova) {
                        fillText(R.raw.a_shachrit_derabanan_kadish_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_rosh_hodesh_mosaf":
                    if (OpeningMenu.rosh_hodesh) {
                        fillText(R.raw.a_shachrit_rosh_hodesh_mosaf, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;

                case "a_shachrit_birkot_hashahar_1":
                    audio_index++;
                    fillText(R.raw.a_shachrit_birkot_hashahar_1, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_birkot_hashahar_1_);
                    break;
                case "a_shachrit_birkot_hashahar_2":
                    audio_index++;
                    fillText(R.raw.a_shachrit_birkot_hashahar_2, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_birkot_hashahar_2_);
                    break;
                case "a_shachrit_barooch_sheamar_3":
                    audio_index++;
                    fillText(R.raw.a_shachrit_barooch_sheamar_3, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_barooch_sheamar_3_);
                    break;
                case "a_shachrit_yehi_cvod_4":
                    audio_index++;
                    fillText(R.raw.a_shachrit_yehi_cvod_4, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_yehi_cvod_4_);
                    break;
                case "a_shachrit_ashrei_ishtabach_5":
                    audio_index++;
                    fillText(R.raw.a_shachrit_ashrei_ishtabach_5, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ashrei_ishtabach_5_);
                    break;
                case "a_shachrit_kriat_shma_6":
                    audio_index++;
                    fillText(R.raw.a_shachrit_kriat_shma_6, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_kriat_shma_6_);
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
                    fillText(R.raw.a_shachrit_amida_17, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_17_);
                    break;
                case "a_shachrit_amida_18":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_18, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_18_);
                    break;
                case "a_shachrit_amida_19":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_19, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_19_);
                    break;
                case "a_shachrit_amida_20":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_20, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_20_);
                    break;
                case "a_shachrit_amida_21":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_21, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_21_);
                    break;
                case "a_shachrit_amida_22":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_22, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_22_);
                    break;
                case "a_shachrit_amida_23":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_23, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_23_);
                    break;
                case "a_shachrit_amida_24":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_24, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_24_);
                    break;
                case "a_shachrit_amida_25":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_25, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_25_);
                    break;

                case "a_shachrit_sound_26":
                    audio_index++;
                    fillText(R.raw.a_shachrit_sound_26, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_sound_26_);
                    break;

                case "a_shachrit_sound_27":
                    audio_index++;
                    fillText(R.raw.a_shachrit_sound_27, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_sound_27_);
                    break;


//                case "a_shachrit_sound_28_":
//                    audio_index++;
//
//                    audio_id_list.add(R.raw.a_shachrit_sound_28_);
//                    break;


                case "a_shachrit_sound_29":
                    audio_index++;
                    fillText(R.raw.a_shachrit_sound_29, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_sound_29_);
                    break;
                case "a_shachrit_sound_30":
                    audio_index++;
                    fillText(R.raw.a_shachrit_sound_30, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_sound_30_);
                    break;
                case "a_shachrit_sound_31":
                    audio_index++;
                    fillText(R.raw.a_shachrit_sound_31, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_sound_31_);
                    break;



                case "a_shachrit_shabat_psokei_dezimra":
                    if (OpeningMenu.special_day.equals("shabat")) {
                        fillText(R.raw.a_shachrit_shabat_psokei_dezimra, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_mizmor_letoda":
                    if ((!OpeningMenu.special_day.equals("hol hamoed pessach"))&&(!OpeningMenu.special_day.equals("erevPessach")) && (!OpeningMenu.special_day.equals("erevYomKipor")) && (!OpeningMenu.special_day.equals("shabat")) && (!OpeningMenu.special_day.equals("hol hamoed pessach"))) {
                        audio_index++;
                        fillText(R.raw.a_shachrit_mizmor_letoda, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_shachrit_mizmor_letoda_);
                    }
                    break;
                case "a_shacharit_shabat_nishmat_ishtabach":
                    if (OpeningMenu.special_day.equals("shabat")) {
                        fillText(R.raw.a_shachrit_shabat_nishmat_ishtabach, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_ishtabach_ragil":
                    if (!OpeningMenu.day_of_week.equals("saturday")) {//theres another days i geuss
                        audio_index++;
                        fillText(R.raw.a_shachrit_ishtabach_ragil, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_shachrit_ishtabach_ragil_);
                    }
                    break;
                case "a_shachrit_shir_hamalot_mimamakim":
                    if (OpeningMenu.aseret_yemei_tshova || OpeningMenu.special_day.equals("hoshanaRaba")) {
                        startRed(byteArrayOutputStream);
                        audio_index++;
                        fillText(R.raw.a_shachrit_shir_hamalot_mimamakim, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_shachrit_shir_hamalot_mimamakim_);
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ayt_zochreno":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        audio_index++;
                        fillText(R.raw.a_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_shachrit_ayt_zochreno_);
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
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        audio_index++;
                        fillText(R.raw.a_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_shachrit_ayt_mi_camocha_);
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_regular_ata_kadosh":
                    if (!OpeningMenu.aseret_yemei_tshova) {
                        audio_index++;
                        fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_shachrit_regular_ata_kadosh_);
                    }
                    break;
                case "a_shachrit_ayt_ata_kadosh":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        audio_index++;
                        fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_shachrit_ayt_ata_kadosh_);
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_kaich_birkat_hashanim":
                    if (!OpeningMenu.tal_matar) {
                        audio_index++;
                        fillText(R.raw.a_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_shachrit_kaich_birkat_hashanim_);
                    }
                    break;
                case "a_shachrit_horef_birkat_hashanim":
                    if (OpeningMenu.tal_matar) {
                        audio_index++;
                        fillText(R.raw.a_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_shachrit_horef_birkat_hashanim_);
                    }
                    break;
                case "a_shachrit_ayt_hashiva":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        audio_id_list.add(R.raw.a_shachrit_ayt_hashiva_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ragil_hashiva":
                    if (!OpeningMenu.aseret_yemei_tshova) {
                        audio_index++;
                        audio_id_list.add(R.raw.a_shachrit_ragil_hashiva_);
                        fillText(R.raw.a_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    }
                    break;
                case "a_shachrit_tanit_chibor_aneno_shliachchibor":
                    if (OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_tanit_chibor_aneno_shliachchibor, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_rosh_hodesh_yale_veyavo":
                    if (OpeningMenu.rosh_hodesh) {
                        startRed(byteArrayOutputStream);
                        audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_yale_veyavo_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_hol_hamoed_pesach_yale_veyavo":
                    if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
                        audio_id_list.add(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo_);
                        audio_index++;
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);

                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_hol_hamoed_sukkot_yale_veyavo":
                    if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        startRed(byteArrayOutputStream);
                        audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo,
                                byteArrayOutputStream, ll);

                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_chanoka_al_hanisim":
                    if (OpeningMenu.special_day.equals("chanoka")) {
                        audio_id_list.add(R.raw.a_shachrit_chanoka_al_hanisim_);
                        audio_index++;
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_purim_al_hanisim":
                    if (OpeningMenu.special_day.equals("purim")) {
                        audio_id_list.add(R.raw.a_shachrit_purim_al_hanisim_);
                        audio_index++;
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);

                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ayt_ochtov":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        audio_id_list.add(R.raw.a_shachrit_ayt_ochtov_);
                        audio_index++;
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);

                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ayt_besefer_haim":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        audio_id_list.add(R.raw.a_shachrit_ayt_besefer_haim_);
                        audio_index++;
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);

                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_elokai_nechor_ayt":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ayt_);
                        audio_index++;
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);

                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_elokai_nechor_ragil":
                    if (!OpeningMenu.aseret_yemei_tshova) {
                        audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ragil_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);

                    }
                    break;
                case "a_shachrit_hol_hamoed_sukkot_netilat_lolav":
                    if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {//what with other days
                        // in sukkot and hoshanaraba
                        audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_netilat_lolav_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_hol_hamoed_sukkot_netilat_lolav, byteArrayOutputStream, ll);
                    }
                    break;
                case "a_shachrit_halel_half":
                    if (OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals(
                            "hol hamoed pessach")|| OpeningMenu.special_day.equals("shvi shelpessach")) {
                        audio_id_list.add(R.raw.a_shachrit_halel_half_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_halel_half, byteArrayOutputStream, ll);

                    }
                    break;
                case "a_shachrit_halel_shalem":
                    if (OpeningMenu.special_day.equals(
                            "yom hazmaut")|| OpeningMenu.special_day.equals("yom yrushalem")|| OpeningMenu.special_day.equals("leil haseder")|| OpeningMenu.special_day.equals("shavoot")|| OpeningMenu.special_day.equals("hol hamoed sukkot")|| OpeningMenu.special_day.equals("hoshana rba")|| OpeningMenu.special_day.equals("simhat tora")|| OpeningMenu.special_day.equals("chanoka")) {
                        audio_id_list.add(R.raw.a_shachrit_halel_shalem_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_halel_shalem, byteArrayOutputStream, ll);

                    }
                    break;
                case "a_shachrit_rosh_hodesh_avraham_zaken":
                    if (OpeningMenu.rosh_hodesh) {
                        fillText(R.raw.a_shachrit_rosh_hodesh_avraham_zaken, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_tanit_chibor_avino_malkeno":
                    if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                        startRed(byteArrayOutputStream);
                        audio_id_list.add(R.raw.a_shachrit_tanit_chibor_avino_malkeno_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_tanit_chibor_avino_malkeno, byteArrayOutputStream, ll);

                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ayt_avino_malkeno":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        audio_id_list.add(R.raw.a_shachrit_ayt_avino_malkeno_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_ayt_avino_malkeno, byteArrayOutputStream, ll);
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_tachanoon_no_sheni_hamishi_yahid":
                    if ((!OpeningMenu.day_of_week.equals("monday")&&!OpeningMenu.day_of_week.equals(
                            "thursday")&&!OpeningMenu.day_of_week.equals("saturday"))&& OpeningMenu.no_tachanoon.equals("")) {
                        audio_id_list.add(R.raw.a_shachrit_tachanoon_no_sheni_hamishi_yahid_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_tachanoon_no_sheni_hamishi_yahid, byteArrayOutputStream, ll);

                    }
                    break;
                case "a_shachrit_tachanoon_sheni_hamishi":
                    if ((OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals(
                            "thursday"))&& OpeningMenu.no_tachanoon.equals("")) {
                        audio_id_list.add(R.raw.a_shachrit_tachanoon_sheni_hamishi_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_tachanoon_sheni_hamishi, byteArrayOutputStream, ll);

                    }
                    break;
                case "a_shachrit_erech_apaim":
                    if (!(OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("chanoka") || OpeningMenu.special_day.equals("to beav")||
                            OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("purim")||
                            OpeningMenu.special_day.equals("purim katan")|| OpeningMenu.special_day.equals("hol hamoed pessach")||
                            OpeningMenu.special_day.equals("hol hamoed sukkot")
                            || OpeningMenu.special_day.equals("yom yerushalem")|| OpeningMenu.special_day.equals("yom hazmaut")||
                            OpeningMenu.special_day.equals("erev sukkot") || OpeningMenu.special_day.equals("erev yom kippur")||
                            OpeningMenu.special_day.equals("erev rosh hashana")|| OpeningMenu.special_day.equals("isrohag sukkot")||
                            OpeningMenu.special_day.equals("isrochag pessach")|| OpeningMenu.special_day.equals("erev pessach") || OpeningMenu.special_day.equals("erev shavoot")|| OpeningMenu.special_day.equals("isrochag shavoot"))) {
                        fillText(R.raw.a_shachrit_erech_apaim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_lamenacheach_yancha":
                    if (!(OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("to beshvat")|| OpeningMenu.special_day.equals("chanoka")||
                            OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("purim")||
                            OpeningMenu.special_day.equals("purim katan")|| OpeningMenu.special_day.equals("hol hamoed pessach")||
                            OpeningMenu.special_day.equals("hol hamoed sukkot")
                            || OpeningMenu.special_day.equals("yom yerushalem")|| OpeningMenu.special_day.equals("yom hazmaut")||
                            OpeningMenu.special_day.equals("erev sukkot") || OpeningMenu.special_day.equals("erev yom kippur")||
                            OpeningMenu.special_day.equals("erev rosh hashana")|| OpeningMenu.special_day.equals("isrohag sukkot")||
                            OpeningMenu.special_day.equals("isrochag pessach")|| OpeningMenu.special_day.equals("erev pessach"))) {
                        audio_id_list.add(R.raw.a_shachrit_lamenacheach_yancha_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_lamenacheach_yancha, byteArrayOutputStream, ll);

                    }
                    break;
                case "a_shachrit_kria_batora":
                    if (OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals(
                            "thursday")|| OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals(
                            "hol hamoed pessach")|| OpeningMenu.special_day.equals("hol " +
                            "hamoed sukkot")|| OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {
                        fillText(R.raw.a_shachrit_kria_batora, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_barcho_no_kria_batora":
                    if (!(OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals(
                            "thursday")|| OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals(
                            "hol hamoed pessach")|| OpeningMenu.special_day.equals("hol " +
                            "hamoed sukkot")|| !(OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")))) {//insert all the taniot
                        fillText(R.raw.a_shachrit_barcho_no_kria_batora, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_rosh_hodesh_mosaf_yahid":
                    if (OpeningMenu.rosh_hodesh) {
                        fillText(R.raw.a_shachrit_rosh_hodesh_mosaf_yahid, byteArrayOutputStream, ll);
                    }
                    break;
                case "a_shachrit_yomtov_mosaf":
                    if (OpeningMenu.special_day.equals("hol hamoed pessach")||OpeningMenu.special_day.equals("hol hamoed sukkot") || OpeningMenu.special_day.equals("hoshana rba")) {
                        if(OpeningMenu.special_day.equals("hol hamoed pessach")){
                            fillText(R.raw.a_shachrit_hol_hamoed_pessach_mosaf, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                        else {
                            fillText(R.raw.a_shachrit_hol_hamoed_sukkot_mosaf, byteArrayOutputStream, ll);
                            //audio_id_list.add(R.raw._);
                            //audio_index++;
                        }
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_1":
                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==16) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_1, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_2":
                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==17) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_2, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_3":
                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==18) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_3, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_4":
                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==19) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_4, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_5":
                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==20) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_5, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba":
                    if (OpeningMenu.special_day.equals("hoshana rba")) {
                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_yomtov_hoshanaraba_kdosha_mosaf":
                    if (!OpeningMenu.special_day.equals("hol hamoed pessach") && !OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_yomtov_hoshanaraba_kdosha_mosaf, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_hol_hamoed_kdosha_mosaf":
                    if (OpeningMenu.special_day.equals("hol hamoed pessach") || OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_hol_hamoed_kdosha_mosaf, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot":
                    if (OpeningMenu.special_day.equals("hoshana rba")|| OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_leman_amitecha":
                    if ((OpeningMenu.special_day.equals("sukkot chag rishon") && (OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals("tuesday")|| OpeningMenu.day_of_week.equals("thursday")))||(OpeningMenu.hebrew_date==16&& OpeningMenu.day_of_week.equals("sunday"))) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_leman_amitecha, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_om_nechora":
                    if ((OpeningMenu.special_day.equals("sukkot chag rishon") && OpeningMenu.day_of_week.equals("saturday"))
                            ||(OpeningMenu.hebrew_date==17&& OpeningMenu.day_of_week.equals(
                            "saturday"))||(OpeningMenu.hebrew_date==19&& OpeningMenu.day_of_week.equals("saturday"))||(OpeningMenu.hebrew_date==20&& OpeningMenu.day_of_week.equals("saturday"))) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_om_nechora, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_even_shtia":
                    if ((OpeningMenu.hebrew_date==16&&(OpeningMenu.day_of_week.equals("tuesday")|| OpeningMenu.day_of_week.equals("wednesday")|| OpeningMenu.day_of_week.equals("friday")))||(OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("tuesday"))){
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_even_shtia, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_eeroch_shavi":
                    if ((OpeningMenu.hebrew_date==17&&(OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals("wednesday")|| OpeningMenu.day_of_week.equals("thursday")))||(OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("sunday"))) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_eeroch_shavi, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_om_ani_homa":
                    if ((OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("thursday"))){
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_om_ani_homa, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_el_lamosheot":
                    if ((OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("friday"))||(OpeningMenu.hebrew_date==19&&(OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals("wednesday")|| OpeningMenu.day_of_week.equals("friday")))) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_el_lamosheot, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_adon_hamoshia":
                    if (OpeningMenu.hebrew_date==20&&(OpeningMenu.day_of_week.equals("sunday")|| OpeningMenu.day_of_week.equals("tuesday")|| OpeningMenu.day_of_week.equals("thursday"))) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_adon_hamoshia, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_hoshana_raba_sheva_hapiutim":
                    if (OpeningMenu.special_day.equals("hoshana rba")) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_hoshana_raba_sheva_hapiutim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_cehoshata_elim":
                    if (!OpeningMenu.day_of_week.equals("saturday")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_cehoshata_elim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_cehoshata_adam":
                    if (OpeningMenu.day_of_week.equals("saturday")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_cehoshata_adam, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_sukkot_hoshanot_hoshia_et_amecha":
                    if (!OpeningMenu.special_day.equals("hoshana rba")) {
                        fillText(R.raw.a_shachrit_sukkot_hoshanot_hoshia_et_amecha, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_shir_shel_yom":
                    switch (OpeningMenu.day_of_week) {
                        case "sunday":
                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_sunday_);
                            audio_index++;
                            fillText(R.raw.a_shachrit_shir_shelyom_sunday, byteArrayOutputStream, ll);
                            break;
                        case "monday":
                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_monday_);
                            audio_index++;
                            fillText(R.raw.a_shachrit_shir_shelyom_monday, byteArrayOutputStream, ll);
                            break;
                        case "tuesday":
                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_tuesday_);
                            audio_index++;
                            fillText(R.raw.a_shachrit_shir_shelyom_tuesday, byteArrayOutputStream, ll);
                            break;
                        case "wednesday":
                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_wednesday_);
                            audio_index++;
                            fillText(R.raw.a_shachrit_shir_shelyom_wednesday, byteArrayOutputStream, ll);
                            break;
                        case "thursday":
                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_thursday_);
                            audio_index++;
                            fillText(R.raw.a_shachrit_shir_shelyom_thursday, byteArrayOutputStream, ll);
                            break;
                        case "friday":
                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_friday_);
                            audio_index++;
                            fillText(R.raw.a_shachrit_shir_shelyom_friday, byteArrayOutputStream, ll);
                            break;
                    }
                    break;
                case "a_shachrit_rosh_hodesh_barchi_nafshi":
                    if (OpeningMenu.rosh_hodesh) {
                        startRed(byteArrayOutputStream);
                        audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi, byteArrayOutputStream, ll);

                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ledavid_ori":
                    if (OpeningMenu.hebrew_month.equals("elul") || (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date<=21)) {
                        startRed(byteArrayOutputStream);
                        audio_id_list.add(R.raw.a_shachrit_ledavid_ori_);
                        audio_index++;
                        fillText(R.raw.a_shachrit_ledavid_ori, byteArrayOutputStream, ll);

                        stopRed(byteArrayOutputStream);
                    }
                    break;
                default:
                    if(func.matches("[A-Za-z0-9_]+")) return;
                    audio_index_jump_list.add(audio_index);
                    TextCreating(byteArrayOutputStream.toString(), func, ll, AshakenazShachritSound.this);
                    byteArrayOutputStream.reset();
                    break;
                    //Toast.makeText(getApplicationContext(), func, Toast.LENGTH_SHORT).show();
//                    System.out.println(func);
            }
        }
























































//            switch (func) {
//                case "לבישת ציצית":
//
//                case "ולמלשינים אל תהי תקווה":
//
//                case "הלל בדילוג":
//
//
//                case "התחלת התפילה":
//                case "ברכות השחר":
//                case "ברוך שאמר":
//                case "אשרי יושבי":
//                case "קריאת שמע ובירכותיה":
//                case "עמידה":
//                case "חזרת השץ":
//                case "אבינו מלכינו":
//                case "תחנון":
//                case "עלינו לשבח":
//                case "הלל":
//                case "קריאת התורה":
//                case "מוסף":
//                case "הפטרה":
//                case "הושענות":
//                case "שיר של יום":
//                case "לדוד ה' אורי וישעי":
//                case "אשרי ובא לציון":
//                case "מגילת אסתר":
//                case "חצי קדיש":
//                case "קדיש תתקבל":
//                case "קדיש":
//                    audio_index_jump_list.add(audio_index);
//                    TextCreating(byteArrayOutputStream.toString(), func, ll, AshakenazShachritSound.this);
//                    byteArrayOutputStream.reset();
//                    break;
//                case "סיום התפילה":
//                case "תיבת טקסט חדשה":
//                    audio_index_jump_list.remove(audio_index_jump_list.size()-1);
//                    audio_index_jump_list.add(audio_index);
//                    TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshakenazShachritSound.this);
//                    byteArrayOutputStream.reset();
//                    break;
//                case "blue":
//                    startBlue(byteArrayOutputStream);
//                    break;
//                case "red":
//                    startRed(byteArrayOutputStream);
//                    break;
//                case "black":
//                    stopRed(byteArrayOutputStream);
//                    break;
//
//
//                case "a_shachrit_tfilin_tishabeav_msg":
//                    if (OpeningMenu.special_day.equals("tishaBeav")) {
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_tfilin_tishabeav_msg, byteArrayOutputStream, ll);
////                    audio_id_list.add(R.raw.a_shachrit_tfilin_tishabeav_msg_);
////                    audio_index++;
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_birkot_hashahar_1":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_birkot_hashahar_1, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_birkot_hashahar_1_);
//                    break;
//                case "a_shachrit_birkot_hashahar_2":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_birkot_hashahar_2, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_birkot_hashahar_2_);
//                    break;
//                case "a_shachrit_barooch_sheamar_3":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_barooch_sheamar_3, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_barooch_sheamar_3_);
//                    break;
//                case "a_shachrit_yehi_cvod_4":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_yehi_cvod_4, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_yehi_cvod_4_);
//                    break;
//                case "a_shachrit_ashrei_ishtabach_5":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_ashrei_ishtabach_5, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_ashrei_ishtabach_5_);
//                    break;
//                case "a_shachrit_kriat_shma_6":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_kriat_shma_6, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_kriat_shma_6_);
//                    break;
//                case "a_shachrit_amida_7":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_7, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_7_);
//                    break;
//                case "a_shachrit_amida_8":
//                    audio_index++;
//                    audio_id_list.add(R.raw.a_shachrit_amida_8_);
//                    fillText(R.raw.a_shachrit_amida_8, byteArrayOutputStream, ll);
//                    break;
//                case "a_shachrit_amida_9_":
//                    audio_index++;
//                    audio_id_list.add(R.raw.a_shachrit_amida_9_);
//                    break;
//                case "a_shachrit_amida_10_":
//                    audio_index++;
//                    audio_id_list.add(R.raw.a_shachrit_amida_10_);
//                    break;
//                case "a_shachrit_amida_11_":
//                    audio_index++;
//                    audio_id_list.add(R.raw.a_shachrit_amida_11_);
//                    break;
//                case "a_shachrit_amida_12_":
//                    audio_index++;
//                    audio_id_list.add(R.raw.a_shachrit_amida_12_);
//                    break;
//                case "a_shachrit_amida_13":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_13, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_13_);
//                    break;
//                case "a_shachrit_amida_14":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_14, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_14_);
//                    break;
//                case "a_shachrit_amida_15":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_15, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_15_);
//                    break;
//                case "a_shachrit_amida_16":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_16, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_16_);
//                    break;
//                case "a_shachrit_amida_17_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_17, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_17_);
//                    break;
//                case "a_shachrit_amida_18_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_18, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_18_);
//                    break;
//                case "a_shachrit_amida_19_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_19, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_19_);
//                    break;
//                case "a_shachrit_amida_20_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_20, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_20_);
//                    break;
//                case "a_shachrit_amida_21_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_21, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_21_);
//                    break;
//                case "a_shachrit_amida_22_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_22, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_22_);
//                    break;
//                case "a_shachrit_amida_23_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_23, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_23_);
//                    break;
//                case "a_shachrit_amida_24_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_24, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_24_);
//                    break;
//                case "a_shachrit_amida_25_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_amida_25, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_amida_25_);
//                    break;
//
//                case "a_shachrit_sound_26_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_sound_26, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_sound_26_);
//                    break;
//
//                case "a_shachrit_sound_27_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_sound_27, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_sound_27_);
//                    break;
//
//
////                case "a_shachrit_sound_28_":
////                    audio_index++;
////
////                    audio_id_list.add(R.raw.a_shachrit_sound_28_);
////                    break;
//
//
//                case "a_shachrit_sound_29_":
//                    audio_index++;
//                    fillText(R.raw.a_shachrit_sound_29, byteArrayOutputStream, ll);
//                    audio_id_list.add(R.raw.a_shachrit_sound_29_);
//                    break;
//                case "a_shachrit_sound_30_":
//                    audio_index++;
//                    audio_id_list.add(R.raw.a_shachrit_sound_30_);
//                    break;
//                case "a_shachrit_sound_31_":
//                    audio_index++;
//                    audio_id_list.add(R.raw.a_shachrit_sound_31_);
//                    break;
//
//
//
//                case "a_shachrit_shabat_psokei_dezimra":
//                    if (OpeningMenu.special_day.equals("shabat")) {
//                        fillText(R.raw.a_shachrit_shabat_psokei_dezimra, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_mizmor_letoda":
//                    if ((!OpeningMenu.special_day.equals("hol hamoed pessach"))&&(!OpeningMenu.special_day.equals("erevPessach")) && (!OpeningMenu.special_day.equals("erevYomKipor")) && (!OpeningMenu.special_day.equals("shabat")) && (!OpeningMenu.special_day.equals("hol hamoed pessach"))) {
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_mizmor_letoda, byteArrayOutputStream, ll);
//                        audio_id_list.add(R.raw.a_shachrit_mizmor_letoda_);
//                    }
//                    break;
//                case "a_shacharit_shabat_nishmat_ishtabach":
//                    if (OpeningMenu.special_day.equals("shabat")) {
//                        fillText(R.raw.a_shachrit_shabat_nishmat_ishtabach, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_ishtabach_ragil":
//                    if (!OpeningMenu.day_of_week.equals("saturday")) {//theres another days i geuss
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_ishtabach_ragil, byteArrayOutputStream, ll);
//                        audio_id_list.add(R.raw.a_shachrit_ishtabach_ragil_);
//                    }
//                    break;
//                case "a_shachrit_shir_hamalot_mimamakim":
//                    if (OpeningMenu.aseret_yemei_tshova || OpeningMenu.special_day.equals("hoshanaRaba")) {
//                        startRed(byteArrayOutputStream);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_shir_hamalot_mimamakim, byteArrayOutputStream, ll);
//                        audio_id_list.add(R.raw.a_shachrit_shir_hamalot_mimamakim_);
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_ayt_zochreno":
//                    if (OpeningMenu.aseret_yemei_tshova) {
//                        startRed(byteArrayOutputStream);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
//                        audio_id_list.add(R.raw.a_shachrit_ayt_zochreno_);
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_kaich_morid_hatal":
//                    if (!OpeningMenu.mashiv_haroach) {
//                        fillText(R.raw.a_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_horef_mashiv":
//                    if (OpeningMenu.mashiv_haroach) {
//                        fillText(R.raw.a_shachrit_horef_mashiv, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_ayt_mi_camocha":
//                    if (OpeningMenu.aseret_yemei_tshova) {
//                        startRed(byteArrayOutputStream);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
//                        audio_id_list.add(R.raw.a_shachrit_ayt_mi_camocha_);
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_regular_ata_kadosh":
//                    if (!OpeningMenu.aseret_yemei_tshova) {
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
//                        audio_id_list.add(R.raw.a_shachrit_regular_ata_kadosh_);
//                    }
//                    break;
//                case "a_shachrit_ayt_ata_kadosh":
//                    if (OpeningMenu.aseret_yemei_tshova) {
//                        startRed(byteArrayOutputStream);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
//                        audio_id_list.add(R.raw.a_shachrit_ayt_ata_kadosh_);
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_kaich_birkat_hashanim":
//                    if (!OpeningMenu.tal_matar) {
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
//                        audio_id_list.add(R.raw.a_shachrit_kaich_birkat_hashanim_);
//                    }
//                    break;
//                case "a_shachrit_horef_birkat_hashanim":
//                    if (OpeningMenu.tal_matar) {
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
//                        audio_id_list.add(R.raw.a_shachrit_horef_birkat_hashanim_);
//                    }
//                    break;
//                case "a_shachrit_ayt_hashiva":
//                    if (OpeningMenu.aseret_yemei_tshova) {
//                        startRed(byteArrayOutputStream);
//                        audio_id_list.add(R.raw.a_shachrit_ayt_hashiva_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_ragil_hashiva":
//                    if (!OpeningMenu.aseret_yemei_tshova) {
//                        audio_index++;
//                        audio_id_list.add(R.raw.a_shachrit_ragil_hashiva_);
//                        fillText(R.raw.a_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
//                    }
//                    break;
//                case "a_shachrit_tanit_chibor_aneno_shliachchibor":
//                    if (OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_tanit_chibor_aneno_shliachchibor, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_rosh_hodesh_yale_veyavo":
//                    if (OpeningMenu.rosh_hodesh) {
//                        startRed(byteArrayOutputStream);
//                        audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_yale_veyavo_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_hol_hamoed_pesach_yale_veyavo":
//                    if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
//                        audio_id_list.add(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo_);
//                        audio_index++;
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
//
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_hol_hamoed_sukkot_yale_veyavo":
//                    if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
//                        startRed(byteArrayOutputStream);
//                        audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_hol_hamoed_sukkot_yale_veyavo,
//                                byteArrayOutputStream, ll);
//
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_chanoka_al_hanisim":
//                    if (OpeningMenu.special_day.equals("chanoka")) {
//                        audio_id_list.add(R.raw.a_shachrit_chanoka_al_hanisim_);
//                        audio_index++;
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_purim_al_hanisim":
//                    if (OpeningMenu.special_day.equals("purim")) {
//                        audio_id_list.add(R.raw.a_shachrit_purim_al_hanisim_);
//                        audio_index++;
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
//
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_ayt_ochtov":
//                    if (OpeningMenu.aseret_yemei_tshova) {
//                        audio_id_list.add(R.raw.a_shachrit_ayt_ochtov_);
//                        audio_index++;
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
//
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_ayt_besefer_haim":
//                    if (OpeningMenu.aseret_yemei_tshova) {
//                        audio_id_list.add(R.raw.a_shachrit_ayt_besefer_haim_);
//                        audio_index++;
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
//
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_elokai_nechor_ayt":
//                    if (OpeningMenu.aseret_yemei_tshova) {
//                        audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ayt_);
//                        audio_index++;
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
//
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_elokai_nechor_ragil":
//                    if (!OpeningMenu.aseret_yemei_tshova) {
//                        audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ragil_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
//
//                    }
//                    break;
//                case "a_shachrit_hol_hamoed_sukkot_netilat_lolav":
//                    if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {//what with other days
//                        // in sukkot and hoshanaraba
//                        audio_id_list.add(R.raw.a_shachrit_hol_hamoed_sukkot_netilat_lolav_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_hol_hamoed_sukkot_netilat_lolav, byteArrayOutputStream, ll);
//                    }
//                    break;
//                case "a_shachrit_halel_half":
//                    if (OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals(
//                            "hol hamoed pessach")|| OpeningMenu.special_day.equals("shvi shelpessach")) {
//                        audio_id_list.add(R.raw.a_shachrit_halel_half_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_halel_half, byteArrayOutputStream, ll);
//
//                    }
//                    break;
//                case "a_shachrit_halel_shalem":
//                    if (OpeningMenu.special_day.equals(
//                            "yom hazmaut")|| OpeningMenu.special_day.equals("yom yrushalem")|| OpeningMenu.special_day.equals("leil haseder")|| OpeningMenu.special_day.equals("shavoot")|| OpeningMenu.special_day.equals("hol hamoed sukkot")|| OpeningMenu.special_day.equals("hoshana rba")|| OpeningMenu.special_day.equals("simhat tora")|| OpeningMenu.special_day.equals("chanoka")) {
//                        audio_id_list.add(R.raw.a_shachrit_halel_shalem_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_halel_shalem, byteArrayOutputStream, ll);
//
//                    }
//                    break;
//                case "a_shachrit_rosh_hodesh_avraham_zaken":
//                    if (OpeningMenu.rosh_hodesh) {
//                        fillText(R.raw.a_shachrit_rosh_hodesh_avraham_zaken, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_tanit_chibor_avino_malkeno":
//                    if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
//                        startRed(byteArrayOutputStream);
//                        audio_id_list.add(R.raw.a_shachrit_tanit_chibor_avino_malkeno_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_tanit_chibor_avino_malkeno, byteArrayOutputStream, ll);
//
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_ayt_avino_malkeno":
//                    if (OpeningMenu.aseret_yemei_tshova) {
//                        startRed(byteArrayOutputStream);
//                        audio_id_list.add(R.raw.a_shachrit_ayt_avino_malkeno_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_ayt_avino_malkeno, byteArrayOutputStream, ll);
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_tachanoon_no_sheni_hamishi_yahid":
//                    if ((!OpeningMenu.day_of_week.equals("monday")&&!OpeningMenu.day_of_week.equals(
//                            "thursday")&&!OpeningMenu.day_of_week.equals("saturday"))&& OpeningMenu.no_tachanoon.equals("")) {
//                        audio_id_list.add(R.raw.a_shachrit_tachanoon_no_sheni_hamishi_yahid_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_tachanoon_no_sheni_hamishi_yahid, byteArrayOutputStream, ll);
//
//                    }
//                    break;
//                case "a_shachrit_tachanoon_sheni_hamishi":
//                    if ((OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals(
//                            "thursday"))&& OpeningMenu.no_tachanoon.equals("")) {
//                        audio_id_list.add(R.raw.a_shachrit_tachanoon_sheni_hamishi_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_tachanoon_sheni_hamishi, byteArrayOutputStream, ll);
//
//                    }
//                    break;
//                case "a_shachrit_erech_apaim":
//                    if (!(OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("chanoka") || OpeningMenu.special_day.equals("to beav")||
//                            OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("purim")||
//                            OpeningMenu.special_day.equals("purim katan")|| OpeningMenu.special_day.equals("hol hamoed pessach")||
//                            OpeningMenu.special_day.equals("hol hamoed sukkot")
//                            || OpeningMenu.special_day.equals("yom yerushalem")|| OpeningMenu.special_day.equals("yom hazmaut")||
//                            OpeningMenu.special_day.equals("erev sukkot") || OpeningMenu.special_day.equals("erev yom kippur")||
//                            OpeningMenu.special_day.equals("erev rosh hashana")|| OpeningMenu.special_day.equals("isrohag sukkot")||
//                            OpeningMenu.special_day.equals("isrochag pessach")|| OpeningMenu.special_day.equals("erev pessach") || OpeningMenu.special_day.equals("erev shavoot")|| OpeningMenu.special_day.equals("isrochag shavoot"))) {
//                        fillText(R.raw.a_shachrit_erech_apaim, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_lamenacheach_yancha":
//                    if (!(OpeningMenu.rosh_hodesh || OpeningMenu.special_day.equals("to beshvat")|| OpeningMenu.special_day.equals("chanoka")||
//                            OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("purim")||
//                            OpeningMenu.special_day.equals("purim katan")|| OpeningMenu.special_day.equals("hol hamoed pessach")||
//                            OpeningMenu.special_day.equals("hol hamoed sukkot")
//                            || OpeningMenu.special_day.equals("yom yerushalem")|| OpeningMenu.special_day.equals("yom hazmaut")||
//                            OpeningMenu.special_day.equals("erev sukkot") || OpeningMenu.special_day.equals("erev yom kippur")||
//                            OpeningMenu.special_day.equals("erev rosh hashana")|| OpeningMenu.special_day.equals("isrohag sukkot")||
//                            OpeningMenu.special_day.equals("isrochag pessach")|| OpeningMenu.special_day.equals("erev pessach"))) {
//                        audio_id_list.add(R.raw.a_shachrit_lamenacheach_yancha_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_lamenacheach_yancha, byteArrayOutputStream, ll);
//
//                    }
//                    break;
//                case "a_shachrit_kria_batora":
//                    if (OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals(
//                            "thursday")|| OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals(
//                            "hol hamoed pessach")|| OpeningMenu.special_day.equals("hol " +
//                            "hamoed sukkot")|| OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {
//                        fillText(R.raw.a_shachrit_kria_batora, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_barcho_no_kria_batora":
//                    if (!(OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals(
//                            "thursday")|| OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals(
//                            "hol hamoed pessach")|| OpeningMenu.special_day.equals("hol " +
//                            "hamoed sukkot")|| !(OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")))) {//insert all the taniot
//                        fillText(R.raw.a_shachrit_barcho_no_kria_batora, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_rosh_hodesh_mosaf_yahid":
//                    if (OpeningMenu.rosh_hodesh) {
//                        fillText(R.raw.a_shachrit_rosh_hodesh_mosaf_yahid, byteArrayOutputStream, ll);
//                    }
//                    break;
//                case "a_shachrit_yomtov_mosaf":
//                    if (OpeningMenu.special_day.equals("hol hamoed pessach")||OpeningMenu.special_day.equals("hol hamoed sukkot") || OpeningMenu.special_day.equals("hoshana rba")) {
//                        if(OpeningMenu.special_day.equals("hol hamoed pessach")){
//                            fillText(R.raw.a_shachrit_hol_hamoed_pessach_mosaf, byteArrayOutputStream, ll);
//                            //audio_id_list.add(R.raw._);
//                            //audio_index++;
//                        }
//                        else {
//                            fillText(R.raw.a_shachrit_hol_hamoed_sukkot_mosaf, byteArrayOutputStream, ll);
//                            //audio_id_list.add(R.raw._);
//                            //audio_index++;
//                        }
//                    }
//                    break;
//                case "s_shachrit_mosaf_korbanot_hol_hamoed_1":
//                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==16) {
//                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_1, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "s_shachrit_mosaf_korbanot_hol_hamoed_2":
//                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==17) {
//                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_2, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "s_shachrit_mosaf_korbanot_hol_hamoed_3":
//                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==18) {
//                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_3, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "s_shachrit_mosaf_korbanot_hol_hamoed_4":
//                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==19) {
//                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_4, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "s_shachrit_mosaf_korbanot_hol_hamoed_5":
//                    if (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date==20) {
//                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_5, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba":
//                    if (OpeningMenu.special_day.equals("hoshana rba")) {
//                        fillText(R.raw.s_shachrit_mosaf_korbanot_hol_hamoed_hoshana_raba, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_yomtov_hoshanaraba_kdosha_mosaf":
//                    if (!OpeningMenu.special_day.equals("hol hamoed pessach") && !OpeningMenu.special_day.equals("hol hamoed sukkot")) {
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_yomtov_hoshanaraba_kdosha_mosaf, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_hol_hamoed_kdosha_mosaf":
//                    if (OpeningMenu.special_day.equals("hol hamoed pessach") || OpeningMenu.special_day.equals("hol hamoed sukkot")) {
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_hol_hamoed_kdosha_mosaf, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot":
//                    if (OpeningMenu.special_day.equals("hoshana rba")|| OpeningMenu.special_day.equals("hol hamoed sukkot")) {
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot_leman_amitecha":
//                    if ((OpeningMenu.special_day.equals("sukkot chag rishon") && (OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals("tuesday")|| OpeningMenu.day_of_week.equals("thursday")))||(OpeningMenu.hebrew_date==16&& OpeningMenu.day_of_week.equals("sunday"))) {
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot_leman_amitecha, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot_om_nechora":
//                    if ((OpeningMenu.special_day.equals("sukkot chag rishon") && OpeningMenu.day_of_week.equals("saturday"))
//                            ||(OpeningMenu.hebrew_date==17&& OpeningMenu.day_of_week.equals(
//                            "saturday"))||(OpeningMenu.hebrew_date==19&& OpeningMenu.day_of_week.equals("saturday"))||(OpeningMenu.hebrew_date==20&& OpeningMenu.day_of_week.equals("saturday"))) {
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot_om_nechora, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot_even_shtia":
//                    if ((OpeningMenu.hebrew_date==16&&(OpeningMenu.day_of_week.equals("tuesday")|| OpeningMenu.day_of_week.equals("wednesday")|| OpeningMenu.day_of_week.equals("friday")))||(OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("tuesday"))){
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot_even_shtia, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot_eeroch_shavi":
//                    if ((OpeningMenu.hebrew_date==17&&(OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals("wednesday")|| OpeningMenu.day_of_week.equals("thursday")))||(OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("sunday"))) {
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot_eeroch_shavi, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot_om_ani_homa":
//                    if ((OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("thursday"))){
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot_om_ani_homa, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot_el_lamosheot":
//                    if ((OpeningMenu.hebrew_date==18&& OpeningMenu.day_of_week.equals("friday"))||(OpeningMenu.hebrew_date==19&&(OpeningMenu.day_of_week.equals("monday")|| OpeningMenu.day_of_week.equals("wednesday")|| OpeningMenu.day_of_week.equals("friday")))) {
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot_el_lamosheot, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot_adon_hamoshia":
//                    if (OpeningMenu.hebrew_date==20&&(OpeningMenu.day_of_week.equals("sunday")|| OpeningMenu.day_of_week.equals("tuesday")|| OpeningMenu.day_of_week.equals("thursday"))) {
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot_adon_hamoshia, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot_hoshana_raba_sheva_hapiutim":
//                    if (OpeningMenu.special_day.equals("hoshana rba")) {
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot_hoshana_raba_sheva_hapiutim, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot_cehoshata_elim":
//                    if (!OpeningMenu.day_of_week.equals("saturday")) {
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot_cehoshata_elim, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot_cehoshata_adam":
//                    if (OpeningMenu.day_of_week.equals("saturday")) {
//                        startRed(byteArrayOutputStream);
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot_cehoshata_adam, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_sukkot_hoshanot_hoshia_et_amecha":
//                    if (!OpeningMenu.special_day.equals("hoshana rba")) {
//                        fillText(R.raw.a_shachrit_sukkot_hoshanot_hoshia_et_amecha, byteArrayOutputStream, ll);
//                        //audio_id_list.add(R.raw._);
//                        //audio_index++;
//                    }
//                    break;
//                case "a_shachrit_shir_shel_yom":
//                    switch (OpeningMenu.day_of_week) {
//                        case "sunday":
//                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_sunday_);
//                            audio_index++;
//                            fillText(R.raw.a_shachrit_shir_shelyom_sunday, byteArrayOutputStream, ll);
//                            break;
//                        case "monday":
//                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_monday_);
//                            audio_index++;
//                            fillText(R.raw.a_shachrit_shir_shelyom_monday, byteArrayOutputStream, ll);
//                            break;
//                        case "tuesday":
//                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_tuesday_);
//                            audio_index++;
//                            fillText(R.raw.a_shachrit_shir_shelyom_tuesday, byteArrayOutputStream, ll);
//                            break;
//                        case "wednesday":
//                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_wednesday_);
//                            audio_index++;
//                            fillText(R.raw.a_shachrit_shir_shelyom_wednesday, byteArrayOutputStream, ll);
//                            break;
//                        case "thursday":
//                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_thursday_);
//                            audio_index++;
//                            fillText(R.raw.a_shachrit_shir_shelyom_thursday, byteArrayOutputStream, ll);
//                            break;
//                        case "friday":
//                            audio_id_list.add(R.raw.a_shachrit_shir_shelyom_friday_);
//                            audio_index++;
//                            fillText(R.raw.a_shachrit_shir_shelyom_friday, byteArrayOutputStream, ll);
//                            break;
//                    }
//                    break;
//                case "a_shachrit_rosh_hodesh_barchi_nafshi":
//                    if (OpeningMenu.rosh_hodesh) {
//                        startRed(byteArrayOutputStream);
//                        audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi, byteArrayOutputStream, ll);
//
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                case "a_shachrit_ledavid_ori":
//                    if (OpeningMenu.hebrew_month.equals("elul") || (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date<=21)) {
//                        startRed(byteArrayOutputStream);
//                        audio_id_list.add(R.raw.a_shachrit_ledavid_ori_);
//                        audio_index++;
//                        fillText(R.raw.a_shachrit_ledavid_ori, byteArrayOutputStream, ll);
//
//                        stopRed(byteArrayOutputStream);
//                    }
//                    break;
//                default:
//                    if(func.matches("[A-Za-z0-9_]+")) return;
//                    audio_index_jump_list.add(audio_index);
//                    TextCreating(byteArrayOutputStream.toString(), func, ll, AshakenazShachritSound.this);
//                    byteArrayOutputStream.reset();
//                    break;
//                    //Toast.makeText(getApplicationContext(), func, Toast.LENGTH_SHORT).show();
////                    System.out.println(func);
//            }
    }
}