package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ParlourDetailActivity extends AppCompatActivity {

    private ImageView parlourImage;
    private TextView parlourName, parlourRating, parlourAddress, parlourDescription, parlourHours;
    private RatingBar ratingBar;
    private Button shareButton, callButton;
    private RecyclerView servicesRecyclerView;
    private ServicesAdapter servicesAdapter;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_parlour_detail);

        // Initialize views
        initViews();

        // Setup RecyclerView
        setupRecyclerView();

        // Set sample data
        setSampleData();

        // Set click listeners
        setClickListeners();

        // Set bottom navigation listener
        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.navigation_home) {
                    onBackPressed();
                    return true;
                } else if (itemId == R.id.navigation_categories) {
                    startActivity(new Intent(ParlourDetailActivity.this, CategoriesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_bookings) {
                    startActivity(new Intent(ParlourDetailActivity.this, MyBookingsActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_favorites) {
                    startActivity(new Intent(ParlourDetailActivity.this, FavoritesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_profile) {
                    startActivity(new Intent(ParlourDetailActivity.this, ProfileActivity.class));
                    return true;
                }
                return false;
            }
        });
    }

    private void initViews() {
        parlourImage = findViewById(R.id.parlourImage);
        parlourName = findViewById(R.id.parlourName);
        parlourRating = findViewById(R.id.parlourRating);
        ratingBar = findViewById(R.id.ratingBar);
        parlourAddress = findViewById(R.id.parlourAddress);
        parlourDescription = findViewById(R.id.parlourDescription);
        parlourHours = findViewById(R.id.parlourHours);
        shareButton = findViewById(R.id.shareButton);
        callButton = findViewById(R.id.callButton);
        servicesRecyclerView = findViewById(R.id.servicesRecyclerView);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        
        // Set the active item to home (as this is accessed from home)
        bottomNavigationView.setSelectedItemId(R.id.navigation_home);
    }

    private void setupRecyclerView() {
        servicesRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        servicesAdapter = new ServicesAdapter(this, getSampleServices());
        servicesRecyclerView.setAdapter(servicesAdapter);
    }

    private void setSampleData() {
        parlourName.setText("Glamour Spa");
        parlourRating.setText("4.7");
        ratingBar.setRating(4.7f);
        parlourAddress.setText("123 Beauty Street, Cosmetics City");
        parlourDescription.setText("Glamour Spa is a premium beauty destination offering a wide range of services including hair styling, facials, massages, and nail art. Our expert team ensures you leave feeling refreshed and beautiful.");
        parlourHours.setText("Mon-Sun: 9:00 AM - 9:00 PM");
    }

    private void setClickListeners() {
        shareButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Share functionality
                Toast.makeText(ParlourDetailActivity.this, "Share clicked", Toast.LENGTH_SHORT).show();
            }
        });

        callButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Call functionality
                Toast.makeText(ParlourDetailActivity.this, "Call clicked", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Sample services data
    private Service[] getSampleServices() {
        return new Service[]{
                new Service("Haircut", "₹299", "30 min", R.drawable.ic_launcher_foreground),
                new Service("Facial", "₹699", "45 min", R.drawable.ic_launcher_foreground),
                new Service("Manicure", "₹499", "30 min", R.drawable.ic_launcher_foreground),
                new Service("Pedicure", "₹599", "45 min", R.drawable.ic_launcher_foreground)
        };
    }
}