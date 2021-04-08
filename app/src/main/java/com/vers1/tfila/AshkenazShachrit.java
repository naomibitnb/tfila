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
import androidx.appcompat.view.menu.MenuBuilder;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class AshkenazShachrit extends AppCompatActivity implements PopupMenu.OnMenuItemClickListener {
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
    static boolean show_sound = false;

    int audio_index = 0;



    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ashkenaz_shachrit);
        findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        setTitle(ChangeDates.chosen_date+" "+ ChangeDates.dayOfWeek+" "+ OpeningMenu.special_day+" "+ (OpeningMenu.rosh_hodesh?"rosh hodesh":""));
        text_views_title_list = new ArrayList<>();
        text_views_list = new ArrayList<>();
        audio_id_list = new ArrayList<>();
        LinearLayout rl=(LinearLayout) findViewById(R.id.as);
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
            this.fillText(R.raw.a_a_shachrit_yahid_cut, byteArrayOutputStream, ll);
        }
        else
        {
            this.fillText(R.raw.a_a_shachrit_cut, byteArrayOutputStream, ll);
        }

                    //audio_id_list.add(R.raw._);
                    //audio_index++;
//        for (int i = current_audio_index; i < audio_id_list.size(); i++) {
//            player = MediaPlayer.create(this, audio_id_list.get(i));

        audio_id_list.add(R.raw.a_shachrit_birkot_hashaher_);
        findViewById(R.id.Play).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                findViewById(R.id.Play).setVisibility(View.GONE);
                findViewById(R.id.Pause).setVisibility(View.VISIBLE);
                play(v);
            }
        });
    }
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Choose your option");
        getMenuInflater().inflate(R.menu.example_menu, menu);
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
    public void play(final View v) {
        if (player == null) {
            player = MediaPlayer.create(this, audio_id_list.get(current_audio_index));
            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    stopPlayer(v);
                }
            });
        }
        player.start();
    }
    public void pause(View v) {
        if (player != null) {
            findViewById(R.id.Pause).setVisibility(View.GONE);
            findViewById(R.id.Play).setVisibility(View.VISIBLE);
            player.pause();
        }
    }
    public void stop(View v) {
        current_audio_index= 0;
        if (player != null) {
            player.release();
            player = null;
            Toast.makeText(this, "MediaPlayer released", Toast.LENGTH_SHORT).show();
        }
    }
    private void stopPlayer(View v) {
        if (player != null) {
            player.release();
            player = null;
            if (current_audio_index<(audio_id_list.size()-1))
            {
                current_audio_index++;
                play(v);
            }
            else {
                current_audio_index = 0;
                findViewById(R.id.Pause).setVisibility(View.GONE);
                findViewById(R.id.Play).setVisibility(View.VISIBLE);
            }
        }
    }
    @Override
    protected void onStop() {
        super.onStop();
        if (player != null) {
            player.release();
            player = null;
            Toast.makeText(this, "MediaPlayer released", Toast.LENGTH_SHORT).show();
        }
    }
    private Handler mHandler = new Handler();
    public TextView TextCreating(final String text, final String name, final LinearLayout ll) {
        final TextView[] tv = new TextView[1];
        mHandler.post(new Runnable() {
            @Override
            public void run() {
                tv[0] = new TextView(AshkenazShachrit.this);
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
                tv[0] = new TextView(AshkenazShachrit.this);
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

    public void startBlue(ByteArrayOutputStream byteArrayOutputStream) {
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
        byteArrayOutputStream.write('b');
        byteArrayOutputStream.write('l');
        byteArrayOutputStream.write('u');
        byteArrayOutputStream.write('e');
        byteArrayOutputStream.write('"');
        byteArrayOutputStream.write('>');
    }

    public void stopBlue(ByteArrayOutputStream byteArrayOutputStream) {
        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('/');
        byteArrayOutputStream.write('p');
        byteArrayOutputStream.write('>');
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
                case "a_shachrit_shabat_psokei_dezimra":
                    if (OpeningMenu.special_day.equals("shabat")) {
                        fillText(R.raw.a_shachrit_shabat_psokei_dezimra, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_mizmor_letoda":
                    if ((!OpeningMenu.special_day.equals("hol hamoed pessach"))&&(!OpeningMenu.special_day.equals("erevPessach")) && (!OpeningMenu.special_day.equals("erevYomKipor")) && (!OpeningMenu.special_day.equals("shabat")) && (!OpeningMenu.special_day.equals("hol hamoed pessach"))) {
                        fillText(R.raw.a_shachrit_mizmor_letoda, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shacharit_shabat_nishmat_ishtabach":
                    if (OpeningMenu.special_day.equals("shabat")) {
                        fillText(R.raw.a_shacharit_shabat_nishmat_ishtabach, byteArrayOutputStream, ll);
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
                    //audio_index_jump_list.add(audio_index);
                    TextCreating(byteArrayOutputStream.toString(), func, ll);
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
                case "a_shachrit_shabat_psokei_dezimra":
                    if (OpeningMenu.special_day.equals("shabat")) {
                        fillText(R.raw.a_shachrit_shabat_psokei_dezimra, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shachrit_mizmor_letoda":
                    if ((!OpeningMenu.special_day.equals("erevPessach")) && (!OpeningMenu.special_day.equals("erevYomKipor")) && (!OpeningMenu.special_day.equals("shabat")) && (!OpeningMenu.special_day.equals("hol hamoed pessach"))) {
                        fillText(R.raw.a_shachrit_mizmor_letoda, byteArrayOutputStream, ll);
                        //audio_id_list.add(R.raw._);
                        //audio_index++;
                    }
                    break;
                case "a_shacharit_shabat_nishmat_ishtabach":
                    if (OpeningMenu.special_day.equals("shabat")) {
                        fillText(R.raw.a_shacharit_shabat_nishmat_ishtabach, byteArrayOutputStream, ll);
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
                case "a_shachrit_rosh_hodesh_mosaf":
                    if (OpeningMenu.rosh_hodesh) {
                        fillText(R.raw.a_shachrit_rosh_hodesh_mosaf, byteArrayOutputStream, ll);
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
                    //Toast.makeText(getApplicationContext(), func, Toast.LENGTH_SHORT).show();
                    System.out.println(func);
            }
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
                while ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')||(Character.isDigit(c))) {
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

    @SuppressLint("RestrictedApi")
    public boolean onCreateOptionsMenu(Menu menu) {
        super.onCreateOptionsMenu(menu);
        int index = 0;
        for (TextView text : text_views_list) {
            MenuItem item = menu.add(0, index, 0, text_views_title_list.get(index));
            item.setIcon(R.drawable.ic_hazan_black);
            item.setShowAsActionFlags(MenuItem.SHOW_AS_ACTION_NEVER);
            index++;
        }
        if(menu instanceof MenuBuilder){
            MenuBuilder m = (MenuBuilder) menu;
            m.setOptionalIconsVisible(ChooseMinyanYahid.yahid);
        }
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.app_bar_menu, menu);
        return true;
    }
    @SuppressLint("RestrictedApi")
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id==R.id.hazan_icon)
        {
            findViewById(R.id.Play).setVisibility(View.VISIBLE);
            findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
            findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);

        }
        else {
            sv.scrollTo(0, (int) text_views_list.get(id).getY());
        }
        return super.onOptionsItemSelected(item);
    }
    public boolean onPrepareOptionsMenu(Menu menu) {
        invalidateOptionsMenu();
        if (ChooseMinyanYahid.minyan)
        {
            menu.findItem(R.id.hazan_icon).setVisible(false);
        }
        return super.onPrepareOptionsMenu(menu);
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