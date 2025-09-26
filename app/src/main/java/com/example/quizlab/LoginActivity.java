package com.example.quizlab;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class LoginActivity extends AppCompatActivity {

    private Button btnLogin;
    private TextInputEditText etEmail, etPassword;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Button login = findViewById(R.id.login);
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        login.setOnClickListener(v -> {

            // Save login state as you had it
            SharedPreferences prefs = getSharedPreferences("OnboardingPrefs", MODE_PRIVATE);
            prefs.edit().putBoolean("LOGGED_IN", true).apply();

                                // Go to Dashboard (or ChatActivity)
                                Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);

                                startActivity(intent);
                                finish();


                    });

    }
}
