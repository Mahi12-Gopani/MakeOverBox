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

public class QuickServicesAdapter extends RecyclerView.Adapter<QuickServicesAdapter.ViewHolder> {

    private Context context;
    private QuickService[] quickServices;

    public QuickServicesAdapter(Context context, QuickService[] quickServices) {
        this.context = context;
        this.quickServices = quickServices;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_quick_service, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        QuickService quickService = quickServices[position];
        holder.serviceName.setText(quickService.getName());
        holder.serviceImage.setImageResource(quickService.getImageResource());
        
        // Set click listener for the entire item
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to CategoriesActivity to show services in this category
                Intent intent = new Intent(context, CategoriesActivity.class);
                intent.putExtra("category_name", quickService.getName());
                context.startActivity(intent);
            }
        });
        
        // Set click listener for favorite button
        holder.favoriteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Toggle favorite state
                // In a real app, you would save this to a database or shared preferences
                Toast.makeText(context, "Added to favorites: " + quickService.getName(), Toast.LENGTH_SHORT).show();
                // Change the icon to indicate it's favorited
                holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_on);
            }
        });
    }

    @Override
    public int getItemCount() {
        return quickServices.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView serviceImage;
        TextView serviceName;
        ImageButton favoriteButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            serviceImage = itemView.findViewById(R.id.serviceImage);
            serviceName = itemView.findViewById(R.id.serviceName);
            favoriteButton = itemView.findViewById(R.id.favoriteButton);
        }
    }
}