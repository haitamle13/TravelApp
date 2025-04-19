package com.example.travelapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.R;
import com.example.travelapp.models.Trip;

import java.util.List;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripViewHolder> {

    private Context context;
    private List<Trip> tripList;
    private OnTripClickListener listener;

    // Interface pour gérer les clics
    public interface OnTripClickListener {
        void onTripClick(Trip trip, int position);
        void onFavoriteClick(Trip trip, int position);
    }

    // Constructeur
    public TripAdapter(Context context, List<Trip> tripList) {
        this.context = context;
        this.tripList = tripList;
    }

    // Setter pour le listener
    public void setOnTripClickListener(OnTripClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_trip, parent, false);
        return new TripViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        Trip trip = tripList.get(position);
        
        // Définir les données dans les vues
        holder.tvDestination.setText(trip.getDestination());
        holder.tvCountry.setText(trip.getCountry());
        holder.tvDates.setText(trip.getDates());
        holder.ivTripImage.setImageResource(trip.getImageResource());
        
        // Définir l'état du favori
        if (trip.isFavorite()) {
            holder.ivFavorite.setImageResource(R.drawable.ic_favorite);
        } else {
            holder.ivFavorite.setImageResource(R.drawable.ic_favorite_border);
        }
        
        // Configurer les écouteurs de clics
        holder.cardTrip.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTripClick(trip, holder.getAdapterPosition());
            }
        });
        
        holder.ivFavorite.setOnClickListener(v -> {
            // Inverser l'état du favori
            trip.setFavorite(!trip.isFavorite());
            
            // Mettre à jour l'icône
            if (trip.isFavorite()) {
                holder.ivFavorite.setImageResource(R.drawable.ic_favorite);
            } else {
                holder.ivFavorite.setImageResource(R.drawable.ic_favorite_border);
            }
            
            // Notifier le listener
            if (listener != null) {
                listener.onFavoriteClick(trip, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return tripList.size();
    }

    // ViewHolder pour les éléments de voyage
    public static class TripViewHolder extends RecyclerView.ViewHolder {
        CardView cardTrip;
        ImageView ivTripImage, ivFavorite;
        TextView tvDestination, tvCountry, tvDates;

        public TripViewHolder(@NonNull View itemView) {
            super(itemView);
            cardTrip = itemView.findViewById(R.id.cardTrip);
            ivTripImage = itemView.findViewById(R.id.ivTripImage);
            ivFavorite = itemView.findViewById(R.id.ivFavorite);
            tvDestination = itemView.findViewById(R.id.tvDestination);
            tvCountry = itemView.findViewById(R.id.tvCountry);
            tvDates = itemView.findViewById(R.id.tvDates);
        }
    }
}
