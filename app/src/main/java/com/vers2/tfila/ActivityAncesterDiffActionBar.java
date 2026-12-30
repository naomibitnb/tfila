package com.vers2.tfilati;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toolbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;

public abstract class ActivityAncesterDiffActionBar extends AppCompatActivity {

    protected void centerTitle() {
        ArrayList<View> textViews = new ArrayList<>();

        getWindow().getDecorView().findViewsWithText(textViews, getTitle(), View.FIND_VIEWS_WITH_TEXT);

        if(textViews.size() > 0) {
            AppCompatTextView appCompatTextView = null;
            if(textViews.size() == 1) {
                appCompatTextView = (AppCompatTextView) textViews.get(0);
            } else {
                for(View v : textViews) {
                    if(v.getParent() instanceof Toolbar) {
                        appCompatTextView = (AppCompatTextView) v;
                        break;
                    }
                }
            }
            if(appCompatTextView != null) {
                ViewGroup.LayoutParams params = appCompatTextView.getLayoutParams();
                params.width = ViewGroup.LayoutParams.MATCH_PARENT;
                appCompatTextView.setLayoutParams(params);
                appCompatTextView.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            }
        }
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyEdgeToEdgeInsetPadding();
        if (this instanceof ChangeDates) return;
        setLocale(this);
    }

    /**
     * Android 15+/API 35+ draws content behind the system status and navigation bars by
     * default (edge-to-edge is enforced and can no longer be opted out of at targetSdk 35+).
     * None of this app's layouts account for that, so without this the action bar/top content
     * gets drawn under the status bar and bottom buttons get drawn under the navigation bar.
     * Padding the window's content frame by the system bar insets restores the old spacing.
     */
    private void applyEdgeToEdgeInsetPadding() {
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        View content = findViewById(android.R.id.content);
        ViewCompat.setOnApplyWindowInsetsListener(content, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            paintStatusBarStrip(bars.top);
            return insets;
        });
    }

    private Drawable windowBackground;

    /**
     * On Android 15+ the status bar is transparent, so the strip behind it showed the white
     * window background with white icons on it. Paint that strip in the dark colour the status
     * bar had on older Android versions, and leave the rest of the window background as it was.
     */
    private void paintStatusBarStrip(int height) {
        View decor = getWindow().getDecorView();
        if (windowBackground == null) windowBackground = decor.getBackground();
        if (windowBackground == null) return;
        LayerDrawable layers = new LayerDrawable(new Drawable[]{
                new ColorDrawable(ContextCompat.getColor(this, R.color.colorPrimaryDark)),
                windowBackground});
        layers.setLayerInset(1, 0, height, 0, 0);
        decor.setBackground(layers);
    }

    public void setLocale(Activity activity) {
        Locale locale = new Locale(Objects.requireNonNull(((tfilaApp) getApplication()).info.sp.getString("lng", "IL")));
        Locale.setDefault(locale);
        Resources resources = activity.getResources();
        Configuration config = resources.getConfiguration();
        config.setLocale(locale);
        resources.updateConfiguration(config, resources.getDisplayMetrics());
    }

}
