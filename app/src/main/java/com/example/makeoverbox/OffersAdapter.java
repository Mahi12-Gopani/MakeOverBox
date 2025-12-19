package com.example.makeoverbox;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class OffersAdapter extends RecyclerView.Adapter<OffersAdapter.ViewHolder> {

    private Context context;
    private Offer[] offers;

    public OffersAdapter(Context context, Offer[] offers) {
        this.context = context;
        this.offers = offers;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_offer, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Offer offer = offers[position];
        holder.offerCode.setText(offer.getCode());
        holder.offerTitle.setText(offer.getTitle());
        holder.offerDescription.setText(offer.getDescription());
        holder.offerValidity.setText(offer.getValidity());
    }

    @Override
    public int getItemCount() {
        return offers.length;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView offerCode, offerTitle, offerDescription, offerValidity;
        Button applyButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            offerCode = itemView.findViewById(R.id.offerCode);
            offerTitle = itemView.findViewById(R.id.offerTitle);
            offerDescription = itemView.findViewById(R.id.offerDescription);
            offerValidity = itemView.findViewById(R.id.offerValidity);
            applyButton = itemView.findViewById(R.id.applyButton);
        }
    }
}