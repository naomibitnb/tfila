package com.vers1.tfila;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;

import com.vers1.tfila.Ashkenaz.AshkenazArvitSound;
import com.vers1.tfila.Ashkenaz.AshkenazMinchaSound;
import com.vers1.tfila.Ashkenaz.AshkenazShachrit;
import com.vers1.tfila.EdotMizrach.EdotMizrachArvit;
import com.vers1.tfila.EdotMizrach.EdotMizrachMincha;
import com.vers1.tfila.EdotMizrach.EdotMizrachShachrit;
import com.vers1.tfila.Morocco.MarocoArvit;
import com.vers1.tfila.Morocco.MarocoMincha;
import com.vers1.tfila.Morocco.MarocoShachrit;
import com.vers1.tfila.Settings.SettingsMenu;
import com.vers1.tfila.Sfard.SfardArvit;
import com.vers1.tfila.Sfard.SfardMincha;
import com.vers1.tfila.Sfard.SfardShachrit;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class OpeningMenu extends ActivityAncesterDiffActionBar {
    public static String wich_tfila = "";
    public static String wich_nosach = "";
    public static String date_str;
    public static String day_of_week;
    public static String hebrew_month;
    public static Integer hebrew_date;
    public static Integer sfirat_haomer;
    public static String sfirat_haomer_a;
    public static String sfirat_haomer_s;
    public static String sfirat_haomer_e;
    public static String special_day;
    public static String special_day_hebrew;
    public static String next_day_special_day = "";
    public static String next_day_special_day_hebrew = "";
    public static String next_day_month = "";
    public static String next_day_day = "";
    public static String no_tachanoon;
    public static String kriat_hatora;
    public static Boolean aseret_yemei_tshova;
    public static Boolean yom_tov = false;
    public static Date shmini_acheret;
    public static Date seven_cheshvan;
    public static Date yom_rishon_shel_pessach;
    public static Boolean tal_matar;
    public static Boolean arvit_tal_matar;
    public static Boolean mashiv_haroach;
    public static Boolean rosh_hodesh;
    public static String mincha_no_tachanoon;
    public static String wich_purim = "purim_non_yerushalaim";

    DatesFromTable datesFromTable;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        tfilaApp app = (tfilaApp) getApplicationContext();
        app.location.locationRequest(this);
        app.setLocale(this);
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(app);

        setContentView(R.layout.activity_opening_menu);
        centerTitle();
        setTitle(getResources().getString(R.string.app_name));
        this.date_str = ChangeDates.chosen_date;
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
            secondDate = sdf.parse(this.date_str);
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
        ChangeDates.dayOfWeek = strDays[c.get(c.DAY_OF_WEEK) - 1];
        assert firstDate != null;
//                long diffInMillies =
//                        Math.abs(secondDate.getTime() - firstDate.getTime());
//                final long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
        final int diff = ChangeDates.daysBetween(f, c);
        InputStream is = getResources().openRawResource(R.raw.dates_added);
        BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
        String line = "";
        int line_index = 0;
        while (true) {
            try {
                line_index++;
                if (((line = reader.readLine()) == null) || (line_index == diff + 5)) {
                    break;
                }
                if (line_index == 2) {
                    String[] tokens = line.split(",");
                    this.shmini_acheret = sdf.parse(tokens[0]);
                }
                if (line_index == 3) {
                    String[] tokens = line.split(",");
                    this.seven_cheshvan = sdf.parse(tokens[0]);

                }
                if (line_index == 4) {
                    String[] tokens = line.split(",");
                    this.yom_rishon_shel_pessach = sdf.parse(tokens[0]);
                    this.tal_matar = tal_matar(sdf.parse(this.date_str));
                    this.arvit_tal_matar = arvit_tal_matar(sdf.parse(this.date_str));
                    this.mashiv_haroach = mashiv_haroach(sdf.parse(this.date_str));

                }
            } catch (IOException | ParseException e) {
                e.printStackTrace();
            }
        }
        String[] tokens = line.split(",");
        day_of_week = tokens[5].toLowerCase();
        hebrew_month = tokens[1];
        hebrew_date = Integer.parseInt(tokens[2]);
        kriat_hatora = tokens.length <= 6 ? "" : tokens[6];
        aseret_yemei_tshova = this.hebrew_month.equals("tishrei") && this.hebrew_date
                <= 10 && this.hebrew_date >= 1;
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


        special_day = tokens[3].equals("") ? this.speical_day(hebrew_month, hebrew_date) : tokens[3];
        special_day_hebrew = get_hebrew_special_day(special_day);
        no_tachanoon = this.no_tahanoon(hebrew_month, hebrew_date, special_day);
        if (special_day.equals("purim_non_yerushalaim")) {
            if (OpeningMenu.wich_purim.equals("purim_non_yerushalaim")) {
                special_day = "purim";
            } else {
                special_day = "";
                if (day_of_week.equals("friday")) {
                    special_day = "megilat ester";
                }
            }
        }
        if (special_day.equals("purim_yerushalaim")) {
            if (OpeningMenu.wich_purim.equals("purim_yerushalaim")) {
                special_day = "purim";
            } else {
                special_day = "";
            }
        }
        try {
            if (((line = reader.readLine()) != null)) {//check what with 31 december get new excel
                // maybe add the 1/1 of next year also to the end of previous year for connivance
                this.mincha_no_tachanoon = this.no_tachanoon;
//                 if (mincha_no_tachanoon.equals(""))
                if (true) {
                    String[] next_day_tokens = line.split(",");
                    next_day_month = next_day_tokens[1];
                    next_day_day = next_day_tokens[2];
                    this.next_day_special_day = next_day_tokens[3].equals("") ?
                            this.speical_day(next_day_tokens[1],
                                    Integer.parseInt(next_day_tokens[2])) :
                            next_day_tokens[3];
                    if (next_day_special_day.equals("purim_non_yerushalaim")) {
                        if (OpeningMenu.wich_purim.equals("purim_non_yerushalaim")) {
                            next_day_special_day = "purim";
                        } else {
                            next_day_special_day = "";
                            if (day_of_week.equals("thursday")) {
                                next_day_special_day = "megilat ester";
                            }
                        }
                    }
                    if (next_day_special_day.equals("purim_yerushalaim")) {
                        if (OpeningMenu.wich_purim.equals("purim_yerushalaim")) {
                            next_day_special_day = "purim";
                        } else {
                            next_day_special_day = "";
                        }
                    }
                    String next_day_no_tachanoon = next_day_tokens[4].equals("") ?
                            this.no_tahanoon(next_day_tokens[1],
                                    Integer.parseInt(next_day_tokens[2]), next_day_special_day) : next_day_tokens[4];
                    this.mincha_no_tachanoon = next_day_no_tachanoon;
                    if (next_day_special_day.equals("erev rosh hashana") || next_day_special_day.equals("erev " +
                            "yom kippur") || next_day_special_day.equals("pessach sheni")) {
                        this.mincha_no_tachanoon = "";
                    }

                }
                next_day_special_day_hebrew = get_hebrew_special_day(next_day_special_day);
            }
        } catch (IOException e) {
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
        Button shortcut = findViewById(R.id.button5);

        String currentTfila = app.info.zmanim.getCurrentTfila();
        TextView zmanim = findViewById(R.id.zmanim_string);
        switch (currentTfila){
            case "שחרית":
                zmanim.setText("סוף זמן תפילת שחרית-"+ app.info.zmanim.sof_tfila_hour +":"+app.info.zmanim.getSof_tfila_minuteString()+"\n"+
                        "סוף זמן קריאת שמע-"  + app.info.zmanim.sof_shma_hour +":"+app.info.zmanim.getSof_shma_minuteString());
                break;
            case "מנחה":
                zmanim.setText( "ניתן להתחיל להתפלל מנחה בשעה-" + app.info.zmanim.getMinha_gdola_hourString()+":"+app.info.zmanim.getMinha_gdola_minuteString()+"\n"+
                        " עד לשקיעה בשעה-" +app.info.zmanim.sunset_hour +":"+ app.info.zmanim.getSunset_minuteString() +"\n"+
                        "ובדיעבד 13 וחצי דקות אחר כך");
                break;
            case "ערבית":
                zmanim.setText("צאת הכוכבים בשעה-"  +app.info.zmanim.tzet_hakohavim_hour +":"+ app.info.zmanim.getTzet_hakohavim_minuteString());
                break;
        }


        String tfilaType = sp.getString("shortcut_tfilaType", "השמעה");
        String noosach = sp.getString("shortcut_noosach", "מרוקו");


        shortcut.setText("תפילת " + currentTfila + "\n" + " נוסח " + noosach.replace('_', ' '));
        shortcut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                wich_tfila = currentTfila;
                wich_nosach = noosach;

                Intent intent;
                switch (tfilaType) {
                    case "יחיד":
                        ChooseMinyanYahid.yahid = true;
                        ChooseMinyanYahid.sound = false;
                        ChooseMinyanYahid.minyan = false;
                        break;
                    case "השמעה":
                        ChooseMinyanYahid.yahid = true;
                        ChooseMinyanYahid.sound = true;
                        ChooseMinyanYahid.minyan = false;
                        break;
                }

                switch (currentTfila) {
                    case "שחרית":
                        switch (noosach) {
                            case "אשכנז":
                                intent = new Intent(OpeningMenu.this,
                                        AshkenazShachrit.class);
                                intent.putExtra("datesFromTable", datesFromTable);
                                startActivity(intent);
                                break;
                            case "ספרד":
                                intent = new Intent(OpeningMenu.this,
                                        SfardShachrit.class);
                                intent.putExtra("datesFromTable", datesFromTable);

                                startActivity(intent);
                                break;
                            case "עדות המזרח":
                                intent = new Intent(OpeningMenu.this,
                                        EdotMizrachShachrit.class);
                                intent.putExtra("datesFromTable", datesFromTable);
                                startActivity(intent);
                                break;
                            case "מרוקו":
                                intent = new Intent(OpeningMenu.this,
                                        MarocoShachrit.class);
                                intent.putExtra("datesFromTable", datesFromTable);
                                startActivity(intent);
                                break;

                        }
                        break;
                    case "מנחה":
                        switch (noosach) {
                            case "אשכנז":
                                intent = new Intent(OpeningMenu.this,
                                        AshkenazMinchaSound.class);
                                intent.putExtra("datesFromTable", datesFromTable);
                                startActivity(intent);
                                break;
                            case "ספרד":
                                intent = new Intent(OpeningMenu.this,
                                        SfardMincha.class);
                                intent.putExtra("datesFromTable", datesFromTable);
                                startActivity(intent);
                                break;
                            case "עדות המזרח":
                                intent = new Intent(OpeningMenu.this,
                                        EdotMizrachMincha.class);
                                intent.putExtra("datesFromTable", datesFromTable);
                                startActivity(intent);
                                break;
                            case "מרוקו":
                                intent = new Intent(OpeningMenu.this,
                                        MarocoMincha.class);
                                intent.putExtra("datesFromTable", datesFromTable);
                                startActivity(intent);
                                break;

                        }
                        break;
                    case "ערבית":
                        switch (noosach) {
                            case "אשכנז":
                                intent = new Intent(OpeningMenu.this,
                                        AshkenazArvitSound.class);
                                intent.putExtra("datesFromTable", datesFromTable);
                                startActivity(intent);
                                break;
                            case "ספרד":
                                intent = new Intent(OpeningMenu.this,
                                        SfardArvit.class);
                                intent.putExtra("datesFromTable", datesFromTable);
                                startActivity(intent);
                                break;
                            case "עדות המזרח":
                                intent = new Intent(OpeningMenu.this,
                                        EdotMizrachArvit.class);
                                intent.putExtra("datesFromTable", datesFromTable);
                                startActivity(intent);
                                break;
                            case "מרוקו":
                                intent = new Intent(OpeningMenu.this,
                                        MarocoArvit.class);
                                intent.putExtra("datesFromTable", datesFromTable);
                                startActivity(intent);
                                break;
                        }
                }
            }
        });

        datesFromTable = new DatesFromTable(
                wich_tfila, wich_nosach, date_str, day_of_week, hebrew_month, hebrew_date, sfirat_haomer, sfirat_haomer_a, sfirat_haomer_s, sfirat_haomer_e, special_day, special_day_hebrew, next_day_special_day, next_day_special_day_hebrew, next_day_month, next_day_day, no_tachanoon, kriat_hatora, aseret_yemei_tshova, yom_tov, shmini_acheret, seven_cheshvan, yom_rishon_shel_pessach, tal_matar, arvit_tal_matar, mashiv_haroach, rosh_hodesh, mincha_no_tachanoon, wich_purim
        );

    }

    public String MessageReminder() {
        if (sfirat_haomer > 0) {
            return "לא לשכוח לספור ספירת העומר";
        }
        if (hebrew_month.equals("nissan")) {
            return "לא לשכוח לברך ברכת האילנות החודש";
        }
        if (special_day.equals("erev yom kippur")) {
            return "לא לשכוח לעשות כפרות";
        }
        if (hebrew_month.equals("adar") && hebrew_date == 14) {
            return "תזכורת מחצית השקל";
        }
        return "לעילוי נשמת מזל בת אסתר";
    }

    public String no_tahanoon(String hebrew_month, Integer hebrew_date, String special_day)//check
    // yehuda did
    // pessach2 adar katan .and what happens when purin is reskejual with tahanoon in origin day
    // check what with taniot chibor make sure mincha befure kippur and rosh are no tahanoon
    {
        if (OpeningMenu.special_day.equals("tanit ester") || OpeningMenu.special_day.equals("tzom gedalya") || OpeningMenu.special_day.equals("asara betevet") || OpeningMenu.special_day.equals("17 tamuz")) {//all tanit chibor check
            return "";//this is the place to put all the speical days that there is a need to say
            // tahanoon
        }
        if (!(special_day.equals(""))) {//check if there is a special day we do say tahanoon
            return "yes";
        }
        if (day_of_week.equals("saturday")) {
            return "yes";
        }
        if (rosh_hodesh) {
            return "yes";
        }
        if (hebrew_month.equals("nissan")) {
            return "yes";
        }
        if (hebrew_month.equals("thisrei") && 11 <= hebrew_date) {
            return "yes";
        }
        if (hebrew_month.equals("sivan") && hebrew_date <= 12 && 1 <= hebrew_date) {
            return "yes";
        }
        return "";
    }

    public String speical_day(String hebrew_month, Integer hebrew_date) {
        if (hebrew_month.equals("nissan") && hebrew_date == 14) {
            return "erev pessach";
        }
        if (hebrew_month.equals("nissan") && hebrew_date == 15) {
            yom_tov = true;
            return "leil haseder";
        }
        if (hebrew_month.equals("iyar") && hebrew_date == 14) {
            return "pessach sheni";
        }
        if (hebrew_month.equals("nissan") && hebrew_date <= 20 && 16 <= hebrew_date) {
            return "hol hamoed pessach";
        }
        if (hebrew_month.equals("nissan") && hebrew_date == 21) {
            yom_tov = true;
            return "shvi shelpessach";
        }
        if (hebrew_month.equals("sivan") && hebrew_date == 5) {
            return "erev shavoot";
        }
        if (hebrew_month.equals("sivan") && hebrew_date == 6) {
            yom_tov = true;
            return "shavoot";
        }
        if (hebrew_month.equals("sivan") && hebrew_date == 7) {
            yom_tov = true;
            return "isrochag shavoot";
        }
        if (hebrew_month.equals("nissan") && hebrew_date == 7) {
            return "isrochag pessach";
        }
        if (hebrew_month.equals("av") && hebrew_date == 15) {
            return "to beav";
        }
        if (hebrew_month.equals("elul") && hebrew_date == 29) {
            return "erev rosh hashana";
        }
        if (hebrew_month.equals("tishrei") && hebrew_date <= 2 && 1 <= hebrew_date) {
            yom_tov = true;
            return "rosh hashana";
        }
        if (hebrew_month.equals("tishrei") && hebrew_date == 9) {
            return "erev yom kippur";
        }
        if (hebrew_month.equals("tishrei") && hebrew_date == 10) {
            yom_tov = true;
            return "yom kippur";
        }
        if (hebrew_month.equals("tishrei") && hebrew_date == 14) {
            return "erev sukkot";
        }
        if (hebrew_month.equals("tishrei") && hebrew_date == 15) {
            yom_tov = true;
            return "sukkot chag rishon";
        }
        if (hebrew_month.equals("tishrei") && hebrew_date <= 20 && 16 <= hebrew_date) {
            return "hol hamoed sukkot";
        }
        if (hebrew_month.equals("tishrei") && hebrew_date == 21) {
            return "hoshanaRaba";
        }
        if (hebrew_month.equals("tishrei") && hebrew_date == 22) {
            yom_tov = true;
            return "simhat tora";
        }
        if (hebrew_month.equals("tishrei") && hebrew_date == 23) {
            return "isrohag sukkot";
        }
        if (hebrew_month.equals("shvat") && hebrew_date == 15) {
            return "to beshvat";
        }
        return "";
    }

    public String get_hebrew_special_day(String special_day) {
        switch (special_day) {
            case "erev pessach":
                return "ערב פסח";
            case "leil haseder":
                return "ליל הסדר";
            case "pessach sheni":
                return "פסח שני";
            case "hol hamoed pessach":
                return "חול המועד פסח";
            case "shvi shelpessach":
                return "שביעי של פסח";
            case "erev shavoo":
                return "ערב שבועות";
            case "shavoot":
                return "שבועות";
            case "isrochag shavoot":
                return "אסרו חג שבועות";
            case "erev yom kippur":
                return "ערב יום כיפור";
            case "yom kippur":
                return "יום כיפור";
            case "erev sukkot":
                return "ערב סוכות";
            case "sukkot chag rishon":
                return "יום טוב של סוכות";
            case "erev rosh hashana":
                return "ערב ראש השנה";
            case "rosh hashana":
                return "ראש השנה";
            case "to beav":
                return "טו באב";
            case "hol hamoed sukkot":
                return "חול המועד סוכות";
            case "hoshanaRaba":
                return "הושענה רבה";
            case "simhat tora":
                return "שמחת תורה";
            case "isrohag sukkot":
                return "אסרו חג סוכות";
            case "to beshvat":
                return "טו בשבט";

        }
        return "";
    }

    /***
     *
     * @param hebrew_date number of hebrew date
     * @return number of sfirat haomer 0 if not sfirat haomer
     */
    public Integer check_sfirat_haomer(Integer hebrew_date) {
        if (hebrew_month.equals("nissan") && hebrew_date >= 15) {
            return hebrew_date - 14;
        } else if (hebrew_month.equals("iyar")) {
            return hebrew_date + 15;
        } else if (hebrew_month.equals("sivan") && hebrew_date < 6) {
            return hebrew_date + 44;
        }
        return 0;
    }

    public boolean tal_matar(Date date) {
        return !((date.before(this.seven_cheshvan)) && (date.after(this.yom_rishon_shel_pessach)));
    }

    public boolean arvit_tal_matar(Date date) {
        return !(date.before(new Date(this.seven_cheshvan.getTime() - (1000 * 60 * 60 * 24))) && (date.after(this.yom_rishon_shel_pessach)) || (date.equals(this.yom_rishon_shel_pessach)));
    }

    public boolean mashiv_haroach(Date date) {
        return !((date.before(this.shmini_acheret)) && (date.after(this.yom_rishon_shel_pessach) || date.equals(this.yom_rishon_shel_pessach)));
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
                        " שהם " + "שבוע אחד " + (yamim_s != "" ? (yamim == 1 ? "ויום אחד" : "ו" + yamim_s + " ימים") : "")) :
                "היום " + sfirat_haomer_s +
                        " שהם " + shavoot_s + " שבועות " + (yamim_s != "" ? (yamim == 1 ? "ויום אחד" : "ו" + yamim_s + " ימים") : "");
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


}
