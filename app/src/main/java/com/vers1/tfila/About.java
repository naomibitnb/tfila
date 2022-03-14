package com.vers1.tfila;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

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
    }
}
