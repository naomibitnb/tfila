package com.vers2.tfilati;

import android.os.Bundle;

/** In memory of Ziv Chen, who recorded the Edot Hamizrach and Morocco prayers. */
public class ZivChen extends ActivityAncester {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ziv_chen);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();
        setTitle(getString(R.string.ziv_page_title));
    }
}
