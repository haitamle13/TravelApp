package com.example.travelapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.R;
import com.example.travelapp.adapters.DestinationAdapter;
import com.example.travelapp.adapters.TripAdapter;
import com.example.travelapp.models.Destination;
import com.example.travelapp.models.Trip;
import com.example.travelapp.services.DataService;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView rvTrips, rvDestinations;
    private TripAdapter tripAdapter;
    private DestinationAdapter destinationAdapter;
    private List<Trip> tripList;
    private List<Destination> destinationList;
    private TextView tvUserName;
    private CardView cvSearch, cvChatbot;
    private Button btnOpenChatbot;
    private FloatingActionButton fabAddTrip;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Initialize views
        tvUserName = view.findViewById(R.id.tvUserName);
        cvSearch = view.findViewById(R.id.cvSearch);
        cvChatbot = view.findViewById(R.id.cvChatbot);
        btnOpenChatbot = view.findViewById(R.id.btnOpenChatbot);
        fabAddTrip = view.findViewById(R.id.fabAddTrip);
        rvTrips = view.findViewById(R.id.rvTrips);
        rvDestinations = view.findViewById(R.id.rvDestinations);

        // Set up user name
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            String displayName = currentUser.getDisplayName();
            if (displayName != null && !displayName.isEmpty()) {
                tvUserName.setText(displayName);
            } else {
                tvUserName.setText("Voyageur");
            }
        }

        // Set up RecyclerViews
        setupRecyclerViews();

        // Set up click listeners
        setupClickListeners();

        return view;
    }

    private void setupRecyclerViews() {
        // Set up Trips RecyclerView
        tripList = new ArrayList<>();
        tripAdapter = new TripAdapter(requireContext(), tripList);
        rvTrips.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        rvTrips.setAdapter(tripAdapter);

        // Set up trip click listener
        tripAdapter.setOnTripClickListener(new TripAdapter.OnTripClickListener() {
            @Override
            public void onTripClick(Trip trip, int position) {
                // Afficher les détails du voyage
                // TODO: Implémenter la navigation vers les détails du voyage
            }

            @Override
            public void onFavoriteClick(Trip trip, int position) {
                // Gérer le clic sur le favori
                tripAdapter.notifyItemChanged(position);
            }
        });

        // Set up Destinations RecyclerView
        destinationList = new ArrayList<>();
        destinationAdapter = new DestinationAdapter(requireContext(), destinationList);
        rvDestinations.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        rvDestinations.setAdapter(destinationAdapter);

        // Set up destination click listener
        destinationAdapter.setOnDestinationClickListener(new DestinationAdapter.OnDestinationClickListener() {
            @Override
            public void onDestinationClick(Destination destination, int position) {
                // Afficher les détails de la destination
                // TODO: Implémenter la navigation vers les détails de la destination
            }

            @Override
            public void onFavoriteClick(Destination destination, int position) {
                // Gérer le clic sur le favori
                destinationAdapter.notifyItemChanged(position);
            }
        });

        // Charger les données
        loadData();
    }

    private void setupClickListeners() {
        cvSearch.setOnClickListener(v -> {
            // Navigate to search
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new RecommendationsFragment())
                    .addToBackStack(null)
                    .commit();
        });

        btnOpenChatbot.setOnClickListener(v -> {
            // Navigate to chatbot
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new ChatbotFragment())
                    .addToBackStack(null)
                    .commit();
        });

        cvChatbot.setOnClickListener(v -> {
            // Navigate to chatbot
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new ChatbotFragment())
                    .addToBackStack(null)
                    .commit();
        });

        fabAddTrip.setOnClickListener(v -> {
            // Navigate to add trip
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new TripsFragment())
                    .addToBackStack(null)
                    .commit();
        });
    }

    private void loadData() {
        // Charger les voyages à venir
        tripList.clear();
        tripList.addAll(DataService.getUpcomingTrips(requireContext()));
        tripAdapter.notifyDataSetChanged();

        // Charger les destinations populaires
        destinationList.clear();
        destinationList.addAll(DataService.getPopularDestinations(requireContext()));
        destinationAdapter.notifyDataSetChanged();
    }
}
