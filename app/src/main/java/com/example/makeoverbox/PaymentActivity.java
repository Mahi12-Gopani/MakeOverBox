package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class PaymentActivity extends AppCompatActivity {

    private RadioGroup paymentMethodGroup;
    private RadioButton upiRadio, cardRadio, cashRadio, razorpayRadio;
    private Button payNowButton;
    private BottomNavigationView bottomNavigationView;
    private TextView totalAmountText;
    private double totalAmount = 1717.00; // Default amount

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        // Get total amount from intent
        totalAmount = getIntent().getDoubleExtra("total_amount", 1717.00);

        // Initialize views
        initViews();

        // Set total amount text
        if (totalAmountText != null) {
            totalAmountText.setText("₹" + String.format("%.2f", totalAmount));
        }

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
                    startActivity(new Intent(PaymentActivity.this, CategoriesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_bookings) {
                    startActivity(new Intent(PaymentActivity.this, MyBookingsActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_favorites) {
                    startActivity(new Intent(PaymentActivity.this, FavoritesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_profile) {
                    startActivity(new Intent(PaymentActivity.this, ProfileActivity.class));
                    return true;
                }
                return false;
            }
        });
    }

    private void initViews() {
        paymentMethodGroup = findViewById(R.id.paymentMethodGroup);
        upiRadio = findViewById(R.id.upiRadio);
        cardRadio = findViewById(R.id.cardRadio);
        cashRadio = findViewById(R.id.cashRadio);
        razorpayRadio = findViewById(R.id.razorpayRadio);
        payNowButton = findViewById(R.id.payNowButton);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        totalAmountText = findViewById(R.id.totalAmountText);
        
        // Set the active item to home (as this is accessed from cart)
        bottomNavigationView.setSelectedItemId(R.id.navigation_home);
    }

    private void setClickListeners() {
        payNowButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = paymentMethodGroup.getCheckedRadioButtonId();
                
                if (selectedId == -1) {
                    Toast.makeText(PaymentActivity.this, "Please select a payment method", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                RadioButton selectedRadioButton = findViewById(selectedId);
                String paymentMethod = selectedRadioButton.getText().toString();
                
                // Process payment (dummy implementation)
                Toast.makeText(PaymentActivity.this, "Processing payment via " + paymentMethod, Toast.LENGTH_SHORT).show();
                
                // Get service information from cart
                CartManager cartManager = CartManager.getInstance();
                CartItem[] cartItems = cartManager.getCartItems().toArray(new CartItem[0]);
                String serviceName = "Service";
                String servicePrice = "₹0";
                String serviceDuration = "0 min";
                
                // Use the first item in cart for booking (in a real app, you might want to handle multiple items differently)
                if (cartItems.length > 0) {
                    CartItem firstItem = cartItems[0];
                    serviceName = firstItem.getName();
                    servicePrice = firstItem.getPrice();
                    serviceDuration = firstItem.getDuration();
                }
                
                // Navigate to booking confirmation screen
                Intent intent = new Intent(PaymentActivity.this, BookingConfirmationActivity.class);
                // Pass total amount and service information to confirmation screen
                intent.putExtra("total_amount", totalAmount);
                intent.putExtra("service_name", serviceName);
                intent.putExtra("service_price", servicePrice);
                intent.putExtra("service_duration", serviceDuration);
                startActivity(intent);
            }
        });
    }
}