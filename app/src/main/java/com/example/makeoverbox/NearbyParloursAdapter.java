package com.example.makeoverbox;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class NearbyParloursAdapter extends RecyclerView.Adapter<NearbyParloursAdapter.ViewHolder> {

    private Context context;
    private NearbyParlour[] nearbyParlours;

    public NearbyParloursAdapter(Context context, NearbyParlour[] nearbyParlours) {
        this.context = context;
        this.nearbyParlours = nearbyParlours;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_nearby_parlour, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NearbyParlour nearbyParlour = nearbyParlours[position];
        holder.parlourName.setText(nearbyParlour.getName());
        holder.parlourRating.setText(nearbyParlour.getRating());
        holder.parlourDistance.setText(nearbyParlour.getDistance());
        holder.parlourImage.setImageResource(nearbyParlour.getImageResource());
        
        // Set click listener for the entire item
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to a parlour detail activity (not implemented yet)
                // For now, we'll just show a toast
                Toast.makeText(context, "Opening details for " + nearbyParlour.getName(), Toast.LENGTH_SHORT).show();
            }
        });
        
        // Set click listener for favorite button
        holder.favoriteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Toggle favorite state
                // In a real app, you would save this to a database or shared preferences
                Toast.makeText(context, "Added to favorites: " + nearbyParlour.getName(), Toast.LENGTH_SHORT).show();
                // Change the icon to indicate it's favorited
                holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_on);
            }
        });
    }

    @Override
    public int getItemCount() {
        return nearbyParlours.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView parlourImage;
        TextView parlourName, parlourRating, parlourDistance;
        ImageButton favoriteButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            parlourImage = itemView.findViewById(R.id.parlourImage);
            parlourName = itemView.findViewById(R.id.parlourName);
            parlourRating = itemView.findViewById(R.id.parlourRating);
            parlourDistance = itemView.findViewById(R.id.parlourDistance);
            favoriteButton = itemView.findViewById(R.id.favoriteButton);
        }
    }
}