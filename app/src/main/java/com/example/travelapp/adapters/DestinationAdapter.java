package com.example.travelapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.R;
import com.example.travelapp.models.Destination;

import java.util.List;

public class DestinationAdapter extends RecyclerView.Adapter<DestinationAdapter.DestinationViewHolder> {

    private Context context;
    private List<Destination> destinationList;
    private OnDestinationClickListener listener;

    // Interface pour gérer les clics
    public interface OnDestinationClickListener {
        void onDestinationClick(Destination destination, int position);
        void onFavoriteClick(Destination destination, int position);
    }

    // Constructeur
    public DestinationAdapter(Context context, List<Destination> destinationList) {
        this.context = context;
        this.destinationList = destinationList;
    }

    // Setter pour le listener
    public void setOnDestinationClickListener(OnDestinationClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public DestinationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_destination, parent, false);
        return new DestinationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DestinationViewHolder holder, int position) {
        Destination destination = destinationList.get(position);
        
        // Définir les données dans les vues
        holder.tvName.setText(destination.getName());
        holder.tvCountry.setText(destination.getCountry());
        holder.tvDescription.setText(destination.getDescription());
        holder.ratingBar.setRating(destination.getRating());
        holder.ivDestinationImage.setImageResource(destination.getImageResource());
        
        // Définir l'état du favori
        if (destination.isFavorite()) {
            holder.ivFavorite.setImageResource(R.drawable.ic_favorite);
        } else {
            holder.ivFavorite.setImageResource(R.drawable.ic_favorite_border);
        }
        
        // Configurer les écouteurs de clics
        holder.cardDestination.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDestinationClick(destination, holder.getAdapterPosition());
            }
        });
        
        holder.ivFavorite.setOnClickListener(v -> {
            // Inverser l'état du favori
            destination.setFavorite(!destination.isFavorite());
            
            // Mettre à jour l'icône
            if (destination.isFavorite()) {
                holder.ivFavorite.setImageResource(R.drawable.ic_favorite);
            } else {
                holder.ivFavorite.setImageResource(R.drawable.ic_favorite_border);
            }
            
            // Notifier le listener
            if (listener != null) {
                listener.onFavoriteClick(destination, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return destinationList.size();
    }

    // ViewHolder pour les éléments de destination
    public static class DestinationViewHolder extends RecyclerView.ViewHolder {
        CardView cardDestination;
        ImageView ivDestinationImage, ivFavorite;
        TextView tvName, tvCountry, tvDescription;
        RatingBar ratingBar;

        public DestinationViewHolder(@NonNull View itemView) {
            super(itemView);
            cardDestination = itemView.findViewById(R.id.cardDestination);
            ivDestinationImage = itemView.findViewById(R.id.ivDestinationImage);
            ivFavorite = itemView.findViewById(R.id.ivFavorite);
            tvName = itemView.findViewById(R.id.tvName);
            tvCountry = itemView.findViewById(R.id.tvCountry);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            ratingBar = itemView.findViewById(R.id.ratingBar);
        }
    }
}
