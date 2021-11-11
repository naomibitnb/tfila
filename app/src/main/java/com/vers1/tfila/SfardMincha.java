package com.vers1.tfila;

        import android.annotation.SuppressLint;
        import android.media.MediaPlayer;
        import android.os.Build;
        import android.os.Bundle;
        import android.os.Handler;
        import android.text.Html;
        import android.view.Menu;
        import android.view.MenuInflater;
        import android.view.MenuItem;
        import android.view.View;
        import android.widget.LinearLayout;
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


public class SfardMincha extends TfilaText {

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sfard_mincha);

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
        centerTitle();
        text_views_title_list = new ArrayList<>();
        text_views_list_titles_views = new ArrayList<>();
        text_views_list = new ArrayList<>();
        audio_id_list = new ArrayList<>();
        audio_id_list2 = new ArrayList<>();

        audio_index_jump_list = new ArrayList<>();
        LinearLayout rl=(LinearLayout) findViewById(R.id.sm);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (ChooseMinyanYahid.minyan)
        {
            this.fillText(R.raw.s_mincha_cut, byteArrayOutputStream, ll);
        }
        else
        {
            this.fillText(R.raw.s_mincha_yahid, byteArrayOutputStream, ll);

            if (ChooseMinyanYahid.sound) {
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

        //audio_id_list.add(R.raw._);
        //audio_index++;
//        for (int i = current_audio_index; i < audio_id_list.size(); i++) {
//            player = MediaPlayer.create(this, audio_id_list.get(i));
    }
//    public void play(final View v) {
//        if (player == null) {
//            player = MediaPlayer.create(this, audio_id_list.get(current_audio_index));
//            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
//                @Override
//                public void onCompletion(MediaPlayer mp) {
//                    stopPlayer(v);
//                }
//            });
//        }
//        player.start();
//    }
//    public void pause(View v) {
//        if (player != null) {
//            player.pause();
//        }
//    }
//    public void stop(View v) {
//        current_audio_index= 0;
//        if (player != null) {
//            player.release();
//            player = null;
//            Toast.makeText(this, "MediaPlayer released", Toast.LENGTH_SHORT).show();
//        }
//    }
//    private void stopPlayer(View v) {
//        if (player != null) {
//            player.release();
//            player = null;
//            if (current_audio_index<(audio_id_list.size()-1))
//            {
//                current_audio_index++;
//                play(v);
//            }
//            else {
//                current_audio_index = 0;
//            }
//        }
//    }
//    @Override
//    protected void onStop() {
//        super.onStop();
//        if (player != null) {
//            player.release();
//            player = null;
//            Toast.makeText(this, "MediaPlayer released", Toast.LENGTH_SHORT).show();
//        }
//    }
    public void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                             LinearLayout ll) throws IOException {
        int begining_audio_index =  audio_index;
        switch (func) {
            case "סיום התפילה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, SfardMincha.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;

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
            case "a_ashrey":
                fillText(R.raw.a_ashrey, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_ashrey_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_ashrey_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_1":
                fillText(R.raw.s_amida_1, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_mincha_amida_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_mincha_amida_1_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_2":
                fillText(R.raw.s_amida_2, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_2_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_3":
                fillText(R.raw.s_amida_3, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_3_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_3_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_4_summer":
                fillText(R.raw.s_amida_4_summer, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_4_summer_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_4_summer_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_4_winter":
                fillText(R.raw.s_amida_4_winter, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_4_winter_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_4_winter_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_5":
                fillText(R.raw.s_amida_5, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_5_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_5_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_6":
                fillText(R.raw.s_amida_6, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_6_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_6_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_7":
                fillText(R.raw.s_amida_7, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_7_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_7_"+".mp3"));
                audio_index++;
            case "s_amida_8":
                fillText(R.raw.s_amida_8, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_8_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_8_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_9":
                fillText(R.raw.s_amida_9, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_9_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_9_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_10":
                fillText(R.raw.s_amida_10, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_10_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_10_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_11":
                fillText(R.raw.s_amida_11, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_11_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_11_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_12":
                fillText(R.raw.s_amida_12, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_12_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_12_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_13":
                fillText(R.raw.s_amida_13, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_13_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_13_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_14":
                fillText(R.raw.s_amida_14, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_14_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_14_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_15":
                fillText(R.raw.s_amida_15, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_15_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_15_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_16":
                fillText(R.raw.s_amida_16, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_16_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_16_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_17":
                fillText(R.raw.s_amida_17, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_17_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_17_"+".mp3"));
                audio_index++;
                break;
            case "s_amida_18":
                fillText(R.raw.s_amida_18, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.s_amida_18_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_amida_18_"+".mp3"));
                audio_index++;
                break;


            case "s_shacharit_end_4":
                fillText(R.raw.s_shacharit_end_4, byteArrayOutputStream, ll);
                audio_id_list.add(R.raw.a_shachrit_sound_30_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_sound_30_"+".mp3"));
                audio_index++;
                break;

            case "s_shachrit_hechi_kadish_no_ayt":
                if (!(OpeningMenu.aseret_yemei_tshova)) {
                    fillText(R.raw.s_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_ayt_hechi_kadish":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_hechi_kadish, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_zochreno":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_zochreno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_zochreno_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_kaich_morid_hatal":
                if (!OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.s_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);

                }
                break;
            case "s_shachrit_horef_mashiv":
                if (OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.s_shachrit_horef_mashiv, byteArrayOutputStream, ll);

                }
                break;
            case "s_shachrit_ayt_mi_camocha":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_ayt_mi_camocha_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_ayt_mi_camocha_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_regular_ata_kadosh":
                if (!OpeningMenu.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_regular_ata_kadosh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_regular_ata_kadosh_"+".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_ata_kadosh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_ata_kadosh_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_kaich_birkat_hashanim":
                if (!OpeningMenu.tal_matar) {
                    fillText(R.raw.s_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_kaich_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_kaich_birkat_hashanim_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_horef_birkat_hashanim":
                if (OpeningMenu.tal_matar) {
                    fillText(R.raw.s_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_horef_birkat_hashanim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_horef_birkat_hashanim_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_ayt_hashiva":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_ayt_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_ayt_hashiva_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_ragil_hashiva":
                if (!OpeningMenu.aseret_yemei_tshova) {
                    fillText(R.raw.s_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_ragil_hashiva_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_ragil_hashiva_"+".mp3"));
                    audio_index++;
                }
                break;
            case "a_mincha_tanit_chibor_aneno":
                if (OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_mincha_tanit_chibor_aneno, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_mincha_tanit_chibor_aneno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_mincha_tanit_chibor_aneno_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_tanit_chibor_aneno_shliachchibor":
                if (OpeningMenu.special_day.equals("tisha b'av") || OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_tanit_chibor_aneno_shliachchibor, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_rosh_hodesh_yale_veyavo":
                if (OpeningMenu.rosh_hodesh) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_rosh_hodesh_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_rosh_hodesh_yale_veyavo_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_hol_hamoed_pesach_yale_veyavo, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_hol_hamoed_pesach_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_hol_hamoed_pesach_yale_veyavo_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_hol_hamoed_sukkot_yale_veyavo_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_hol_hamoed_sukkot_yale_veyavo_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_chanoka_al_hanisim":
                if (OpeningMenu.special_day.equals("chanoka")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_chanoka_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_chanoka_al_hanisim_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_purim_al_hanisim":
                if (OpeningMenu.special_day.equals("purim")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_purim_al_hanisim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_purim_al_hanisim_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_ochtov":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_ochtov_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_ochtov_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_ayt_besefer_haim":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_ayt_besefer_haim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_ayt_besefer_haim_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ayt":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ayt_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_elokai_nechor_ayt_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ragil":
                if (!OpeningMenu.aseret_yemei_tshova) {
                    fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_elokai_nechor_ragil_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_elokai_nechor_ragil_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_tachanoon_nefilat_apaim":
                if (OpeningMenu.no_tachanoon.equals("")) {
                    fillText(R.raw.s_shachrit_tachanoon_nefilat_apaim, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_tachanoon_nefilat_apaim_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_tachanoon_nefilat_apaim_"+".mp3"));
                    audio_index++;
                }
                break;
            case "a_shachrit_tanit_chibor_avino_malkeno":
                if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_tanit_chibor_avino_malkeno, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_tanit_chibor_avino_malkeno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_tanit_chibor_avino_malkeno_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_avino_malkeno":
                if (OpeningMenu.aseret_yemei_tshova&&(!OpeningMenu.day_of_week.equals("friday"))) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_avino_malkeno, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ayt_avino_malkeno_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ayt_avino_malkeno_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_tachanoon_end_everyday":
                if (OpeningMenu.no_tachanoon.equals("")) {
                    fillText(R.raw.s_shachrit_tachanoon_end_everyday, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.s_shachrit_tachanoon_end_everyday_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"s_shachrit_tachanoon_end_everyday_"+".mp3"));
                    audio_index++;
                }
                break;
            case "s_shachrit_ayt_titkabal_kadish":
                if (OpeningMenu.aseret_yemei_tshova) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_titkabal_kadish, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_titkabal_kadish_ragil":
                if (!OpeningMenu.aseret_yemei_tshova) {
                    fillText(R.raw.s_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_yatom_kadish_ragil":
                if (!(OpeningMenu.aseret_yemei_tshova) && ChooseMinyanYahid.minyan) {
                    fillText(R.raw.s_shachrit_yatom_kadish_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_ayt_yatom_kadish":
                if (OpeningMenu.aseret_yemei_tshova && ChooseMinyanYahid.minyan) {
                    fillText(R.raw.s_shachrit_ayt_yatom_kadish, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_ledavid_ori":
                if (OpeningMenu.hebrew_month.equals("elul") || (OpeningMenu.hebrew_month.equals("tishrei") &&  OpeningMenu.hebrew_date<=21)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ledavid_ori, byteArrayOutputStream, ll);
                    audio_id_list.add(R.raw.a_shachrit_ledavid_ori_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_shachrit_ledavid_ori_"+".mp3"));
                    audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_mincha_tanit_chibor_kria_batora":
                if (OpeningMenu.special_day.equals("tisha b'av")||OpeningMenu.special_day.equals(
                        "tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
                    fillText(R.raw.s_mincha_tanit_chibor_kria_batora, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_mincha_which_kria_batora":
                if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {
                    fillText(R.raw.a_mincha_tanit_chibor_kria_batora, byteArrayOutputStream, ll);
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
            case "a_mincha_wich_haftara":
                if (OpeningMenu.special_day.equals("tisha b'av")){
                    fillText(R.raw.a_mincha_tisha_beav_haftara_kria_batora, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                else if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet")|| OpeningMenu.special_day.equals("17 tamuz")) {
                    fillText(R.raw.tanit_chibor_haftara, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            default:
                if(func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, SfardMincha.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if ((begining_audio_index != audio_index)&&!ChooseMinyanYahid.minyan) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, SfardMincha.this);
            byteArrayOutputStream.reset();
        }
    }
}