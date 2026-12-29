package com.vers2.tfilati;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.preference.PreferenceManager;
import android.text.Html;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.ActionBar;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static java.lang.Character.isDigit;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.play.core.assetpacks.AssetPackManagerFactory;
import com.vers2.tfilati.SerializableClasses.DatesFromTable;
import com.vers2.tfilati.SerializableClasses.MinyanYahidSound;

public abstract class TfilaShared extends ActivityAncesterDiffActionBar  {


    public MediaPlayer player;
    View vw;
    protected ScrollView sv;
    protected LinearLayout ll;
    private MutableLiveData<Integer> current_audio_index_live_data;

    protected static List<String> text_views_title_list = new ArrayList<>();
    protected static List<TextView> text_views_list = new ArrayList<>();
    protected static List<TextView> text_views_list_titles_views = new ArrayList<>();
    protected static List<FileDescriptor> audio_id_list = new ArrayList<>();
    protected static List<AssetFileDescriptor> audio_id_list2 = new ArrayList<>();
    protected static List<String> audio_paths_list = new ArrayList<>();
    protected String hazan = "ittai";
    protected LinearLayout rl;

    protected int IDitemSelected;

    protected static List<Integer> audio_index_jump_list = new ArrayList<>();
    boolean writeTfila = true;
    protected tfilaApp app;

    protected DatesFromTable datesFromTable;
    protected MinyanYahidSound minyanYahidSound;

    PowerManager powerManager;
//    PowerManager.WakeLock wakeLock;


    List<String> notJumpNames = Arrays.asList("חצי קדיש", "קדיש תתקבל", "קדיש", "תיבת טקסט חדשה");


    protected String title;

//                    ChangeDates.day_Of_week_to_hebrew(ChangeDates.dayOfWeek);

    protected String nextDayTitle;

    protected int audio_index = 0;

    protected String assetPath;


    @RequiresApi(api = Build.VERSION_CODES.O)
    @SuppressLint("InvalidWakeLockTag")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        datesFromTable = (DatesFromTable) getIntent().getSerializableExtra("datesFromTable");
        minyanYahidSound = (MinyanYahidSound) getIntent().getSerializableExtra("minyanYahidSound");

        title = datesFromTable.special_day_hebrew+" "+ (datesFromTable.rosh_hodesh?"ראש חודש":"")+" "+
                ChangeDates.day_Of_month_to_hebrew(datesFromTable.hebrew_date)+" "+
                ChangeDates.month_english_to_hebrew(datesFromTable.hebrew_month_enum);
        nextDayTitle = "ליל "+datesFromTable.next_day_special_day_hebrew+" "+ (datesFromTable.hebrew_date == 30 || datesFromTable.hebrew_date == 1?"ראש חודש":"")+" "+
                ChangeDates.day_Of_month_to_hebrew(Integer.parseInt(datesFromTable.next_day_day))+" "+
                ChangeDates.month_english_to_hebrew(datesFromTable.next_day_month_enum);
//            ChangeDates.day_Of_week_to_hebrew(ChangeDates.next_day_Of_week(ChangeDates.dayOfWeek));
        showActionBar();
        setContentView(R.layout.general_tfila_layout);
        rl = findViewById(R.id.tl);
        setLayoutVisibilty();
        app = (tfilaApp) getApplication();
//        Log.i("ASSET_FOLDER_PATH", AssetPackManagerFactory.getInstance(getApplicationContext()).getPackLocation(hazan).assetsPath());
        powerManager = (PowerManager)this.getSystemService(Context.POWER_SERVICE);
//        wakeLock = powerManager.newWakeLock(PowerManager.FULL_WAKE_LOCK, "My Lock");
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        text_views_title_list.clear();
        text_views_list_titles_views.clear();
        text_views_list.clear();
//        audio_id_list.clear();
//        audio_id_list2.clear();
        audio_index_jump_list.clear();
        audio_paths_list.clear();
        if(datesFromTable.wich_tfila.equals("ערבית") ||
                (datesFromTable.wich_tfila.equals("ברכות")&& !app.info.zmanim.is_before_shkia())){
            setTitle(nextDayTitle);
            TextView tv = findViewById(R.id.date);
            tv.setText(nextDayTitle);
        }
        else{
            setTitle(title);
            TextView tv = findViewById(R.id.date);
            tv.setText(title);
        }
        centerTitle();

    }

    protected void setAssetPath(){
        File file = new File(this.getFilesDir().getPath()+"/assetpacks/"+hazan);
        File[] files = file.listFiles();
        if(files!=null && files.length>0){
            file = files[0];
        }
        files = file.listFiles();
        if(files!=null && files.length>0){
            file = files[0];
        }
        assetPath =  file.getPath()+"/assets/"+hazan+"/";
    }


    public void play(final View v){

//        if(app.info.sp.getString(hazan+ app.versionCode,"false").equals("false")){
//            Snackbar snackbar = Snackbar
//                    .make(this.getWindow().getDecorView(), "לא הורדו קבצי השמעה מתאימים", Snackbar.LENGTH_INDEFINITE)
//                    .setAction("להורדה לחץ כאן", v1 -> {
//                        Log.i("Pressed", "!!!");
//                        Intent intent = new Intent(TfilaShared.this,
//                                DownloadAudio.class);
//                        startActivity(intent);
//                    });
//            View view = snackbar.getView();
//            FrameLayout.LayoutParams params = (FrameLayout.LayoutParams)view.getLayoutParams();
//            params.gravity = Gravity.BOTTOM;
//            params.setMargins(0, 0, 0, 150);
//            view.setLayoutParams(params);
//            snackbar.show();
//        }


        tfilaApp app = (tfilaApp) getApplicationContext();
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);
        vw = v;
//        wakeLock.acquire();

        if (!initPlayer()) return;
        player.start();
        findViewById(R.id.Play).setVisibility(View.GONE);
        findViewById(R.id.Pause).setVisibility(View.VISIBLE);


        if(getCurrent_audio_index_live_data().getValue()==0){
            IDitemSelected = 1;
            sv.smoothScrollTo(0, (int) text_views_list.get(0).getY());
        }
    }

    /**
     * A few recordings were never added to the voice packs. When the pack itself is on the
     * phone such a recording is passed over instead of offering a download that cannot help.
     */
    private boolean isRecordingMissingFromInstalledPack(int index){
        return assetPath != null
                && index >= 0 && index < audio_paths_list.size()
                && new File(assetPath + "blank_.mp3").exists()
                && !new File(assetPath + audio_paths_list.get(index)).exists();
    }

    /** Scrolls on to the text of the next recording (the same step as in stopPlayer and next). */
    private void scrollToNextRecordingText(){
        while(IDitemSelected < text_views_list.size() - 1 && text_views_list.get(IDitemSelected).getText().length()==0){
            ++IDitemSelected;
        }
        if (IDitemSelected < text_views_list.size() - 1) {
            sv.smoothScrollTo(0, (int) text_views_list.get(++IDitemSelected).getY());
        }
    }

    /** Prepares the player for the current recording. False when there is nothing to play. */
    private boolean initPlayer(){
        if (player == null) {
            int index = getCurrent_audio_index_live_data().getValue();
            // The last entry of audio_paths_list only marks the end.
            while (isRecordingMissingFromInstalledPack(index) && index + 1 < audio_paths_list.size() - 1) {
                ++index;
                getCurrent_audio_index_live_data().setValue(index);
                scrollToNextRecordingText();
            }
            if (isRecordingMissingFromInstalledPack(index)) {
                // The last recording is the missing one: the prayer is over.
                getCurrent_audio_index_live_data().setValue(0);
                IDitemSelected = 0;
                findViewById(R.id.Pause).setVisibility(View.GONE);
                findViewById(R.id.Play).setVisibility(View.VISIBLE);
                return false;
            }
            String path = assetPath+audio_paths_list.get(getCurrent_audio_index_live_data().getValue());
            player = new MediaPlayer();
            try{
                player.setDataSource(path);
                player.prepare();
                player.setPlaybackParams(player.getPlaybackParams().setSpeed(app.info.sp.getFloat("speed", 1.0f)));

                player.setOnCompletionListener(mp -> {
                    try {
                        stopPlayer(vw);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
            }catch (FileNotFoundException e){
                Snackbar snackbar = Snackbar
                        .make(this.getWindow().getDecorView(), R.string.missing_sound_file, Snackbar.LENGTH_INDEFINITE)
                        .setAction(R.string.to_download_press_here, v1 -> {
                            Log.i("Pressed", "!!!");
                            Intent intent = new Intent(TfilaShared.this,
                                    DownloadAudio.class);
                            startActivity(intent);
                        });
                View view = snackbar.getView();
                FrameLayout.LayoutParams params = (FrameLayout.LayoutParams)view.getLayoutParams();
                params.gravity = Gravity.BOTTOM;
                params.setMargins(0, 0, 0, 150);
                view.setLayoutParams(params);
                snackbar.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return true;
    }

    public void pause(View v) {
        if (player != null) {
//            wakeLock.release();
            findViewById(R.id.Pause).setVisibility(View.GONE);
            findViewById(R.id.Play).setVisibility(View.VISIBLE);
//            findViewById(R.id.Play).setAlpha(0);
//            findViewById(R.id.Play).setVisibility(View.VISIBLE);
//
//            findViewById(R.id.Pause).animate().alpha(0).setDuration(1000);
//            findViewById(R.id.Play).animate().alpha(1).setDuration(1000);

            player.pause();
        }
    }

    public void stop(View v) {
        getCurrent_audio_index_live_data().setValue(0);
        if (player != null) {
            if(player.isPlaying()){
                pause(v);
            }
            player.release();
            player = null;
            Toast.makeText(this, "MediaPlayer released", Toast.LENGTH_SHORT).show();
        }
    }


    private void stopPlayer(View v) throws IOException {
        if (player != null) {
            player.release();
            player = null;

            if (getCurrent_audio_index_live_data().getValue()!= null && getCurrent_audio_index_live_data().getValue()+1 < (audio_paths_list.size()-1))//to check
            {
                getCurrent_audio_index_live_data().setValue(getCurrent_audio_index_live_data().getValue()+1);;
                while(text_views_list.get(IDitemSelected).getText().length()==0){
                    ++IDitemSelected;
                }
                sv.smoothScrollTo(0, (int) text_views_list.get(++IDitemSelected).getY());
                play(v);


            } else {
                getCurrent_audio_index_live_data().setValue(0);
                IDitemSelected= 0;
                findViewById(R.id.Pause).setVisibility(View.GONE);
                findViewById(R.id.Play).setVisibility(View.VISIBLE);
            }
        }
    }

    private void next(View v){
        Log.i("PRESSED", "NEXT");
        if(player==null && !initPlayer()) return;
        if(getCurrent_audio_index_live_data()== null ) return;
        if (+1 < (audio_paths_list.size()-1)){
            player.release();
            player = null;
            if(getCurrent_audio_index_live_data().getValue()==0){
                IDitemSelected = 1;
                sv.smoothScrollTo(0, (int) text_views_list.get(0).getY());
            }
            getCurrent_audio_index_live_data().setValue(getCurrent_audio_index_live_data().getValue()+1);
                while(text_views_list.get(IDitemSelected).getText().length()==0){
                    ++IDitemSelected;
                }
                sv.smoothScrollTo(0, (int) text_views_list.get(++IDitemSelected).getY());
                play(v);


        }
    }

    private void previous(View v){
        if(player==null && !initPlayer()) return;
        if(getCurrent_audio_index_live_data()== null ) return;

        if (getCurrent_audio_index_live_data().getValue()-1 >=0){
            player.release();
            player = null;
            do {
                getCurrent_audio_index_live_data().setValue(getCurrent_audio_index_live_data().getValue()-1);
                while(text_views_list.get(--IDitemSelected).getText().length()==0);
                if(text_views_list.get(IDitemSelected-1).getText().length() == 0){
                    sv.smoothScrollTo(0, (int) text_views_list.get(--IDitemSelected).getY());
                }
                else{
                    sv.smoothScrollTo(0, (int) text_views_list.get(IDitemSelected).getY());

                }
                // A recording that is missing from the pack is passed over in this direction too.
            } while (getCurrent_audio_index_live_data().getValue() > 0
                    && isRecordingMissingFromInstalledPack(getCurrent_audio_index_live_data().getValue()));
            play(v);


        }
    }

    protected void initNextPrevCallbacks(){
        Button nextButton =findViewById(R.id.next);
        Button prevButton = findViewById(R.id.previous);

        nextButton.setEnabled(getCurrent_audio_index_live_data().getValue() + 1 != (audio_paths_list.size() - 2));
        prevButton.setEnabled(getCurrent_audio_index_live_data().getValue() != 0);
        nextButton.setOnClickListener(v -> next(vw));
        prevButton.setOnClickListener(v -> previous(vw));
        initLiveDataListener();
    }



//    @Override
//    protected void onStop() {
//        super.onStop();
//        pause(vw);
//    }

    @Override
    protected void onPause() {
        super.onPause();
        pause(vw);
    }


    public void startSpanAttribute(ByteArrayOutputStream byteArrayOutputStream,
                                   String key, String value){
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
        for (int i = 0; i < key.length(); i++){
            byteArrayOutputStream.write(key.charAt(i));
        }
        byteArrayOutputStream.write(':');

        for (int i = 0; i < value.length(); i++){
            byteArrayOutputStream.write(value.charAt(i));
        }

        byteArrayOutputStream.write('"');
        byteArrayOutputStream.write('>');
    }

    public void stopColor(ByteArrayOutputStream byteArrayOutputStream){
        endChunkFeature(byteArrayOutputStream);
    }

    public void startRed(ByteArrayOutputStream byteArrayOutputStream) {
        startSpanAttribute(byteArrayOutputStream,"color","red");
    }


    public void stopRed(ByteArrayOutputStream byteArrayOutputStream) {
        endChunkFeature(byteArrayOutputStream);
    }



    public void startBlue(ByteArrayOutputStream byteArrayOutputStream) {
        startSpanAttribute(byteArrayOutputStream,"color","blue");
    }


    private Handler mHandler = new Handler();

    private void addText(final TextView[] tv, final Context context, final String text,
                         final String name, final LinearLayout ll, final boolean addToMenu, final boolean noHeigth){
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);
        mHandler.post(() -> {
            tv[0] = new TextView(context);
            tv[0].setText(Html.fromHtml(text));
//                tv[0].setText(HtmlCompat.fromHtml(html, HtmlCompat.FROM_HTML_MODE_LEGACY));
            tv[0].setTextSize( sp.getInt("text_size", 30));
//                tv[0].setTypeface(null, Typeface.BOLD);
            if((addToMenu && !minyanYahidSound.minyan)||noHeigth){
                tv[0].setHeight(0);
            }
            if(noHeigth){
                tv[0].setHeight(0);
            }
            ll.addView(tv[0]);
            if(addToMenu){
                if(!notJumpNames.contains(name)){
                    text_views_list.add(tv[0]);
                    text_views_title_list.add(name);
                    text_views_list_titles_views.add(tv[0]);
                }
            }
            else{
                if(!notJumpNames.contains(name)){
                    text_views_list.add(tv[0]);
//                    text_views_title_list.add(name);
                }
            }

        });
    }


    public TextView TextCreating(String text, final String name, final LinearLayout ll, final Context context) {
        final TextView[] tv = new TextView[1];
        tfilaApp app = (tfilaApp) getApplicationContext();
        addText(tv, context, "<b>"+text+"</b>", name, ll, true, (name.equals("tilda")));
        return tv[0];
    }


    public TextView TextCreatingNoMenu(final String text, final String name,
                                       final LinearLayout ll , final Context context) {
        final TextView[] tv = new TextView[1];
        tfilaApp app = (tfilaApp) getApplicationContext();
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);
        addText(tv, context, "<b>"+text+"</b>", name, ll, false, name.equals("tilda")&&text.matches("[\\r\\n<b>]+"));
        return tv[0];
    }


    public abstract void cases_switch(String func, ByteArrayOutputStream byteArrayOutputStream,
                                      LinearLayout ll) throws IOException;

    public void endChunkFeature(ByteArrayOutputStream byteArrayOutputStream){
        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('/');
        byteArrayOutputStream.write('s');
        byteArrayOutputStream.write('p');
        byteArrayOutputStream.write('a');
        byteArrayOutputStream.write('n');

        byteArrayOutputStream.write('>');
    }

    public void startInvisibleComment(ByteArrayOutputStream byteArrayOutputStream,
                                      InputStream inputStream) throws IOException {
        while((char)inputStream.read() != '<'){

        }
        char c = (char)inputStream.read();
        if(c == '/'){
            c = (char)inputStream.read();
            if(c == 't'){
                c = (char)inputStream.read();
                if(c == '0'){
                    return;

                }
            }
        }
        startInvisibleComment(byteArrayOutputStream, inputStream);


    }

    public void startHeadingComment(ByteArrayOutputStream byteArrayOutputStream){
        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('i');
        byteArrayOutputStream.write('>');
        startSpanAttribute(byteArrayOutputStream, "color", "maroon");
        // http://daniel-codes.blogspot.com/2011/04/html-in-textviews.html color options
    }

    public void endHeadindComment(ByteArrayOutputStream byteArrayOutputStream){
        endChunkFeature(byteArrayOutputStream);
        byteArrayOutputStream.write('<');
        byteArrayOutputStream.write('/');
        byteArrayOutputStream.write('i');
        byteArrayOutputStream.write('>');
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
        startSpanAttribute(byteArrayOutputStream,"color", "gray");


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
                              InputStream inputStream, char num, boolean opening) throws IOException {
        switch (num){
            case '0':
                if(opening){
                    startInvisibleComment(byteArrayOutputStream, inputStream);
                }
                break;
            case '1':
                if(opening){
                    startVisibleComment(byteArrayOutputStream);
                }
                else{
                    stopVisibleComment(byteArrayOutputStream);
                }
                break;
            case '2':
                break;
            case '3':
                break;
            case '4':
                if(opening){
                    startHeadingComment(byteArrayOutputStream);
                }
                else{
                    endHeadindComment(byteArrayOutputStream);
                }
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

    public boolean handleStrudelColor(String input, ByteArrayOutputStream byteArrayOutputStream){
        switch (input){
            case "blue":
                startBlue(byteArrayOutputStream);
                return true;
            case "red":
                startRed(byteArrayOutputStream);
                return true;
            case "black":
                stopRed(byteArrayOutputStream);
                return true;
        }
        return false;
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
        if(!handleStrudelColor(symbol, byteArrayOutputStream)){
            TextCreatingNoMenu(byteArrayOutputStream.toString(), "tilda", ll, this);
            byteArrayOutputStream.reset();
            cases_switch(symbol, byteArrayOutputStream, ll);
        }
        b.reset();
        setTextSettings(byteArrayOutputStream);
        return inputStream.read();
    }

    public int handleTilda(ByteArrayOutputStream byteArrayOutputStream,
                           InputStream inputStream, LinearLayout ll) throws IOException {
        int i = inputStream.read();
        char c = (char) i;
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        while(c!='~')
        {
            b.write(i);
            i = inputStream.read();
            c = (char) i;
        }
        String symbol = b.toString();
        if(!minyanYahidSound.minyan){
            writeTfila = app.info.sp.getBoolean(datesFromTable.wich_nosach+datesFromTable.wich_tfila+symbol, true);
        }
        b.reset();
        setTextSettings(byteArrayOutputStream);
        TextCreating(byteArrayOutputStream.toString(), "tilda", ll, TfilaShared.this);
        audio_index_jump_list.add(audio_index);
        byteArrayOutputStream.reset();
        return inputStream.read();
    }


    public int handleHTMLTag(ByteArrayOutputStream byteArrayOutputStream,
                             InputStream inputStream, int i) throws IOException {
        i = inputStream.read();
        char c = (char) i;
        boolean opening = true;
        if(c=='/'){
            opening = false;
            c = (char) inputStream.read();
        }
        while (c != '>') {
            if(c =='t'){
                i = inputStream.read();
                c = (char) i;
                if(isDigit(c)){
                    handleComment(byteArrayOutputStream,inputStream,c, opening);
                    i = inputStream.read();
                    c = (char) i;
                }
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
        setTextSettings(byteArrayOutputStream);
        try {
            int i = inputStream.read();
            while (i != -1) {
                char c = (char) i;
                if (c == '~') {
                    i = handleTilda(byteArrayOutputStream, inputStream, ll);
                    continue;
                }
                if(!writeTfila){
                    i = inputStream.read();
                    continue;
                }
                if (c == '@') {

                    i = handleStrudel(byteArrayOutputStream, inputStream, ll);
                    continue;
                }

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
//        stopTextSettings(byteArrayOutputStream);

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

    protected void setLayoutVisibilty(){
        if (minyanYahidSound.sound) {
            findViewById(R.id.Play).setVisibility(View.VISIBLE);
//            findViewById(R.id.ExplainSound).setVisibility(View.VISIBLE);
            findViewById(R.id.next).setVisibility(View.VISIBLE);
            findViewById(R.id.previous).setVisibility(View.VISIBLE);
            findViewById(R.id.sound_lauout).setVisibility(View.VISIBLE);
        } else {
            findViewById(R.id.sound_lauout).setVisibility(View.GONE);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (player != null){
            player.release();
            player = null;
        }
    }


    protected MutableLiveData<Integer> getCurrent_audio_index_live_data() {
        if (current_audio_index_live_data == null) {
            current_audio_index_live_data = new MutableLiveData<Integer>();
            current_audio_index_live_data.setValue(0);
        }
        return current_audio_index_live_data;
    }

    private void initLiveDataListener(){
        final Observer<Integer> nameObserver = new Observer<Integer>() {
            @Override
            public void onChanged(@Nullable final Integer newValue) {
                findViewById(R.id.next).setEnabled(newValue != (audio_paths_list.size() - 2));
                findViewById(R.id.previous).setEnabled(newValue != 0);
            }
        };

        // Observe the LiveData, passing in this activity as the LifecycleOwner and the observer.
        getCurrent_audio_index_live_data().observe(this, nameObserver);
    }

    private void showActionBar() {
        LayoutInflater inflator = (LayoutInflater) this
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View v = inflator.inflate(R.layout.action_bar_tfila, null);
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(false);
        actionBar.setDisplayShowHomeEnabled (false);
        actionBar.setDisplayShowCustomEnabled(true);
        actionBar.setDisplayShowTitleEnabled(false);
        actionBar.setCustomView(v);
    }

}


