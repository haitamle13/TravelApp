package com.example.travelapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.R;
import com.example.travelapp.models.RecommendedTrip;

import java.util.List;

public class RecommendedAdapter extends RecyclerView.Adapter<RecommendedAdapter.RecommendedViewHolder> {

    private Context context;
    private List<RecommendedTrip> trips;

    public RecommendedAdapter(Context context, List<RecommendedTrip> trips) {
        this.context = context;
        this.trips = trips;
    }

    @NonNull
    @Override
    public RecommendedViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_recommended, parent, false);
        return new RecommendedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecommendedViewHolder holder, int position) {
        RecommendedTrip trip = trips.get(position);
        
        holder.tvRecommendedName.setText(trip.getName());
        holder.tvRecommendedDuration.setText(trip.getDuration());
        holder.rbRecommended.setRating(trip.getRating());
        holder.tvRecommendedRating.setText(String.format("%.1f (%d)", trip.getRating(), trip.getReviewCount()));
        holder.tvRecommendedPrice.setText(String.format("%d €", trip.getPrice()));
        holder.ivRecommendedImage.setImageResource(trip.getImageResId());
    }

    @Override
    public int getItemCount() {
        return trips.size();
    }

    public static class RecommendedViewHolder extends RecyclerView.ViewHolder {
        ImageView ivRecommendedImage;
        TextView tvRecommendedName;
        TextView tvRecommendedDuration;
        RatingBar rbRecommended;
        TextView tvRecommendedRating;
        TextView tvRecommendedPrice;
        TextView tvPerPerson;

        public RecommendedViewHolder(@NonNull View itemView) {
            super(itemView);
            ivRecommendedImage = itemView.findViewById(R.id.ivRecommendedImage);
            tvRecommendedName = itemView.findViewById(R.id.tvRecommendedName);
            tvRecommendedDuration = itemView.findViewById(R.id.tvRecommendedDuration);
            rbRecommended = itemView.findViewById(R.id.rbRecommended);
            tvRecommendedRating = itemView.findViewById(R.id.tvRecommendedRating);
            tvRecommendedPrice = itemView.findViewById(R.id.tvRecommendedPrice);
            tvPerPerson = itemView.findViewById(R.id.tvPerPerson);
        }
    }
}
