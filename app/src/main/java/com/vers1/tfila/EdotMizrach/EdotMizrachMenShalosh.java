package com.vers1.tfila.EdotMizrach;

        import android.annotation.SuppressLint;
        import android.os.Build;
        import android.os.Bundle;
        import android.view.View;
        import android.widget.LinearLayout;
        import android.widget.ScrollView;

        import androidx.annotation.RequiresApi;

        import com.vers1.tfila.OpeningMenu;
        import com.vers1.tfila.R;
        import com.vers1.tfila.TfilaText;

        import java.io.ByteArrayOutputStream;
        import java.io.IOException;


public class EdotMizrachMenShalosh extends TfilaText {

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.general_tfila_layout);
        LinearLayout rl = (LinearLayout) findViewById(R.id.tl);
        findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        findViewById(R.id.Play).setVisibility(View.VISIBLE);
        findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
        findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        initNextPrevCallbacks();
        this.fillText(R.raw.e_men_shalosh, byteArrayOutputStream, ll);
        try {
            audio_id_list2.add(this.getAssets().openFd(hazan + "/" + "blank_" + ".mp3"));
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
    @RequiresApi(api = Build.VERSION_CODES.O)
    public void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                             LinearLayout ll) {
        switch (func) {
            case "התחלת הברכה":
            case "ובנה ירושלים":
            case "הרחמן":
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, EdotMizrachMenShalosh.this);
                byteArrayOutputStream.reset();
                break;
            case "סיום התפילה":
            case "תיבת טקסט חדשה":
                audio_index_jump_list.remove(audio_index_jump_list.size()-1);
                audio_index_jump_list.add(audio_index);
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, EdotMizrachMenShalosh.this);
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
            case "e_men_shalosh_rosh_hodesh":
                if (OpeningMenu.rosh_hodesh|| OpeningMenu.hebrew_date==29) {
                    if(OpeningMenu.hebrew_date==29){
                        if(app.info.zmanim.is_before_shkia()){
                            return;
                        }
                    }
                    if(OpeningMenu.hebrew_date==1){
                        if(!app.info.zmanim.is_before_shkia()){
                            return;
                        }
                    }
                    startRed(byteArrayOutputStream);
//                    //audio_id_list.add(R.raw.e_men_shalosh_rosh_hodesh_);
                    audio_index++;
                    fillText(R.raw.e_men_shalosh_rosh_hodesh, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_men_shalosh_pessach":
                if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
//                    //audio_id_list.add(R.raw.e_men_shalosh_pessach_);
                    audio_index++;
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.e_men_shalosh_pessach, byteArrayOutputStream, ll);

                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_men_shalosh_sukkot":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
//                    //audio_id_list.add(R.raw.e_men_shalosh_sukkot_);
                    audio_index++;
                    fillText(R.raw.e_men_shalosh_sukkot,
                            byteArrayOutputStream, ll);

                    stopRed(byteArrayOutputStream);
                }
                break;
            case "e_men_shalosh_1":
                    fillText(R.raw.e_men_shalosh_1,
                            byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw.e_men_shalosh_sukkot_);
//                    audio_index++;
                break;
            case "e_men_shalosh_2":
                fillText(R.raw.e_men_shalosh_2,
                        byteArrayOutputStream, ll);
//                    //audio_id_list.add(R.raw.e_men_shalosh_sukkot_);
//                    audio_index++;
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