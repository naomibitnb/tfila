package com.vers1.tfila.EdotMizrach;

        import android.annotation.SuppressLint;
        import android.content.Intent;

        import androidx.annotation.RequiresApi;
        import androidx.appcompat.app.AppCompatActivity;

        import android.os.Build;
        import android.os.Bundle;
        import android.view.Menu;
        import android.view.MenuInflater;
        import android.view.MenuItem;
        import android.view.View;
        import android.widget.Toast;

        import com.vers1.tfila.ActivityAncester;
        import com.vers1.tfila.ChooseBrachot;
        import com.vers1.tfila.ChooseMinyanYahid;
        import com.vers1.tfila.ChooseWhichTfila;
        import com.vers1.tfila.Morocco.Maroco;
        import com.vers1.tfila.OpeningMenu;
        import com.vers1.tfila.R;
        import com.vers1.tfila.tfilaApp;

public class EdotMizrach extends ChooseWhichTfila {
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("עדות המזרח");
        datesFromTable.wich_nosach = "עדות המזרח";
    }


}