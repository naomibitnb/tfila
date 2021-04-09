package com.vers1.tfila;

        import android.annotation.SuppressLint;
        import android.media.MediaPlayer;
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
        import androidx.appcompat.app.AppCompatActivity;

        import java.io.ByteArrayOutputStream;
        import java.io.IOException;
        import java.io.InputStream;
        import java.util.ArrayList;
        import java.util.Date;
        import java.util.List;


public class MarocoMincha extends AppCompatActivity implements PopupMenu.OnMenuItemClickListener {
    MediaPlayer player;
    boolean stop;
    boolean Pause;
    MediaPlayer p;
    ScrollView sv;
    int texts_index = 0;
    Date sunday;
    Date monday;
    Date tuesday;
    Date wednesday;
    Date thursday;
    Date friday;
    Date saturday;
    int current_audio_index = 0;
    static List<String> text_views_title_list;
    static List<TextView> text_views_list;
    static List<Integer> audio_id_list;
    static List<Integer> audio_index_jump_list;

    int audio_index = 0;



    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maroco_mincha);

        setTitle(ChangeDates.chosen_date+" "+ ChangeDates.dayOfWeek+" "+ OpeningMenu.special_day+" "+ (OpeningMenu.rosh_hodesh?"rosh hodesh":""));
        text_views_title_list = new ArrayList<>();
        text_views_list = new ArrayList<>();
        audio_id_list = new ArrayList<>();
        LinearLayout rl=(LinearLayout) findViewById(R.id.em);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (ChooseMinyanYahid.yahid)
        {
            this.fillText(R.raw.m_mincha_cut, byteArrayOutputStream, ll);

        }
        else
        {
            this.fillText(R.raw.m_mincha_cut, byteArrayOutputStream, ll);

        }
    }
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Choose your option");
        getMenuInflater().inflate(R.menu.no_sound_menu, menu);
    }
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.option_1:
                Toast.makeText(this, "Option 1 selected", Toast.LENGTH_SHORT).show();
                return true;
            case R.id.option_2:
                Toast.makeText(this, "Option 2 selected", Toast.LENGTH_SHORT).show();
                return true;
            default:
                return super.onContextItemSelected(item);
        }
    }
    private Handler mHandler = new Handler();
    public TextView TextCreating(final String text, final String name, final LinearLayout ll) {
        final TextView[] tv = new TextView[1];
        mHandler.post(new Runnable() {
            @Override
            public void run() {
                tv[0] = new TextView(MarocoMincha.this);
                tv[0].setText(Html.fromHtml(text));
                tv[0].setTextSize(ControlLettersSize.size);
                ll.addView(tv[0]);
                text_views_list.add(tv[0]);
                text_views_title_list.add(name);
            }
        });
        return tv[0];
    }
    public TextView TextCreatingNoMenu(final String text, final String name,
                                       final LinearLayout ll) {
        final TextView[] tv = new TextView[1];
        mHandler.post(new Runnable() {
            @Override
            public void run() {
                tv[0] = new TextView(MarocoMincha.this);
                tv[0].setText(Html.fromHtml(text));
                tv[0].setTextSize(ControlLettersSize.size);
                ll.addView(tv[0]);
            }
        });
        return tv[0];
    }

    public void startRed(ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('p');
        byteArrayOutputStream.write(' ');
        byteArrayOutputStream.write('s');
        byteArrayOutputStream.write('t');
        byteArrayOutputStream.write('y');
        byteArrayOutputStream.write('l');
        byteArrayOutputStream.write('e');
        byteArrayOutputStream.write('=');
        byteArrayOutputStream.write('"');
        byteArrayOutputStream.write('c');
        byteArrayOutputStream.write('o');
        byteArrayOutputStream.write('l');
        byteArrayOutputStream.write('o');
        byteArrayOutputStream.write('r');
        byteArrayOutputStream.write(':');
        byteArrayOutputStream.write('r');
        byteArrayOutputStream.write('e');
        byteArrayOutputStream.write('d');
        byteArrayOutputStream.write('"');
        byteArrayOutputStream.write('>');
    }

    public void stopRed(ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('/');
        byteArrayOutputStream.write('p');
        byteArrayOutputStream.write('>');
    }


    public void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                             LinearLayout ll) {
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
                TextCreating(byteArrayOutputStream.toString(), func, ll);
                byteArrayOutputStream.reset();
                break;
            case "חצי קדיש":
            case "קדיש תתקבל":
            case "קדיש":
            case "תיבת טקסט חדשה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll);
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
            case "e_shachrit_hechi_kadish":
                fillText(R.raw.e_shachrit_hechi_kadish, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "e_shachrit_kaich_morid_hatal":
                if (!OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.e_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "e_shachrit_horef_mashiv":
                if (OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.e_shachrit_horef_mashiv, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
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
            case "e_shachrit_kaich_birkat_hashanim":
                if (!OpeningMenu.tal_matar) {
                    fillText(R.raw.e_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "e_shachrit_horef_birkat_hashanim":
                if (OpeningMenu.tal_matar) {
                    fillText(R.raw.e_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "e_shachrit_ayt_hashiva":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_ragil_hashiva":
                if (!OpeningMenu.aseret_yemei_tshova) {
                    fillText(R.raw.e_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "e_mincha_birkat_yerushalaim_tisha_beav":
                if (OpeningMenu.special_day.equals("tisha b'av")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_mincha_birkat_yerushalaim_tisha_beav, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_mincha_birkat_yerushalaim_ragil":
                if (!OpeningMenu.special_day.equals("tisha b'av")) {
                    fillText(R.raw.e_mincha_birkat_yerushalaim_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "e_shachrit_tanit_chibor_aneno":
                if (OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_tanit_chibor_aneno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_rosh_hodesh_yale_veyavo":
                if (OpeningMenu.rosh_hodesh) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_hol_hamoed_pesach_yale_veyavo,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_mincha_hol_hamoed_pessach_vayeromemoho":
                if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
                    fillText(R.raw.m_mincha_hol_hamoed_pessach_vayeromemoho,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_mincha_hol_hamoed_sukkot_shafteni":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_mincha_hol_hamoed_sukkot_shafteni,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_chanoka_al_hanisim":
                if (OpeningMenu.special_day.equals("chanoka")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_purim_al_hanisim":
                if (OpeningMenu.special_day.equals("purim")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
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
            case "m_shachrit_ayt_besefer_haim":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_elokai_nechor_ayt":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_elokai_nechor_ragil":
                if (!OpeningMenu.aseret_yemei_tshova) {
                    fillText(R.raw.e_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "e_shachrit_tanit_chibor_aneno_shliachchibor"://in tisha beav also in arvit
                if (OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_tanit_chibor_aneno_shliachchibor,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_ayt_avino_malkeno":
                if (OpeningMenu.aseret_yemei_tshova&&(!OpeningMenu.day_of_week.equals("friday"))) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_ayt_avino_malkeno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_yehi_shaem_no_tahanoon":
                if (!OpeningMenu.mincha_no_tachanoon.equals("")) {
                    fillText(R.raw.e_shachrit_yehi_shaem_no_tahanoon, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_mincha_tahanoon":
                if (OpeningMenu.mincha_no_tachanoon.equals("")) {
                    fillText(R.raw.m_mincha_tahanoon, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;

            case "m_mincha_tzum_gedalya_ad_matai":
                if(OpeningMenu.special_day.equals("tzom gedalya")){
                    fillText(R.raw.m_mincha_tzum_gedalya_ad_matai, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_mincha_asara_betevet_yegonai":
                if(OpeningMenu.special_day.equals("asara betevet")){
                    fillText(R.raw.m_mincha_asara_betevet_yegonai, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_mincha_tzum_ester_oyev_gavar":
                if(OpeningMenu.special_day.equals("tanit ester")){
                    fillText(R.raw.m_mincha_tzum_ester_oyev_gavar, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_mincha_17_tamuz_shtoofa_hatoofa":
                if(OpeningMenu.special_day.equals("17 tamuz")){
                    fillText(R.raw.m_mincha_17_tamuz_shtoofa_hatoofa, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;

            case "e_shachrit_titkabal_kadish_no_tachanoon":
                if (!OpeningMenu.mincha_no_tachanoon.equals("")) {
                    fillText(R.raw.m_shachrit_titkabal_kadish, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_shachrit_titkabal_kadish":
                fillText(R.raw.m_shachrit_titkabal_kadish, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "m_kadish_al_israel":
                fillText(R.raw.m_kadish_al_israel, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "aseret_yemei_tshova_ha":
                if (OpeningMenu.aseret_yemei_tshova) {
                    fillText(R.raw.aseret_yemei_tshova_ha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "e_mincha_no_friday_lamenacheach_benginot":
                if((!(OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")))&&!OpeningMenu.day_of_week.equals("friday")){
                    fillText(R.raw.e_mincha_no_friday_lamenacheach_benginot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "e_mincha_friday_geot_lavesh":
                if((!(OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")))&&OpeningMenu.day_of_week.equals("friday")){
                    fillText(R.raw.e_mincha_friday_geot_lavesh, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_mincha_shoov_meharon_apecha_sheni_hamishi_tzumot":
                if (OpeningMenu.special_day.equals("tisha b'av")  || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("17 tamuz")|| OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")||OpeningMenu.day_of_week.equals("monday")||OpeningMenu.day_of_week.equals("thursday")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_mincha_shoov_meharon_apecha_sheni_hamishi_tzumot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_mincha_tanit_chibor_no_ester_tfila_leani":
                if (OpeningMenu.special_day.equals("tisha b'av")  || OpeningMenu.special_day.equals("tzom gedalya") || (OpeningMenu.special_day.equals("asara betevet")&&(!OpeningMenu.day_of_week.equals("friday")))|| OpeningMenu.special_day.equals("17 tamuz")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_mincha_tanit_chibor_no_ester_tfila_leani, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_mincha_mizmor_ayelet_tzum_ester":
                if (OpeningMenu.special_day.equals("tanit ester")||OpeningMenu.special_day.equals("purim")){
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_mincha_mizmor_ayelet_tzum_ester, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_kadish_yehe_shlama":
                startRed(byteArrayOutputStream);
                fillText(R.raw.e_shachrit_kadish_yehe_shlama, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                stopRed(byteArrayOutputStream);
                break;
            case "m_mincha_tanit_chibor_kria_batora":
                if (OpeningMenu.special_day.equals("tisha b'av")||OpeningMenu.special_day.equals(
                        "tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                    fillText(R.raw.m_mincha_tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_mincha_erech_apaim":
                if (!(OpeningMenu.special_day.equals(
                        "tanit ester") || (OpeningMenu.day_of_week.equals(friday) && OpeningMenu.special_day.equals("asara betevet")))) {
                    fillText(R.raw.e_shachrit_erech_apaim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_mincha_yancha":
                if (!(OpeningMenu.special_day.equals(
                        "tanit ester") || (OpeningMenu.day_of_week.equals(friday) && OpeningMenu.special_day.equals("asara betevet")))) {
                    fillText(R.raw.a_shachrit_lamenacheach_yancha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_mincha_asara_betevet_friday_shir_hamalot":
                if (OpeningMenu.day_of_week.equals(friday) && OpeningMenu.special_day.equals("asara betevet")) {
                    fillText(R.raw.shir_hamalot, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "m_mincha_tanit_ester_lole_hashem":
                if (OpeningMenu.special_day.equals("tanit ester")) {
                    fillText(R.raw.m_mincha_tanit_ester_lole_hashem, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "e_shachrit_hachzarat_sefer_tora":
                fillText(R.raw.e_shachrit_hachzarat_sefer_tora, byteArrayOutputStream, ll);
                break;
            case "e_mincha_which_kria_batora":
                if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {
                    fillText(R.raw.tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                else if (OpeningMenu.special_day.equals("tisha b'av")){
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.mincha_tisha_beav_kria_batora_everyone, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_mincha_wich_haftara":
                if (OpeningMenu.special_day.equals("tisha b'av")||OpeningMenu.special_day.equals("tzom gedalya")){
                    fillText(R.raw.e_mincha_tisha_beav_haftara_kria_batora, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            default:
                //Toast.makeText(getApplicationContext(), func, Toast.LENGTH_SHORT).show();
//                System.out.println(func);
        }
    }

    public void fillText(int id_txt_file, ByteArrayOutputStream byteArrayOutputStream,
                         LinearLayout ll) {
        InputStream inputStream = getResources().openRawResource(id_txt_file);
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        int i;
        try {
            i = inputStream.read();
            while (i != -1) {
                char c = (char) i;
                String func = "";
                if (c == ':') {
                    byteArrayOutputStream.write(':');
                    i = inputStream.read();
                    c = (char) i;
                    if (c == ':') {
                        byteArrayOutputStream.write('<');
                        byteArrayOutputStream.write('b');
                        byteArrayOutputStream.write('r');
                        byteArrayOutputStream.write('>');
                        byteArrayOutputStream.write(' ');
                        byteArrayOutputStream.write('<');
                        byteArrayOutputStream.write('b');
                        byteArrayOutputStream.write('r');
                        byteArrayOutputStream.write('>');
                        i = inputStream.read();
                    }
                    continue;
                }
                if (c == '?') {
                    byteArrayOutputStream.write('<');
                    byteArrayOutputStream.write('b');
                    byteArrayOutputStream.write('r');
                    byteArrayOutputStream.write('>');
                    i = inputStream.read();
                    continue;
                }
                while ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                    func += c;
                    i = inputStream.read();
                    c = (char) i;
                    if (c == '_') {
                        func += c;
                        i = inputStream.read();
                        c = (char) i;
                    }
                    if (c == '(') {
                        i = inputStream.read();
                        i = inputStream.read();
                        c = (char) i;
                        cases_switch(func, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                        stopRed(byteArrayOutputStream);
                    }
                    continue;
                }
                if (c == '@') {
                    i = inputStream.read();
                    c = (char) i;
                    while(c!='@')
                    {
                        b.write(i);
                        i = inputStream.read();
                        c = (char) i;
                    }
                    cases_switch(b.toString(), byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    b.reset();
                    i = inputStream.read();
                    continue;
                }
                if (c == '<') {
                    byteArrayOutputStream.write(i);
                    i = inputStream.read();
                    c = (char) i;
                    while (c != '>') {
                        byteArrayOutputStream.write(i);
                        i = inputStream.read();
                        c = (char) i;
                    }
                    byteArrayOutputStream.write(i);
                    i = inputStream.read();
                    continue;
                }
                byteArrayOutputStream.write(i);
                i = inputStream.read();
            }
            inputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        int index = 0;
        for (TextView text : text_views_list) {
            MenuItem item = menu.add(0, index, 0, text_views_title_list.get(index));
            index++;
        }
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.no_sound_menu, menu);
//        MenuItem getItem = menu.findItem(R.id.get_item);
//        if (getItem != null) {
//            AppCompatButton button = (AppCompatButton) getItem.getActionView();
//            //Set a ClickListener, the text,
//            //the background color or something like that
//            button.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    PopupMenu popup = new PopupMenu(MarocoMincha.this, v);
//                    popup.setOnMenuItemClickListener(MarocoMincha.this);
//                    popup.inflate(R.menu.example_menu);
//                    popup.show();
//                }
//            });
//        }
        return true;
    }
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        sv.scrollTo(0, (int)text_views_list.get(id).getY());

        return super.onOptionsItemSelected(item);
    }


    @Override
    public boolean onMenuItemClick(MenuItem item) {
        Toast.makeText(this, "Selected Item: " +item.getTitle(), Toast.LENGTH_SHORT).show();
        switch (item.getItemId()) {
            case R.id.option_1:
                // do your code
                return true;
            case R.id.option_2:
                // do your code
                return true;
            default:
                return false;
        }
    }
}