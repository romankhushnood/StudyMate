package com.example.studymate;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        SharedPreferences prefs =
                getSharedPreferences("AppSettings", MODE_PRIVATE);

        int theme = prefs.getInt("theme", 0);

        if (theme == 1) {
            setTheme(R.style.Theme_StudyMate_Dark);
        } else if (theme == 2) {
            setTheme(R.style.Theme_StudyMate_Blue);
        } else {
            setTheme(R.style.Theme_StudyMate_Light);
        }

        super.onCreate(savedInstanceState);
    }
}
