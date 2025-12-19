package com.example.makeoverbox;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.makeoverbox.FavoriteManager;

public class FavoritesAdapter extends RecyclerView.Adapter<FavoritesAdapter.ViewHolder> {

    private Context context;
    private Favorite[] favorites;

    public FavoritesAdapter(Context context, Favorite[] favorites) {
        this.context = context;
        this.favorites = favorites;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_favorite, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Favorite favorite = favorites[position];
        holder.serviceName.setText(favorite.getServiceName());
        holder.parlourName.setText(favorite.getParlourName());
        holder.price.setText(favorite.getPrice());
        holder.serviceImage.setImageResource(favorite.getImageResource());
        
        // Set click listener for remove favorite button
        holder.removeFavoriteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Remove from FavoriteManager
                FavoriteManager favoriteManager = FavoriteManager.getInstance();
                favoriteManager.initialize(context);
                favoriteManager.removeFavorite(favorite);
                Toast.makeText(context, "Removed from favorites: " + favorite.getServiceName(), Toast.LENGTH_SHORT).show();
                // Refresh the list
                notifyDataSetChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        return favorites.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView serviceImage;
        TextView serviceName, parlourName, price;
        ImageButton removeFavoriteButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            serviceImage = itemView.findViewById(R.id.serviceImage);
            serviceName = itemView.findViewById(R.id.serviceName);
            parlourName = itemView.findViewById(R.id.parlourName);
            price = itemView.findViewById(R.id.price);
            removeFavoriteButton = itemView.findViewById(R.id.removeFavoriteButton);
        }
    }
}