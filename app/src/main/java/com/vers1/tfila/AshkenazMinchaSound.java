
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


public class AshkenazMinchaSound extends AppCompatActivity implements PopupMenu.OnMenuItemClickListener {
    MediaPlayer player;
    View vw;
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
        setContentView(R.layout.activity_ashkenaz_mincha_sound);

        findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        findViewById(R.id.Play).setVisibility(View.VISIBLE);
        findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
        findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);
        setTitle(ChangeDates.chosen_date+" "+ ChangeDates.dayOfWeek+" "+ OpeningMenu.special_day+" "+ (OpeningMenu.rosh_hodesh?"rosh hodesh":""));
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
        this.fillText(R.raw.a_mincha_sound_cut, byteArrayOutputStream, ll);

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
    @RequiresApi(api = Build.VERSION_CODES.M)
    public void play(final View v) {
        vw = v;
        if (player == null) {
            player = MediaPlayer.create(this, audio_id_list.get(current_audio_index));
            player.setPlaybackParams(player.getPlaybackParams().setSpeed(ControlSound.speed));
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
            if (current_audio_index<(audio_id_list.size()))//to check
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
                tv[0] = new TextView(AshkenazMinchaSound.this);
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
                tv[0] = new TextView(AshkenazMinchaSound.this);
                tv[0].setText(Html.fromHtml(text));
                tv[0].setTextSize(ControlLettersSize.size);
                ll.addView(tv[0]);
            }
        });
        return tv[0];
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
            case "עמידה":
            case "אבינו מלכינו":
            case "תחנון":
            case "עלינו לשבח":
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll);
                byteArrayOutputStream.reset();
                break;
            case "חצי קדיש":
            case "קדיש תתקבל":
            case "קדיש":
            case "סיום התפילה":
                audio_index_jump_list.remove(audio_index_jump_list.size()-1);
                audio_index_jump_list.add(audio_index);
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
//            case "a_mincha_tanit_chibor_no_tishabeav_kria_batora":
//                if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
//                    fillText(R.raw.a_mincha_tanit_chibor_no_tishabeav_kria_batora, byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw._);
//                    //audio_index++;
//                }
//                break;
            case "a_shachrit_sound_26_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_sound_26_);
                break;
            case "a_mincha_amida_1_":
                audio_index++;
                audio_id_list.add(R.raw.a_mincha_amida_1_);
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
            case "a_shachrit_amida_9_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_9_);
                break;
            case "a_shachrit_amida_10_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_10_);
                break;
            case "a_shachrit_amida_11_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_11_);
                break;
            case "a_shachrit_amida_12_":
                audio_index++;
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
            case "a_shachrit_amida_17_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_17_);
                break;
            case "a_shachrit_amida_18_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_18_);
                break;
            case "a_shachrit_amida_19_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_19_);
                break;
            case "a_mincha_tishabeav_amida_19_":
                if (OpeningMenu.special_day.equals("tisha b'av")) {
                    audio_index++;
                    audio_id_list.add(R.raw.a_mincha_tishabeav_amida_19_);
                }
                break;
            case "a_shachrit_amida_20_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_20_);
                break;
            case "a_shachrit_amida_21_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_21_);
                break;
            case "a_shachrit_amida_22_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_22_);
                break;
            case "a_shachrit_amida_23_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_23_);
                break;
            case "a_shachrit_amida_24_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_amida_24_);
                break;
            case "a_shachrit_amida_25_":
                audio_index++;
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
                if (OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_mincha_tanit_chibor_aneno, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_mincha_tanit_chibor_aneno_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_tanit_chibor_avino_malkeno":
                if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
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
            case "a_shachrit_sound_30_":
                audio_index++;
                audio_id_list.add(R.raw.a_shachrit_sound_30_);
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
            m.setOptionalIconsVisible(true);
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
        }
        else {
            stop(vw);
            sv.scrollTo(0, (int) text_views_list.get(id).getY());
            if (id==0)
            {
                current_audio_index = 0;
            }
            else {
                current_audio_index = audio_index_jump_list.get(id-1);
            }
            findViewById(R.id.Pause).setVisibility(View.GONE);
            findViewById(R.id.Play).setVisibility(View.VISIBLE);
        }
        return super.onOptionsItemSelected(item);
    }
    public boolean onPrepareOptionsMenu(Menu menu) {
        invalidateOptionsMenu();
//        if (ChooseMinyanYahid.minyan)
//        {
//            menu.findItem(R.id.hazan_icon).setVisible(false);
//        }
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