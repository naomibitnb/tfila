package com.vers1.tfila;

import android.os.Build;

import androidx.annotation.RequiresApi;

import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class Zmanim {
    private double zmanit_hour;

    public LocalTime sunrise;
    public LocalTime sunset;
    public int sunrise_hour;
    public int sunrise_minute;
    public int sunset_hour;
    public int sunset_minute;

    public int sof_shma_hour;
    public int sof_shma_minute;
    public int sof_tfila_hour;
    public int sof_tfila_minute;
    public int hazot_hayom_hour;
    public int hazot_hayom_minute;
    public int minha_gdola_hour;
    public int minha_gdola_minute;
    public int tzet_hakohavim_hour;
    public int tzet_hakohavim_minute;
    public int alot_hashachar_hour;
    public int alot_hashachar_minute;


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
        int hour = (int) (this.sunrise_hour + (this.zmanit_hour * after / 60));
        int minute = (int) (this.sunrise_minute + ((this.zmanit_hour * after) % 60));
        if (minute > 60) {
            ++hour;
            minute -= 60;
        }
        return new int[]{hour, minute};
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
        int[] arr = setAfterShaaZmanit(6.5);
        this.minha_gdola_hour = arr[0];
        this.minha_gdola_minute = arr[1];
    }

    private void setTzetHakohavim() {
        if (sunset_minute > 42) {
            this.tzet_hakohavim_hour = this.sunset_hour + 1;
            this.tzet_hakohavim_minute = this.sunset_minute + 18 % 60;
        } else {
            this.tzet_hakohavim_hour = this.sunset_hour;
            this.tzet_hakohavim_minute = this.sunset_minute;
        }
    }

    private void setAlotHashachar(){ // doesn't seem to be accurate
        double fraction = this.zmanit_hour / 60;
        double shaa_minutes = 72*fraction;
        double alot_minutes = this.sunrise_hour*60+this.sunset_minute - shaa_minutes;
        this.alot_hashachar_hour = (int) (alot_minutes/60);
        this.alot_hashachar_minute = (int) (alot_minutes%60);
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public boolean is_before_shkia(){
        return this.sunset.isAfter(LocalTime.now());
    }
}
