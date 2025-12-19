package com.example.makeoverbox;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class TimeSlotsAdapter extends RecyclerView.Adapter<TimeSlotsAdapter.ViewHolder> {

    private Context context;
    private String[] timeSlots;
    private int selectedPosition = -1;

    public TimeSlotsAdapter(Context context, String[] timeSlots) {
        this.context = context;
        this.timeSlots = timeSlots;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_time_slot, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String timeSlot = timeSlots[position];
        holder.timeSlotText.setText(timeSlot);
        
        // Highlight selected item
        if (selectedPosition == position) {
            holder.timeSlotText.setBackgroundResource(R.drawable.bg_time_slot_selected);
            holder.timeSlotText.setTextColor(context.getResources().getColor(android.R.color.white));
        } else {
            holder.timeSlotText.setBackgroundResource(R.drawable.bg_time_slot_normal);
            holder.timeSlotText.setTextColor(context.getResources().getColor(R.color.black));
        }
        
        // Set click listener
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Update selected position
                selectedPosition = position;
                notifyDataSetChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        return timeSlots.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView timeSlotText;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            timeSlotText = itemView.findViewById(R.id.timeSlotText);
        }
    }
}