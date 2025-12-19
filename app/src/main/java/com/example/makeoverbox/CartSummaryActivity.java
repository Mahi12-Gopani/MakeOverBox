package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import com.example.makeoverbox.CartManager;

public class CartSummaryActivity extends AppCompatActivity {

    private RecyclerView cartItemsRecyclerView;
    private CartItemsAdapter cartItemsAdapter;
    private TextView subtotalText, taxText, totalText, discountText;
    private EditText promoCodeEditText;
    private Button applyPromoButton, proceedToPaymentButton;
    private BottomNavigationView bottomNavigationView;
    private Toolbar toolbar;
    
    // Cart calculation variables
    private double subtotal = 0.00;
    private double tax = 0.00;
    private double discount = 0.00;
    private double total = 0.00;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart_summary);

        // Initialize toolbar
        toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        // Get service details from intent (if coming from booking flow)
        String serviceName = getIntent().getStringExtra("service_name");
        String servicePrice = getIntent().getStringExtra("service_price");
        String serviceDuration = getIntent().getStringExtra("service_duration");

        // Initialize views
        initViews();

        // Setup RecyclerView
        setupRecyclerView();

        // Calculate totals
        calculateTotals();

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
                        startActivity(new Intent(CartSummaryActivity.this, CategoriesActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_bookings) {
                        startActivity(new Intent(CartSummaryActivity.this, MyBookingsActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_favorites) {
                        startActivity(new Intent(CartSummaryActivity.this, FavoritesActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_profile) {
                        startActivity(new Intent(CartSummaryActivity.this, ProfileActivity.class));
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    private void initViews() {
        cartItemsRecyclerView = findViewById(R.id.cartItemsRecyclerView);
        subtotalText = findViewById(R.id.subtotalText);
        taxText = findViewById(R.id.taxText);
        totalText = findViewById(R.id.totalText);
        discountText = findViewById(R.id.discountText);
        promoCodeEditText = findViewById(R.id.promoCodeEditText);
        applyPromoButton = findViewById(R.id.applyPromoButton);
        proceedToPaymentButton = findViewById(R.id.proceedToPaymentButton);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        toolbar = findViewById(R.id.toolbar);
        
        // Set the active item to home (as this is accessed from booking)
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(R.id.navigation_home);
        }
    }

    private void setupRecyclerView() {
        if (cartItemsRecyclerView != null) {
            cartItemsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
            cartItemsAdapter = new CartItemsAdapter(this, getCartItems());
            cartItemsRecyclerView.setAdapter(cartItemsAdapter);
        }
    }

    private void calculateTotals() {
        // Calculate based on actual cart items
        CartManager cartManager = CartManager.getInstance();
        subtotal = cartManager.getTotalPrice();
        tax = subtotal * 0.075; // 7.5% tax
        total = subtotal + tax - discount;
        
        if (subtotalText != null) {
            subtotalText.setText("₹" + String.format("%.2f", subtotal));
        }
        if (taxText != null) {
            taxText.setText("₹" + String.format("%.2f", tax));
        }
        if (discountText != null) {
            discountText.setText("-₹" + String.format("%.2f", discount));
        }
        if (totalText != null) {
            totalText.setText("₹" + String.format("%.2f", total));
        }
    }

    private void setClickListeners() {
        if (applyPromoButton != null) {
            applyPromoButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (promoCodeEditText != null) {
                        String promoCode = promoCodeEditText.getText().toString().trim();
                        if (!promoCode.isEmpty()) {
                            // Apply promo code logic
                            if (promoCode.equalsIgnoreCase("SAVE10")) {
                                discount = subtotal * 0.10; // 10% discount
                                Toast.makeText(CartSummaryActivity.this, "10% discount applied!", Toast.LENGTH_SHORT).show();
                            } else if (promoCode.equalsIgnoreCase("SAVE20")) {
                                discount = subtotal * 0.20; // 20% discount
                                Toast.makeText(CartSummaryActivity.this, "20% discount applied!", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(CartSummaryActivity.this, "Invalid promo code", Toast.LENGTH_SHORT).show();
                                discount = 0.00;
                            }
                            // Recalculate totals with discount
                            calculateTotals();
                        } else {
                            Toast.makeText(CartSummaryActivity.this, "Please enter a promo code", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });
        }

        if (proceedToPaymentButton != null) {
            proceedToPaymentButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Proceed to payment screen
                    Intent intent = new Intent(CartSummaryActivity.this, PaymentActivity.class);
                    // Pass total amount to payment screen
                    intent.putExtra("total_amount", total);
                    startActivity(intent);
                }
            });
        }
    }

    // Get cart items from CartManager
    private CartItem[] getCartItems() {
        CartManager cartManager = CartManager.getInstance();
        return cartManager.getCartItems().toArray(new CartItem[0]);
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