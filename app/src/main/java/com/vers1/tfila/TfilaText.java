package com.vers1.tfila;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.Html;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.text.HtmlCompat;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import static java.lang.Character.isDigit;


public abstract class TfilaText extends AppCompatActivity {

    int NO_COMMENT = -1;
    int INVISIBLE_COMMENT = 0;
    int VISIBLE_COMMENT = 1;

    MediaPlayer player;
    ScrollView sv;
    int current_audio_index = 0;
    static List<String> text_views_title_list;
    static List<TextView> text_views_list;
    static List<Integer> audio_id_list;
    static List<Integer> audio_index_jump_list;
    String title =
            OpeningMenu.special_day_hebrew+" "+ (OpeningMenu.rosh_hodesh?"ראש חודש":"")+" "+
                    ChangeDates.day_Of_month_to_hebrew(OpeningMenu.hebrew_date)+" "+
                    ChangeDates.month_english_to_hebrew(OpeningMenu.hebrew_month)+
                    ChangeDates.day_Of_week_to_hebrew(ChangeDates.dayOfWeek);


    int audio_index = 0;

    int commentType = -1;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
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


    public void startColor(ByteArrayOutputStream byteArrayOutputStream,
                           String color){
        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('s');
        byteArrayOutputStream.write('p');
        byteArrayOutputStream.write('a');
        byteArrayOutputStream.write('n');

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

        for (int i = 0; i < color.length(); i++){
            byteArrayOutputStream.write(color.charAt(i));
        }

        byteArrayOutputStream.write('"');
        byteArrayOutputStream.write('>');
    }

    public void stopColor(ByteArrayOutputStream byteArrayOutputStream){
        endChunkFeature(byteArrayOutputStream);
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





    private Handler mHandler = new Handler();

    /**
     * will appear in the menu
     * @param text
     * @param name
     * @param ll
     * @param context
     * @return
     */
    public TextView TextCreating(final String text, final String name, final LinearLayout ll, final Context context) {
        final TextView[] tv = new TextView[1];
        tfilaApp app = (tfilaApp) getApplicationContext();
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);
        mHandler.post(new Runnable() {
            @Override
            public void run() {
                tv[0] = new TextView(context);
                tv[0].setText(Html.fromHtml(text));
//                tv[0].setText(HtmlCompat.fromHtml(html, HtmlCompat.FROM_HTML_MODE_LEGACY));
                tv[0].setTextSize( sp.getInt("text_size", 30));
//                tv[0].setTypeface(null, Typeface.BOLD);
                ll.addView(tv[0]);
                text_views_list.add(tv[0]);
                text_views_title_list.add(name);
            }
        });
        return tv[0];
    }

    /**
     *
     * @param text
     * @param name irrelevant TODO
     * @param ll
     * @param context
     * @return
     */
    public TextView TextCreatingNoMenu(final String text, final String name,
                                       final LinearLayout ll , final Context context) {
        final TextView[] tv = new TextView[1];
        tfilaApp app = (tfilaApp) getApplicationContext();
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);
        mHandler.post(new Runnable() {
            @Override
            public void run() {
                tv[0] = new TextView(context);
                tv[0].setText(Html.fromHtml(text));
                tv[0].setTextSize( sp.getInt("text_size", 30));
                ll.addView(tv[0]);
            }
        });
        return tv[0];
    }


    public abstract void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                                      LinearLayout ll);

    public void endChunkFeature(ByteArrayOutputStream byteArrayOutputStream){
        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('/');
        byteArrayOutputStream.write('s');
        byteArrayOutputStream.write('p');
        byteArrayOutputStream.write('a');
        byteArrayOutputStream.write('n');

        byteArrayOutputStream.write('>');
    }

    public void startInvisibleComment(ByteArrayOutputStream byteArrayOutputStream) throws IOException{

        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('s');
        byteArrayOutputStream.write('p');
        byteArrayOutputStream.write('a');
        byteArrayOutputStream.write('n');

        byteArrayOutputStream.write(' ');
        byteArrayOutputStream.write('s');
        byteArrayOutputStream.write('t');
        byteArrayOutputStream.write('y');
        byteArrayOutputStream.write('l');
        byteArrayOutputStream.write('e');
        byteArrayOutputStream.write('=');
        byteArrayOutputStream.write('"');
        byteArrayOutputStream.write('v');
        byteArrayOutputStream.write('i');
        byteArrayOutputStream.write('s');
        byteArrayOutputStream.write('i');
        byteArrayOutputStream.write('b');
        byteArrayOutputStream.write('i');
        byteArrayOutputStream.write('l');
        byteArrayOutputStream.write('i');
        byteArrayOutputStream.write('t');
        byteArrayOutputStream.write('y');

        byteArrayOutputStream.write(':');
        byteArrayOutputStream.write('h');
        byteArrayOutputStream.write('i');
        byteArrayOutputStream.write('d');
        byteArrayOutputStream.write('d');
        byteArrayOutputStream.write('e');
        byteArrayOutputStream.write('n');


        byteArrayOutputStream.write('"');
        byteArrayOutputStream.write('>');


    }

    public void stopInvisibleComment(ByteArrayOutputStream byteArrayOutputStream) throws IOException{
        endChunkFeature(byteArrayOutputStream);
    }


    private void startVisibleComment(ByteArrayOutputStream byteArrayOutputStream){

        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('/');
        byteArrayOutputStream.write('b');
        byteArrayOutputStream.write('>');

        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('i');
        byteArrayOutputStream.write('>');

        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('s');
        byteArrayOutputStream.write('m');
        byteArrayOutputStream.write('a');
        byteArrayOutputStream.write('l');
        byteArrayOutputStream.write('l');

        byteArrayOutputStream.write('>');

        startColor(byteArrayOutputStream, "gray");


    }

    private void stopVisibleComment(ByteArrayOutputStream byteArrayOutputStream){
        stopColor(byteArrayOutputStream);

        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('/');
        byteArrayOutputStream.write('s');
        byteArrayOutputStream.write('m');
        byteArrayOutputStream.write('a');
        byteArrayOutputStream.write('l');
        byteArrayOutputStream.write('l');
        byteArrayOutputStream.write('>');

        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('/');
        byteArrayOutputStream.write('i');
        byteArrayOutputStream.write('>');

        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('b');
        byteArrayOutputStream.write('>');
    }

    public void handleSidurVisibleComments(ByteArrayOutputStream byteArrayOutputStream,
                                          InputStream inputStream) throws IOException {
        startVisibleComment(byteArrayOutputStream);
        int i = inputStream.read();
        char c = (char) i;
        while (c != 't') {
            byteArrayOutputStream.write(i);
            i = inputStream.read();
            c = (char) i;
        }
        stopVisibleComment(byteArrayOutputStream);
        inputStream.read();

    }


    public void handleComment(ByteArrayOutputStream byteArrayOutputStream,
                             InputStream inputStream, char num) throws IOException {


        switch (num){
            case '0':
                if(commentType==NO_COMMENT){
                    startInvisibleComment(byteArrayOutputStream);
                    commentType = INVISIBLE_COMMENT;
                }
                else{
                    stopInvisibleComment(byteArrayOutputStream);
                    commentType =NO_COMMENT;
                }
                break;
            case '1':
                if(commentType==NO_COMMENT){
                    startVisibleComment(byteArrayOutputStream);
                    commentType = VISIBLE_COMMENT;
                }
                else{
                    stopVisibleComment(byteArrayOutputStream);
                    commentType =NO_COMMENT;
                }
                break;
            case '2':
            case '3':
        }
    }


    public int handleBlankLine(ByteArrayOutputStream byteArrayOutputStream,
                                 InputStream inputStream) throws IOException {
        byteArrayOutputStream.write(':');
        int i = inputStream.read();
        char c = (char) i;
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
        return i;
    }

    public int handleNewLine(ByteArrayOutputStream byteArrayOutputStream,
                                InputStream inputStream) throws IOException {
        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('b');
        byteArrayOutputStream.write('r');
        byteArrayOutputStream.write('>');
        return inputStream.read();
    }

    public int handleStrudel(ByteArrayOutputStream byteArrayOutputStream,
                                  InputStream inputStream, LinearLayout ll) throws IOException {
        int i = inputStream.read();
        char c = (char) i;
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        while(c!='@')
        {
            b.write(i);
            i = inputStream.read();
            c = (char) i;
        }
        String symbol = b.toString();
        if (symbol.equals("t1"))
        {

        }
        cases_switch(b.toString(), byteArrayOutputStream, ll);
        b.reset();
        return inputStream.read();
    }

    public int handleHTMLTag(ByteArrayOutputStream byteArrayOutputStream,
                             InputStream inputStream, int i) throws IOException {
        i = inputStream.read();
        char c = (char) i;
        while (c != '>') {
            if(c =='t'){
                i = inputStream.read();
                c = (char) i;
                if(isDigit(c)){
                    handleComment(byteArrayOutputStream,inputStream,c);
                    i = inputStream.read();
                    c = (char) i;
                }
                continue;
            }
        }
//        byteArrayOutputStream.write(i);
        return inputStream.read();
    }

    public int handleEnglishTextAndNumbers(ByteArrayOutputStream byteArrayOutputStream,
                                           InputStream inputStream, char c,
                                           LinearLayout ll) throws IOException {
        String func = "";
        int i = 0;
        while ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (isDigit(c))) {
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
//                        stopRed(byteArrayOutputStream);
            }
        }
        return i;

    }


    public void fillText(int id_txt_file, ByteArrayOutputStream byteArrayOutputStream,
                         LinearLayout ll) {
        InputStream inputStream = getResources().openRawResource(id_txt_file);
        try {
            int i = inputStream.read();
            while (i != -1) {
                char c = (char) i;
                if (c == ':') {
                    i = handleBlankLine(byteArrayOutputStream, inputStream);
                    continue;
                }
                if (c == '?') {
                    i = handleNewLine(byteArrayOutputStream, inputStream);
                    continue;
                }
                if((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')||(isDigit(c))){
                    i = handleEnglishTextAndNumbers(byteArrayOutputStream, inputStream, c, ll);
                    continue;
                }
                if (c == '@') {
                    i = handleStrudel(byteArrayOutputStream, inputStream, ll);
                    continue;
                }
                if (c == '<') {
                    i = handleHTMLTag(byteArrayOutputStream, inputStream, i);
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

        } else if(id == R.id.MainMenubutton){
            Intent intent = new Intent(TfilaText.this,
                    OpeningMenu.class);
            super.onOptionsItemSelected(item);
            startActivity(intent);
            finish();
        }
        else if (id == android.R.id.home){
            onBackPressed();
            return true;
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


    protected void setTextSettings(ByteArrayOutputStream byteArrayOutputStream){
        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('b');
        byteArrayOutputStream.write('>');

//        startColor(byteArrayOutputStream, "black");
    }

    protected void stopTextSettings(ByteArrayOutputStream byteArrayOutputStream){
//        stopColor(byteArrayOutputStream);

        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('/');
        byteArrayOutputStream.write('b');
        byteArrayOutputStream.write('>');
    }
}



