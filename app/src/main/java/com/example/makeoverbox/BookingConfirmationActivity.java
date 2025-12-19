package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

import com.example.makeoverbox.BookingManager;
import com.example.makeoverbox.UserProfile;

public class BookingConfirmationActivity extends AppCompatActivity {

    private TextView serviceNameText, parlourNameText, dateTimeText, bookingIdText, amountPaidText;
    private Button doneButton;
    private BottomNavigationView bottomNavigationView;
    private double totalAmount = 1717.00; // Default amount

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_confirmation);

        // Get total amount from intent
        totalAmount = getIntent().getDoubleExtra("total_amount", 1717.00);

        // Initialize views
        initViews();

        // Set booking data
        setBookingData();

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
                    startActivity(new Intent(BookingConfirmationActivity.this, CategoriesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_bookings) {
                    startActivity(new Intent(BookingConfirmationActivity.this, MyBookingsActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_favorites) {
                    startActivity(new Intent(BookingConfirmationActivity.this, FavoritesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_profile) {
                    startActivity(new Intent(BookingConfirmationActivity.this, ProfileActivity.class));
                    return true;
                }
                return false;
            }
        });
    }

    private void initViews() {
        serviceNameText = findViewById(R.id.serviceNameText);
        parlourNameText = findViewById(R.id.parlourNameText);
        dateTimeText = findViewById(R.id.dateTimeText);
        bookingIdText = findViewById(R.id.bookingIdText);
        amountPaidText = findViewById(R.id.amountPaidText);
        doneButton = findViewById(R.id.doneButton);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        
        // Set the active item to home (as this is accessed from payment)
        bottomNavigationView.setSelectedItemId(R.id.navigation_home);
    }

    private void setBookingData() {
        // Get service information from intent
        String serviceName = getIntent().getStringExtra("service_name");
        String servicePrice = getIntent().getStringExtra("service_price");
        String serviceDuration = getIntent().getStringExtra("service_duration");
        
        // Use default values if not provided
        if (serviceName == null) serviceName = "Service";
        if (servicePrice == null) servicePrice = "₹0";
        if (serviceDuration == null) serviceDuration = "0 min";
        
        // Generate booking ID
        String bookingId = "BK" + new Random().nextInt(1000000000);
        
        // Get current date and time
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault());
        String dateTime = sdf.format(new Date());
        
        serviceNameText.setText(serviceName);
        parlourNameText.setText("Glamour Spa");
        dateTimeText.setText(dateTime);
        bookingIdText.setText(bookingId);
        
        if (amountPaidText != null) {
            amountPaidText.setText("₹" + String.format("%.2f", totalAmount));
        }
        
        // Add booking to BookingManager
        BookingManager bookingManager = BookingManager.getInstance();
        bookingManager.initialize(this);
        UserProfile userProfile = UserProfile.getInstance();
        Booking booking = new Booking(
            serviceName,
            "Glamour Spa",
            dateTime,
            bookingId,
            "₹" + String.format("%.2f", totalAmount),
            "Upcoming"
        );
        booking.setUserName(userProfile.getName());
        bookingManager.addBooking(booking);
    }

    private void setClickListeners() {
        doneButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to home screen
                startActivity(new Intent(BookingConfirmationActivity.this, HomeActivity.class));
                finish();
            }
        });
    }
}