package com.example.studymate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class QuizActivity extends BaseActivity {

    TextView tvQuestion;
    RadioGroup radioGroup;
    RadioButton option1, option2, option3;
    Button btnNext;
    ProgressBar progressBar;

    String[] questions = {
            "Android is developed by?",
            "Which language is used for Android?",
            "Android Studio is an?"
    };

    String[][] options = {
            {"Google", "Apple", "Microsoft"},
            {"Java", "Python", "C++"},
            {"IDE", "Browser", "OS"}
    };

    int[] answers = {0, 0, 0}; // correct option index

    int currentQuestion = 0;
    int score = 0;

    SharedPreferences quizPrefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvQuestion = findViewById(R.id.tvQuestion);
        radioGroup = findViewById(R.id.radioGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        btnNext = findViewById(R.id.btnNext);
        progressBar = findViewById(R.id.progressBar);

        quizPrefs = getSharedPreferences("QuizData", MODE_PRIVATE);

        boolean quizCompleted = quizPrefs.getBoolean("quizCompleted", false);

        if (quizCompleted) {
            showCompletedMessage();
        } else {
            loadQuestion();
        }

        btnNext.setOnClickListener(v -> checkAnswer());
    }

    private void loadQuestion() {
        radioGroup.clearCheck();

        tvQuestion.setText(questions[currentQuestion]);
        option1.setText(options[currentQuestion][0]);
        option2.setText(options[currentQuestion][1]);
        option3.setText(options[currentQuestion][2]);

        progressBar.setProgress((currentQuestion * 100) / questions.length);
    }

    private void checkAnswer() {
        int selectedId = radioGroup.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, "Select an answer", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedIndex = radioGroup.indexOfChild(findViewById(selectedId));

        if (selectedIndex == answers[currentQuestion]) {
            score++;
        }

        currentQuestion++;

        if (currentQuestion < questions.length) {
            loadQuestion();
        } else {
            quizCompleted();
        }
    }

    private void quizCompleted() {
        progressBar.setProgress(100);

        quizPrefs.edit()
                .putBoolean("quizCompleted", true)
                .putInt("progress", 100)
                .apply();

        Toast.makeText(this,
                "Quiz Completed! Score: " + score + "/" + questions.length,
                Toast.LENGTH_LONG).show();

        finish();
    }

    private void showCompletedMessage() {
        progressBar.setProgress(100);
        Toast.makeText(this, "Quiz already completed. Reset from Settings.", Toast.LENGTH_LONG).show();
        finish();
    }
}
