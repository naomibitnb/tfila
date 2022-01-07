
package com.vers1.tfila;

        import android.annotation.SuppressLint;
        import android.graphics.Path;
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


public class AshkenazMenShalosh extends TfilaText {

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ashkenaz_men_shalosh);

        findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        findViewById(R.id.Play).setVisibility(View.VISIBLE);
        findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
        findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);
        setTitle(title);
        centerTitle();
        text_views_title_list = new ArrayList<>();
        text_views_list_titles_views = new ArrayList<>();
        text_views_list = new ArrayList<>();
        audio_id_list = new ArrayList<>();
        audio_index_jump_list = new ArrayList<>();
        LinearLayout rl=(LinearLayout) findViewById(R.id.amsh);
        sv = new ScrollView(this);
        sv.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
        LinearLayout ll = new LinearLayout(this);
        ll.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        ll.setOrientation(1);
        sv.addView(ll);
        rl.addView(sv);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.fillText(R.raw.a_men_shalosh, byteArrayOutputStream, ll);
//        //audio_id_list.add(R.raw.a_men_shalosh_);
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
                             LinearLayout ll) throws IOException {
        boolean wasSpecial = false;
        switch (func) {
            case "התחלת הברכה":
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, AshkenazMenShalosh.this);
                byteArrayOutputStream.reset();
                ++IDitemSelected;
                wasSpecial = true;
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
                    fillText(R.raw.a_men_shalosh_rosh_hodesh, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_men_shalosh_rosh_hodesh_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_men_shalosh_rosh_hodesh_"+".mp3"));
                    audio_index++;



                }
                break;
            case "a_men_shalosh_pessach":
                if (OpeningMenu.special_day.equals("hol hamoed pessach")) {
//                    //audio_id_list.add(R.raw.a_men_shalosh_pessach_);
                    audio_index++;
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_men_shalosh_pessach, byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_men_shalosh_pessach_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_men_shalosh_pessach_"+".mp3"));
                    audio_index++;



                }
                break;
            case "a_men_shalosh_sukkot":
                if (OpeningMenu.special_day.equals("hol hamoed sukkot")) {
                    startRed(byteArrayOutputStream);
                    fillText(R.raw.a_men_shalosh_sukkot,
                            byteArrayOutputStream, ll);
                    stopRed(byteArrayOutputStream);
                    //audio_id_list.add(R.raw.a_men_shalosh_sukkot_);
                    audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_men_shalosh_sukkot_"+".mp3"));
                    audio_index++;



                }
                break;
            case "a_men_shalosh_1":
                    fillText(R.raw.a_men_shalosh_1,
                            byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_men_shalosh_1_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_men_shalosh_1_"+".mp3"));
                audio_index++;



                break;
            case "a_men_shalosh_2":
                fillText(R.raw.a_men_shalosh_2,
                        byteArrayOutputStream, ll);
                //audio_id_list.add(R.raw.a_men_shalosh_2_);
                audio_id_list2.add(this.getAssets().openFd(hazan+"/"+"a_men_shalosh_2_"+".mp3"));
                audio_index++;


                break;
            default:
                if (func.matches("[A-Za-z0-9_]+")) return;
                audio_index_jump_list.add(audio_index);
                TextCreating(byteArrayOutputStream.toString(), func, ll, this);
                wasSpecial = true;

                break;
        }
        if(!wasSpecial){
            TextCreatingNoMenu(byteArrayOutputStream.toString(), func, ll, AshkenazMenShalosh.this);
            byteArrayOutputStream.reset();
        }

    }
}