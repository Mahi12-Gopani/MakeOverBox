package com.example.makeoverbox;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BookingSlotSelectionActivity extends AppCompatActivity {

    private CalendarView calendarView;
    private RecyclerView timeSlotsRecyclerView;
    private TimeSlotsAdapter timeSlotsAdapter;
    private TextView selectedDateText, staffName, serviceNameText, servicePriceText;
    private Button proceedButton;
    private BottomNavigationView bottomNavigationView;
    private Toolbar toolbar;
    private String selectedServiceName, selectedServicePrice, selectedServiceDuration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_slot_selection);

        // Get service details from intent
        selectedServiceName = getIntent().getStringExtra("service_name");
        selectedServicePrice = getIntent().getStringExtra("service_price");
        selectedServiceDuration = getIntent().getStringExtra("service_duration");

        // Initialize toolbar
        toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        }

        // Initialize views
        initViews();

        // Set service details
        if (selectedServiceName != null && serviceNameText != null) {
            serviceNameText.setText(selectedServiceName);
        }
        if (selectedServicePrice != null && servicePriceText != null) {
            servicePriceText.setText(selectedServicePrice);
        }

        // Setup RecyclerView
        setupRecyclerView();

        // Set initial date
        setInitialDate();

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
                        startActivity(new Intent(BookingSlotSelectionActivity.this, CategoriesActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_bookings) {
                        startActivity(new Intent(BookingSlotSelectionActivity.this, MyBookingsActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_favorites) {
                        startActivity(new Intent(BookingSlotSelectionActivity.this, FavoritesActivity.class));
                        return true;
                    } else if (itemId == R.id.navigation_profile) {
                        startActivity(new Intent(BookingSlotSelectionActivity.this, ProfileActivity.class));
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    private void initViews() {
        calendarView = findViewById(R.id.calendarView);
        timeSlotsRecyclerView = findViewById(R.id.timeSlotsRecyclerView);
        selectedDateText = findViewById(R.id.selectedDateText);
        staffName = findViewById(R.id.staffName);
        proceedButton = findViewById(R.id.proceedButton);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        toolbar = findViewById(R.id.toolbar);
        serviceNameText = findViewById(R.id.serviceName);
        servicePriceText = findViewById(R.id.servicePrice);
        
        // Set the active item to home (as this is accessed from service detail)
        if (bottomNavigationView != null) {
            bottomNavigationView.setSelectedItemId(R.id.navigation_home);
        }
    }

    private void setupRecyclerView() {
        if (timeSlotsRecyclerView != null) {
            timeSlotsRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
            timeSlotsAdapter = new TimeSlotsAdapter(this, getTimeSlots());
            timeSlotsRecyclerView.setAdapter(timeSlotsAdapter);
        }
    }

    private void setInitialDate() {
        // Set today's date as initial selected date
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        String currentDate = sdf.format(new Date());
        if (selectedDateText != null) {
            selectedDateText.setText(currentDate);
        }
    }

    private void setClickListeners() {
        if (calendarView != null) {
            calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
                @Override
                public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
                    // Format the selected date
                    SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
                    Date selectedDate = new Date(year - 1900, month, dayOfMonth);
                    String formattedDate = sdf.format(selectedDate);
                    
                    // Update the selected date text
                    if (selectedDateText != null) {
                        selectedDateText.setText(formattedDate);
                    }
                    
                    // Update time slots based on selected date (in a real app, this would fetch available slots)
                    if (timeSlotsAdapter != null) {
                        timeSlotsAdapter.notifyDataSetChanged();
                    }
                }
            });
        }

        if (proceedButton != null) {
            proceedButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Proceed to cart/summary screen
                    Intent intent = new Intent(BookingSlotSelectionActivity.this, CartSummaryActivity.class);
                    // Pass service details to cart
                    intent.putExtra("service_name", selectedServiceName);
                    intent.putExtra("service_price", selectedServicePrice);
                    intent.putExtra("service_duration", selectedServiceDuration);
                    startActivity(intent);
                }
            });
        }
    }

    // Sample time slots data
    private String[] getTimeSlots() {
        return new String[]{
                "09:00 AM", "10:00 AM", "11:00 AM", "12:00 PM",
                "01:00 PM", "02:00 PM", "03:00 PM", "04:00 PM",
                "05:00 PM", "06:00 PM", "07:00 PM", "08:00 PM"
        };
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