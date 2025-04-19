package com.example.travelapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.R;
import com.example.travelapp.adapters.DestinationAdapter;
import com.example.travelapp.adapters.RecommendationAdapter;
import com.example.travelapp.models.Destination;
import com.example.travelapp.models.Recommendation;
import com.example.travelapp.services.DataService;
import com.google.android.material.chip.Chip;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class RecommendationsFragment extends Fragment {

    private RecyclerView rvPopularDestinations, rvPersonalizedRecommendations, rvTrendingActivities, rvTopRestaurants;
    private DestinationAdapter destinationAdapter;
    private RecommendationAdapter personalizedAdapter, activitiesAdapter, restaurantsAdapter;
    private List<Destination> destinationList;
    private List<Recommendation> personalizedList, activitiesList, restaurantsList;
    private Chip chipAll, chipActivities, chipRestaurants, chipHotels, chipAttractions;
    private EditText etSearchDestination;
    private Button btnSearch;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_recommendations, container, false);

        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Initialize views
        rvPopularDestinations = view.findViewById(R.id.rvPopularDestinations);
        rvPersonalizedRecommendations = view.findViewById(R.id.rvPersonalizedRecommendations);
        rvTrendingActivities = view.findViewById(R.id.rvTrendingActivities);
        rvTopRestaurants = view.findViewById(R.id.rvTopRestaurants);
        chipAll = view.findViewById(R.id.chipAll);
        chipActivities = view.findViewById(R.id.chipActivities);
        chipRestaurants = view.findViewById(R.id.chipRestaurants);
        chipHotels = view.findViewById(R.id.chipHotels);
        chipAttractions = view.findViewById(R.id.chipAttractions);
        etSearchDestination = view.findViewById(R.id.etSearchDestination);
        btnSearch = view.findViewById(R.id.btnSearch);

        // Set up RecyclerViews
        setupRecyclerViews();

        // Set up click listeners
        setupClickListeners();

        return view;
    }

    private void setupRecyclerViews() {
        // Set up Popular Destinations RecyclerView
        destinationList = new ArrayList<>();
        destinationAdapter = new DestinationAdapter(requireContext(), destinationList);
        rvPopularDestinations.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        rvPopularDestinations.setAdapter(destinationAdapter);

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

        // Set up Personalized Recommendations RecyclerView
        personalizedList = new ArrayList<>();
        personalizedAdapter = new RecommendationAdapter(requireContext(), personalizedList);
        rvPersonalizedRecommendations.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvPersonalizedRecommendations.setAdapter(personalizedAdapter);

        // Set up recommendation click listener
        personalizedAdapter.setOnRecommendationClickListener(new RecommendationAdapter.OnRecommendationClickListener() {
            @Override
            public void onRecommendationClick(Recommendation recommendation, int position) {
                // Afficher les détails de la recommandation
                // TODO: Implémenter la navigation vers les détails de la recommandation
            }

            @Override
            public void onFavoriteClick(Recommendation recommendation, int position) {
                // Gérer le clic sur le favori
                personalizedAdapter.notifyItemChanged(position);
            }
        });

        // Set up Trending Activities RecyclerView
        activitiesList = new ArrayList<>();
        activitiesAdapter = new RecommendationAdapter(requireContext(), activitiesList);
        rvTrendingActivities.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvTrendingActivities.setAdapter(activitiesAdapter);

        // Set up activities click listener
        activitiesAdapter.setOnRecommendationClickListener(new RecommendationAdapter.OnRecommendationClickListener() {
            @Override
            public void onRecommendationClick(Recommendation recommendation, int position) {
                // Afficher les détails de l'activité
                // TODO: Implémenter la navigation vers les détails de l'activité
            }

            @Override
            public void onFavoriteClick(Recommendation recommendation, int position) {
                // Gérer le clic sur le favori
                activitiesAdapter.notifyItemChanged(position);
            }
        });

        // Set up Top Restaurants RecyclerView
        restaurantsList = new ArrayList<>();
        restaurantsAdapter = new RecommendationAdapter(requireContext(), restaurantsList);
        rvTopRestaurants.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvTopRestaurants.setAdapter(restaurantsAdapter);

        // Set up restaurants click listener
        restaurantsAdapter.setOnRecommendationClickListener(new RecommendationAdapter.OnRecommendationClickListener() {
            @Override
            public void onRecommendationClick(Recommendation recommendation, int position) {
                // Afficher les détails du restaurant
                // TODO: Implémenter la navigation vers les détails du restaurant
            }

            @Override
            public void onFavoriteClick(Recommendation recommendation, int position) {
                // Gérer le clic sur le favori
                restaurantsAdapter.notifyItemChanged(position);
            }
        });

        // Load sample data
        loadData();
    }

    private void setupClickListeners() {
        // Chip filters
        chipAll.setOnClickListener(v -> {
            updateChipSelection(chipAll);
            showAllCategories();
        });

        chipActivities.setOnClickListener(v -> {
            updateChipSelection(chipActivities);
            showActivitiesOnly();
        });

        chipRestaurants.setOnClickListener(v -> {
            updateChipSelection(chipRestaurants);
            showRestaurantsOnly();
        });

        chipHotels.setOnClickListener(v -> {
            updateChipSelection(chipHotels);
            showHotelsOnly();
        });

        chipAttractions.setOnClickListener(v -> {
            updateChipSelection(chipAttractions);
            showAttractionsOnly();
        });

        // Search button
        btnSearch.setOnClickListener(v -> {
            String destination = etSearchDestination.getText().toString().trim();
            if (!destination.isEmpty()) {
                searchDestination(destination);
            }
        });
    }

    private void updateChipSelection(Chip selectedChip) {
        // Reset all chips
        chipAll.setChipBackgroundColorResource(R.color.lightGray);
        chipAll.setTextColor(getResources().getColor(R.color.darkGray));
        chipActivities.setChipBackgroundColorResource(R.color.lightGray);
        chipActivities.setTextColor(getResources().getColor(R.color.darkGray));
        chipRestaurants.setChipBackgroundColorResource(R.color.lightGray);
        chipRestaurants.setTextColor(getResources().getColor(R.color.darkGray));
        chipHotels.setChipBackgroundColorResource(R.color.lightGray);
        chipHotels.setTextColor(getResources().getColor(R.color.darkGray));
        chipAttractions.setChipBackgroundColorResource(R.color.lightGray);
        chipAttractions.setTextColor(getResources().getColor(R.color.darkGray));

        // Set selected chip
        selectedChip.setChipBackgroundColorResource(R.color.colorPrimary);
        selectedChip.setTextColor(getResources().getColor(R.color.white));
    }

    private void loadData() {
        // Charger les destinations populaires
        destinationList.clear();
        destinationList.addAll(DataService.getPopularDestinations(requireContext()));
        destinationAdapter.notifyDataSetChanged();

        // Charger les recommandations personnalisées
        personalizedList.clear();
        List<Recommendation> allRecommendations = DataService.getRecommendations(requireContext());
        for (Recommendation recommendation : allRecommendations) {
            if (recommendation.getCategory().equals("Attraction")) {
                personalizedList.add(recommendation);
            }
        }
        personalizedAdapter.notifyDataSetChanged();

        // Charger les activités tendance
        activitiesList.clear();
        activitiesList.addAll(DataService.getRecommendationsByCategory(requireContext(), "Activité"));
        activitiesAdapter.notifyDataSetChanged();

        // Charger les meilleurs restaurants
        restaurantsList.clear();
        restaurantsList.addAll(DataService.getRecommendationsByCategory(requireContext(), "Restaurant"));
        restaurantsAdapter.notifyDataSetChanged();
    }

    private void showAllCategories() {
        rvPersonalizedRecommendations.setVisibility(View.VISIBLE);
        rvTrendingActivities.setVisibility(View.VISIBLE);
        rvTopRestaurants.setVisibility(View.VISIBLE);
    }

    private void showActivitiesOnly() {
        rvPersonalizedRecommendations.setVisibility(View.GONE);
        rvTrendingActivities.setVisibility(View.VISIBLE);
        rvTopRestaurants.setVisibility(View.GONE);
    }

    private void showRestaurantsOnly() {
        rvPersonalizedRecommendations.setVisibility(View.GONE);
        rvTrendingActivities.setVisibility(View.GONE);
        rvTopRestaurants.setVisibility(View.VISIBLE);
    }

    private void showHotelsOnly() {
        // Dans une application réelle, nous afficherions les hôtels
        // Pour l'instant, afficher simplement un message
        rvPersonalizedRecommendations.setVisibility(View.GONE);
        rvTrendingActivities.setVisibility(View.GONE);
        rvTopRestaurants.setVisibility(View.GONE);
        
        // Afficher un message indiquant que les hôtels arrivent bientôt
        // Ce serait mieux avec une vue d'état vide appropriée
    }

    private void showAttractionsOnly() {
        // Dans une application réelle, nous afficherions les attractions
        // Pour l'instant, afficher simplement les recommandations personnalisées qui incluent des attractions
        rvPersonalizedRecommendations.setVisibility(View.VISIBLE);
        rvTrendingActivities.setVisibility(View.GONE);
        rvTopRestaurants.setVisibility(View.GONE);
    }

    private void searchDestination(String destination) {
        // Dans une application réelle, nous rechercherions la destination
        // Pour l'instant, filtrer simplement les listes existantes
        
        // Filtrer les destinations
        List<Destination> filteredDestinations = new ArrayList<>();
        for (Destination dest : DataService.getPopularDestinations(requireContext())) {
            if (dest.getName().toLowerCase().contains(destination.toLowerCase()) ||
                    dest.getCountry().toLowerCase().contains(destination.toLowerCase())) {
                filteredDestinations.add(dest);
            }
        }
        
        destinationList.clear();
        destinationList.addAll(filteredDestinations);
        destinationAdapter.notifyDataSetChanged();
        
        // Filtrer les recommandations par emplacement
        List<Recommendation> filteredRecommendations = DataService.getRecommendationsByLocation(requireContext(), destination);
        
        // Mettre à jour les listes
        personalizedList.clear();
        activitiesList.clear();
        restaurantsList.clear();
        
        for (Recommendation rec : filteredRecommendations) {
            if (rec.getCategory().equals("Attraction")) {
                personalizedList.add(rec);
            } else if (rec.getCategory().equals("Activité")) {
                activitiesList.add(rec);
            } else if (rec.getCategory().equals("Restaurant")) {
                restaurantsList.add(rec);
            }
        }
        
        personalizedAdapter.notifyDataSetChanged();
        activitiesAdapter.notifyDataSetChanged();
        restaurantsAdapter.notifyDataSetChanged();
    }
}
