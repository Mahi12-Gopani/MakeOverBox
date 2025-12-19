package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.makeoverbox.BookingManager;
import com.example.makeoverbox.FavoriteManager;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;

import com.example.makeoverbox.UserProfile;

public class ProfileActivity extends AppCompatActivity {

    private ImageView profileImage;
    private TextView nameText, emailText, genderText, phoneText, addressText;
    private Button editProfileButton, settingsButton, helpSupportButton, logoutButton;
    private BottomNavigationView bottomNavigationView;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize toolbar
        toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
        }

        // Initialize views
        initViews();

        // Set sample data
        setSampleData();

        // Set click listeners
        setClickListeners();

        // Set bottom navigation listener
        if (bottomNavigationView != null) {
            bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    int itemId = item.getItemId();
                    if (itemId == R.id.navigation_home) {
                        startActivity(new Intent(ProfileActivity.this, HomeActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_categories) {
                        startActivity(new Intent(ProfileActivity.this, CategoriesActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_bookings) {
                        startActivity(new Intent(ProfileActivity.this, MyBookingsActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_favorites) {
                        startActivity(new Intent(ProfileActivity.this, FavoritesActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_profile) {
                        // Current screen, do nothing
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    private void initViews() {
        profileImage = findViewById(R.id.profileImage);
        nameText = findViewById(R.id.nameText);
        emailText = findViewById(R.id.emailText);
        genderText = findViewById(R.id.genderText);
        phoneText = findViewById(R.id.phoneText);
        addressText = findViewById(R.id.addressText);
        editProfileButton = findViewById(R.id.editProfileButton);
        settingsButton = findViewById(R.id.settingsButton);
        helpSupportButton = findViewById(R.id.helpSupportButton);
        logoutButton = findViewById(R.id.logoutButton);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        toolbar = findViewById(R.id.toolbar);
        
        // Set the active item to profile
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(R.id.navigation_profile);
        }
    }

    private void setSampleData() {
        UserProfile userProfile = UserProfile.getInstance();
        userProfile.initialize(this);
        if (nameText != null) nameText.setText(userProfile.getName());
        if (emailText != null) emailText.setText(userProfile.getEmail());
        if (genderText != null) genderText.setText(userProfile.getGender());
        if (phoneText != null) phoneText.setText(userProfile.getPhone());
        if (addressText != null) addressText.setText(userProfile.getAddress());
    }

    private void setClickListeners() {
        if (editProfileButton != null) {
            editProfileButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Navigate to edit profile screen
                    startActivity(new Intent(ProfileActivity.this, EditProfileActivity.class));
                }
            });
        }
        
        if (settingsButton != null) {
            settingsButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Navigate to settings screen
                    startActivity(new Intent(ProfileActivity.this, SettingsActivity.class));
                }
            });
        }
        
        if (helpSupportButton != null) {
            helpSupportButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Navigate to help & support screen
                    startActivity(new Intent(ProfileActivity.this, ContactHelpActivity.class));
                }
            });
        }
        
        if (logoutButton != null) {
            logoutButton.setOnClickListener(new View.OnClickListener() {
                 @Override
                public void onClick(View v) {
                    // Handle logout
                    FirebaseAuth.getInstance().signOut();
                    
                    // Clear booking data
                    BookingManager bookingManager = BookingManager.getInstance();
                    bookingManager.initialize(ProfileActivity.this);
                    bookingManager.clearBookingsOnLogout();
                    
                    // Clear favorite data
                    FavoriteManager favoriteManager = FavoriteManager.getInstance();
                    favoriteManager.initialize(ProfileActivity.this);
                    favoriteManager.clearFavoritesOnLogout();
                    
                    // Clear profile data
                    UserProfile userProfile = UserProfile.getInstance();
                    userProfile.clearProfileOnLogout();
                    
                    // Show toast and navigate to login screen
                    Toast.makeText(ProfileActivity.this, "Logged out successfully", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                }
            });
        }
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        // Refresh profile data when activity resumes
        setSampleData();
    }
}