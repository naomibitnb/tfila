
package com.vers1.tfila;

import android.annotation.SuppressLint;
        import android.os.Build;
        import android.os.Bundle;
        import android.view.View;
        import android.widget.LinearLayout;
        import android.widget.ScrollView;

        import androidx.annotation.RequiresApi;

        import java.io.ByteArrayOutputStream;
        import java.util.ArrayList;


public class AshkenazBirkatHamazon extends TfilaText {

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ashkenaz_birkat_hamazon);

        findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        findViewById(R.id.Play).setVisibility(View.VISIBLE);
        findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
        findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);
        setTitle(title);
        centerTitle();
        text_views_title_list = new ArrayList<>();
        text_views_list = new ArrayList<>();
        audio_id_list = new ArrayList<>();
        audio_index_jump_list = new ArrayList<>();
        LinearLayout rl=(LinearLayout) findViewById(R.id.ab);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.fillText(R.raw.a_birkat_hamazon, byteArrayOutputStream, ll);
//        audio_id_list.add(R.raw.a_birkat_hamazon_);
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
            case "סיום התפילה":
            case "תיבת טקסט חדשה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazBirkatHamazon.this);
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
            case "a_shachrit_chanoka_al_hanisim":
                if (OpeningMenu.special_day.equals("chanoka")||OpeningMenu.next_day_special_day.equals("chanoka")) {
                    if(!OpeningMenu.next_day_special_day.equals("chanoka")){
                        fillText(R.raw.message_special_day_until_dark, byteArrayOutputStream, ll);
                    }
                    if(OpeningMenu.next_day_special_day.equals("chanoka")&&(!OpeningMenu.special_day.equals("chanoka"))){
                        fillText(R.raw.special_day_from_dark, byteArrayOutputStream, ll);
                    }
                    audio_id_list.add(R.raw.a_shachrit_chanoka_al_hanisim_);
                    audio_index++;
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_chanoka_al_hanisim, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_purim_al_hanisim":
                if (OpeningMenu.special_day.equals("purim")||OpeningMenu.next_day_special_day.equals("purim")) {
                    if(!OpeningMenu.next_day_special_day.equals("purim")){
                        fillText(R.raw.message_special_day_until_dark, byteArrayOutputStream, ll);
                    }
                    if(OpeningMenu.next_day_special_day.equals("purim")&&(!OpeningMenu.special_day.equals("purim"))){
                        fillText(R.raw.special_day_from_dark, byteArrayOutputStream, ll);
                    }
                    audio_id_list.add(R.raw.a_shachrit_purim_al_hanisim_);
                    audio_index++;
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_shachrit_purim_al_hanisim, byteArrayOutputStream, ll);

                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_shachrit_rosh_hodesh_yale_veyavo":
                if (OpeningMenu.rosh_hodesh|| OpeningMenu.hebrew_date==29) {
                    if(OpeningMenu.hebrew_date==29){
                        fillText(R.raw.special_day_from_dark, byteArrayOutputStream, ll);
                    }
                    if(OpeningMenu.hebrew_date==1){
                        fillText(R.raw.message_special_day_until_dark, byteArrayOutputStream, ll);
                    }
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
            case "neharot_bavel":
                if (OpeningMenu.no_tachanoon.equals("")) {
//                    audio_id_list.add(R.raw.neharot_bavel_);
                    audio_index++;
                    fillText(R.raw.neharot_bavel, byteArrayOutputStream, ll);

                }
                break;
            case "shir_hamalot"://the night before dont suits
                if (!OpeningMenu.no_tachanoon.equals("")) {
//                    audio_id_list.add(R.raw.shir_hamalot_);
                    audio_index++;
                    fillText(R.raw.shir_hamalot, byteArrayOutputStream, ll);
                }
                break;
            case "a_rosh_hodesh_harachaman":
                if (OpeningMenu.rosh_hodesh|| OpeningMenu.hebrew_date==29) {
                    if(OpeningMenu.hebrew_date==29){
                        fillText(R.raw.special_day_from_dark, byteArrayOutputStream, ll);
                    }
                    if(OpeningMenu.hebrew_date==1){
                        fillText(R.raw.message_special_day_until_dark, byteArrayOutputStream, ll);
                    }
                    startRed(byteArrayOutputStream);
//                    audio_id_list.add(R.raw.a_rosh_hodesh_harachaman_);
                    audio_index++;
                    fillText(R.raw.a_rosh_hodesh_harachaman, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_sukkot_harachaman":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
//                    audio_id_list.add(R.raw.a_sukkot_harachaman_);
                    audio_index++;
                    fillText(R.raw.a_sukkot_harachaman, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "a_magdil":
                if (!(OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals("hol " +
                        "hamoed pessach")|| OpeningMenu.special_day.equals("hol hamoed sukkot"))) {
                    //audio_id_list.add(R.raw.a_magdil_);
                    audio_index++;
                    fillText(R.raw.a_magdil, byteArrayOutputStream, ll);
                }
                break;
            case "a_yesh_mosaf_migdol"://the night before dont suits
                if (OpeningMenu.rosh_hodesh|| OpeningMenu.special_day.equals("hol " +
                        "hamoed pessach")|| OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    //audio_id_list.add(R.raw.a_yesh_mosaf_migdol_);
                    audio_index++;
                    fillText(R.raw.a_yesh_mosaf_migdol, byteArrayOutputStream, ll);
                }
                break;
            case "a_birkat_hamazon_1":
                    //audio_id_list.add(R.raw.a_yesh_mosaf_migdol_);
                    audio_index++;
                    if(getIntent().getStringExtra("nosach").equals("אשכנז")){
                        fillText(R.raw.a_birkat_hamazon_1, byteArrayOutputStream, ll);
                    }
                    else{
                        fillText(R.raw.s_birkat_hamazon_1, byteArrayOutputStream, ll);
                    }
                break;
            case "a_birkat_hamazon_2":
                //audio_id_list.add(R.raw.a_yesh_mosaf_migdol_);
                audio_index++;
                fillText(R.raw.a_birkat_hamazon_2, byteArrayOutputStream, ll);
                break;
            case "a_birkat_hamazon_3":
                //audio_id_list.add(R.raw.a_yesh_mosaf_migdol_);
                audio_index++;
                fillText(R.raw.a_birkat_hamazon_3, byteArrayOutputStream, ll);
                break;
            case "a_birkat_hamazon_4":
                //audio_id_list.add(R.raw.a_yesh_mosaf_migdol_);
                audio_index++;
                fillText(R.raw.a_birkat_hamazon_4, byteArrayOutputStream, ll);
                break;
            case "a_birkat_hamazon_5":
                //audio_id_list.add(R.raw.a_yesh_mosaf_migdol_);
                audio_index++;
                fillText(R.raw.a_birkat_hamazon_5, byteArrayOutputStream, ll);
                break;
            default:
                if (func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, this);
                byteArrayOutputStream.reset();
                break;
        }
    }
}