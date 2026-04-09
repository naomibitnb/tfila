package com.vers2.tfilati.EdotMizrach;

        import android.os.Bundle;

        import com.vers2.tfilati.ChooseWhichTfila;

public class EdotMizrach extends ChooseWhichTfila {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("עדות המזרח");
        datesFromTable.wich_nosach = "עדות המזרח";
    }


}