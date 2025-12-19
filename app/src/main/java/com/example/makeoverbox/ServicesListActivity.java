package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class ServicesListActivity extends AppCompatActivity {

    private RecyclerView servicesRecyclerView;
    private ServicesAdapter servicesAdapter;
    private BottomNavigationView bottomNavigationView;
    private TextView categoryTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_services_list);

        // Get category name from intent
        String categoryName = getIntent().getStringExtra("category_name");
        if (categoryName == null) {
            categoryName = "Services";
        }

        // Initialize views
        initViews();

        // Set category title
        categoryTitle.setText(categoryName);

        // Setup RecyclerView
        setupRecyclerView(categoryName);

        // Set bottom navigation listener
        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.navigation_home) {
                    onBackPressed();
                    return true;
                } else if (itemId == R.id.navigation_categories) {
                    onBackPressed();
                    return true;
                } else if (itemId == R.id.navigation_bookings) {
                    startActivity(new Intent(ServicesListActivity.this, MyBookingsActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_favorites) {
                    startActivity(new Intent(ServicesListActivity.this, FavoritesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_profile) {
                    startActivity(new Intent(ServicesListActivity.this, ProfileActivity.class));
                    return true;
                }
                return false;
            }
        });
    }

    private void initViews() {
        servicesRecyclerView = findViewById(R.id.servicesRecyclerView);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        categoryTitle = findViewById(R.id.categoryTitle);
        
        // Set the active item to categories (as this is accessed from categories)
        bottomNavigationView.setSelectedItemId(R.id.navigation_categories);
    }

    private void setupRecyclerView(String categoryName) {
        servicesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        servicesAdapter = new ServicesAdapter(this, getServicesData(categoryName));
        servicesRecyclerView.setAdapter(servicesAdapter);
    }

    // Dummy data method
    private Service[] getServicesData(String categoryName) {
        // Return different services based on category
        switch (categoryName) {
            case "Hair":
                return new Service[]{
                        new Service("Haircut", "₹299", "30 min", R.drawable.ic_hair_category),
                        new Service("Hair Spa", "₹699", "45 min", R.drawable.ic_hair_category),
                        new Service("Keratin Treatment", "₹2499", "2 hours", R.drawable.ic_hair_category),
                        new Service("Hair Coloring", "₹999", "1 hour", R.drawable.ic_hair_category)
                };
            case "Makeup":
                return new Service[]{
                        new Service("Party Makeup", "₹1499", "1 hour", R.drawable.ic_makeup_category),
                        new Service("Bridal Makeup", "₹4999", "2 hours", R.drawable.ic_bridal_category),
                        new Service("Eye Makeup", "₹799", "30 min", R.drawable.ic_makeup_category)
                };
            case "Skin":
                return new Service[]{
                        new Service("Face Cleansing", "₹599", "30 min", R.drawable.ic_skin_category),
                        new Service("Facial", "₹1299", "1 hour", R.drawable.ic_skin_category),
                        new Service("Anti-Ageing Treatment", "₹2499", "1.5 hours", R.drawable.ic_skin_category)
                };
            case "Nail Art":
                return new Service[]{
                        new Service("Basic Manicure", "₹499", "30 min", R.drawable.ic_nail_category),
                        new Service("Deluxe Pedicure", "₹999", "1 hour", R.drawable.ic_nail_category),
                        new Service("Nail Art Design", "₹799", "45 min", R.drawable.ic_nail_category)
                };
            case "Spa":
                return new Service[]{
                        new Service("Body Massage", "₹1299", "1 hour", R.drawable.ic_spa_category),
                        new Service("Hot Stone Therapy", "₹1999", "1.5 hours", R.drawable.ic_spa_category),
                        new Service("Aromatherapy", "₹1499", "1 hour", R.drawable.ic_spa_category)
                };
            case "Bridal":
                return new Service[]{
                        new Service("Bridal Makeup", "₹4999", "2 hours", R.drawable.ic_bridal_category),
                        new Service("Bridal Hair Styling", "₹3999", "1.5 hours", R.drawable.ic_hair_category),
                        new Service("Bridal Package", "₹8999", "4 hours", R.drawable.ic_bridal_category)
                };
            case "Grooming":
                return new Service[]{
                        new Service("Beard Trim", "₹299", "20 min", R.drawable.ic_grooming_category),
                        new Service("Shave", "₹199", "15 min", R.drawable.ic_grooming_category),
                        new Service("Grooming Package", "₹799", "1 hour", R.drawable.ic_grooming_category)
                };
            default:
                return new Service[]{
                        new Service("Basic Service", "₹499", "30 min", R.drawable.ic_launcher_foreground),
                        new Service("Premium Service", "₹999", "1 hour", R.drawable.ic_launcher_foreground),
                        new Service("Deluxe Service", "₹1999", "1.5 hours", R.drawable.ic_launcher_foreground)
                };
        }
    }
}