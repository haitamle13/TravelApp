package com.example.travelapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.R;
import com.example.travelapp.adapters.TripAdapter;
import com.example.travelapp.models.Trip;
import com.example.travelapp.services.DataService;
import com.google.android.material.chip.Chip;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class TripsFragment extends Fragment {

    private RecyclerView rvTrips;
    private TripAdapter adapter;
    private List<Trip> tripList;
    private LinearLayout llEmptyState;
    private Button btnCreateTrip;
    private FloatingActionButton fabAddTrip;
    private Chip chipAll, chipUpcoming, chipPast, chipFavorites;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private boolean isDataLoaded = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_trips, container, false);

        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Initialize views
        rvTrips = view.findViewById(R.id.rvTrips);
        llEmptyState = view.findViewById(R.id.llEmptyState);
        btnCreateTrip = view.findViewById(R.id.btnCreateTrip);
        fabAddTrip = view.findViewById(R.id.fabAddTrip);
        chipAll = view.findViewById(R.id.chipAll);
        chipUpcoming = view.findViewById(R.id.chipUpcoming);
        chipPast = view.findViewById(R.id.chipPast);
        chipFavorites = view.findViewById(R.id.chipFavorites);

        // Set up RecyclerView
        tripList = new ArrayList<>();
        adapter = new TripAdapter(requireContext(), tripList);
        rvTrips.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvTrips.setAdapter(adapter);

        // Set up click listeners for trips
        adapter.setOnTripClickListener(new TripAdapter.OnTripClickListener() {
            @Override
            public void onTripClick(Trip trip, int position) {
                // Afficher les détails du voyage
                // TODO: Implémenter la navigation vers les détails du voyage
            }

            @Override
            public void onFavoriteClick(Trip trip, int position) {
                // Gérer le clic sur le favori
                adapter.notifyItemChanged(position);
            }
        });

        // Set up click listeners
        setupClickListeners();

        // Load trips from Firestore or show sample data for offline mode
        loadTrips();

        return view;
    }

    private void setupClickListeners() {
        // Chip filters
        chipAll.setOnClickListener(v -> {
            updateChipSelection(chipAll);
            loadTrips();
        });

        chipUpcoming.setOnClickListener(v -> {
            updateChipSelection(chipUpcoming);
            filterUpcomingTrips();
        });

        chipPast.setOnClickListener(v -> {
            updateChipSelection(chipPast);
            filterPastTrips();
        });

        chipFavorites.setOnClickListener(v -> {
            updateChipSelection(chipFavorites);
            filterFavoriteTrips();
        });

        // Create trip buttons
        btnCreateTrip.setOnClickListener(v -> createNewTrip());
        fabAddTrip.setOnClickListener(v -> createNewTrip());
    }

    private void updateChipSelection(Chip selectedChip) {
        // Reset all chips
        chipAll.setChipBackgroundColorResource(R.color.lightGray);
        chipAll.setTextColor(getResources().getColor(R.color.darkGray));
        chipUpcoming.setChipBackgroundColorResource(R.color.lightGray);
        chipUpcoming.setTextColor(getResources().getColor(R.color.darkGray));
        chipPast.setChipBackgroundColorResource(R.color.lightGray);
        chipPast.setTextColor(getResources().getColor(R.color.darkGray));
        chipFavorites.setChipBackgroundColorResource(R.color.lightGray);
        chipFavorites.setTextColor(getResources().getColor(R.color.darkGray));

        // Set selected chip
        selectedChip.setChipBackgroundColorResource(R.color.colorPrimary);
        selectedChip.setTextColor(getResources().getColor(R.color.white));
    }

    private void loadTrips() {
        // Check if user is logged in
        if (mAuth.getCurrentUser() == null) {
            showEmptyState();
            return;
        }

        // Check if network is available
        if (isNetworkAvailable()) {
            // In a real app, we would load trips from Firestore
            // For now, use our DataService
            tripList.clear();
            tripList.addAll(DataService.getUserTrips(requireContext()));
            isDataLoaded = true;
            updateUI();
        } else {
            // Load offline data
            loadOfflineTrips();
        }
    }

    private void loadOfflineTrips() {
        // Load sample data for offline mode
        tripList.clear();
        tripList.addAll(DataService.getUserTrips(requireContext()));
        isDataLoaded = true;
        updateUI();
    }

    private void filterUpcomingTrips() {
        // Filtrer les voyages à venir
        tripList.clear();
        tripList.addAll(DataService.getUpcomingTrips(requireContext()));
        adapter.notifyDataSetChanged();
        updateUI();
    }

    private void filterPastTrips() {
        // Filtrer les voyages passés
        tripList.clear();
        tripList.addAll(DataService.getPastTrips(requireContext()));
        adapter.notifyDataSetChanged();
        updateUI();
    }

    private void filterFavoriteTrips() {
        // Dans une application réelle, nous filtrerions les voyages favoris
        // Pour l'instant, filtrer manuellement
        tripList.clear();
        List<Trip> allTrips = DataService.getUserTrips(requireContext());
        for (Trip trip : allTrips) {
            if (trip.isFavorite()) {
                tripList.add(trip);
            }
        }
        adapter.notifyDataSetChanged();
        updateUI();
    }

    private void createNewTrip() {
        // Dans une application réelle, nous naviguerions vers un écran de création de voyage
        // Pour l'instant, ajouter simplement un nouveau voyage à la liste
        String id = String.valueOf(System.currentTimeMillis());
        Trip newTrip = new Trip(id, "Nouveau voyage", "Destination à définir", "Dates à définir", R.drawable.beach_background);
        tripList.add(0, newTrip);
        adapter.notifyItemInserted(0);
        
        // Masquer l'état vide
        hideEmptyState();
        
        // Faire défiler vers le haut
        rvTrips.smoothScrollToPosition(0);
    }

    private void updateUI() {
        if (tripList.isEmpty()) {
            showEmptyState();
        } else {
            hideEmptyState();
        }
    }

    private void showEmptyState() {
        llEmptyState.setVisibility(View.VISIBLE);
        rvTrips.setVisibility(View.GONE);
    }

    private void hideEmptyState() {
        llEmptyState.setVisibility(View.GONE);
        rvTrips.setVisibility(View.VISIBLE);
        adapter.notifyDataSetChanged();
    }

    private boolean isNetworkAvailable() {
        // Dans une application réelle, nous vérifierions la connectivité réseau
        // Pour l'instant, retourner simplement true
        return true;
    }
}
