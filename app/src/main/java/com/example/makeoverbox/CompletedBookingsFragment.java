package com.example.makeoverbox;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.makeoverbox.BookingManager;

public class CompletedBookingsFragment extends Fragment {

    private RecyclerView completedBookingsRecyclerView;
    private BookingsAdapter bookingsAdapter;

    public CompletedBookingsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_completed_bookings, container, false);

        // Initialize views
        completedBookingsRecyclerView = view.findViewById(R.id.completedBookingsRecyclerView);

        // Setup RecyclerView
        setupRecyclerView();

        return view;
    }

    private void setupRecyclerView() {
        if (completedBookingsRecyclerView != null && getContext() != null) {
            completedBookingsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            bookingsAdapter = new BookingsAdapter(getContext(), getCompletedBookingsData());
            completedBookingsRecyclerView.setAdapter(bookingsAdapter);
        }
    }

    // Get completed bookings from BookingManager
    private Booking[] getCompletedBookingsData() {
        BookingManager bookingManager = BookingManager.getInstance();
        if (getContext() != null) {
            bookingManager.initialize(getContext());
        }
        return bookingManager.getCompletedBookings().toArray(new Booking[0]);
    }
}