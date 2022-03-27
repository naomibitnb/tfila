package com.vers1.tfila;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.CalendarView;
import android.widget.Toast;

import com.vers1.tfila.enums.HebrewMonths;
import com.vers1.tfila.enums.SpecialDays;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class ChangeDates extends ActivityAncester {
    @SuppressLint("SimpleDateFormat")
    static String chosen_date=new SimpleDateFormat("dd/MM/yy").format(new Date());
    static String chosen_date_hebrew;
    @SuppressLint("SimpleDateFormat")
    static String dayOfWeek =
            new SimpleDateFormat("EEEE", Locale.ENGLISH).format(Calendar.getInstance().getTime()).toLowerCase();
//    static String dayOfWeekHebrew = month_english_to_hebrew()


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();setTitle(getString(R.string.choose_date));

        CalendarView simpleCalendarView = (CalendarView) findViewById(R.id.simpleCalendarView); // get the reference of CalendarView
        simpleCalendarView.setMaxDate((long) (simpleCalendarView.getMaxDate()*1.2));
        simpleCalendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            public void onSelectedDayChange(CalendarView view, final int year, int month,
                                            final int dayOfMonth) {
                Button ishor=(Button)findViewById(R.id.ishor);
                ishor.setVisibility(View.VISIBLE); //To set visible
                Date firstDate = null;
                try {
                    firstDate =
                            new SimpleDateFormat("dd/MM/yy", Locale.ENGLISH).parse("01/01/" + "2021");
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                Date secondDate = null;
                try {
                    secondDate =
                            new SimpleDateFormat("dd/MM/yy", Locale.ENGLISH).parse(dayOfMonth +
                                    "/" + ++month + "/" + year);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                Calendar c = Calendar.getInstance();
                assert secondDate != null;
                c.setTime(secondDate);
                Calendar f = Calendar.getInstance();
                f.setTime(firstDate);
                String[] strDays = new String[] { "sunday", "monday", "tuesday","wednesday",
                        "thursday","friday", "saturday" };
                ChangeDates.dayOfWeek = strDays[c.get(c.DAY_OF_WEEK)-1];

                assert firstDate != null;
                final int diff = daysBetween(f,c);
                InputStream is = getResources().openRawResource(R.raw.dates_added);
                BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
                String line = "";
                int line_index = 0;
                while (true) {
                    try {
                        line_index++;
                        if (((line = reader.readLine()) == null) || (line_index == diff + 5))
                            break;
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                assert line != null;
                String[] tokens = line.split(",");
                Calendar calendar = Calendar.getInstance();
//                day_of_week=
//                        new SimpleDateFormat("EEEE", Locale.ENGLISH).format(calendar.getTime()).toLowerCase();
                String hebrew_month_chosen = tokens[1];
                final String hebrew_month_chosen_hebrew = month_english_to_hebrew(monthStringToEnum(hebrew_month_chosen));
                int hebrew_date_chosen = Integer.parseInt(tokens[2]);
                final String the_num_hebrew = day_Of_month_to_hebrew(hebrew_date_chosen);
                TextView textView = (TextView) findViewById(R.id.your_choise_is);
//                textView.setText("בחרת ב"+the_num_hebrew+hebrew_month_chosen_hebrew+"לחץ לאישור"); //set text for text view
                textView.setText(getString(R.string.you_chose)+the_num_hebrew+hebrew_month_chosen_hebrew+getString(R.string.press_to_accept));
                final int finalMonth = month;
                findViewById(R.id.ishor).setOnClickListener(new View.OnClickListener() {
                    public void onClick(View v) {
                        chosen_date = dayOfMonth + "/" + finalMonth + "/" + year;
                        chosen_date_hebrew = hebrew_month_chosen_hebrew +" "+ the_num_hebrew;
                        Intent intent = new Intent(ChangeDates.this, OpeningMenu.class);
                        startActivity(intent);
                    }
                });
            }
        });
    }
    static public String day_Of_month_to_hebrew(int day) {
        String hebrew = "ל',כ'ט,כ'ח,כ'ז,כ'ו,כ'ה,כ'ד,כ'ג,כ'ב,כ'א,כ',י'ט,י'ח,י'ז,ט'ז,ט'ו,י'ד,י'ג,י'ב,י'א,י',ט'," +
                "ח'," +
                "ז',ו',ה',ד',ג',ב',א'";
        String[] list_hebrew = hebrew.split(",");
        return list_hebrew[30-day];
    }

    static public String day_Of_week_to_hebrew(String day) {
        String yom = "יום ";
        switch(day){
            case "sunday":
                return  yom+"ראשון";
            case "moday":
                return  yom+"שני";
            case "tuesday":
                return  yom+"שלישי";
            case "wednesday":
                return  yom+"רביעי";
            case "thursday":
                return  yom+"חמישי";
            case "friday":
                return  yom+"שישי";
            case "saturday":
                return  yom+"שבת";
            default:
                return "";
        }
    }

    static public String month_english_to_hebrew(HebrewMonths month) {
        switch (month) {
            case ELUL:
            return " אלול ";
            case TISHREY:
            return " תישרי ";
            case HESHVAN:
            return " חשון ";
            case KISLEV:
            return " כסלו ";
            case TEVET:
            return " טבת ";
            case SHVAT:
            return " שבט ";
            case ADAR:
            return " אדר ";
            case NISSAN:
            return " ניסן ";
            case IYAR:
            return " אייר ";
            case SIVAN:
            return " סיון ";
            case TAMOOZ:
            return " תמוז ";
            case AV:
            return " אב ";
            case ADAR_B:
            return " אדר ב ";
            case ADAR_A:
            return " אדר א ";
        default:
            return "";
        }
    }
    public static int daysBetween(Calendar day1, Calendar day2){
        Calendar dayOne = (Calendar) day1.clone(),
                dayTwo = (Calendar) day2.clone();
        if (dayOne.get(Calendar.YEAR) == dayTwo.get(Calendar.YEAR)) {
            return Math.abs(dayOne.get(Calendar.DAY_OF_YEAR) - dayTwo.get(Calendar.DAY_OF_YEAR));
        } else {
            if (dayTwo.get(Calendar.YEAR) > dayOne.get(Calendar.YEAR)) {
                //swap them
                Calendar temp = dayOne;
                dayOne = dayTwo;
                dayTwo = temp;
            }
            int extraDays = 0;
            int dayOneOriginalYearDays = dayOne.get(Calendar.DAY_OF_YEAR);
            while (dayOne.get(Calendar.YEAR) > dayTwo.get(Calendar.YEAR)) {
                dayOne.add(Calendar.YEAR, -1);
                // getActualMaximum() important for leap years
                extraDays += dayOne.getActualMaximum(Calendar.DAY_OF_YEAR);
            }
            return extraDays - dayTwo.get(Calendar.DAY_OF_YEAR) + dayOneOriginalYearDays ;
        }
    }

    public void refreshDate(){

    }

    static public String nextMonth(String month) {
        switch (month) {
            case "elul":
                return " tishrei ";
            case "tishrei":
                return " heshvan ";
            case "heshvan":
                return " kislev ";
            case "kislev":
                return " tevet ";
            case "tevet":
                return " shvat ";
            case "shvat":
                return " adar ";
            case "adar":
                return " nissan ";
            case "nissan":
                return " iyar ";
            case "iyar":
                return " sivan ";
            case "sivan":
                return " tamuz ";
            case "tamuz":
                return " av ";
            case "av":
                return " elul ";
            case "adar b":
                return "nissan";
            case "adar a":
                return "adar b";
            default:
                return "";
        }
    }

    static public HebrewMonths monthStringToEnum(String month) {
        switch (month) {
            case "elul": return HebrewMonths.ELUL;
            case "tishrei": return HebrewMonths.TISHREY;
            case "heshvan": return HebrewMonths.HESHVAN;
            case "kislev": return HebrewMonths.KISLEV;
            case "tevet": return HebrewMonths.TEVET;
            case "shvat": return HebrewMonths.SHVAT;
            case "adar": return HebrewMonths.ADAR;
            case "nissan": return HebrewMonths.NISSAN;
            case "iyar": return HebrewMonths.IYAR;
            case "sivan": return HebrewMonths.SIVAN;
            case "tamuz": return HebrewMonths.TAMOOZ;
            case "av": return HebrewMonths.AV;
            case "adar b": return HebrewMonths.ADAR_B;
            case "adar a": return HebrewMonths.ADAR_A;
            default: return HebrewMonths.BLANK;
        }
    }

    static public String next_day_Of_week(String day) {
        String yom = "יום ";
        switch(day){
            case "sunday":
                return  "moday";
            case "moday":
                return  "tuesday";
            case "tuesday":
                return  "wednesday";
            case "wednesday":
                return "thursday";
            case "thursday":
                return  "friday";
            case "friday":
                return  "saturday";
            case "saturday":
                return  "sunday";
            default:
                return "";
        }
    }

    static public SpecialDays SpecialDayStringToEnum(String specialDay) throws Exception {
        switch (specialDay){
            case "":
                return SpecialDays.NONE;
            case "erev rosh hashana":
                return SpecialDays.EREV_ROSH_HASHANA;
            case "rosh hashana":
                return SpecialDays.ROSH_HASHANA;
            case "tzom gedalya":
                return SpecialDays.TZOM_GEDALYA;
            case "erev yom kippur":
            case "erevYomKipor":
                return SpecialDays.EREV_YOM_KIPPUR;
            case "yom kippur":
                return SpecialDays.YOM_KIPPUR;
            case "erev sukkot":
                return SpecialDays.EREV_SUKKOT;
            case "sukkot chag rishon":
                return SpecialDays.SUKKOT_CHAG_RISHON;
            case "hol hamoed sukkot":
                return SpecialDays.HOL_HAMOED_SUCCOT;
            case "hoshanaRaba":
                return SpecialDays.HOSHANA_RABA;
            case "simhat tora":
                return SpecialDays.SIMCHAT_TORA;
            case "isrohag sukkot":
                return SpecialDays.ISROO_CHAG_SUKKOT;
            case "chanoka":
                return SpecialDays.CHANUKA;
            case "asara betevet":
                return SpecialDays.ASARA_BETEVET;
            case "to beshvat":
                return SpecialDays.TU_BESHVAT;
            case "tanit ester":
                return SpecialDays.TAANIT_ESTHER;
            case "purim katan":
                return SpecialDays.PURIM_KATAN;
            case "purim_non_yerushalaim":
                return SpecialDays.PURIM_NON_YERUSHALAYIM;
            case "purim_yerushalaim":
                return SpecialDays.PURIM_YERUSHALAYIM;
            case "purim":
                return SpecialDays.PURIM;
            case "erev pessach":
            case "erevPessach":
                return SpecialDays.EREV_PESSACH;
            case "leil haseder":
                return SpecialDays.LEIL_HASEDER;
            case "hol hamoed pessach":
                return SpecialDays.HOL_HAMOED_PESSACH;
            case "shvi shelpessach":
                return SpecialDays.SHVII_SHEL_PESSACH;
            case "isrochag pessach":
                return SpecialDays.ISROO_CHAG_PESSACH;
            case "pessach sheni":
                return SpecialDays.PESSACH_SHENI;
            case "yom hazicaeron":
                return SpecialDays.YOM_HAZIKARON;
            case "yom hazmaut":
                return SpecialDays.YOM_HAATZMAUT;
            case "yom yerushalem":
                return SpecialDays.YOM_YERUSHALAYIM;
            case "yom hashoa":
                return SpecialDays.YOM_HASHOA;


            case "erev shavoot":
                return SpecialDays.EREV_SHAVUOT;
            case "shavoot":
                return SpecialDays.SHAVUOT;
            case "isrochag shavoot":
                return SpecialDays.ISROO_CHAG_SHAVUOT;

            case "17 tamuz":
                return SpecialDays.SHEVA_ASAR_BETAMOOZ;
            case "tisha b'av":
                return SpecialDays.TISHA_BAV;

            case "to beav":
                return SpecialDays.TU_BEAV;

                default:
                    Log.e("error",specialDay );
                    throw new Exception("SPECIAL DAY NOT IN ENUM");

        }
    }
}