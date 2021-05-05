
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


public class MarocoArvitSound extends AppCompatActivity implements PopupMenu.OnMenuItemClickListener {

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
        setContentView(R.layout.activity_maroco_arvit_sound);
        findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        findViewById(R.id.Play).setVisibility(View.VISIBLE);
        findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
        findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);
        setTitle(ChangeDates.chosen_date+" "+ ChangeDates.dayOfWeek+" "+ OpeningMenu.next_day_special_day+" "+ ((OpeningMenu.hebrew_date==29||OpeningMenu.hebrew_date==30)?"rosh hodesh":""));
        text_views_title_list = new ArrayList<>();
        text_views_list = new ArrayList<>();
        audio_id_list = new ArrayList<>();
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
        this.fillText(R.raw.m_arvit_sound_cut, byteArrayOutputStream, ll);
        //audio_id_list.add(R.raw._);
        //audio_index++;
//        for (int i = current_audio_index; i < audio_id_list.size(); i++) {
//            player = MediaPlayer.create(this, audio_id_list.get(i));

//        audio_id_list.add(R.raw.e_arvit_1);
        findViewById(R.id.Play).setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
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
    @RequiresApi(api = Build.VERSION_CODES.M)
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
                tv[0] = new TextView(MarocoArvitSound.this);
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
                tv[0] = new TextView(MarocoArvitSound.this);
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
            case "התחלת התפילה":
            case "שמע ישראל":
            case "עמידה":
            case "ויהי נעם":
            case "עלינו לשבח":
            case "סיום התפילה":
            case "ספירת העומר":
            case "מגילת אסתר":
            case "מזמורים":
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll);
                byteArrayOutputStream.reset();
                break;
            case "חצי קדיש":
            case "קדיש תתקבל":
            case "קדיש":
            case "תיבת טקסט חדשה":
                audio_index_jump_list.remove(audio_index_jump_list.size()-1);
                audio_index_jump_list.add(audio_index);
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
            case "a_shachrit_rosh_hodesh_barchi_nafshi":
                if (OpeningMenu.hebrew_date==29||OpeningMenu.hebrew_date==30) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_rosh_hodesh_barchi_nafshi_g_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_hechi_kadish":
                fillText(R.raw.e_shachrit_hechi_kadish, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "m_kadish_al_israel":
                fillText(R.raw.m_kadish_al_israel, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "e_shachrit_kaich_morid_hatal":
                if (!OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.e_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_kaich_morid_hatal_);
                    audio_index++;
                }
                break;
            case "e_shachrit_horef_mashiv":
                if (OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.e_shachrit_horef_mashiv, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_horef_mashiv_);
                    audio_index++;
                }
                break;
            case "a_shachrit_regular_ata_kadosh":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_regular_ata_kadosh_g_);
                    audio_index++;
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_ata_kadosh_g_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_arvit_atachonantano_mochei_shabat_yomtov":
                if (OpeningMenu.day_of_week.equals("saturday")||OpeningMenu.yom_tov) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_arvit_atachonantano_mochei_shabat_yomtov, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_kaich_birkat_hashanim":
                if (!OpeningMenu.arvit_tal_matar) {
                    fillText(R.raw.e_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_kaich_birkat_hashanim_);
                    audio_index++;
                }
                break;
            case "e_shachrit_horef_birkat_hashanim":
                if (OpeningMenu.arvit_tal_matar) {
                    fillText(R.raw.e_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_horef_birkat_hashanim_);
                    audio_index++;
                }
                break;
            case "e_shachrit_ayt_hashiva":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_ayt_hashiva_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_ragil_hashiva":
                if ((!(OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.e_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_ragil_hashiva_);
                    audio_index++;
                }
                break;
            case "m_shachrit_rosh_hodesh_yale_veyavo":
                if (OpeningMenu.hebrew_date==29||OpeningMenu.hebrew_date==30) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.m_shachrit_rosh_hodesh_yale_veyavo_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed pessach") || OpeningMenu.special_day.equals("leil haseder")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_hol_hamoed_pesach_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.m_shachrit_hol_hamoed_pesach_yale_veyavo_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")||OpeningMenu.special_day.equals("sukkot chag rishon")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.m_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_chanoka_al_hanisim":
                if (OpeningMenu.next_day_special_day.equals("chanoka")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.m_shachrit_chanoka_al_hanisim_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_purim_al_hanisim":
                if (OpeningMenu.next_day_special_day.equals("purim")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_ochtov":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_ochtov_g_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_ayt_besefer_haim":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.m_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.m_shachrit_ayt_besefer_haim_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_elokai_nechor_ayt":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_elokai_nechor_ayt_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_elokai_nechor_ragil":
                if ((!(OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.e_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "e_arvit_mochash_tosafot"://i should also check it is not in 6 days before yomtov
                if (OpeningMenu.day_of_week.equals("saturday")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_arvit_mochash_tosafot, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_arvit_mochash_tosafot_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "m_shachrit_titkabal_kadish":
                fillText(R.raw.m_shachrit_titkabal_kadish, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "e_shachrit_kadish_yehe_shlama":
                fillText(R.raw.e_shachrit_kadish_yehe_shlama, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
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

            case "e_arvit_purim_titkabal_kadish_no_titkabal":
                fillText(R.raw.e_shachrit_hechi_kadish, byteArrayOutputStream, ll);
                break;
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
            case "e_shachrit_ayt_mi_camocha":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_ayt_mi_camocha_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_shachrit_ayt_zochreno":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.e_shachrit_ayt_zochreno_);
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_arvit_1":
                audio_index++;
                audio_id_list.add(R.raw.e_arvit_1);
                break;
            case "m_arvit_2":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_2);
                break;
            case "m_arvit_3":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_3);
                break;
            case "m_arvit_4":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_4);
                break;
            case "m_arvit_5":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_5);
                break;
            case "m_arvit_6":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_6);
                break;
            case "m_arvit_7":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_7);
                break;
            case "m_arvit_8":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_8);
                break;
            case "m_arvit_9":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_9);
                break;
            case "m_arvit_10":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_10);
                break;
            case "m_arvit_11":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_11);
                break;
            case "m_arvit_12":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_12);
                break;
            case "m_arvit_13":
                audio_index++;
                audio_id_list.add(R.raw.m_arvit_13);
                break;



//          Need to add halel for yom hatzmaot
            case "wich_sfirat_haomer":

                //to fill
                break;
            default:
                //Toast.makeText(getApplicationContext(),func, Toast.LENGTH_SHORT).show();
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