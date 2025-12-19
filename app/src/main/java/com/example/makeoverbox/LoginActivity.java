package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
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
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;
import com.google.firebase.auth.FirebaseAuthWeakPasswordException;
import com.google.firebase.auth.FirebaseUser;

import com.example.makeoverbox.UserProfile;

public class LoginActivity extends AppCompatActivity {
    private static final String TAG = "LoginActivity";
    private EditText emailEditText, passwordEditText;
    private Button loginButton, googleSignInButton;
    private TextView forgotPasswordText, signUpText;
    private ProgressBar progressBar;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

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
        loginButton = findViewById(R.id.loginButton);
        googleSignInButton = findViewById(R.id.googleSignInButton);
        forgotPasswordText = findViewById(R.id.forgotPasswordText);
        signUpText = findViewById(R.id.signUpText);
        progressBar = findViewById(R.id.progressBar);
    }

    private void setClickListeners() {
        if (loginButton != null) {
            loginButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    loginUser();
                }
            });
        }

        if (googleSignInButton != null) {
            googleSignInButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Handle Google Sign-In
                    Toast.makeText(LoginActivity.this, "Google Sign-In clicked", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (forgotPasswordText != null) {
            forgotPasswordText.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Handle Forgot Password
                    handleForgotPassword();
                }
            });
        }

        if (signUpText != null) {
            signUpText.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Navigate to SignUp Activity
                    Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
                    startActivity(intent);
                }
            });
        }
    }

    private void handleForgotPassword() {
        if (emailEditText == null) return;
        
        String email = emailEditText.getText().toString().trim();
        
        if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please enter your email address first", Toast.LENGTH_SHORT).show();
            emailEditText.setError("Email is required");
            emailEditText.requestFocus();
            return;
        }
        
        // Show progress
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
        
        if (mAuth != null) {
            mAuth.sendPasswordResetEmail(email)
                    .addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (progressBar != null) {
                                progressBar.setVisibility(View.GONE);
                            }
                            if (task.isSuccessful()) {
                                Toast.makeText(LoginActivity.this, "Password reset email sent. Check your inbox.", Toast.LENGTH_LONG).show();
                            } else {
                                Toast.makeText(LoginActivity.this, "Failed to send password reset email: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                            }
                        }
                    });
        }
    }

    private void loginUser() {
        if (emailEditText == null || passwordEditText == null) return;
        
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();

        // Validate input
        if (TextUtils.isEmpty(email)) {
            emailEditText.setError("Email is required");
            emailEditText.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            passwordEditText.setError("Password is required");
            passwordEditText.requestFocus();
            return;
        }

        // Additional validation for password
        if (password.length() < 6) {
            passwordEditText.setError("Password must be at least 6 characters");
            passwordEditText.requestFocus();
            return;
        }

        // Show progress bar
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
        if (loginButton != null) {
            loginButton.setEnabled(false);
        }

        // Authenticate user
        if (mAuth != null) {
            mAuth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (progressBar != null) {
                                progressBar.setVisibility(View.GONE);
                            }
                            if (loginButton != null) {
                                loginButton.setEnabled(true);
                            }
                            
                            if (task.isSuccessful()) {
                                // Sign in success
                                Log.d(TAG, "Login successful");
                                Toast.makeText(LoginActivity.this, "Login successful", Toast.LENGTH_SHORT).show();
                                
                                // Initialize UserProfile with user's email
                                FirebaseUser user = mAuth.getCurrentUser();
                                if (user != null) {
                                    UserProfile.getInstance(LoginActivity.this, user.getEmail());
                                }
                                
                                // Navigate to home activity with error handling
                                try {
                                    Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                                    startActivity(intent);
                                    finish(); // Close login activity
                                } catch (Exception e) {
                                    Log.e(TAG, "Error starting HomeActivity", e);
                                    Toast.makeText(LoginActivity.this, "Error opening home screen: " + e.getMessage(), Toast.LENGTH_LONG).show();
                                }
                            } else {
                                // If sign in fails, display a message to the user
                                String errorMessage = "Authentication failed";
                                if (task.getException() != null) {
                                    Log.e(TAG, "Authentication failed", task.getException());
                                    
                                    // Handle specific error types
                                    if (task.getException() instanceof FirebaseAuthInvalidUserException) {
                                        errorMessage = "No user found with this email. Please check your email or sign up.";
                                    } else if (task.getException() instanceof FirebaseAuthInvalidCredentialsException) {
                                        errorMessage = "Invalid email or password. Please check your credentials.";
                                    } else if (task.getException() instanceof FirebaseAuthWeakPasswordException) {
                                        errorMessage = "Password is too weak. It must be at least 6 characters.";
                                    } else if (task.getException() instanceof FirebaseException) {
                                        errorMessage = "Firebase Exception: " + task.getException().getMessage();
                                    } else {
                                        errorMessage += ": " + task.getException().getMessage();
                                    }
                                }
                                Toast.makeText(LoginActivity.this, errorMessage, Toast.LENGTH_LONG).show();
                            }
                        }
                    });
        }
    }
}