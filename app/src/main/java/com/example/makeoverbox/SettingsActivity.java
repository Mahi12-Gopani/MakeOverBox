package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Switch;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SettingsActivity extends AppCompatActivity {

    private Switch darkModeSwitch, notificationsSwitch;
    private Button changePasswordButton, aboutAppButton, contactSupportButton, logoutButton;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // Initialize views
        initViews();

        // Set click listeners
        setClickListeners();

        // Set bottom navigation listener
        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.navigation_home) {
                    startActivity(new Intent(SettingsActivity.this, HomeActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_categories) {
                    startActivity(new Intent(SettingsActivity.this, CategoriesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_bookings) {
                    startActivity(new Intent(SettingsActivity.this, MyBookingsActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_favorites) {
                    startActivity(new Intent(SettingsActivity.this, FavoritesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_profile) {
                    startActivity(new Intent(SettingsActivity.this, ProfileActivity.class));
                    return true;
                }
                return false;
            }
        });
    }

    private void initViews() {
        darkModeSwitch = findViewById(R.id.darkModeSwitch);
        notificationsSwitch = findViewById(R.id.notificationsSwitch);
        changePasswordButton = findViewById(R.id.changePasswordButton);
        aboutAppButton = findViewById(R.id.aboutAppButton);
        contactSupportButton = findViewById(R.id.contactSupportButton);
        logoutButton = findViewById(R.id.logoutButton);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        
        // Set the active item to profile (as settings is accessed from profile)
        bottomNavigationView.setSelectedItemId(R.id.navigation_profile);
    }

    private void setClickListeners() {
        darkModeSwitch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle dark mode toggle
                // Implementation would depend on your theme handling mechanism
            }
        });

        notificationsSwitch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle notifications toggle
            }
        });

        changePasswordButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to change password screen
                // startActivity(new Intent(SettingsActivity.this, ChangePasswordActivity.class));
            }
        });

        aboutAppButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Show about app dialog or screen
            }
        });

        contactSupportButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to contact support screen
                startActivity(new Intent(SettingsActivity.this, ContactHelpActivity.class));
            }
        });

        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle logout
                // Clear user session and navigate to login screen
                // startActivity(new Intent(SettingsActivity.this, LoginActivity.class));
                // finish(); // Close settings activity
            }
        });
    }
}