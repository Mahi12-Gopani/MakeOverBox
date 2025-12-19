package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import com.example.makeoverbox.UserProfile;

public class EditProfileActivity extends AppCompatActivity {

    private ImageView profileImage;
    private EditText nameEditText, emailEditText, phoneEditText, addressEditText;
    private Button saveButton, cancelButton;
    private BottomNavigationView bottomNavigationView;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        // Initialize toolbar
        toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle("Edit Profile");
            }
        }

        // Initialize views
        initViews();

        // Set current user data
        setCurrentUserData();

        // Set click listeners
        setClickListeners();

        // Set bottom navigation listener
        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.navigation_home) {
                    startActivity(new Intent(EditProfileActivity.this, HomeActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_categories) {
                    startActivity(new Intent(EditProfileActivity.this, CategoriesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_bookings) {
                    startActivity(new Intent(EditProfileActivity.this, MyBookingsActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_favorites) {
                    startActivity(new Intent(EditProfileActivity.this, FavoritesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_profile) {
                    startActivity(new Intent(EditProfileActivity.this, ProfileActivity.class));
                    return true;
                }
                return false;
            }
        });
    }

    private void initViews() {
        profileImage = findViewById(R.id.profileImage);
        nameEditText = findViewById(R.id.nameEditText);
        emailEditText = findViewById(R.id.emailEditText);
        phoneEditText = findViewById(R.id.phoneEditText);
        addressEditText = findViewById(R.id.addressEditText);
        saveButton = findViewById(R.id.saveButton);
        cancelButton = findViewById(R.id.cancelButton);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        toolbar = findViewById(R.id.toolbar);
        
        // Set the active item to profile
        bottomNavigationView.setSelectedItemId(R.id.navigation_profile);
    }

    private void setCurrentUserData() {
        // Set data from UserProfile singleton
        UserProfile userProfile = UserProfile.getInstance();
        nameEditText.setText(userProfile.getName());
        emailEditText.setText(userProfile.getEmail());
        phoneEditText.setText(userProfile.getPhone());
        addressEditText.setText(userProfile.getAddress());
    }

    private void setClickListeners() {
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Save profile data to UserProfile singleton
                String name = nameEditText.getText().toString().trim();
                String email = emailEditText.getText().toString().trim();
                String phone = phoneEditText.getText().toString().trim();
                String address = addressEditText.getText().toString().trim();
                
                if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                    Toast.makeText(EditProfileActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                // Save to UserProfile singleton
                UserProfile userProfile = UserProfile.getInstance();
                userProfile.setName(name);
                userProfile.setEmail(email);
                userProfile.setPhone(phone);
                userProfile.setAddress(address);
                
                Toast.makeText(EditProfileActivity.this, "Profile updated successfully", Toast.LENGTH_SHORT).show();
                
                // Navigate back to profile screen
                Intent intent = new Intent(EditProfileActivity.this, ProfileActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });
        
        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to profile screen without saving
                onBackPressed();
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}