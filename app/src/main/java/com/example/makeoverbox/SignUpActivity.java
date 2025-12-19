package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthWeakPasswordException;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseUser;

import com.example.makeoverbox.UserProfile;

public class SignUpActivity extends AppCompatActivity {
    private static final String TAG = "SignUpActivity";
    private EditText emailEditText, passwordEditText, confirmPasswordEditText;
    private Button signUpButton, googleSignUpButton;
    private TextView loginText;
    private ProgressBar progressBar;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        // Check Google Play Services availability
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        int resultCode = googleApiAvailability.isGooglePlayServicesAvailable(this);
        if (resultCode != ConnectionResult.SUCCESS) {
            Log.e(TAG, "Google Play Services not available. Result code: " + resultCode);
            if (googleApiAvailability.isUserResolvableError(resultCode)) {
                // Show error dialog
                googleApiAvailability.getErrorDialog(this, resultCode, 9000).show();
            }
        }

        // Initialize Firebase Auth
        try {
            mAuth = FirebaseAuth.getInstance();
            Log.d(TAG, "FirebaseAuth instance obtained successfully");
        } catch (Exception e) {
            Log.e(TAG, "Failed to get FirebaseAuth instance", e);
        }

        // Initialize views
        initViews();

        // Set click listeners
        setClickListeners();
    }

    private void initViews() {
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        confirmPasswordEditText = findViewById(R.id.confirmPasswordEditText);
        signUpButton = findViewById(R.id.signUpButton);
        googleSignUpButton = findViewById(R.id.googleSignUpButton);
        loginText = findViewById(R.id.loginText);
        progressBar = findViewById(R.id.progressBar);
    }

    private void setClickListeners() {
        if (signUpButton != null) {
            signUpButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    registerUser();
                }
            });
        }

        if (googleSignUpButton != null) {
            googleSignUpButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Handle Google Sign-Up
                    Toast.makeText(SignUpActivity.this, "Google Sign-Up clicked", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (loginText != null) {
            loginText.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Navigate to Login Activity
                    Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
                    startActivity(intent);
                    finish();
                }
            });
        }
    }

    private boolean isValidEmail(String email) {
        return !TextUtils.isEmpty(email) && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    private boolean isValidPassword(String password) {
        // Firebase requires at least 6 characters
        return !TextUtils.isEmpty(password) && password.length() >= 6;
    }

    private void registerUser() {
        if (emailEditText == null || passwordEditText == null || confirmPasswordEditText == null) return;
        
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        String confirmPassword = confirmPasswordEditText.getText().toString().trim();

        // Validate input
        if (TextUtils.isEmpty(email)) {
            emailEditText.setError("Email is required");
            emailEditText.requestFocus();
            return;
        }

        if (!isValidEmail(email)) {
            emailEditText.setError("Please enter a valid email address");
            emailEditText.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            passwordEditText.setError("Password is required");
            passwordEditText.requestFocus();
            return;
        }

        if (!isValidPassword(password)) {
            passwordEditText.setError("Password must be at least 6 characters");
            passwordEditText.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            confirmPasswordEditText.setError("Passwords do not match");
            confirmPasswordEditText.requestFocus();
            return;
        }

        // Show progress bar
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
        if (signUpButton != null) {
            signUpButton.setEnabled(false);
        }

        // Create user with email and password
        if (mAuth != null) {
            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (progressBar != null) {
                                progressBar.setVisibility(View.GONE);
                            }
                            if (signUpButton != null) {
                                signUpButton.setEnabled(true);
                            }
                            
                            if (task.isSuccessful()) {
                                // Sign up success
                                Log.d(TAG, "Registration successful");
                                Toast.makeText(SignUpActivity.this, "Registration successful! Welcome!", Toast.LENGTH_SHORT).show();
                                
                                // Initialize UserProfile with user's email
                                FirebaseUser user = mAuth.getCurrentUser();
                                if (user != null) {
                                    UserProfile.getInstance(SignUpActivity.this, user.getEmail());
                                }
                                
                                // Navigate to home activity with error handling
                                try {
                                    Intent intent = new Intent(SignUpActivity.this, HomeActivity.class);
                                    startActivity(intent);
                                    finish(); // Close signup activity
                                } catch (Exception e) {
                                    Log.e(TAG, "Error starting HomeActivity", e);
                                    Toast.makeText(SignUpActivity.this, "Error opening home screen: " + e.getMessage(), Toast.LENGTH_LONG).show();
                                }
                            } else {
                                // If sign up fails, display a message to the user
                                String errorMessage = "Registration failed";
                                if (task.getException() != null) {
                                    Log.e(TAG, "Registration failed", task.getException());
                                    
                                    // Handle specific error types
                                    if (task.getException() instanceof FirebaseAuthWeakPasswordException) {
                                        errorMessage = "Password is too weak. It must be at least 6 characters.";
                                    } else if (task.getException() instanceof FirebaseAuthInvalidCredentialsException) {
                                        errorMessage = "Invalid email address. Please check your email.";
                                    } else if (task.getException() instanceof FirebaseAuthUserCollisionException) {
                                        errorMessage = "An account already exists with this email. Please use a different email or try logging in.";
                                    } else if (task.getException() instanceof FirebaseException) {
                                        errorMessage = "Firebase Exception: " + task.getException().getMessage();
                                    } else {
                                        errorMessage += ": " + task.getException().getMessage();
                                    }
                                }
                                Toast.makeText(SignUpActivity.this, errorMessage, Toast.LENGTH_LONG).show();
                            }
                        }
                    });
        }
    }
}