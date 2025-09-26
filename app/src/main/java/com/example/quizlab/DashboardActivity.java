package com.example.quizlab;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvDashboard;
    private Button btnLogout;
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvDashboard = findViewById(R.id.tvDashboard);
        btnLogout = findViewById(R.id.btnLogout);
        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        // Get UID from LoginActivity
        String uid = getIntent().getStringExtra("USER_ID");

        if(uid != null){
            // Fetch user data from Firestore
            db.collection("users").document(uid).get()
                    .addOnSuccessListener(documentSnapshot -> {
                        if(documentSnapshot.exists()){
                            String name = documentSnapshot.getString("name");
                            tvDashboard.setText("Hello, " + name);
                        }
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(DashboardActivity.this, "Failed to fetch name", Toast.LENGTH_SHORT).show();
                    });
        }

        btnLogout.setOnClickListener(v -> {
            // Clear SharedPreferences login state
            getSharedPreferences("OnboardingPrefs", MODE_PRIVATE)
                    .edit()
                    .putBoolean("LOGGED_IN", false)
                    .apply();

            // Optional: sign out from Firebase
            mAuth.signOut();

            // Go back to LoginActivity
            startActivity(new Intent(DashboardActivity.this, LoginActivity.class));
            finish();
        });
    }
}
