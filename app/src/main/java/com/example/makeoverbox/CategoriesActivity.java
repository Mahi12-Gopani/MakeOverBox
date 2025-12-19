package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class CategoriesActivity extends AppCompatActivity {

    private RecyclerView categoriesRecyclerView;
    private CategoriesAdapter categoriesAdapter;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories);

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
                    onBackPressed();
                    return true;
                } else if (itemId == R.id.navigation_categories) {
                    // Current screen, do nothing
                    return true;
                } else if (itemId == R.id.navigation_bookings) {
                    startActivity(new Intent(CategoriesActivity.this, MyBookingsActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_favorites) {
                    startActivity(new Intent(CategoriesActivity.this, FavoritesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_profile) {
                    startActivity(new Intent(CategoriesActivity.this, ProfileActivity.class));
                    return true;
                }
                return false;
            }
        });
    }

    private void initViews() {
        categoriesRecyclerView = findViewById(R.id.categoriesRecyclerView);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        
        // Set the active item to categories
        bottomNavigationView.setSelectedItemId(R.id.navigation_categories);
    }

    private void setupRecyclerView() {
        categoriesRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        categoriesAdapter = new CategoriesAdapter(this, getCategoriesData());
        categoriesRecyclerView.setAdapter(categoriesAdapter);
    }

    // Dummy data method
    private Category[] getCategoriesData() {
        return new Category[]{
                new Category("Hair", R.drawable.ic_hair_category),
                new Category("Makeup", R.drawable.ic_makeup_category),
                new Category("Skin", R.drawable.ic_skin_category),
                new Category("Nail Art", R.drawable.ic_nail_category),
                new Category("Spa", R.drawable.ic_spa_category),
                new Category("Bridal", R.drawable.ic_bridal_category),
                new Category("Grooming", R.drawable.ic_grooming_category)
        };
    }
}