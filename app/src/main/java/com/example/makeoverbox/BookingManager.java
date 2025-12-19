package com.example.makeoverbox;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class BookingManager {
    private static BookingManager instance;
    private List<Booking> bookings;
    private static final String PREFS_NAME = "BookingPrefs";
    private static final String BOOKINGS_KEY = "bookings";
    private SharedPreferences sharedPreferences;
    private Gson gson;

    private BookingManager() {
        bookings = new ArrayList<>();
        gson = new Gson();
    }

    public void initialize(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        loadBookings();
    }

    public static synchronized BookingManager getInstance() {
        if (instance == null) {
            instance = new BookingManager();
        }
        return instance;
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        saveBookings();
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
        saveBookings();
    }

    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings); // Return a copy to prevent external modification
    }

    public List<Booking> getUpcomingBookings() {
        List<Booking> upcomingBookings = new ArrayList<>();
        for (Booking booking : bookings) {
            if ("Upcoming".equalsIgnoreCase(booking.getStatus())) {
                upcomingBookings.add(booking);
            }
        }
        return upcomingBookings;
    }

    public List<Booking> getCompletedBookings() {
        List<Booking> completedBookings = new ArrayList<>();
        for (Booking booking : bookings) {
            if ("Completed".equalsIgnoreCase(booking.getStatus())) {
                completedBookings.add(booking);
            }
        }
        return completedBookings;
    }

    public List<Booking> getCancelledBookings() {
        List<Booking> cancelledBookings = new ArrayList<>();
        for (Booking booking : bookings) {
            if ("Cancelled".equalsIgnoreCase(booking.getStatus())) {
                cancelledBookings.add(booking);
            }
        }
        return cancelledBookings;
    }

    public int getBookingCount() {
        return bookings.size();
    }
    
    public void updateBookingStatus(Booking booking, String newStatus) {
        booking.setStatus(newStatus);
        saveBookings();
    }
    
    public void cancelBooking(Booking booking) {
        updateBookingStatus(booking, "Cancelled");
    }
    
    public void moveToUpcoming(Booking booking) {
        updateBookingStatus(booking, "Upcoming");
    }
    
    public void completeBooking(Booking booking) {
        updateBookingStatus(booking, "Completed");
    }
    
    

    private void saveBookings() {
        if (sharedPreferences != null) {
            String json = gson.toJson(bookings);
            sharedPreferences.edit().putString(BOOKINGS_KEY, json).apply();
        }
    }

    private void loadBookings() {
        if (sharedPreferences != null) {
            String json = sharedPreferences.getString(BOOKINGS_KEY, null);
            if (json != null) {
                Type type = new TypeToken<List<Booking>>(){}.getType();
                List<Booking> savedBookings = gson.fromJson(json, type);
                if (savedBookings != null) {
                    bookings.clear();
                    bookings.addAll(savedBookings);
                }
            }
        }
    }

    public void clearBookingsOnLogout() {
        bookings.clear();
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove(BOOKINGS_KEY).apply();
        }
    }
}