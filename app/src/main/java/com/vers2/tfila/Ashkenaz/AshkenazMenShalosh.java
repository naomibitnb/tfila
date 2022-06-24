
package com.vers2.tfila.Ashkenaz;

        import android.annotation.SuppressLint;
        import android.os.Bundle;
        import android.view.View;
        import android.widget.LinearLayout;
        import android.widget.ScrollView;


        import com.vers2.tfila.R;
        import com.vers2.tfila.TfilaText;
        import com.vers2.tfila.enums.SpecialDays;

        import java.io.ByteArrayOutputStream;
        import java.io.IOException;
        import java.util.ArrayList;


public class AshkenazMenShalosh extends TfilaText {

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        text_views_title_list = new ArrayList<>();
        text_views_list_titles_views = new ArrayList<>();
        text_views_list = new ArrayList<>();
        audio_id_list = new ArrayList<>();
        audio_index_jump_list = new ArrayList<>();
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.fillText(R.raw.a_men_shalosh, byteArrayOutputStream, ll);
        initNextPrevCallbacks();
        audio_paths_list.add(this.getFilesDir().getPath()+"assetpacks/"+hazan+"/2/2/assets/"+hazan + "/" + "blank_" + ".mp3");
        findViewById(R.id.Play).setOnClickListener(v -> {
            findViewById(R.id.Play).setVisibility(View.GONE);
            findViewById(R.id.Pause).setVisibility(View.VISIBLE);
            play(v);
        });
    }
    public void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                             LinearLayout ll) throws IOException {
        int begining_audio_index = audio_index;
        switch (func) {
            case "התחלת הברכה":
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazMenShalosh.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
            case "סיום התפילה":
            case "תיבת טקסט חדשה":
                TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazMenShalosh.this);
                ++IDitemSelected;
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
            case "a_men_shalosh_rosh_hodesh":
                if (datesFromTable.rosh_hodesh|| datesFromTable.hebrew_date==29) {
                    if(datesFromTable.hebrew_date==29){
                        if(app.info.zmanim.is_before_shkia()){
                            return;
                        }
                    }
                    if(datesFromTable.hebrew_date==1){
                        if(!app.info.zmanim.is_before_shkia()){
                            return;
                        }
                    }
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_men_shalosh_rosh_hodesh, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_men_shalosh_rosh_hodesh_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_men_shalosh_rosh_hodesh_"+".mp3");
                    audio_index++;
                }
                break;
            case "a_men_shalosh_pessach":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_PESSACH)) {
//                    //audio_id_list.add(R.raw.a_men_shalosh_pessach_);
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_men_shalosh_pessach, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_men_shalosh_pessach_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_men_shalosh_pessach_"+".mp3");
                    audio_index++;
                }
                break;
            case "a_men_shalosh_sukkot":
                if (datesFromTable.special_day.equals(SpecialDays.HOL_HAMOED_SUCCOT)) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_men_shalosh_sukkot,
                            byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_men_shalosh_sukkot_);
                    audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_men_shalosh_sukkot_"+".mp3");
                    audio_index++;
                }
                break;
            case "a_men_shalosh_1":
                    fillText(R.raw.a_men_shalosh_1,
                            byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_men_shalosh_1_);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_men_shalosh_1_"+".mp3");
                audio_index++;
                break;
            case "a_men_shalosh_2":
                fillText(R.raw.a_men_shalosh_2,
                        byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_men_shalosh_2_);
                audio_paths_list.add(this.getFilesDir().getPath()+"/assetpacks/"+hazan+"/2/2/assets/"+hazan+"/"+"a_men_shalosh_2_"+".mp3");
                audio_index++;
                break;
            default:
                if (func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                break;
        }
        if (begining_audio_index != audio_index) {
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazMenShalosh.this);
            byteArrayOutputStream.reset();
        }

    }
}