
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
        import androidx.appcompat.view.menu.MenuBuilder;

        import java.io.ByteArrayOutputStream;
        import java.io.IOException;
        import java.io.InputStream;
        import java.util.ArrayList;
        import java.util.Date;
        import java.util.List;


public class AshkenazMinchaSound extends TfilaSound {

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ashkenaz_mincha_sound);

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
        LinearLayout rl=(LinearLayout) findViewById(R.id.ashkenaz_mincha);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

        if(ChooseMinyanYahid.minyan){
            this.fillText(R.raw.a_mincha_cut, byteArrayOutputStream, ll);

        }
        else{
            this.fillText(R.raw.a_mincha_sound_cut, byteArrayOutputStream, ll);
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
        if(ChooseMinyanYahid.yahid) {
            switch (func) {
                case "אשרי יושבי":
                case "קריאת התורה":
                case "עמידה":
                case "אבינו מלכינו":
                case "תחנון":
                case "עלינו לשבח":
                    audio_index_jump_list.add(audio_index);
                    TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazMinchaSound.this);
                    byteArrayOutputStream.reset();
                    break;
                case "חצי קדיש":
                case "קדיש תתקבל":
                case "קדיש":
                case "סיום התפילה":
                    audio_index_jump_list.remove(audio_index_jump_list.size() - 1);
                    audio_index_jump_list.add(audio_index);
                    TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazMinchaSound.this);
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
//            case "a_mincha_tanit_chibor_no_tishabeav_kria_batora":
//                if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
//                    fillText(R.raw.a_mincha_tanit_chibor_no_tishabeav_kria_batora, byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw._);
//                    //audio_index++;
//                }
//                break;
                case "a_shachrit_sound_26":
                    audio_index++;
                    audio_id_list.add(R.raw.a_shachrit_sound_26_);
                    fillText(R.raw.a_shachrit_sound_26, byteArrayOutputStream, ll);

                    break;
                case "a_mincha_amida_1":
                    audio_index++;
                    audio_id_list.add(R.raw.a_mincha_amida_1_);
                    fillText(R.raw.a_mincha_amida_1, byteArrayOutputStream, ll);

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
                    fillText(R.raw.a_shachrit_amida_9, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_9_);
                    break;
                case "a_shachrit_amida_10":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_10, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_10_);
                    break;
                case "a_shachrit_amida_11":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_11, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_11_);
                    break;
                case "a_shachrit_amida_12":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_12, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_12_);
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
                case "a_mincha_amida_18_1":
                    audio_index++;
                    fillText(R.raw.a_mincha_amida_18_1, byteArrayOutputStream, ll);
//                audio_id_list.add(R.raw.a_mincha_amida_18_1_); TODO add sound file
                    break;
                case "a_mincha_amida_18_2":
                    audio_index++;
                    fillText(R.raw.a_mincha_amida_18_2, byteArrayOutputStream, ll);
//                audio_id_list.add(R.raw.a_mincha_amida_18_2_); TODO add sound file
                    break;
                case "a_shachrit_amida_19":
                    audio_index++;
                    fillText(R.raw.a_shachrit_amida_19, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_amida_19_);
                    break;
                case "a_mincha_tishabeav_amida_19":
                    if (OpeningMenu.special_day.equals("tisha b'av")) {
                        audio_index++;
                        fillText(R.raw.a_mincha_tishabeav_amida_19, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_mincha_tishabeav_amida_19_);
                    }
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
                case "a_shachrit_birkat_yerushalaim_tisha_beav":
                    if (OpeningMenu.special_day.equals("tisha b'av")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_birkat_yerushalaim_tisha_beav, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_birkat_yerushalaim_ragil":
                    if (!OpeningMenu.special_day.equals("tisha b'av")) {
                        fillText(R.raw.a_shachrit_birkat_yerushalaim_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_mincha_tanit_chibor_aneno":
                    if (OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet") || OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_mincha_tanit_chibor_aneno, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_mincha_tanit_chibor_aneno_);
                        audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_tanit_chibor_avino_malkeno":
                    if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("asara betevet") || OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_tanit_chibor_avino_malkeno, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_shachrit_tanit_chibor_avino_malkeno_);
                        audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_ayt_avino_malkeno":
                    if (OpeningMenu.aseret_yemei_tshova) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_avino_malkeno, byteArrayOutputStream, ll);
                        audio_id_list.add(R.raw.a_shachrit_ayt_avino_malkeno_);
                        audio_index++;
                        stopRed(byteArrayOutputStream);

                    }
                    break;
                case "a_shachrit_tachanoon_no_sheni_hamishi_yahid":
                    if (OpeningMenu.mincha_no_tachanoon.equals("")) {
                        fillText(R.raw.a_shachrit_tachanoon_no_sheni_hamishi_yahid, byteArrayOutputStream,
                                ll);
                        audio_id_list.add(R.raw.a_shachrit_tachanoon_no_sheni_hamishi_yahid_);
                        audio_index++;
                    }
                    break;
                case "a_shachrit_sound_30":
                    audio_index++;
                    fillText(R.raw.a_shachrit_sound_30, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_sound_30_);
                    break;
                default:
                    if(func.matches("[A-Za-z0-9_]+")) return;
                    audio_index_jump_list.add(audio_index);
                    TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazMinchaSound.this);
                    byteArrayOutputStream.reset();
                    break;
            }
        }
        else{

            switch (func) {
                case "אשרי יושבי":
                case "קריאת התורה":
                case "הפטרה":
                case "עמידה":
                case "חזרת השץ":
                case "אבינו מלכינו":
                case "תחנון":
                case "עלינו לשבח":
                case "סיום התפילה":
                    //audio_index_jump_list.add(audio_index);
                    TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazMinchaSound.this);
                    byteArrayOutputStream.reset();
                    break;
                case "חצי קדיש":
                case "קדיש תתקבל":
                case "קדיש":
                case "תיבת טקסט חדשה":
                    TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazMinchaSound.this);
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
                case "a_mincha_tanit_chibor_kria_batora":
                    if (OpeningMenu.special_day.equals("tisha b'av")||OpeningMenu.special_day.equals(
                            "tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                        fillText(R.raw.a_mincha_tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "e_shachrit_hachzarat_sefer_tora":
                    if (OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {
                        fillText(R.raw.e_shachrit_hachzarat_sefer_tora, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_mincha_which_kria_batora":
                    if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_mincha_tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    else if (OpeningMenu.special_day.equals("tisha b'av")){
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.mincha_tisha_beav_kria_batora_everyone, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_mincha_wich_haftara":
                    if (OpeningMenu.special_day.equals("tisha b'av")){
                        fillText(R.raw.a_before_haftara, byteArrayOutputStream, ll);
                        fillText(R.raw.a_mincha_tisha_beav_haftara_kria_batora, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        fillText(R.raw.a_after_haftara, byteArrayOutputStream, ll);
                    }
                    else if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {
                        fillText(R.raw.tanit_chibor_haftara, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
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
                case "a_shachrit_birkat_yerushalaim_tisha_beav":
                    if (OpeningMenu.special_day.equals("tisha b'av")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_birkat_yerushalaim_tisha_beav, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_shachrit_birkat_yerushalaim_ragil":
                    if (!OpeningMenu.special_day.equals("tisha b'av")) {
                        fillText(R.raw.a_shachrit_birkat_yerushalaim_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_mincha_tanit_chibor_aneno":
                    if (OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_mincha_tanit_chibor_aneno, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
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
                case "a_mincha_tanit_chibor_birkat_cohanim":
                    if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check no tushabeav
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_mincha_tanit_chibor_birkat_cohanim, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    break;
                case "a_mincha_tishabeav_birkat_cohanim":
                    if (OpeningMenu.special_day.equals("tisha b'av")) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_mincha_tishabeav_birkat_cohanim, byteArrayOutputStream, ll);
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
                    if (OpeningMenu.aseret_yemei_tshova&&(!OpeningMenu.day_of_week.equals("friday"))) {
                        startRed(byteArrayOutputStream);
                        fillText(R.raw.a_shachrit_ayt_avino_malkeno, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);

                    }
                    break;
                case "a_mincha_tahanoon":
                    if (OpeningMenu.mincha_no_tachanoon.equals("")) {
                        fillText(R.raw.a_mincha_tahanoon, byteArrayOutputStream, ll);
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
                case "a_shachrit_titkabal_kadish_ragil_achrei_amida":
                    if (OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals("hol " +
                            "hamoed pessach")|| OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                        fillText(R.raw.a_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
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
                case "a_shachrit_sound_26":
                    fillText(R.raw.a_shachrit_sound_26, byteArrayOutputStream, ll);
                    break;
                case "a_mincha_amida_1":
                    fillText(R.raw.a_mincha_amida_1, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_7":
                    fillText(R.raw.a_shachrit_amida_7, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_8":
                    fillText(R.raw.a_shachrit_amida_8, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_9":
                    fillText(R.raw.a_shachrit_amida_9, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_10":
                    fillText(R.raw.a_shachrit_amida_10, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_11":
                    fillText(R.raw.a_shachrit_amida_11, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_12":
                    fillText(R.raw.a_shachrit_amida_12, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_13":
                    fillText(R.raw.a_shachrit_amida_13, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_14":
                    fillText(R.raw.a_shachrit_amida_14, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_15":
                    fillText(R.raw.a_shachrit_amida_15, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_16":
                    fillText(R.raw.a_shachrit_amida_16, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_17":
                    fillText(R.raw.a_shachrit_amida_17, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_18":
                    fillText(R.raw.a_shachrit_amida_18, byteArrayOutputStream, ll);
                    break;
                case "a_mincha_amida_18_1":
                    fillText(R.raw.a_mincha_amida_18_1, byteArrayOutputStream, ll);
                    break;
                case "a_mincha_amida_18_2":
                    fillText(R.raw.a_mincha_amida_18_2, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_19":
                    fillText(R.raw.a_shachrit_amida_19, byteArrayOutputStream, ll);
                    break;
                case "a_mincha_tishabeav_amida_19":
                    if (OpeningMenu.special_day.equals("tisha b'av")) {
                        fillText(R.raw.a_mincha_tishabeav_amida_19, byteArrayOutputStream, ll);
                    }
                    break;
                case "a_shachrit_amida_20":
                    fillText(R.raw.a_shachrit_amida_20, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_21":
                    fillText(R.raw.a_shachrit_amida_21, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_22":
                    fillText(R.raw.a_shachrit_amida_22, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_23":
                    fillText(R.raw.a_shachrit_amida_23, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_24":
                    fillText(R.raw.a_shachrit_amida_24, byteArrayOutputStream, ll);
                    break;
                case "a_shachrit_amida_25":
                    fillText(R.raw.a_shachrit_amida_25, byteArrayOutputStream, ll);
                    break;


                case "a_shachrit_tachanoon_no_sheni_hamishi_yahid":
                    if (OpeningMenu.mincha_no_tachanoon.equals("")) {
                        fillText(R.raw.a_shachrit_tachanoon_no_sheni_hamishi_yahid, byteArrayOutputStream,
                                ll);
                    }
                    break;
                case "a_shachrit_sound_30":
                    fillText(R.raw.a_shachrit_sound_30, byteArrayOutputStream, ll);
                    break;
                default:
                    if(func.matches("[A-Za-z0-9_]+")) return;
                    audio_index_jump_list.add(audio_index);
                    TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazMinchaSound.this);
                    byteArrayOutputStream.reset();
                    break;
            }
        }
    }
}