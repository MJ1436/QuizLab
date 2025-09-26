package com.example.quizlab;

import android.content.Intent; // <-- Add this import
import android.content.SharedPreferences; // <-- Add this import
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Constants for SharedPreferences
    private static final String PREFS_NAME = "OnboardingPrefs";
    private static final String LOGGED_IN_KEY = "LOGGED_IN";
    private static final String ONBOARDING_COMPLETED_KEY = "OnboardingCompleted";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // --- START: Onboarding Check Logic ---
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean onboardingCompleted = prefs.getBoolean(ONBOARDING_COMPLETED_KEY, false);
        boolean loggedIn = prefs.getBoolean(LOGGED_IN_KEY, false);

       /* if (!onboardingCompleted) {
            // First launch → Onboarding
            startActivity(new Intent(this, OnboardingActivity.class));
        } else */if (!loggedIn) {
            // Not logged in → Login
            startActivity(new Intent(this, LoginActivity.class));
        } else {
            // Logged in → Dashboard
            startActivity(new Intent(this, DashboardActivity.class));
        }

        finish();


        // Add any other specific setup for your MainActivity's content here
    }
}
