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
import com.example.travelapp.models.Recommendation;

import java.util.List;

public class RecommendationAdapter extends RecyclerView.Adapter<RecommendationAdapter.RecommendationViewHolder> {

    private Context context;
    private List<Recommendation> recommendationList;
    private OnRecommendationClickListener listener;

    // Interface pour gérer les clics
    public interface OnRecommendationClickListener {
        void onRecommendationClick(Recommendation recommendation, int position);
        void onFavoriteClick(Recommendation recommendation, int position);
    }

    // Constructeur
    public RecommendationAdapter(Context context, List<Recommendation> recommendationList) {
        this.context = context;
        this.recommendationList = recommendationList;
    }

    // Setter pour le listener
    public void setOnRecommendationClickListener(OnRecommendationClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public RecommendationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_recommendation, parent, false);
        return new RecommendationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecommendationViewHolder holder, int position) {
        Recommendation recommendation = recommendationList.get(position);
        
        // Définir les données dans les vues
        holder.tvName.setText(recommendation.getName());
        holder.tvLocation.setText(recommendation.getLocation());
        holder.tvCategory.setText(recommendation.getCategory());
        holder.tvDescription.setText(recommendation.getDescription());
        holder.ratingBar.setRating(recommendation.getRating());
        holder.ivImage.setImageResource(recommendation.getImageResource());
        
        // Définir l'état du favori
        if (recommendation.isFavorite()) {
            holder.ivFavorite.setImageResource(R.drawable.ic_favorite);
        } else {
            holder.ivFavorite.setImageResource(R.drawable.ic_favorite_border);
        }
        
        // Configurer les écouteurs de clics
        holder.cardRecommendation.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRecommendationClick(recommendation, holder.getAdapterPosition());
            }
        });
        
        holder.ivFavorite.setOnClickListener(v -> {
            // Inverser l'état du favori
            recommendation.setFavorite(!recommendation.isFavorite());
            
            // Mettre à jour l'icône
            if (recommendation.isFavorite()) {
                holder.ivFavorite.setImageResource(R.drawable.ic_favorite);
            } else {
                holder.ivFavorite.setImageResource(R.drawable.ic_favorite_border);
            }
            
            // Notifier le listener
            if (listener != null) {
                listener.onFavoriteClick(recommendation, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return recommendationList.size();
    }

    // ViewHolder pour les éléments de recommandation
    public static class RecommendationViewHolder extends RecyclerView.ViewHolder {
        CardView cardRecommendation;
        ImageView ivImage, ivFavorite;
        TextView tvName, tvLocation, tvCategory, tvDescription;
        RatingBar ratingBar;

        public RecommendationViewHolder(@NonNull View itemView) {
            super(itemView);
            cardRecommendation = itemView.findViewById(R.id.cardRecommendation);
            ivImage = itemView.findViewById(R.id.ivRecommendationImage);
            ivFavorite = itemView.findViewById(R.id.ivFavorite);
            tvName = itemView.findViewById(R.id.tvName);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            ratingBar = itemView.findViewById(R.id.ratingBar);
        }
    }
}
