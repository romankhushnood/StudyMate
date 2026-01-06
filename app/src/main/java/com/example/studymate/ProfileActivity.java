package com.example.studymate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends BaseActivity {

    EditText etUsername;
    TextView tvSavedName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        etUsername = findViewById(R.id.etUsername);
        tvSavedName = findViewById(R.id.tvSavedName);
        Button btnSaveName = findViewById(R.id.btnSaveName);

        SharedPreferences prefs = getSharedPreferences("UserProfile", MODE_PRIVATE);

        // Restore saved name
        String savedName = prefs.getString("username", "Not set");
        tvSavedName.setText("Saved Name: " + savedName);

        btnSaveName.setOnClickListener(v -> {
            String name = etUsername.getText().toString();

            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("username", name);
            editor.apply();

            tvSavedName.setText("Saved Name: " + name);

            SharedPreferences pref = getSharedPreferences("Auth", MODE_PRIVATE);
            String username = pref.getString("username", "Not set");
            tvSavedName.setText("Logged in as: " + username);

        });
    }
}
