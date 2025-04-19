package com.example.travelapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.adapters.DestinationAdapter;
import com.example.travelapp.adapters.RecommendedAdapter;
import com.example.travelapp.models.Destination;
import com.example.travelapp.models.RecommendedTrip;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView rvPopularDestinations;
    private RecyclerView rvRecommended;
    private TextView tvUserName;
    private CardView cardSearch;
    private BottomNavigationView bottomNavigation;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home_redesign, container, false);
        
        // Initialiser les vues
        rvPopularDestinations = view.findViewById(R.id.rvPopularDestinations);
        rvRecommended = view.findViewById(R.id.rvRecommended);
        tvUserName = view.findViewById(R.id.tvUserName);
        cardSearch = view.findViewById(R.id.cardSearch);
        bottomNavigation = view.findViewById(R.id.bottomNavigation);
        
        // Configurer le nom d'utilisateur
        tvUserName.setText("Oussama"); // À remplacer par le nom réel de l'utilisateur
        
        // Configurer les destinations populaires
        setupPopularDestinations();
        
        // Configurer les voyages recommandés
        setupRecommendedTrips();
        
        // Configurer les événements de clic
        setupClickListeners();
        
        return view;
    }
    
    private void setupPopularDestinations() {
        List<Destination> destinations = new ArrayList<>();
        
        // Ajouter des destinations d'exemple
        destinations.add(new Destination(
                "paris_id",
                "Paris", 
                "France", 
                4.5f, 
                "La ville de l'amour avec la Tour Eiffel et de nombreux musées.", 
                R.drawable.paris));
        
        destinations.add(new Destination(
                "rome_id",
                "Rome", 
                "Italie", 
                4.7f, 
                "La ville éternelle avec le Colisée et le Vatican.", 
                R.drawable.rome));
        
        destinations.add(new Destination(
                "barcelona_id",
                "Barcelone", 
                "Espagne", 
                4.6f, 
                "Célèbre pour son architecture unique et ses plages.", 
                R.drawable.barcelona));
        
        // Temporairement commenté car la ressource london.xml est manquante
        // destinations.add(new Destination(
        //         "london_id",
        //         "Londres", 
        //         "Royaume-Uni", 
        //         4.4f, 
        //         "Une métropole dynamique avec de nombreux sites historiques.", 
        //         R.drawable.london));
        
        // Configurer l'adaptateur et le RecyclerView
        DestinationAdapter adapter = new DestinationAdapter(getContext(), destinations);
        rvPopularDestinations.setAdapter(adapter);
        rvPopularDestinations.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
    }
    
    private void setupRecommendedTrips() {
        List<RecommendedTrip> trips = new ArrayList<>();
        
        // Ajouter des voyages recommandés d'exemple
        trips.add(new RecommendedTrip(
                "Bali, Indonésie",
                "7 jours",
                4.8f,
                120,
                1299,
                R.drawable.bali));
        
        // Temporairement commenté car la ressource santorini.xml est manquante
        // trips.add(new RecommendedTrip(
        //         "Santorini, Grèce",
        //         "5 jours",
        //         4.9f,
        //         85,
        //         1499,
        //         R.drawable.santorini));
        
        trips.add(new RecommendedTrip(
                "Tokyo, Japon",
                "10 jours",
                4.7f,
                150,
                1899,
                R.drawable.tokyo));
        
        // Configurer l'adaptateur et le RecyclerView
        RecommendedAdapter adapter = new RecommendedAdapter(getContext(), trips);
        rvRecommended.setAdapter(adapter);
        rvRecommended.setLayoutManager(new LinearLayoutManager(getContext()));
    }
    
    private void setupClickListeners() {
        // Configurer le clic sur la barre de recherche
        cardSearch.setOnClickListener(v -> {
            // TODO: Implémenter la recherche
        });
        
        // Configurer la navigation du bas
        bottomNavigation.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            
            if (itemId == R.id.navigation_home) {
                // Déjà sur l'écran d'accueil
                return true;
            } else if (itemId == R.id.navigation_explore) {
                // TODO: Naviguer vers l'écran d'exploration
                return true;
            } else if (itemId == R.id.navigation_bookings) {
                // TODO: Naviguer vers l'écran des réservations
                return true;
            } else if (itemId == R.id.navigation_profile) {
                // TODO: Naviguer vers l'écran de profil
                return true;
            }
            
            return false;
        });
    }
}
