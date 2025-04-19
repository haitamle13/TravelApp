package com.example.travelapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.R;

import java.util.List;

public class ChatSuggestionAdapter extends RecyclerView.Adapter<ChatSuggestionAdapter.SuggestionViewHolder> {

    private Context context;
    private List<String> suggestionList;
    private OnSuggestionClickListener listener;

    // Interface pour gérer les clics
    public interface OnSuggestionClickListener {
        void onSuggestionClick(String suggestion, int position);
    }

    // Constructeur
    public ChatSuggestionAdapter(Context context, List<String> suggestionList) {
        this.context = context;
        this.suggestionList = suggestionList;
    }

    // Setter pour le listener
    public void setOnSuggestionClickListener(OnSuggestionClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public SuggestionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_chatbot_suggestion, parent, false);
        return new SuggestionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SuggestionViewHolder holder, int position) {
        String suggestion = suggestionList.get(position);
        
        // Définir le texte de la suggestion
        holder.tvSuggestion.setText(suggestion);
        
        // Configurer l'écouteur de clic
        holder.tvSuggestion.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSuggestionClick(suggestion, holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return suggestionList.size();
    }

    // ViewHolder pour les suggestions
    public static class SuggestionViewHolder extends RecyclerView.ViewHolder {
        TextView tvSuggestion;

        public SuggestionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSuggestion = itemView.findViewById(R.id.tvSuggestion);
        }
    }
}
