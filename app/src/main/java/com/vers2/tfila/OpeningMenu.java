package com.vers2.tfilati;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.Button;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;


import com.vers2.tfilati.SerializableClasses.DatesFromTable;
import com.vers2.tfilati.SerializableClasses.MinyanYahidSound;
import com.vers2.tfilati.Settings.SettingsMenu;

import com.vers2.tfilati.enums.HebrewMonths;
import com.vers2.tfilati.enums.SpecialDays;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class OpeningMenu extends ActivityAncesterDiffActionBar {
    public static String wich_tfila = "";
    public static String wich_nosach = "";
    public static String date_str;
    public static String day_of_week;
    public static String hebrew_month;
    public static HebrewMonths hebrew_month_enum;
    public static Integer hebrew_date;
    public static Integer sfirat_haomer;
    public static String sfirat_haomer_a;
    public static String sfirat_haomer_s;
    public static String sfirat_haomer_e;
    public static SpecialDays special_day;
    public static String special_day_hebrew;
    public static SpecialDays next_day_special_day = SpecialDays.NONE;
    public static String next_day_special_day_hebrew = "";
//    public static String next_day_month = "";
    public static HebrewMonths next_day_month_enum;
    public static String next_day_day = "";
    public static String no_tachanoon;
    public static String kriat_hatora;
    public static Boolean aseret_yemei_tshova;
    public static Boolean yom_tov = false;
    public static Date shmini_acheret;
    public static Date seven_cheshvan;
//    public static Date yom_rishon_shel_pessach;
    public static Boolean tal_matar;
    public static Boolean arvit_tal_matar;
    public static Boolean mashiv_haroach;
    public static Boolean rosh_hodesh;
    public static String mincha_no_tachanoon;
    public static String wich_purim = "purim_non_yerushalaim";
    /** True on the days when the choice of Purim changes the prayers: 13, 14 and 15 Adar. */
    public static boolean purim_days = false;

    DatesFromTable datesFromTable;
    private tfilaApp app;
    private float shownLatitude;
    private float shownLongitude;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        app = (tfilaApp) getApplicationContext();
        app.location.locationRequest(this);
        shownLatitude = app.location.getLatitude();
        shownLongitude = app.location.getLongitude();
        // The app can stay in memory for days: work out the times of day for today.
        app.info.CalcSunriseSunset();
        app.setLocale(this);
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);

        checkForDownloads();

        setContentView(R.layout.activity_opening_menu);
        centerTitle();
        setTitle(getResources().getString(R.string.app_name));
        if (!ChangeDates.user_chose_date) {
            // Follow the calendar; the stored date may be from the day the app was started.
            ChangeDates.chosen_date = new SimpleDateFormat("dd/MM/yy").format(new Date());
        }
        date_str = ChangeDates.chosen_date;
        if (!ChangeDates.user_chose_date) {
            // Before dawn it is still "yesterday", but not for a date the user picked.
            update_date_after_midnight_before_sunrise(app);
        }

//        String year =  new SimpleDateFormat("yy").format(sdf.parse());//if he changed year here
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yy", Locale.ENGLISH);
        Date firstDate = null;
        try {
            firstDate = sdf.parse("01/01/21");
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Date secondDate = null;
        try {
            secondDate = sdf.parse(date_str);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        assert firstDate != null;
        Calendar c = Calendar.getInstance();
        assert secondDate != null;
        c.setTime(secondDate);
        Calendar f = Calendar.getInstance();
        f.setTime(firstDate);
        String[] strDays = new String[]{"sunday", "monday", "tuesday", "wednesday",
                "thursday", "friday", "saturday"};
        ChangeDates.dayOfWeek = strDays[c.get(Calendar.DAY_OF_WEEK) - 1];
        assert firstDate != null;
//                long diffInMillies =
//                        Math.abs(secondDate.getTime() - firstDate.getTime());
//                final long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
        final int diff = ChangeDates.daysBetween(f, c);
        InputStream is = getResources().openRawResource(R.raw.dates_added2);
        BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
        String line = "";
        int line_index = 0;
        while (true) {
            try {
                line_index++;
                if (((line = reader.readLine()) == null) || (line_index == diff + 5)) {
                    break;
                }
//                if (line_index == 2) {
//                    String[] tokens = line.split(",");
//                    this.shmini_acheret = sdf.parse(tokens[0]);
//                }
//                if (line_index == 3) {
//                    String[] tokens = line.split(",");
//                    this.seven_cheshvan = sdf.parse(tokens[0]);
//
//                }
//                if (line_index == 4) {
//                    String[] tokens = line.split(",");
////                    this.yom_rishon_shel_pessach = sdf.parse(tokens[0]);
////                    this.tal_matar = tal_matar(sdf.parse(this.date_str));
////                    this.arvit_tal_matar = arvit_tal_matar(sdf.parse(this.date_str));
////                    this.mashiv_haroach = mashiv_haroach(sdf.parse(this.date_str));
//                    this.mashiv_haroach = check_mashiv_harooah();
//                    this.arvit_tal_matar = check_arvit_tal_umatar();
//                    this.tal_matar = check_tal_matar();

//                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        if (line == null) {
            // The date is before or after the days listed in dates_added2.csv.
            showDateOutOfRange();
            return;
        }
        String[] tokens = line.split(",");
        day_of_week = tokens[5].toLowerCase();
        hebrew_month = tokens[1];
        hebrew_month_enum = ChangeDates.monthStringToEnum(hebrew_month);
        hebrew_date = Integer.parseInt(tokens[2]);
        kriat_hatora = tokens.length <= 6 ? "" : tokens[6];
        aseret_yemei_tshova = hebrew_month_enum.equals(HebrewMonths.TISHREY) && hebrew_date
                <= 10 && hebrew_date >= 1;
        rosh_hodesh =
                hebrew_date == 30 || hebrew_date == 1;
        sfirat_haomer = check_sfirat_haomer(hebrew_date);
        String temp = sfirat_haomer_string(sfirat_haomer);
        String[] sfirat_haomer_parts = temp.split("שהם");
        if (sfirat_haomer_parts.length > 1) {
            sfirat_haomer_e = sfirat_haomer_parts[0] + " לעמר שהם" + sfirat_haomer_parts[1];
        } else {
            sfirat_haomer_e = sfirat_haomer_parts[0] + " לעמר";
        }
        sfirat_haomer_s = temp + " לעמר";
        sfirat_haomer_a = temp + " בעמר";


        String special_day_string = tokens[3].equals("") ? this.speical_day(hebrew_month_enum, hebrew_date) : tokens[3];
        try {
            special_day = ChangeDates.SpecialDayStringToEnum(special_day_string);
        } catch (Exception e) {
            e.printStackTrace();
        }

        special_day_hebrew = get_hebrew_special_day(special_day);
        no_tachanoon = this.no_tahanoon(hebrew_month_enum, hebrew_date, special_day);
        wich_purim = sp.getString("Purim", "purim_non_yerushalaim");
        purim_days = special_day.equals(SpecialDays.PURIM_NON_YERUSHALAYIM)
                || special_day.equals(SpecialDays.PURIM_YERUSHALAYIM);
        if (special_day.equals(SpecialDays.PURIM_NON_YERUSHALAYIM)) {
            if (sp.getString("Purim", "purim_non_yerushalaim").equals("purim_non_yerushalaim")) {
                special_day = SpecialDays.PURIM;
            } else {
                special_day = SpecialDays.NONE;
                if (day_of_week.equals("friday")) {
                    special_day = SpecialDays.MEGILAT_ESTER;
                }
            }
        }
        if (special_day.equals(SpecialDays.PURIM_YERUSHALAYIM)) {
            if (sp.getString("Purim", "purim_non_yerushalaim").equals("purim_yerushalaim")) {
                special_day = SpecialDays.PURIM;
            } else {
                special_day = SpecialDays.NONE;
            }
        }
        try {
            if (((line = reader.readLine()) != null)) {//check what with 31 december get new excel
                // maybe add the 1/1 of next year also to the end of previous year for connivance
                    String[] next_day_tokens = line.split(",");
                next_day_month_enum = ChangeDates.monthStringToEnum(next_day_tokens[1]);

                next_day_day = next_day_tokens[2];
                String next_day_special_day_string = next_day_tokens[3].equals("") ?
                        this.speical_day(next_day_month_enum,
                                Integer.parseInt(next_day_tokens[2])) :
                        next_day_tokens[3];
                next_day_special_day = ChangeDates.SpecialDayStringToEnum(next_day_special_day_string);
                if (next_day_special_day.equals(SpecialDays.PURIM_NON_YERUSHALAYIM)
                        || next_day_special_day.equals(SpecialDays.PURIM_YERUSHALAYIM)) {
                    // Tonight's arvit already belongs to Purim.
                    purim_days = true;
                }
                if (next_day_special_day.equals(SpecialDays.PURIM_NON_YERUSHALAYIM)) {
                    if (sp.getString("Purim", "purim_non_yerushalaim").equals("purim_non_yerushalaim")) {
                        next_day_special_day = SpecialDays.PURIM;
                    } else {
                        next_day_special_day = SpecialDays.NONE;
                        if (day_of_week.equals("thursday")) {
                            next_day_special_day = SpecialDays.MEGILAT_ESTER;
                        }
                    }
                }
                if (next_day_special_day.equals(SpecialDays.PURIM_YERUSHALAYIM)) {
                    if (sp.getString("Purim", "purim_non_yerushalaim").equals("purim_yerushalaim")) {
                        next_day_special_day = SpecialDays.PURIM;
                    } else {
                        next_day_special_day = SpecialDays.NONE;
                    }
                }
                String next_day_no_tachanoon = next_day_tokens[4].equals("") ?
                        this.no_tahanoon(next_day_month_enum,
                                Integer.parseInt(next_day_tokens[2]), next_day_special_day) : next_day_tokens[4];
                mincha_no_tachanoon = no_tachanoon;
                if (mincha_no_tachanoon.equals("")) {
                    mincha_no_tachanoon = next_day_no_tachanoon;
                    if (next_day_special_day.equals(SpecialDays.EREV_ROSH_HASHANA) || next_day_special_day.equals(SpecialDays.EREV_YOM_KIPPUR) || next_day_special_day.equals(SpecialDays.PESSACH_SHENI)) {
                        mincha_no_tachanoon = "";
                    }
                }




                next_day_special_day_hebrew = get_hebrew_special_day(next_day_special_day);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
        findViewById(R.id.button1).setOnClickListener(v -> {
            Toast.makeText(getApplicationContext(), MessageReminder(),
                    Toast.LENGTH_LONG).show();
            Intent intent = new Intent(OpeningMenu.this, NosachMenu.class);
            intent.putExtra("datesFromTable", datesFromTable);
            startActivity(intent);
        });
        findViewById(R.id.button3).setOnClickListener(v -> {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(OpeningMenu.this, SettingsMenu.class);
            intent.putExtra("datesFromTable", datesFromTable);
            startActivity(intent);
        });
        findViewById(R.id.button4).setOnClickListener(v -> {
//                Toast.makeText(getApplicationContext(), "לעילוי נשמת מזל בת אסתר", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(OpeningMenu.this, About.class);
            intent.putExtra("datesFromTable", datesFromTable);
            startActivity(intent);
        });
        TextView backToToday = findViewById(R.id.back_to_today);
        backToToday.setVisibility(ChangeDates.user_chose_date ? View.VISIBLE : View.GONE);
        backToToday.setOnClickListener(v -> {
            ChangeDates.user_chose_date = false;
            recreate();
        });
        Button shortcut = findViewById(R.id.button5);

        String currentTfila = app.info.zmanim.getCurrentTfila();
        TextView zmanim = findViewById(R.id.zmanim_string);
        switch (currentTfila){
            case "שחרית":
                zmanim.setText(getString(R.string.sof_shacharit)+ app.info.zmanim.sof_tfila_hour +":"+app.info.zmanim.getSof_tfila_minuteString()+"\n"+
                        getString(R.string.sof_shema)  + app.info.zmanim.sof_shma_hour +":"+app.info.zmanim.getSof_shma_minuteString());
                break;
            case "מנחה":
                zmanim.setText( getString(R.string.start_mincha) + app.info.zmanim.getMinha_gdola_hourString()+":"+app.info.zmanim.getMinha_gdola_minuteString()+"\n"+
                        getString(R.string.till_shkia) +app.info.zmanim.sunset_hour +":"+ app.info.zmanim.getSunset_minuteString() +"\n"+
                        getString(R.string.thirteen_minutes));
                break;
            case "ערבית":
                zmanim.setText(getString(R.string.stars_out)  +app.info.zmanim.tzet_hakohavim_hour +":"+ app.info.zmanim.getTzet_hakohavim_minuteString());
                break;
        }


        String tfilaType = sp.getString("shortcut_tfilaType", "השמעה");
        String noosach = sp.getString("shortcut_noosach", "מרוקו");


        shortcut.setText("תפילת " + currentTfila + "\n" + " נוסח " + noosach.replace('_', ' '));
        shortcut.setOnClickListener(view -> {
            String className = ChooseMinyanYahid.getClassName(noosach, currentTfila);
            datesFromTable.wich_tfila = wich_tfila;
            Intent intent = null;
            try {
                intent = new Intent(OpeningMenu.this,
                        Class.forName(className));
            } catch (ClassNotFoundException e) {
                Toast.makeText(OpeningMenu.this, "Try again soon ", Toast.LENGTH_SHORT).show();
            }

            if(intent == null) return;

            switch (tfilaType) {
                case "יחיד":
                    intent.putExtra("minyanYahidSound", new MinyanYahidSound(false, true ,false));
                    break;
                case "השמעה":
                    intent.putExtra("minyanYahidSound", new MinyanYahidSound(false, true ,true));
                    break;
                case "מניין":
                    intent.putExtra("minyanYahidSound", new MinyanYahidSound(true, false ,false));
            }
            intent.putExtra("datesFromTable", datesFromTable);
            startActivity(intent);

        });
        mashiv_haroach = check_mashiv_harooah();
        arvit_tal_matar = check_arvit_tal_umatar();
        tal_matar = check_tal_matar();

        datesFromTable = new DatesFromTable(
                wich_tfila,
                wich_nosach,
                date_str,
                day_of_week,
                hebrew_month_enum,
                hebrew_date,
                sfirat_haomer,
                sfirat_haomer_a,
                sfirat_haomer_s,
                sfirat_haomer_e, special_day, special_day_hebrew, next_day_special_day, next_day_special_day_hebrew, next_day_month_enum, next_day_day, no_tachanoon, kriat_hatora, aseret_yemei_tshova, yom_tov, shmini_acheret, seven_cheshvan, tal_matar, arvit_tal_matar, mashiv_haroach, rosh_hodesh, mincha_no_tachanoon, wich_purim
        );
        askWhichPurimIfNeeded(sp);

    }

    /**
     * On Purim the user is asked which Purim they keep this year, once a year:
     * nobody knows in advance where they will be.
     */
    private void askWhichPurimIfNeeded(SharedPreferences sp) {
        if (!purim_days) {
            return;
        }
        // Purim is always in February or March, so the civil year names it.
        // Two digits: today's date is written "27" and a chosen date "2027".
        final String year = date_str.substring(date_str.length() - 2);
        if (year.equals(sp.getString("purim_asked_year", ""))) {
            return;
        }
        // A layout of our own, so the question and the note are centred.
        View content = getLayoutInflater().inflate(R.layout.dialog_purim, null);
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(content)
                .setCancelable(false)
                .create();
        content.findViewById(R.id.purim_out_of_jerusalem).setOnClickListener(v -> {
            dialog.dismiss();
            savePurim(sp, "purim_non_yerushalaim", year);
        });
        content.findViewById(R.id.purim_jerusalem).setOnClickListener(v -> {
            dialog.dismiss();
            savePurim(sp, "purim_yerushalaim", year);
        });
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(R.drawable.dialog_background);
        }
        dialog.show();
    }

    private void savePurim(SharedPreferences sp, String purim, String year) {
        sp.edit().putString("Purim", purim).putString("purim_asked_year", year).apply();
        wich_purim = purim;
        // Build the day again with the answer.
        recreate();
    }

    private void showDateOutOfRange() {
        View content = getLayoutInflater().inflate(R.layout.dialog_message, null);
        ((TextView) content.findViewById(R.id.dialog_message_text)).setText(R.string.date_out_of_range);
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(content)
                .setCancelable(false)
                .create();
        content.findViewById(R.id.dialog_message_button).setOnClickListener(v -> {
            dialog.dismiss();
            if (ChangeDates.user_chose_date) {
                // Back to today's date.
                ChangeDates.user_chose_date = false;
                recreate();
            } else {
                finish();
            }
        });
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(R.drawable.dialog_background);
        }
        dialog.show();
    }

    private void refreshIfLocationChanged() {
        if (app.location.getLatitude() != shownLatitude || app.location.getLongitude() != shownLongitude) {
            // The times of day and the shortcut on this screen were made for another place.
            recreate();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        app.location.onLocationChanged = this::refreshIfLocationChanged;
        refreshIfLocationChanged();
    }

    @Override
    protected void onPause() {
        super.onPause();
        app.location.onLocationChanged = null;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            // The user has just allowed location: ask for it now, not only at the next launch.
            app.location.locationRequest(this);
        }
    }

    public String MessageReminder() {
        if (sfirat_haomer > 0) {
            return getString(R.string.dont_forget_omer);
        }
        if (hebrew_month_enum.equals(HebrewMonths.NISSAN)) {
            return getString(R.string.dont_forget_ilanot);
        }
        if (special_day.equals(SpecialDays.EREV_YOM_KIPPUR)) {
            return getString(R.string.dont_forget_caparot);
        }
        if ((hebrew_month_enum.equals(HebrewMonths.ADAR)||(hebrew_month_enum.equals(HebrewMonths.ADAR_B)) && hebrew_date == 14)) {
            return getString(R.string.dont_forget_machatsit_hashekel);
        }
        return "לעילוי נשמת מזל בת אסתר";
    }

    public String no_tahanoon(HebrewMonths hebrew_month, Integer hebrew_date, SpecialDays special_day)//check
    // yehuda did
    // pessach2 adar katan .and what happens when purin is reschedule with tahanoon in origin day
    // check what with taniot chibor make sure mincha befure kippur and rosh are no tahanoon
    {
        if (special_day.equals(SpecialDays.TAANIT_ESTHER) || special_day.equals(SpecialDays.TZOM_GEDALYA) || special_day.equals(SpecialDays.ASARA_BETEVET) || special_day.equals(SpecialDays.SHEVA_ASAR_BETAMOOZ)) {//all tanit chibor check
            return "";//this is the place to put all the speical days that there is a need to say
            // tahanoon
        }
        if (!(special_day.equals(SpecialDays.NONE))) {//check if there is a special day we do say tahanoon
            return "yes";
        }
        if (day_of_week.equals("saturday")) {
            return "yes";
        }
        if (rosh_hodesh) {
            return "yes";
        }
        if (hebrew_month.equals(HebrewMonths.NISSAN)) {
            return "yes";
        }
        if (hebrew_month.equals(HebrewMonths.TISHREY) && 11 <= hebrew_date) {
            return "yes";
        }
        if (hebrew_month.equals(HebrewMonths.SIVAN) && hebrew_date <= 12 && 1 <= hebrew_date) {
            return "yes";
        }
        if (hebrew_month.equals(HebrewMonths.IYAR) && hebrew_date == 5) {
            return "yes";
        }
        return "";
    }

    public String speical_day(HebrewMonths hebrew_month, Integer hebrew_date) {
        if (hebrew_month.equals(HebrewMonths.NISSAN) && hebrew_date == 14) {
            return "erev pessach";
        }
        if (hebrew_month.equals(HebrewMonths.NISSAN) && hebrew_date == 15) {
            yom_tov = true;
            return "leil haseder";
        }
        if (hebrew_month.equals(HebrewMonths.IYAR) && hebrew_date == 14) {
            return "pessach sheni";
        }
        if (hebrew_month.equals(HebrewMonths.NISSAN) && hebrew_date <= 20 && 16 <= hebrew_date) {
            return "hol hamoed pessach";
        }
        if (hebrew_month.equals(HebrewMonths.NISSAN) && hebrew_date == 21) {
            yom_tov = true;
            return "shvi shelpessach";
        }
        if (hebrew_month.equals(HebrewMonths.SIVAN) && hebrew_date == 5) {
            return "erev shavoot";
        }
        if (hebrew_month.equals(HebrewMonths.SIVAN) && hebrew_date == 6) {
            yom_tov = true;
            return "shavoot";
        }
        if (hebrew_month.equals(HebrewMonths.SIVAN) && hebrew_date == 7) {
            yom_tov = true;
            return "isrochag shavoot";
        }
        if (hebrew_month.equals(HebrewMonths.NISSAN) && hebrew_date == 22) {
            return "isrochag pessach";
        }
        if (hebrew_month.equals(HebrewMonths.AV) && hebrew_date == 15) {
            return "to beav";
        }
        if (hebrew_month.equals(HebrewMonths.ELUL) && hebrew_date == 29) {
            return "erev rosh hashana";
        }
        if (hebrew_month.equals(HebrewMonths.TISHREY) && hebrew_date <= 2 && 1 <= hebrew_date) {
            yom_tov = true;
            return "rosh hashana";
        }
        if (hebrew_month.equals(HebrewMonths.TISHREY) && hebrew_date == 9) {
            return "erev yom kippur";
        }
        if (hebrew_month.equals(HebrewMonths.TISHREY) && hebrew_date == 10) {
            yom_tov = true;
            return "yom kippur";
        }
        if (hebrew_month.equals(HebrewMonths.TISHREY) && hebrew_date == 14) {
            return "erev sukkot";
        }
        if (hebrew_month.equals(HebrewMonths.TISHREY) && hebrew_date == 15) {
            yom_tov = true;
            return "sukkot chag rishon";
        }
        if (hebrew_month.equals(HebrewMonths.TISHREY) && hebrew_date <= 20 && 16 <= hebrew_date) {
            return "hol hamoed sukkot";
        }
        if (hebrew_month.equals(HebrewMonths.TISHREY) && hebrew_date == 21) {
            return "hoshanaRaba";
        }
        if (hebrew_month.equals(HebrewMonths.TISHREY) && hebrew_date == 22) {
            yom_tov = true;
            return "simhat tora";
        }
        if (hebrew_month.equals(HebrewMonths.TISHREY) && hebrew_date == 23) {
            return "isrohag sukkot";
        }
        if (hebrew_month.equals(HebrewMonths.SHVAT) && hebrew_date == 15) {
            return "to beshvat";
        }
        if ((hebrew_month.equals(HebrewMonths.ADAR_A)) && (hebrew_date == 14|| hebrew_date==15)) {
            return "purim katan";
        }
        return "";
    }

    public String get_hebrew_special_day(SpecialDays special_day) {
        switch (special_day) {
            case PURIM_KATAN:
                return "פורים קטן";
            case EREV_PESSACH:
                return "ערב פסח";
            case LEIL_HASEDER:
                return "ליל הסדר";
            case PESSACH_SHENI:
                return "פסח שני";
            case HOL_HAMOED_PESSACH:
                return "חול המועד פסח";
            case SHVII_SHEL_PESSACH:
                return "שביעי של פסח";
            case EREV_SHAVUOT:
                return "ערב שבועות";
            case SHAVUOT:
                return "שבועות";
            case EREV_YOM_KIPPUR:
                return "ערב יום כיפור";
            case YOM_KIPPUR:
                return "יום כיפור";
            case EREV_SUKKOT:
                return "ערב סוכות";
            case SUKKOT_CHAG_RISHON:
                return "יום טוב של סוכות";
            case EREV_ROSH_HASHANA:
                return "ערב ראש השנה";
            case ROSH_HASHANA:
                return "ראש השנה";
            case TU_BEAV:
                return ""; // only used for title of tfila. it's the same as the date so no need for it
            case HOL_HAMOED_SUCCOT:
                return "חול המועד סוכות";
            case HOSHANA_RABA:
                return "הושענה רבה";
            case SIMCHAT_TORA:
                return "שמחת תורה";
            case TU_BESHVAT:
                return ""; // only used for title of tfila. it's the same as the date so no need for it
            case TZOM_GEDALYA:
                return "צום גדליה";
            case ISROO_CHAG_PESSACH:
            case ISROO_CHAG_SHAVUOT:
            case ISROO_CHAG_SUKKOT:
                return "אסרו חג";
            case LAG_BAOMER:
                return "לג בעומר";
            case TAANIT_ESTHER:
                return "תענית אסתר";
            case YOM_HAATZMAUT:
                return "יום העצמאות";
            case YOM_HASHOA:
                return "יום השואה";
            case YOM_HAZIKARON:
                return "יום הזכרון";
            case YOM_YERUSHALAYIM:
                return "יום ירושלים";
            case CHANUKA:
                return "חנוכה";
            case NONE:
                return "";
        }
        return "";
    }

    /***
     *
     * @param hebrew_date number of hebrew date
     * @return number of sfirat haomer 0 if not sfirat haomer
     */
    public Integer check_sfirat_haomer(Integer hebrew_date) {
        if (hebrew_month_enum.equals(HebrewMonths.NISSAN) && hebrew_date >= 15) {
            return hebrew_date - 14;
        } else if (hebrew_month_enum.equals(HebrewMonths.IYAR)) {
            return hebrew_date + 16;
        } else if (hebrew_month_enum.equals(HebrewMonths.SIVAN) && hebrew_date < 5) {
            return hebrew_date + 45;
        }
        return 0;
    }

//    public boolean tal_matar(Date date) {
//        return !((date.before(this.seven_cheshvan)) && (date.after(this.yom_rishon_shel_pessach)));
//    }

//    public boolean arvit_tal_matar(Date date) {
//        return !(date.before(new Date(this.seven_cheshvan.getTime() - (1000 * 60 * 60 * 24))) && (date.after(this.yom_rishon_shel_pessach)) || (date.equals(this.yom_rishon_shel_pessach)));
//    }
//
//    public boolean mashiv_haroach(Date date) {
//        return !((date.before(this.shmini_acheret)) && (date.after(this.yom_rishon_shel_pessach) || date.equals(this.yom_rishon_shel_pessach)));
//    }

    public static boolean check_arvit_tal_umatar(){
        if(hebrew_month_enum.equals(HebrewMonths.HESHVAN) && hebrew_date==6){
            return true;
        }
        else if (hebrew_month_enum.equals(HebrewMonths.NISSAN) && hebrew_date==15) return false;
        else return check_tal_matar();
    }

    public static boolean check_tal_matar(){
        switch(hebrew_month_enum){
            case IYAR:
            case SIVAN:
            case TAMOOZ:
            case AV:
            case ELUL:
            case TISHREY: return false;
            case NISSAN:
                return hebrew_date <= 15;
            case HESHVAN:
                return hebrew_date >= 7;
            default: return true;
        }
    }

    public static boolean check_mashiv_harooah(){
        switch(hebrew_month_enum){
            case IYAR:
            case SIVAN:
            case TAMOOZ:
            case AV:
            case ELUL: return false;
            case NISSAN:
                return hebrew_date <= 15;
            case TISHREY:
                return hebrew_date >= 22;
            default: return true;
        }
    }


    public static String sfirat_haomer_string(Integer sfirat_haomer) {
        int asarot = (sfirat_haomer / 10) * 10;
        int yehidot = sfirat_haomer % 10;
        int shavoot = sfirat_haomer / 7;
        int yamim = sfirat_haomer % 7;
        String sfirat_haomer_s = sfirat_haomer < 21 ? number_to_string_date(sfirat_haomer) :
                (yehidot == 2 ? "שנים" : number_to_string_date(yehidot)) + (yehidot == 0 ? "" :
                        " ו") + number_to_string_date(asarot);
        String shavoot_s = number_to_string_date(shavoot);
        String yamim_s = number_to_string_date(yamim);
        String all_together = sfirat_haomer < 14 ? (sfirat_haomer < 7 ? "היום " + (sfirat_haomer == 1 ? "יום " +
                "אחד " :
                sfirat_haomer_s + " ימים ") :
                "היום " + sfirat_haomer_s + (sfirat_haomer < 11 ? " ימים " : "") +
                        " שהם " + "שבוע אחד " + (!yamim_s.equals("") ? (yamim == 1 ? "ויום אחד" : "ו" + yamim_s + " ימים") : "")) :
                "היום " + sfirat_haomer_s +
                        " שהם " + shavoot_s + " שבועות " + (!yamim_s.equals("") ? (yamim == 1 ? "ויום אחד" : "ו" + yamim_s + " ימים") : "");
        return all_together;


    }

    public static String number_to_string_date(int day_num) {
        switch (day_num) {
            case 1:
                return "אחד";

            case 2:
                return "שני";

            case 3:
                return "שלשה";

            case 4:
                return "ארבעה";

            case 5:
                return "חמשה";

            case 6:
                return "ששה";

            case 7:
                return "שבעה";

            case 8:
                return "שמונה";

            case 9:
                return "תשעה";

            case 10:
                return "עשרה";

            case 11:
                return "אחד עשר יום";

            case 12:
                return "שנים עשר יום";

            case 13:
                return "שלושה עשר יום";

            case 14:
                return "ארבעה עשר יום";

            case 15:
                return "חמשה עשר יום";

            case 16:
                return "ששה עשר יום";

            case 17:
                return "שבעה עשר יום";

            case 18:
                return "שמונה עשר יום";

            case 19:
                return "תשעה עשר יום";

            case 20:
                return "עשרים יום";

            case 30:
                return "שלושים יום";

            case 40:
                return "ארבעים יום";

            default:
                return "";
        }
    }

    public Context getContext() {
        return this;
    }

    public static boolean CheckVayehiNoam(DatesFromTable datesFromTable){
        switch (datesFromTable.hebrew_month_enum){
            case TISHREY:
                return (hebrew_date<3 || hebrew_date> 21);
            case NISSAN:
                return (hebrew_date<=8 || hebrew_date>= 21);
            case IYAR:
                return hebrew_date< 29;
            case SIVAN:
                return hebrew_date>6;
            case AV:
                return hebrew_date<=2 || hebrew_date>10;
            case ELUL:
                return  hebrew_date < 24;
            default:return true;
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void update_date_after_midnight_before_sunrise(tfilaApp app){
        if(app.info.zmanim.getAlot_hashachar_hour()>(LocalTime.now(TimeZone.getDefault().toZoneId()).getHour())){
            Date dt = new Date();
            Calendar c = Calendar.getInstance();
            c.setTime(dt);
            c.add(Calendar.DATE, -1);
            dt = c.getTime();

            date_str = new SimpleDateFormat("dd/MM/yy").format(dt);
        }
    }

    private void checkForDownloads(){
        if(app.info.sp.getString("visited_download_audio", "false").equals("true")){
            return;
        }


            String noosach = app.info.sp.getString("shortcut_noosach", "מרוקו");
        switch (noosach){
            case "אשכנז":
            case "ספרד":
                if(app.info.sp.getString("ittai"+ app.versionCode, "false").equals("false")){
                    Intent intent = new Intent(this, DownloadAudio.class);
                    startActivity(intent);
                    this.finish();
                }
                break;
            case "עדות_המזרח":
            case "מרוקו":
                if(app.info.sp.getString("ziv"+ app.versionCode, "false").equals("false")){
                    Intent intent = new Intent(this, DownloadAudio.class);
                    startActivity(intent);
                    this.finish();
                }
                    break;
        }
    }
}
