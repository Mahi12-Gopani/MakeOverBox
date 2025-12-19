package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class OffersActivity extends AppCompatActivity {

    private RecyclerView offersRecyclerView;
    private OffersAdapter offersAdapter;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offers);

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
                    startActivity(new Intent(OffersActivity.this, HomeActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_categories) {
                    startActivity(new Intent(OffersActivity.this, CategoriesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_bookings) {
                    startActivity(new Intent(OffersActivity.this, MyBookingsActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_favorites) {
                    startActivity(new Intent(OffersActivity.this, FavoritesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_profile) {
                    startActivity(new Intent(OffersActivity.this, ProfileActivity.class));
                    return true;
                }
                return false;
            }
        });
    }

    private void initViews() {
        offersRecyclerView = findViewById(R.id.offersRecyclerView);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        
        // Set the active item to home (as this is accessed from home)
        bottomNavigationView.setSelectedItemId(R.id.navigation_home);
    }

    private void setupRecyclerView() {
        offersRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        offersAdapter = new OffersAdapter(this, getOffersData());
        offersRecyclerView.setAdapter(offersAdapter);
    }

    // Sample data
    private Offer[] getOffersData() {
        return new Offer[]{
                new Offer("NEW100", "Get Flat ₹100 Off", "Min purchase of ₹499", "Valid till 31 Dec 2023"),
                new Offer("BEAUTY25", "25% Discount Today", "On all services", "Valid for today only"),
                new Offer("WELCOME50", "Welcome Offer - ₹50 Off", "For new users", "Valid till 31 Jan 2024"),
                new Offer("FESTIVE15", "15% Off Festival Special", "On premium services", "Valid till 15 Jan 2024")
        };
    }
}