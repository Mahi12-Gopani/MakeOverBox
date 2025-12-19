package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class SplashScreenActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

        Button getStartedButton = findViewById(R.id.getStartedButton);
        getStartedButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkUserStatusAndRedirect();
            }
        });
    }

    private void checkUserStatusAndRedirect() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        Intent intent;
        
        if (currentUser != null) {
            // User is already logged in, go directly to home
            intent = new Intent(SplashScreenActivity.this, HomeActivity.class);
        } else {
            // User is not logged in, go to onboarding
            intent = new Intent(SplashScreenActivity.this, OnboardingActivity.class);
        }
        
        startActivity(intent);
        finish();
    }
}