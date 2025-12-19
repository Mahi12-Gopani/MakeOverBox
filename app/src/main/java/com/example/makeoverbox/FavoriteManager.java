package com.example.makeoverbox;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FavoriteManager {
    private static FavoriteManager instance;
    private List<Favorite> favorites;
    private static final String PREFS_NAME = "FavoritePrefs";
    private static final String FAVORITES_KEY = "favorites";
    private SharedPreferences sharedPreferences;
    private Gson gson;

    private FavoriteManager() {
        favorites = new ArrayList<>();
        gson = new Gson();
    }

    public void initialize(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        loadFavorites();
    }

    public static synchronized FavoriteManager getInstance() {
        if (instance == null) {
            instance = new FavoriteManager();
        }
        return instance;
    }

    public void addFavorite(Favorite favorite) {
        // Check if favorite already exists
        for (Favorite fav : favorites) {
            if (fav.getServiceName().equals(favorite.getServiceName()) && 
                fav.getParlourName().equals(favorite.getParlourName())) {
                // Favorite already exists, don't add duplicate
                return;
            }
        }
        favorites.add(favorite);
        saveFavorites();
    }

    public void removeFavorite(Favorite favorite) {
        favorites.remove(favorite);
        saveFavorites();
    }

    public List<Favorite> getFavorites() {
        return new ArrayList<>(favorites); // Return a copy to prevent external modification
    }

    public int getFavoriteCount() {
        return favorites.size();
    }

    public boolean isFavorite(String serviceName, String parlourName) {
        for (Favorite favorite : favorites) {
            if (favorite.getServiceName().equals(serviceName) && 
                favorite.getParlourName().equals(parlourName)) {
                return true;
            }
        }
        return false;
    }
    
    private void saveFavorites() {
        if (sharedPreferences != null) {
            String json = gson.toJson(favorites);
            sharedPreferences.edit().putString(FAVORITES_KEY, json).apply();
        }
    }

    private void loadFavorites() {
        if (sharedPreferences != null) {
            String json = sharedPreferences.getString(FAVORITES_KEY, null);
            if (json != null) {
                Type type = new TypeToken<List<Favorite>>(){}.getType();
                List<Favorite> savedFavorites = gson.fromJson(json, type);
                if (savedFavorites != null) {
                    favorites.clear();
                    favorites.addAll(savedFavorites);
                }
            }
        }
    }

    public void clearFavoritesOnLogout() {
        favorites.clear();
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove(FAVORITES_KEY).apply();
        }
    }
}