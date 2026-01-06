package com.example.studymate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

public class NotesActivity extends  BaseActivity {

    EditText etNote;
    TextView tvSavedNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        etNote = findViewById(R.id.etNote);
        tvSavedNote = findViewById(R.id.tvSavedNote);
        Button btnSave = findViewById(R.id.btnSave);

        SharedPreferences prefs = getSharedPreferences("NotesData", MODE_PRIVATE);
        tvSavedNote.setText(prefs.getString("note", "Saved Note:"));

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnSave.setOnClickListener(v -> {
            String note = etNote.getText().toString();

            if (note.isEmpty()) {
                etNote.setError("Note cannot be empty");
                return;
            }

            tvSavedNote.setText(note);
            prefs.edit().putString("note", note).apply();
        });
    }
}
