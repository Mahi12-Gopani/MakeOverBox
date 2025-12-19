package com.example.makeoverbox;

import android.app.Application;
import android.util.Log;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;

public class MakeoverBoxApplication extends Application {
    private static final String TAG = "MakeoverBoxApplication";

    @Override
    public void onCreate() {
        super.onCreate();
        
        // Enable Firebase logging for debugging
        //FirebaseApp.setLogLevel(FirebaseApp.LOG_LEVEL_DEBUG);
        
        // Initialize Firebase
        try {
            FirebaseApp.initializeApp(this);
            Log.d(TAG, "Firebase initialized successfully");
            
            // Log Firebase options for debugging
            Log.d(TAG, "Firebase Options - Project ID: " + FirebaseApp.getInstance().getOptions().getProjectId());
            Log.d(TAG, "Firebase Options - App ID: " + FirebaseApp.getInstance().getOptions().getApplicationId());
            Log.d(TAG, "Firebase Options - API Key: " + FirebaseApp.getInstance().getOptions().getApiKey());
        } catch (Exception e) {
            Log.e(TAG, "Failed to initialize Firebase", e);
        }
    }
}