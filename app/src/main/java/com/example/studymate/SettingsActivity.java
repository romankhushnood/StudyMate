package com.example.studymate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        Button btnResetQuiz = findViewById(R.id.btnResetQuiz);
        Button btnClearNotes = findViewById(R.id.btnClearNotes);

        btnResetQuiz.setOnClickListener(v -> {
            SharedPreferences quizPrefs = getSharedPreferences("QuizData", MODE_PRIVATE);

            quizPrefs.edit()
                    .clear()
                    .apply();

            Toast.makeText(this, "Quiz reset successfully", Toast.LENGTH_SHORT).show();
        });




        btnClearNotes.setOnClickListener(v -> {
            SharedPreferences notesPrefs = getSharedPreferences("NotesData", MODE_PRIVATE);
            notesPrefs.edit().clear().apply();

            Toast.makeText(this, "Notes cleared", Toast.LENGTH_SHORT).show();
        });
    }
}

