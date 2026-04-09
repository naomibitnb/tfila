package com.vers2.tfilati.SerializableClasses;

import com.vers2.tfilati.enums.HebrewMonths;
import com.vers2.tfilati.enums.SpecialDays;

import java.io.Serializable;
import java.util.Date;

public class DatesFromTable implements Serializable {
    public String wich_tfila = "";
    public String wich_nosach = "";
    public String date_str;
    public String day_of_week;
    public HebrewMonths hebrew_month_enum;
//    public String hebrew_month;
    public Integer hebrew_date;
    public Integer sfirat_haomer;
    public String sfirat_haomer_a;
    public String sfirat_haomer_s;
    public String sfirat_haomer_e;
    public SpecialDays special_day;
    public String special_day_hebrew;
    public SpecialDays next_day_special_day = SpecialDays.NONE;
    public String next_day_special_day_hebrew = "";
    public HebrewMonths next_day_month_enum;
    public String next_day_day = "";
    public String no_tachanoon;
    public String kriat_hatora;
    public Boolean aseret_yemei_tshova;
    public Boolean yom_tov = false;
    public Date shmini_acheret;
    public Date seven_cheshvan;
    public Date yom_rishon_shel_pessach;
    public Boolean tal_matar;
    public Boolean arvit_tal_matar;
    public Boolean mashiv_haroach;
    public Boolean rosh_hodesh;
    public String mincha_no_tachanoon;
    public String wich_purim;

    public DatesFromTable(
            String wich_tfila,
            String wich_nosach,
            String date_str,
            String day_of_week,
            HebrewMonths hebrew_month_enum,
            Integer hebrew_date,
            Integer sfirat_haomer,
            String sfirat_haomer_a,
            String sfirat_haomer_s,
            String sfirat_haomer_e,
            SpecialDays special_day,
            String special_day_hebrew,
            SpecialDays next_day_special_day,
            String next_day_special_day_hebrew,
            HebrewMonths next_day_month_enum,
            String next_day_day,
            String no_tachanoon,
            String kriat_hatora,
            Boolean aseret_yemei_tshova,
            Boolean yom_tov,
            Date shmini_acheret,
            Date seven_cheshvan,
//             Date yom_rishon_shel_pessach,
            Boolean tal_matar,
            Boolean arvit_tal_matar,
            Boolean mashiv_haroach,
            Boolean rosh_hodesh,
            String mincha_no_tachanoon,
            String wich_purim
    ){
        this.wich_tfila                 =   wich_tfila;
        this.wich_nosach                =    wich_nosach;
        this.date_str                   = date_str;
        this.day_of_week                =    day_of_week;
        this.hebrew_month_enum          =     hebrew_month_enum;

//        this.hebrew_month               =     hebrew_month;
        this.hebrew_date                =    hebrew_date;
        this.sfirat_haomer              =      sfirat_haomer;
        this.sfirat_haomer_a            =        sfirat_haomer_a;
        this.sfirat_haomer_s            =        sfirat_haomer_s;
        this.sfirat_haomer_e            =        sfirat_haomer_e;
        this.special_day                =    special_day;
        this.special_day_hebrew         =           special_day_hebrew;
        this.next_day_special_day       =             next_day_special_day;
        this.next_day_special_day_hebrew=                    next_day_special_day_hebrew;
        this.next_day_month_enum             =       next_day_month_enum;
        this.next_day_day               =     next_day_day;
        this.no_tachanoon               =     no_tachanoon;
        this.kriat_hatora               =     kriat_hatora;
        this.aseret_yemei_tshova        =            aseret_yemei_tshova;
        this.yom_tov                    =yom_tov;
        this.shmini_acheret             =       shmini_acheret;
        this.seven_cheshvan             =       seven_cheshvan;
//        this.yom_rishon_shel_pessach    =                yom_rishon_shel_pessach;
        this.tal_matar                  =  tal_matar;
        this.arvit_tal_matar            =        arvit_tal_matar;
        this.mashiv_haroach             =       mashiv_haroach;
        this.rosh_hodesh                =    rosh_hodesh;
        this.mincha_no_tachanoon        =            mincha_no_tachanoon;
        this.wich_purim                 =   wich_purim;
    }
}
