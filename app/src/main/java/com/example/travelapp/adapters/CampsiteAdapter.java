package com.example.travelapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.R;
import com.example.travelapp.models.Campsite;

import java.util.List;

public class CampsiteAdapter extends RecyclerView.Adapter<CampsiteAdapter.CampsiteViewHolder> {

    private Context context;
    private List<Campsite> campsiteList;

    public CampsiteAdapter(Context context, List<Campsite> campsiteList) {
        this.context = context;
        this.campsiteList = campsiteList;
    }

    @NonNull
    @Override
    public CampsiteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_campsite, parent, false);
        return new CampsiteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CampsiteViewHolder holder, int position) {
        Campsite campsite = campsiteList.get(position);
        
        holder.tvCampsiteName.setText(campsite.getName());
        holder.tvLocation.setText(campsite.getLocation());
        holder.tvRating.setText(String.valueOf(campsite.getRating()));
        holder.tvPrice.setText("À partir de " + campsite.getPricePerNight() + "€/nuit");
        
        // For now, we're using a placeholder image
        // In a real app, you would use a library like Glide or Picasso to load images
        holder.ivCampsite.setImageResource(R.drawable.placeholder_campsite);
        
        holder.btnReserve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, "Réservation pour " + campsite.getName(), Toast.LENGTH_SHORT).show();
                // In a real app, you would navigate to a booking screen
            }
        });
    }

    @Override
    public int getItemCount() {
        return campsiteList.size();
    }

    public static class CampsiteViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCampsite;
        TextView tvCampsiteName, tvLocation, tvRating, tvPrice;
        Button btnReserve;

        public CampsiteViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCampsite = itemView.findViewById(R.id.ivCampsite);
            tvCampsiteName = itemView.findViewById(R.id.tvCampsiteName);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnReserve = itemView.findViewById(R.id.btnReserve);
        }
    }
}
