package com.vers2.tfilati;

import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;

public class About extends ActivityAncester {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.about);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        centerTitle();
        setTitle(getString(R.string.about_word));
        TextView feedback = (TextView) findViewById(R.id.email_link);
        feedback.setText(Html.fromHtml("<a href=\"mailto:kol.tefila@gmail.com\">kol.tefila@gmail.com</a>"));
        feedback.setMovementMethod(LinkMovementMethod.getInstance());
        TextView zivLink = (TextView) findViewById(R.id.ziv_link);
        zivLink.setPaintFlags(zivLink.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
        zivLink.setOnClickListener(v -> startActivity(new Intent(this, ZivChen.class)));
    }
}
