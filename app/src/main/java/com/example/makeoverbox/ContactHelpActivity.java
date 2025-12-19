package com.example.makeoverbox;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ExpandableListView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ContactHelpActivity extends AppCompatActivity {

    private ExpandableListView faqListView;
    private Button callSupportButton, emailSupportButton, chatBotButton;
    private BottomNavigationView bottomNavigationView;
    private FAQExpandableListAdapter faqAdapter;
    private List<String> faqQuestions;
    private HashMap<String, List<String>> faqAnswers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_help);

        // Initialize views
        initViews();

        // Prepare FAQ data
        prepareFAQData();

        // Set up FAQ adapter
        faqAdapter = new FAQExpandableListAdapter(this, faqQuestions, faqAnswers);
        faqListView.setAdapter(faqAdapter);

        // Set click listeners
        setClickListeners();

        // Set bottom navigation listener
        bottomNavigationView.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.navigation_home) {
                    startActivity(new Intent(ContactHelpActivity.this, HomeActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_categories) {
                    startActivity(new Intent(ContactHelpActivity.this, CategoriesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_bookings) {
                    startActivity(new Intent(ContactHelpActivity.this, MyBookingsActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_favorites) {
                    startActivity(new Intent(ContactHelpActivity.this, FavoritesActivity.class));
                    return true;
                } else if (itemId == R.id.navigation_profile) {
                    startActivity(new Intent(ContactHelpActivity.this, ProfileActivity.class));
                    return true;
                }
                return false;
            }
        });
    }

    private void initViews() {
        faqListView = findViewById(R.id.faqListView);
        callSupportButton = findViewById(R.id.callSupportButton);
        emailSupportButton = findViewById(R.id.emailSupportButton);
        chatBotButton = findViewById(R.id.chatBotButton);
        bottomNavigationView = findViewById(R.id.bottom_navigation);
        
        // Set the active item to profile (as help is accessed from profile/settings)
        bottomNavigationView.setSelectedItemId(R.id.navigation_profile);
    }

    private void prepareFAQData() {
        faqQuestions = new ArrayList<>();
        faqAnswers = new HashMap<>();

        // Adding FAQs
        faqQuestions.add("How do I book a service?");
        faqQuestions.add("What payment methods do you accept?");
        faqQuestions.add("Can I cancel or reschedule my appointment?");
        faqQuestions.add("How do I apply a coupon code?");
        faqQuestions.add("What safety measures are in place at parlors?");

        // Adding answers
        List<String> ans1 = new ArrayList<>();
        ans1.add("To book a service, browse through categories, select a service, choose a time slot, and proceed to checkout.");

        List<String> ans2 = new ArrayList<>();
        ans2.add("We accept UPI, credit/debit cards, and cash on visit.");

        List<String> ans3 = new ArrayList<>();
        ans3.add("Yes, you can cancel or reschedule your appointment up to 2 hours before the scheduled time.");

        List<String> ans4 = new ArrayList<>();
        ans4.add("Enter your coupon code in the 'Apply Promo Code' section on the cart summary page.");

        List<String> ans5 = new ArrayList<>();
        ans5.add("All our partner parlors follow strict hygiene protocols and sanitization measures.");

        faqAnswers.put(faqQuestions.get(0), ans1);
        faqAnswers.put(faqQuestions.get(1), ans2);
        faqAnswers.put(faqQuestions.get(2), ans3);
        faqAnswers.put(faqQuestions.get(3), ans4);
        faqAnswers.put(faqQuestions.get(4), ans5);
    }

    private void setClickListeners() {
        callSupportButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Initiate phone call
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel:+919876543210"));
                startActivity(callIntent);
            }
        });

        emailSupportButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Send email
                Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                emailIntent.setData(Uri.parse("mailto:support@makeoverbox.com"));
                emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Support Request");
                startActivity(emailIntent);
            }
        });

        chatBotButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open chat bot (dummy implementation)
                // In a real app, this would integrate with a chat bot service
            }
        });
    }
}