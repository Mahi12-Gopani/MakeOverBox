package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class HomeActivity extends AppCompatActivity {
    private static final String TAG = "HomeActivity";
    private RecyclerView quickServicesRecyclerView, nearbyParloursRecyclerView, bookAgainRecyclerView;
    private QuickServicesAdapter quickServicesAdapter;
    private NearbyParloursAdapter nearbyParloursAdapter;
    private BookAgainAdapter bookAgainAdapter;
    private BottomNavigationView bottomNavigationView;
    private LinearLayout offersBanner;
    private Button viewAllCategoriesButton;
    private Toolbar toolbar;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_home);
        } catch (Exception e) {
            Log.e(TAG, "Error setting content view", e);
            Toast.makeText(this, "Error loading home screen: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Initialize Firebase Auth
        try {
            mAuth = FirebaseAuth.getInstance();
            Log.d(TAG, "FirebaseAuth instance obtained successfully");
            
            // Check if user is authenticated
            FirebaseUser currentUser = mAuth.getCurrentUser();
            if (currentUser == null) {
                Log.d(TAG, "User not authenticated, redirecting to login");
                // User not authenticated, redirect to login
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
                return;
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to initialize Firebase Auth", e);
            Toast.makeText(this, "Authentication error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Initialize views
        try {
            initViews();
        } catch (Exception e) {
            Log.e(TAG, "Error initializing views", e);
            Toast.makeText(this, "Error initializing screen: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        // Setup RecyclerViews
        try {
            setupRecyclerViews();
        } catch (Exception e) {
            Log.e(TAG, "Error setting up RecyclerViews", e);
            Toast.makeText(this, "Error loading content: " + e.getMessage(), Toast.LENGTH_LONG).show();
            // Continue without crashing, just show a partial UI
        }

        // Set click listeners
        try {
            setClickListeners();
        } catch (Exception e) {
            Log.e(TAG, "Error setting click listeners", e);
            Toast.makeText(this, "Error setting up interactions: " + e.getMessage(), Toast.LENGTH_LONG).show();
            // Continue without crashing
        }

        // Set bottom navigation listener
        try {
            bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    try {
                        int itemId = item.getItemId();
                        if (itemId == R.id.navigation_home) {
                            // Current screen, do nothing
                            return true;
                        } else if (itemId == R.id.navigation_categories) {
                            startActivity(new Intent(HomeActivity.this, CategoriesActivity.class));
                            return true;
                        } else if (itemId == R.id.navigation_bookings) {
                            startActivity(new Intent(HomeActivity.this, MyBookingsActivity.class));
                            return true;
                        } else if (itemId == R.id.navigation_favorites) {
                            startActivity(new Intent(HomeActivity.this, FavoritesActivity.class));
                            return true;
                        } else if (itemId == R.id.navigation_profile) {
                            startActivity(new Intent(HomeActivity.this, ProfileActivity.class));
                            return true;
                        }
                    } catch (Exception e) {
                        Log.e(TAG, "Error handling navigation item selection", e);
                        Toast.makeText(HomeActivity.this, "Navigation error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                    return false;
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "Error setting bottom navigation listener", e);
            Toast.makeText(this, "Navigation error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            // Continue without crashing
        }
    }

    private void initViews() {
        // Initialize toolbar
        toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
        }
        
        quickServicesRecyclerView = findViewById(R.id.quickServicesRecyclerView);
        nearbyParloursRecyclerView = findViewById(R.id.nearbyParloursRecyclerView);
        bookAgainRecyclerView = findViewById(R.id.bookAgainRecyclerView);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        offersBanner = findViewById(R.id.offersBanner);
        viewAllCategoriesButton = findViewById(R.id.viewAllCategoriesButton);
        
        // Set the active item to home
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(R.id.navigation_home);
        }
    }

    private void setupRecyclerViews() {
        // Setup Quick Services RecyclerView
        try {
            if (quickServicesRecyclerView != null) {
                quickServicesRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
                quickServicesAdapter = new QuickServicesAdapter(this, getQuickServicesData());
                quickServicesRecyclerView.setAdapter(quickServicesAdapter);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error setting up Quick Services RecyclerView", e);
            throw e; // Re-throw to be caught in onCreate
        }

        // Setup Location-Based Services RecyclerView
        try {
            if (nearbyParloursRecyclerView != null) {
                nearbyParloursRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
                nearbyParloursAdapter = new NearbyParloursAdapter(this, getLocationBasedServicesData());
                nearbyParloursRecyclerView.setAdapter(nearbyParloursAdapter);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error setting up Location-Based Services RecyclerView", e);
            throw e; // Re-throw to be caught in onCreate
        }

        // Setup Book Again RecyclerView
        try {
            if (bookAgainRecyclerView != null) {
                bookAgainRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
                bookAgainAdapter = new BookAgainAdapter(this, getBookAgainData());
                bookAgainRecyclerView.setAdapter(bookAgainAdapter);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error setting up Book Again RecyclerView", e);
            throw e; // Re-throw to be caught in onCreate
        }
    }

    private void setClickListeners() {
        if (viewAllCategoriesButton != null) {
            viewAllCategoriesButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        startActivity(new Intent(HomeActivity.this, CategoriesActivity.class));
                    } catch (Exception e) {
                        Log.e(TAG, "Error starting CategoriesActivity", e);
                        Toast.makeText(HomeActivity.this, "Error opening categories: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }

        if (offersBanner != null) {
            offersBanner.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        startActivity(new Intent(HomeActivity.this, OffersActivity.class));
                    } catch (Exception e) {
                        Log.e(TAG, "Error starting OffersActivity", e);
                        Toast.makeText(HomeActivity.this, "Error opening offers: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }
    }

    // Dummy data methods
    private QuickService[] getQuickServicesData() {
        return new QuickService[]{
                new QuickService("Haircut", R.drawable.ic_haircut),
                new QuickService("Facial", R.drawable.ic_facial),
                new QuickService("Bridal Makeup", R.drawable.ic_bridal_makeup),
                new QuickService("Massage", R.drawable.ic_massage)
        };
    }

    private NearbyParlour[] getLocationBasedServicesData() {
        return new NearbyParlour[]{
                new NearbyParlour("City Center Salon", "4.7 ★", "1.2 km away", R.drawable.ic_location_theme),
                new NearbyParlour("Downtown Beauty", "4.5 ★", "2.5 km away", R.drawable.ic_location_theme),
                new NearbyParlour("Metro Spa", "4.8 ★", "3.1 km away", R.drawable.ic_location_theme)
        };
    }

    private BookAgainItem[] getBookAgainData() {
        return new BookAgainItem[]{
                new BookAgainItem("Hair Spa", "₹699", R.drawable.ic_haircut),
                new BookAgainItem("Manicure", "₹499", R.drawable.ic_facial),
                new BookAgainItem("Facial", "₹899", R.drawable.ic_facial)
        };
    }
}