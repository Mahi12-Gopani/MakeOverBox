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

public class BookAgainAdapter extends RecyclerView.Adapter<BookAgainAdapter.ViewHolder> {

    private Context context;
    private BookAgainItem[] bookAgainItems;

    public BookAgainAdapter(Context context, BookAgainItem[] bookAgainItems) {
        this.context = context;
        this.bookAgainItems = bookAgainItems;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_book_again, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BookAgainItem bookAgainItem = bookAgainItems[position];
        holder.serviceName.setText(bookAgainItem.getServiceName());
        holder.servicePrice.setText(bookAgainItem.getPrice());
        holder.serviceImage.setImageResource(bookAgainItem.getImageResource());
        
        // Set click listener for the entire item
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to ServiceDetailActivity with service details
                Intent intent = new Intent(context, ServiceDetailActivity.class);
                intent.putExtra("service_name", bookAgainItem.getServiceName());
                intent.putExtra("service_price", bookAgainItem.getPrice());
                // We don't have duration info, so we'll pass a default value
                intent.putExtra("service_duration", "30 min");
                context.startActivity(intent);
            }
        });
        
        // Set click listener for favorite button
        holder.favoriteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Toggle favorite state
                // In a real app, you would save this to a database or shared preferences
                Toast.makeText(context, "Added to favorites: " + bookAgainItem.getServiceName(), Toast.LENGTH_SHORT).show();
                // Change the icon to indicate it's favorited
                holder.favoriteButton.setImageResource(android.R.drawable.btn_star_big_on);
            }
        });
    }

    @Override
    public int getItemCount() {
        return bookAgainItems.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView serviceImage;
        TextView serviceName, servicePrice;
        ImageButton favoriteButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            serviceImage = itemView.findViewById(R.id.serviceImage);
            serviceName = itemView.findViewById(R.id.serviceName);
            servicePrice = itemView.findViewById(R.id.servicePrice);
            favoriteButton = itemView.findViewById(R.id.favoriteButton);
        }
    }
}