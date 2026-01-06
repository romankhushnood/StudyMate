package com.example.studymate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;

import androidx.appcompat.widget.Toolbar;

public class MainActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔐 Login check
        SharedPreferences authPrefs = getSharedPreferences("Auth", MODE_PRIVATE);
        if (!authPrefs.getBoolean("isLoggedIn", false)) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        // 🧰 Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        Button btnNotes = findViewById(R.id.btnNotes);
        Button btnQuiz = findViewById(R.id.btnQuiz);
        Button btnProfile = findViewById(R.id.btnProfile);
        Button btnSettings = findViewById(R.id.btnSettings);

        btnNotes.setOnClickListener(v ->
                startActivity(new Intent(this, NotesActivity.class)));

        btnQuiz.setOnClickListener(v ->
                startActivity(new Intent(this, QuizActivity.class)));

        btnProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));
    }

    // 🔹 MENU
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        SharedPreferences prefs = getSharedPreferences("AppSettings", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        if (item.getItemId() == R.id.menu_light) {
            editor.putInt("theme", 0).apply();
            recreate();
            return true;
        }

        if (item.getItemId() == R.id.menu_dark) {
            editor.putInt("theme", 1).apply();
            recreate();
            return true;
        }

        if (item.getItemId() == R.id.menu_blue) {
            editor.putInt("theme", 2).apply();
            recreate();
            return true;
        }

        if (item.getItemId() == R.id.menu_logout) {
            getSharedPreferences("Auth", MODE_PRIVATE)
                    .edit().putBoolean("isLoggedIn", false).apply();

            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
