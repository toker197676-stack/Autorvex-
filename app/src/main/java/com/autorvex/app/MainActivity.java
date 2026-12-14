package com.autorvex.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout ekran = new LinearLayout(this);
        ekran.setOrientation(LinearLayout.VERTICAL);
        ekran.setGravity(Gravity.CENTER);
        ekran.setPadding(28, 30, 28, 30);
        ekran.setBackgroundColor(Color.rgb(12, 14, 20));

        TextView logo = new TextView(this);
        logo.setText("AUTORVEX");
        logo.setTextColor(Color.rgb(255, 55, 65));
        logo.setTextSize(34);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(null, 1);

        TextView slogan = new TextView(this);
        slogan.setText("ARACINI BUL. YOLUNA DEVAM ET.");
        slogan.setTextColor(Color.WHITE);
        slogan.setTextSize(14);
        slogan.setGravity(Gravity.CENTER);

        TextView baslik = new TextView(this);
        baslik.setText("\nHayalindeki araç burada!");
        baslik.setTextColor(Color.WHITE);
        baslik.setTextSize(23);
        baslik.setGravity(Gravity.CENTER);

        TextView aciklama = new TextView(this);
        aciklama.setText("\nOtomobil dünyasına hoş geldin.");
        aciklama.setTextColor(Color.LTGRAY);
        aciklama.setTextSize(16);
        aciklama.setGravity(Gravity.CENTER);

        ekran.addView(logo);
        ekran.addView(slogan);
        ekran.addView(baslik);
        ekran.addView(aciklama);

        setContentView(ekran);
    }
}
