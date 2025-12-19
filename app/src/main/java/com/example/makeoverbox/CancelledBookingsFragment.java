package com.example.makeoverbox;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.makeoverbox.BookingManager;

public class CancelledBookingsFragment extends Fragment {

    private RecyclerView cancelledBookingsRecyclerView;
    private BookingsAdapter bookingsAdapter;

    public CancelledBookingsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_cancelled_bookings, container, false);

        // Initialize views
        cancelledBookingsRecyclerView = view.findViewById(R.id.cancelledBookingsRecyclerView);

        // Setup RecyclerView
        setupRecyclerView();

        return view;
    }

    private void setupRecyclerView() {
        if (cancelledBookingsRecyclerView != null && getContext() != null) {
            cancelledBookingsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            bookingsAdapter = new BookingsAdapter(getContext(), getCancelledBookingsData());
            cancelledBookingsRecyclerView.setAdapter(bookingsAdapter);
        }
    }

    // Get cancelled bookings from BookingManager
    private Booking[] getCancelledBookingsData() {
        BookingManager bookingManager = BookingManager.getInstance();
        if (getContext() != null) {
            bookingManager.initialize(getContext());
        }
        return bookingManager.getCancelledBookings().toArray(new Booking[0]);
    }
}