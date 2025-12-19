package com.example.makeoverbox;

import android.content.Context;
import android.content.SharedPreferences;

public class UserProfile {
    private static UserProfile instance;
    private String name;
    private String email;
    private String gender;
    private String phone;
    private String address;
    private static final String PREFS_NAME = "UserProfilePrefs";
    private static final String NAME_KEY = "name";
    private static final String EMAIL_KEY = "email";
    private static final String GENDER_KEY = "gender";
    private static final String PHONE_KEY = "phone";
    private static final String ADDRESS_KEY = "address";
    private SharedPreferences sharedPreferences;

    private UserProfile() {
        // Private constructor to prevent instantiation
        // Set default values
        this.name = "John Doe";
        this.email = "johndoe@example.com";
        this.gender = "Male";
        this.phone = "+91 98765 43210";
        this.address = "123 Main Street, City, State - 123456";
    }

    public void initialize(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        loadProfile();
    }

    public static synchronized UserProfile getInstance() {
        if (instance == null) {
            instance = new UserProfile();
        }
        return instance;
    }

    public static synchronized UserProfile getInstance(Context context, String email) {
        if (instance == null) {
            instance = new UserProfile();
        }
        // Initialize with context
        instance.initialize(context);
        // Update email if provided
        if (email != null && !email.isEmpty()) {
            instance.setEmail(email);
            // Set name based on email if it's still default
            if ("John Doe".equals(instance.getName())) {
                String nameFromEmail = email.split("@")[0];
                nameFromEmail = nameFromEmail.substring(0, 1).toUpperCase() + 
                               (nameFromEmail.length() > 1 ? nameFromEmail.substring(1) : "");
                instance.setName(nameFromEmail);
            }
        }
        return instance;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getGender() {
        return gender;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
        saveProfile();
    }

    public void setEmail(String email) {
        this.email = email;
        saveProfile();
    }

    public void setGender(String gender) {
        this.gender = gender;
        saveProfile();
    }

    public void setPhone(String phone) {
        this.phone = phone;
        saveProfile();
    }

    public void setAddress(String address) {
        this.address = address;
        saveProfile();
    }
    
    private void saveProfile() {
        if (sharedPreferences != null) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString(NAME_KEY, name);
            editor.putString(EMAIL_KEY, email);
            editor.putString(GENDER_KEY, gender);
            editor.putString(PHONE_KEY, phone);
            editor.putString(ADDRESS_KEY, address);
            editor.apply();
        }
    }
    
    private void loadProfile() {
        if (sharedPreferences != null) {
            name = sharedPreferences.getString(NAME_KEY, "John Doe");
            email = sharedPreferences.getString(EMAIL_KEY, "johndoe@example.com");
            gender = sharedPreferences.getString(GENDER_KEY, "Male");
            phone = sharedPreferences.getString(PHONE_KEY, "+91 98765 43210");
            address = sharedPreferences.getString(ADDRESS_KEY, "123 Main Street, City, State - 123456");
        }
    }
    
    public void clearProfileOnLogout() {
        if (sharedPreferences != null) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.clear();
            editor.apply();
        }
        // Reset to default values
        this.name = "John Doe";
        this.email = "johndoe@example.com";
        this.gender = "Male";
        this.phone = "+91 98765 43210";
        this.address = "123 Main Street, City, State - 123456";
    }
}