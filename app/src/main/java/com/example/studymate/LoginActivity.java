package com.example.studymate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    TextInputEditText etUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUser = findViewById(R.id.etUser);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> authenticateUser());
    }

    private void authenticateUser() {

        String username = etUser.getText().toString().trim();

        // 1️⃣ Validation
        if (username.isEmpty()) {
            etUser.setError("Username is required");
            return;
        }

        // 2️⃣ Simple authentication (demo user)
        if (username.equalsIgnoreCase("student")) {

            SharedPreferences prefs =
                    getSharedPreferences("Auth", MODE_PRIVATE);

            prefs.edit()
                    .putBoolean("isLoggedIn", true)
                    .putString("username", username)
                    .apply();

            Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show();

            startActivity(new Intent(this, MainActivity.class));
            finish();

        } else {
            Toast.makeText(this,
                    "Invalid username (try: student)",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
