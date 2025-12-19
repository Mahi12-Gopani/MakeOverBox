package com.example.makeoverbox;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.makeoverbox.BookingManager;

public class UpcomingBookingsFragment extends Fragment {

    private RecyclerView upcomingBookingsRecyclerView;
    private BookingsAdapter bookingsAdapter;

    public UpcomingBookingsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_upcoming_bookings, container, false);

        // Initialize views
        upcomingBookingsRecyclerView = view.findViewById(R.id.upcomingBookingsRecyclerView);

        // Setup RecyclerView
        setupRecyclerView();

        return view;
    }

    private void setupRecyclerView() {
        if (upcomingBookingsRecyclerView != null && getContext() != null) {
            upcomingBookingsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            bookingsAdapter = new BookingsAdapter(getContext(), getUpcomingBookingsData());
            upcomingBookingsRecyclerView.setAdapter(bookingsAdapter);
        }
    }

    // Get upcoming bookings from BookingManager
    private Booking[] getUpcomingBookingsData() {
        BookingManager bookingManager = BookingManager.getInstance();
        if (getContext() != null) {
            bookingManager.initialize(getContext());
        }
        return bookingManager.getUpcomingBookings().toArray(new Booking[0]);
    }
}