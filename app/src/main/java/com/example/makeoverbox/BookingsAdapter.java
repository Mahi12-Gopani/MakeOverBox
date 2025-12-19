package com.example.makeoverbox;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.makeoverbox.BookingManager;

public class BookingsAdapter extends RecyclerView.Adapter<BookingsAdapter.ViewHolder> {

    private Context context;
    private Booking[] bookings;

    public BookingsAdapter(Context context, Booking[] bookings) {
        this.context = context;
        this.bookings = bookings;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Booking booking = bookings[position];
        holder.serviceName.setText(booking.getServiceName());
        holder.parlourName.setText(booking.getParlourName());
        holder.dateTime.setText(booking.getDateTime());
        holder.bookingId.setText(booking.getBookingId());
        holder.price.setText(booking.getPrice());
        if (holder.userName != null) {
            holder.userName.setText("Booked by: " + booking.getUserName());
        }
        
        // Set status color based on booking status
        if (holder.status != null) {
            holder.status.setText(booking.getStatus());
            if ("Completed".equals(booking.getStatus())) {
                holder.status.setTextColor(context.getResources().getColor(android.R.color.holo_green_dark));
            } else if ("Cancelled".equals(booking.getStatus())) {
                holder.status.setTextColor(context.getResources().getColor(android.R.color.holo_red_dark));
            } else {
                holder.status.setTextColor(context.getResources().getColor(android.R.color.holo_blue_dark));
            }
        }
        
        // Make the item clickable
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle item click - could show booking details
                // For now, we'll just show a toast with booking info
                // In a real app, you might navigate to a booking detail screen
            }
        });
        
        // Show action buttons based on booking status
        if (holder.actionButtonsLayout != null) {
            holder.actionButtonsLayout.setVisibility(View.VISIBLE);
            
            if ("Upcoming".equals(booking.getStatus())) {
                // For upcoming bookings, show cancel button
                holder.cancelButton.setText("Cancel");
                holder.cancelButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        // Cancel the booking
                        BookingManager bookingManager = BookingManager.getInstance();
                        bookingManager.cancelBooking(booking);
                        // Notify adapter to refresh
                        notifyDataSetChanged();
                    }
                });
            } else if ("Cancelled".equals(booking.getStatus())) {
                // For cancelled bookings, show "Complete" button
                holder.cancelButton.setText("Complete");
                holder.cancelButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        // Mark booking as completed
                        BookingManager bookingManager = BookingManager.getInstance();
                        bookingManager.completeBooking(booking);
                        // Notify adapter to refresh
                        notifyDataSetChanged();
                    }
                });
            } else if ("Completed".equals(booking.getStatus())) {
                // For completed bookings, show "Delete" button
                holder.cancelButton.setText("Delete");
                holder.cancelButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        // Delete the booking permanently
                        BookingManager bookingManager = BookingManager.getInstance();
                        bookingManager.removeBooking(booking);
                        // Notify adapter to refresh
                        notifyDataSetChanged();
                    }
                });
            } else {
                // Hide action buttons for unknown status
                holder.actionButtonsLayout.setVisibility(View.GONE);
            }
        }
    }

    @Override
    public int getItemCount() {
        return bookings.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView serviceName, parlourName, dateTime, bookingId, price, status, userName;
        LinearLayout actionButtonsLayout;
        Button cancelButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            serviceName = itemView.findViewById(R.id.serviceName);
            parlourName = itemView.findViewById(R.id.parlourName);
            dateTime = itemView.findViewById(R.id.dateTime);
            bookingId = itemView.findViewById(R.id.bookingId);
            price = itemView.findViewById(R.id.price);
            status = itemView.findViewById(R.id.status);
            userName = itemView.findViewById(R.id.userName);
            actionButtonsLayout = itemView.findViewById(R.id.actionButtonsLayout);
            cancelButton = itemView.findViewById(R.id.cancelButton);
        }
    }
}