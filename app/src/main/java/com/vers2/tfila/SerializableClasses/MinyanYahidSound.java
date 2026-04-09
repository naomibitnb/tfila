package com.vers2.tfilati.SerializableClasses;

import java.io.Serializable;

public class MinyanYahidSound implements Serializable {
    public Boolean minyan = false;
    public Boolean yahid = true;
    public Boolean sound = true;

    public MinyanYahidSound(Boolean minyan, Boolean yahid, Boolean sound){
        this.minyan = minyan;
        this.yahid = yahid;
        this.sound = sound;
    }
}
