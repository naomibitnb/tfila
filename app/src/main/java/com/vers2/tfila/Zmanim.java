package com.vers2.tfilati;

import android.os.Build;

import androidx.annotation.RequiresApi;

import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.TimeZone;

public class Zmanim {
    private double zmanit_hour;

    private LocalTime sunrise;
    private LocalTime sunset;
    public int sunrise_hour;
    private int sunrise_minute;
    public int sunset_hour;
    private int sunset_minute;
    public int sof_shma_hour;
    private int sof_shma_minute;
    public int sof_tfila_hour;
    private int sof_tfila_minute;
    public int hazot_hayom_hour;
    private int hazot_hayom_minute;
    private int minha_gdola_hour;
    private int minha_gdola_minute;
    public int tzet_hakohavim_hour;
    private int tzet_hakohavim_minute;
    private int alot_hashachar_hour;
    private int alot_hashachar_minute;


    @RequiresApi(api = Build.VERSION_CODES.O)
    public void SetZmanim(ZonedDateTime newSunrise, ZonedDateTime newSunset) {
        this.setSunrise(newSunrise);
        this.setSunset(newSunset);
        this.setZmanit_hour();
        this.setOtherTimes();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void setZmanit_hour() {
        this.zmanit_hour = this.sunrise.until(this.sunset, ChronoUnit.MINUTES) / 12.0;
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void setSunrise(ZonedDateTime newSunrise) {
        this.sunrise = newSunrise.toLocalTime();
        this.sunrise_hour = sunrise.getHour();
        this.sunrise_minute = sunrise.getMinute();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void setSunset(ZonedDateTime newSunset) {
        this.sunset = newSunset.toLocalTime();
        this.sunset_hour = sunset.getHour();
        this.sunset_minute = sunset.getMinute();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void setOtherTimes() {
        this.setAlotHashachar();
        this.setSofShma();
        this.setSofTfila();
        this.setHazot();
        this.setMinchaGdola();
        this.setTzetHakohavim();
        this.is_before_shkia();
    }

    private int[] setAfterShaaZmanit(double after) {
        // zmanit_hour is the length of a shaa zmanit in minutes.
        int minutes = (int) (this.sunrise_hour * 60 + this.sunrise_minute + this.zmanit_hour * after);
        return new int[]{minutes / 60, minutes % 60};
    }


    private void setSofShma() {
        int[] arr = setAfterShaaZmanit(3);
        this.sof_shma_hour = arr[0];
        this.sof_shma_minute = arr[1];
    }

    private void setSofTfila() {
        int[] arr = setAfterShaaZmanit(4);
        this.sof_tfila_hour = arr[0];
        this.sof_tfila_minute = arr[1];
    }

    private void setHazot() {
        int[] arr = setAfterShaaZmanit(6);
        this.hazot_hayom_hour = arr[0];
        this.hazot_hayom_minute = arr[1];
    }

    private void setMinchaGdola() {
        // Half an hour after hazot: a seasonal half hour or 30 minutes, whichever is later.
        int[] arr = setAfterShaaZmanit(6.5);
        int fixed = (int) (this.sunrise_hour * 60 + this.sunrise_minute + this.zmanit_hour * 6) + 30;
        if (fixed > arr[0] * 60 + arr[1]) {
            arr = new int[]{fixed / 60, fixed % 60};
        }
        this.minha_gdola_hour = arr[0];
        this.minha_gdola_minute = arr[1];
    }

    private void setTzetHakohavim() {
        if (sunset_minute >= 42) {
            this.tzet_hakohavim_hour = this.sunset_hour + 1;
            this.tzet_hakohavim_minute = (this.sunset_minute + 18) % 60;
        } else {
            this.tzet_hakohavim_hour = this.sunset_hour;
            this.tzet_hakohavim_minute = this.sunset_minute + 18;
        }
    }

    private void setAlotHashachar(){
        // 72 seasonal minutes before sunrise.
        double fraction = this.zmanit_hour / 60;
        double shaa_minutes = 72*fraction;
        double alot_minutes = this.sunrise_hour*60+this.sunrise_minute - shaa_minutes;
        this.alot_hashachar_hour = (int) (alot_minutes/60);
        this.alot_hashachar_minute = (int) (alot_minutes%60);
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public boolean is_before_shkia(){
        return this.sunset.isAfter(LocalTime.now(TimeZone.getDefault().toZoneId()));
    }

    public String getSof_shma_minuteString() {
        if(sof_shma_minute<10){
            return "0"+ sof_shma_minute;
        }
        else return Integer.toString(sof_shma_minute);
    }

    public String getAlot_hashachar_minuteString() {
        if(alot_hashachar_minute<10){
            return "0"+ alot_hashachar_minute;
        }
        else return Integer.toString(alot_hashachar_minute);
    }

    public int getAlot_hashachar_hour() {
        return alot_hashachar_hour;
    }

    public String getSunrise_minuteString() {
        if(sunrise_minute<10){
            return "0"+ sunrise_minute;
        }
        else return Integer.toString(sunrise_minute);
    }

    public String getSunset_minuteString() {
        if(sunset_minute<10){
            return "0"+ sunset_minute;
        }
        else return Integer.toString(sunset_minute);
    }

    public String getMinha_gdola_minuteString() {
        if(minha_gdola_minute<10){
            return "0"+ minha_gdola_minute;
        }
        else return Integer.toString(minha_gdola_minute);
    }
    public String getMinha_gdola_hourString() {

        return Integer.toString(minha_gdola_hour);
    }

    public String getSof_tfila_minuteString() {
        if(sof_tfila_minute<10){
            return "0"+ sof_tfila_minute;
        }
        else return Integer.toString(sof_tfila_minute);
    }

    public String getHazot_hayom_minuteString() {
        if(hazot_hayom_minute<10){
            return "0"+ hazot_hayom_minute;
        }
        else return Integer.toString(hazot_hayom_minute);
    }

    public String getTzet_hakohavim_minuteString() {
        if(tzet_hakohavim_minute<10){
            return "0"+ tzet_hakohavim_minute;
        }
        else return Integer.toString(tzet_hakohavim_minute);
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public String getCurrentTfila(){
        int currentHour = LocalTime.now(TimeZone.getDefault().toZoneId()).getHour();
        int currentMinute = LocalTime.now(TimeZone.getDefault().toZoneId()).getMinute();

        if(currentHour< this.alot_hashachar_hour){
            return "ערבית";
        }
        if(currentHour==this.alot_hashachar_hour){
            if(currentMinute<this.alot_hashachar_minute){
                return "ערבית";
            }
            return "שחרית";
        }
        if(currentHour<this.minha_gdola_hour){
            return "שחרית";
        }
        if(currentHour==this.minha_gdola_hour){
            if(currentMinute<this.minha_gdola_minute){
                return "שחרית" ;
            }
            return "מנחה";
        }
        if(currentHour<this.tzet_hakohavim_hour){
            return "מנחה";
        }
        if(currentHour==this.tzet_hakohavim_hour){
            if(currentMinute<tzet_hakohavim_minute){
                return "מנחה";
            }
            return "ערבית";
        }
        return "ערבית";



    }

}
