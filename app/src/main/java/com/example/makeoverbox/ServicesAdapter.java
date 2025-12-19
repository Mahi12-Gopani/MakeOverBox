package com.example.makeoverbox;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.makeoverbox.CartManager;
import com.example.makeoverbox.FavoriteManager;

public class ServicesAdapter extends RecyclerView.Adapter<ServicesAdapter.ViewHolder> {

    private Context context;
    private Service[] services;

    public ServicesAdapter(Context context, Service[] services) {
        this.context = context;
        this.services = services;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_service, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Service service = services[position];
        holder.serviceName.setText(service.getName());
        holder.servicePrice.setText(service.getPrice());
        holder.serviceDuration.setText(service.getDuration());
        holder.serviceImage.setImageResource(service.getImageResource());
        
        // Set click listener for book now button
        holder.bookNowButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to ServiceDetailActivity with service details
                Intent intent = new Intent(context, ServiceDetailActivity.class);
                intent.putExtra("service_name", service.getName());
                intent.putExtra("service_price", service.getPrice());
                intent.putExtra("service_duration", service.getDuration());
                context.startActivity(intent);
            }
        });
        
        // Set initial favorite state
        FavoriteManager favoriteManager = FavoriteManager.getInstance();
        favoriteManager.initialize(context);
        if (favoriteManager.isFavorite(service.getName(), "Parlour")) {
            holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_on);
        } else {
            holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_off);
        }
        
        // Set click listener for favorite button
        holder.favoriteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FavoriteManager favoriteManager = FavoriteManager.getInstance();
                favoriteManager.initialize(context);
                if (favoriteManager.isFavorite(service.getName(), "Parlour")) {
                    // Already favorited, remove from favorites
                    Favorite favoriteToRemove = null;
                    for (Favorite fav : favoriteManager.getFavorites()) {
                        if (fav.getServiceName().equals(service.getName()) && fav.getParlourName().equals("Parlour")) {
                            favoriteToRemove = fav;
                            break;
                        }
                    }
                    if (favoriteToRemove != null) {
                        favoriteManager.removeFavorite(favoriteToRemove);
                        holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_off);
                        Toast.makeText(context, "Removed from favorites: " + service.getName(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    // Not favorited, add to favorites
                    Favorite favorite = new Favorite(
                        service.getName(),
                        "Parlour",
                        service.getPrice(),
                        service.getImageResource()
                    );
                    favoriteManager.addFavorite(favorite);
                    holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_on);
                    Toast.makeText(context, "Added to favorites: " + service.getName(), Toast.LENGTH_SHORT).show();
                }
            }
        });
        
        
        
        // Set click listener for the entire item
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to ServiceDetailActivity with service details
                Intent intent = new Intent(context, ServiceDetailActivity.class);
                intent.putExtra("service_name", service.getName());
                intent.putExtra("service_price", service.getPrice());
                intent.putExtra("service_duration", service.getDuration());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return services.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView serviceImage;
        TextView serviceName, servicePrice, serviceDuration;
        Button bookNowButton;
        ImageButton favoriteButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            serviceImage = itemView.findViewById(R.id.serviceImage);
            serviceName = itemView.findViewById(R.id.serviceName);
            servicePrice = itemView.findViewById(R.id.servicePrice);
            serviceDuration = itemView.findViewById(R.id.serviceDuration);
            bookNowButton = itemView.findViewById(R.id.bookNowButton);
            favoriteButton = itemView.findViewById(R.id.favoriteButton);
        }
    }
}