package com.vers1.tfila;

        import androidx.annotation.RequiresApi;
        import androidx.appcompat.app.AppCompatActivity;

        import android.os.Build;
        import android.os.Bundle;

        import android.annotation.SuppressLint;
        import android.media.MediaPlayer;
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

        import java.io.ByteArrayOutputStream;
        import java.io.IOException;
        import java.io.InputStream;
        import java.util.ArrayList;
        import java.util.Date;
        import java.util.List;


public class SfardArvit extends TfilaText {


    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sfard_arvit);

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
        LinearLayout rl=(LinearLayout) findViewById(R.id.sa);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        //audio_id_list.add(R.raw._);
        //audio_index++;
//        for (int i = current_audio_index; i < audio_id_list.size(); i++) {
//            player = MediaPlayer.create(this, audio_id_list.get(i));

        setTextSettings(byteArrayOutputStream);
        if (ChooseMinyanYahid.minyan)
        {
            this.fillText(R.raw.s_arvit_cut, byteArrayOutputStream, ll);

        }
        else
        {
            this.fillText(R.raw.s_arvit_yahid, byteArrayOutputStream, ll);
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


        //audio_id_list.add(R.raw._);
        //audio_index++;
//        for (int i = current_audio_index; i < audio_id_list.size(); i++) {
//            player = MediaPlayer.create(this, audio_id_list.get(i));


//        findViewById(R.id.Play).setOnClickListener(new View.OnClickListener() {
//            public void onClick(View v) {
//                play(v);
//            }
//        });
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
                             LinearLayout ll) {
        switch (func) {
            case "התחלת התפילה":
            case "שמע ישראל":
            case "עמידה":
            case "ויהי נעם":
            case "עלינו לשבח":
            case "לדוד ה' אורי וישעי":
            case "סיום התפילה":
            case "ספירת העומר":
            case "מגילת אסתר":
            case "מזמורים":
                //audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, SfardArvit.this);
                byteArrayOutputStream.reset();
                break;
            case "חצי קדיש":
            case "קדיש תתקבל":
            case "קדיש":
            case "תיבת טקסט חדשה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, SfardArvit.this);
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

            case "s_amida_2":
                fillText(R.raw.s_amida_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_3":
                fillText(R.raw.s_amida_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_4_summer":
                fillText(R.raw.s_amida_4_summer, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_4_winter":
                fillText(R.raw.s_amida_4_winter, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_5":
                fillText(R.raw.s_amida_5, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_6":
                fillText(R.raw.s_amida_6, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_7":
                fillText(R.raw.s_amida_7, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_8":
                fillText(R.raw.s_amida_8, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_9":
                fillText(R.raw.s_amida_9, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_10":
                fillText(R.raw.s_amida_10, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_11":
                fillText(R.raw.s_amida_11, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_12":
                fillText(R.raw.s_amida_12, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_13":
                fillText(R.raw.s_amida_13, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_14":
                fillText(R.raw.s_amida_14, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_15":
                fillText(R.raw.s_amida_15, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_16":
                fillText(R.raw.s_amida_16, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_17":
                fillText(R.raw.s_amida_17, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_amida_18":
                fillText(R.raw.s_amida_18, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;

            case "s_arvit_1":
                fillText(R.raw.s_arvit_1, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_arvit_2":
                fillText(R.raw.s_arvit_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_arvit_3":
                fillText(R.raw.s_arvit_3, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_arvit_4":
                fillText(R.raw.s_arvit_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_arvit_5":
                fillText(R.raw.s_arvit_5, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;

            case "s_shacharit_end_4":
                fillText(R.raw.s_shacharit_end_4, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "s_shacharit_birkot_shma_yahid_2":
                fillText(R.raw.s_shacharit_birkot_shma_yahid_2, byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw._);
                //audio_index++;
                break;
            case "a_shachrit_ayt_zochreno":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_zochreno, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_kaich_morid_hatal":
                if (!OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.s_shachrit_kaich_morid_hatal, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_horef_mashiv":
                if (OpeningMenu.mashiv_haroach) {
                    fillText(R.raw.s_shachrit_horef_mashiv, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_ayt_mi_camocha":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_mi_camocha, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_regular_ata_kadosh":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_regular_ata_kadosh, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "a_shachrit_ayt_ata_kadosh":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ata_kadosh, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_arvit_atachonantano_mochei_shabat_yomtov":
                if (OpeningMenu.day_of_week.equals("saturday")||OpeningMenu.yom_tov) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_arvit_atachonantano_mochei_shabat_yomtov, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_kaich_birkat_hashanim":
                if (!OpeningMenu.arvit_tal_matar) {
                    fillText(R.raw.s_shachrit_kaich_birkat_hashanim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_horef_birkat_hashanim":
                if (OpeningMenu.arvit_tal_matar) {
                    fillText(R.raw.s_shachrit_horef_birkat_hashanim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_ayt_hashiva":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_hashiva, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_ragil_hashiva":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.s_shachrit_ragil_hashiva, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_rosh_hodesh_yale_veyavo":
                if (OpeningMenu.hebrew_date==29||OpeningMenu.hebrew_date==30) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_rosh_hodesh_yale_veyavo, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_hol_hamoed_pesach_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed pessach") || OpeningMenu.special_day.equals("leil haseder")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_hol_hamoed_pesach_yale_veyavo,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);

                }
                break;
            case "s_shachrit_hol_hamoed_sukkot_yale_veyavo":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")||OpeningMenu.special_day.equals("sukkot chag rishon")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_hol_hamoed_sukkot_yale_veyavo,
                            byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_chanoka_al_hanisim":
                if ((OpeningMenu.special_day.equals("chanoka")&& (OpeningMenu.next_day_special_day!=""))||(OpeningMenu.next_day_special_day.equals("chanoka"))) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_purim_al_hanisim":
                if (OpeningMenu.next_day_special_day.equals("purim")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_ayt_ochtov":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_ayt_ochtov, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_ayt_besefer_haim":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_besefer_haim, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ayt":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_elokai_nechor_ayt, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_elokai_nechor_ragil":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.a_shachrit_elokai_nechor_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_arvit_mochash_vihi_noam":
                if (OpeningMenu.day_of_week.equals("saturday")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_arvit_mochash_vihi_noam, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_hechi_kadish_no_ayt":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.s_shachrit_hechi_kadish_no_ayt, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_ayt_hechi_kadish":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_hechi_kadish, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_ayt_titkabal_kadish":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_titkabal_kadish, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "s_shachrit_titkabal_kadish_ragil":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.s_shachrit_titkabal_kadish_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_yatom_kadish_ragil":
                if (!((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29))) {
                    fillText(R.raw.s_shachrit_yatom_kadish_ragil, byteArrayOutputStream, ll);
                    //audio_id_list.add(R.raw._);
                    //audio_index++;
                }
                break;
            case "s_shachrit_ayt_yatom_kadish":
                if ((OpeningMenu.aseret_yemei_tshova&&OpeningMenu.hebrew_date!=10)||(OpeningMenu.hebrew_month.equals("elul") && OpeningMenu.hebrew_date == 29)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.s_shachrit_ayt_yatom_kadish, byteArrayOutputStream, ll);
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

            case "s_arvit_purim_titkabal_kadish_no_titkabal":
                fillText(R.raw.s_shachrit_titkabal_kadish_no_titkabal, byteArrayOutputStream, ll);
                break;
            case "arvit_veata_kadosh_purim_achrei_kriat_megila":
                fillText(R.raw.arvit_veata_kadosh_purim_achrei_kriat_megila, byteArrayOutputStream, ll);
                break;
            case "a_s_mizmorim_achrei_megila":
                fillText(R.raw.a_s_mizmorim_achrei_megila, byteArrayOutputStream, ll);
                break;
            case "s_sfirat_haomer":
                if (OpeningMenu.sfirat_haomer>0)
                {
                    fillText(R.raw.s_sfirat_haomer, byteArrayOutputStream, ll);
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
            default:
                if(func.matches("[A-Za-z0-9_]+")) return;
                TextCreating(byteArrayOutputStream.toString(), func, ll, SfardArvit.this);
                byteArrayOutputStream.reset();
                break;
        }
    }
}