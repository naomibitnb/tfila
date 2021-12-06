package com.vers1.tfila;

import android.os.Build;

import androidx.annotation.RequiresApi;

import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class Zmanim {
    private double zmanit_hour;

    private LocalTime sunrise;
    private LocalTime sunset;
    private int sunrise_hour;
    private int sunrise_minute;
    private int sunset_hour;
    private int sunset_minute;

    private int sof_shma_hour;
    private int sof_shma_minute;
    private int sof_tfila_hour;
    private int sof_tfila_minute;
    private int hazot_hayom_hour;
    private int hazot_hayom_minute;
    private int minha_gdola_hour;
    private int minha_gdola_minute;
    private int tzet_hakohavim_hour;
    private int tzet_hakohavim_minute;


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
        this.setSofShma();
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
        this.sof_shma_hour = arr[1];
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
            this.tzet_hakohavim_minute = this.sunrise_minute + 18 % 60;
        } else {
            this.tzet_hakohavim_hour = this.sunset_hour;
            this.tzet_hakohavim_minute = this.sunrise_minute;
        }
    }


}
