package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class NotificationsActivity extends AppCompatActivity {

    private RecyclerView notificationsRecyclerView;
    private NotificationsAdapter notificationsAdapter;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        // Initialize views
        initViews();

        // Setup RecyclerView
        setupRecyclerView();

        // Set bottom navigation listener
        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.navigation_home) {
                    startActivity(new Intent(NotificationsActivity.this, HomeActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_categories) {
                    startActivity(new Intent(NotificationsActivity.this, CategoriesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_bookings) {
                    startActivity(new Intent(NotificationsActivity.this, MyBookingsActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_favorites) {
                    startActivity(new Intent(NotificationsActivity.this, FavoritesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_profile) {
                    startActivity(new Intent(NotificationsActivity.this, ProfileActivity.class));
                    return true;
                }
                return false;
            }
        });
    }

    private void initViews() {
        notificationsRecyclerView = findViewById(R.id.notificationsRecyclerView);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        
        // Set the active item to home (as this is accessed from home)
        bottomNavigationView.setSelectedItemId(R.id.navigation_home);
    }

    private void setupRecyclerView() {
        notificationsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        notificationsAdapter = new NotificationsAdapter(this, getNotificationsData());
        notificationsRecyclerView.setAdapter(notificationsAdapter);
    }

    // Sample data
    private Notification[] getNotificationsData() {
        return new Notification[]{
                new Notification("Your appointment is tomorrow", "Hair Spa at Glamour Spa on 15 Dec 2023, 10:00 AM", "10 min ago"),
                new Notification("New offer available", "Get 25% off on all services today only", "1 hour ago"),
                new Notification("Grooming festival discount", "15% off on premium services for the festive season", "2 hours ago"),
                new Notification("Appointment confirmed", "Your booking for Manicure at Beauty Palace is confirmed", "1 day ago")
        };
    }
}