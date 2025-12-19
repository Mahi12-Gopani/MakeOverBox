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

import com.google.android.material.bottomnavigation.BottomNavigationView;

import com.example.makeoverbox.CartManager;

public class ServiceDetailActivity extends AppCompatActivity {

    private ImageView serviceImage;
    private TextView serviceName, serviceDescription, servicePrice, serviceDuration;
    private Button chooseTimeButton, addToCartButton, bookNowButton;
    private BottomNavigationView bottomNavigationView;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_detail);

        // Initialize toolbar
        toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        // Get service details from intent
        String serviceNameStr = getIntent().getStringExtra("service_name");
        String servicePriceStr = getIntent().getStringExtra("service_price");
        String serviceDurationStr = getIntent().getStringExtra("service_duration");

        // Initialize views
        initViews();

        // Set service details
        if (serviceNameStr != null) {
            serviceName.setText(serviceNameStr);
        }
        if (servicePriceStr != null) {
            servicePrice.setText(servicePriceStr);
        }
        if (serviceDurationStr != null) {
            serviceDuration.setText(serviceDurationStr);
        }

        // Set click listeners
        setClickListeners();

        // Set bottom navigation listener
        if (bottomNavigationView != null) {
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
                        startActivity(new Intent(ServiceDetailActivity.this, MyBookingsActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_favorites) {
                        startActivity(new Intent(ServiceDetailActivity.this, FavoritesActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_profile) {
                        startActivity(new Intent(ServiceDetailActivity.this, ProfileActivity.class));
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    private void initViews() {
        serviceImage = findViewById(R.id.serviceImage);
        serviceName = findViewById(R.id.serviceName);
        serviceDescription = findViewById(R.id.serviceDescription);
        servicePrice = findViewById(R.id.servicePrice);
        serviceDuration = findViewById(R.id.serviceDuration);
        chooseTimeButton = findViewById(R.id.chooseTimeButton);
        addToCartButton = findViewById(R.id.addToCartButton);
        bookNowButton = findViewById(R.id.bookNowButton);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        toolbar = findViewById(R.id.toolbar);
        
        // Set the active item to categories (as this is accessed from services)
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(R.id.navigation_categories);
        }
    }

    private void setClickListeners() {
        if (chooseTimeButton != null) {
            chooseTimeButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Navigate to BookingSlotSelectionActivity
                    Intent intent = new Intent(ServiceDetailActivity.this, BookingSlotSelectionActivity.class);
                    // Pass service details to the next activity
                    intent.putExtra("service_name", serviceName.getText().toString());
                    intent.putExtra("service_price", servicePrice.getText().toString());
                    intent.putExtra("service_duration", serviceDuration.getText().toString());
                    startActivity(intent);
                }
            });
        }

        if (addToCartButton != null) {
            addToCartButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Add to cart functionality using CartManager
                    CartManager cartManager = CartManager.getInstance();
                    CartItem item = new CartItem(
                        serviceName.getText().toString(),
                        servicePrice.getText().toString(),
                        serviceDuration.getText().toString(),
                        R.drawable.ic_launcher_foreground
                    );
                    cartManager.addItem(item);
                    Toast.makeText(ServiceDetailActivity.this, "Added to cart", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (bookNowButton != null) {
            bookNowButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Book now functionality - go directly to cart
                    Intent intent = new Intent(ServiceDetailActivity.this, CartSummaryActivity.class);
                    startActivity(intent);
                }
            });
        }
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