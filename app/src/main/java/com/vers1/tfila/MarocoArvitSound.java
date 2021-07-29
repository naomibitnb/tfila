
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


public class MarocoArvitSound extends TfilaSound {


    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maroco_arvit_sound);
        findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        findViewById(R.id.Play).setVisibility(View.VISIBLE);
        findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
        findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);
        setTitle(ChangeDates.chosen_date+" "+ ChangeDates.dayOfWeek+" "+ OpeningMenu.next_day_special_day_hebrew+" "+ ((OpeningMenu.hebrew_date==29||OpeningMenu.hebrew_date==30)?"rosh hodesh":""));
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
                TextCreating(byteArrayOutputStream.toString(), func, ll, MarocoArvitSound.this);
                byteArrayOutputStream.reset();
                break;
            case "חצי קדיש":
            case "קדיש תתקבל":
            case "קדיש":
            case "תיבת טקסט חדשה":
                audio_index_jump_list.remove(audio_index_jump_list.size()-1);
                audio_index_jump_list.add(audio_index);
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, MarocoArvitSound.this);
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
}