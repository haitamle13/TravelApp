package com.example.travelapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.travelapp.LoginActivity;
import com.example.travelapp.R;
import com.example.travelapp.utils.PreferenceManager;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

public class ProfileFragment extends Fragment {

    private TextView tvUserName, tvUserEmail, tvTripCount, tvCountriesVisited, tvFavoriteCount, tvCurrentLanguage, tvAppVersion;
    private Button btnEditProfile, btnLogout;
    private LinearLayout llPersonalInfo, llNotifications, llOfflineMode, llLanguage, llHelp, llAbout;
    private Switch switchOfflineMode;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private PreferenceManager preferenceManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Initialize preference manager
        preferenceManager = new PreferenceManager(requireContext());

        // Initialize views
        tvUserName = view.findViewById(R.id.tvUserName);
        tvUserEmail = view.findViewById(R.id.tvUserEmail);
        tvTripCount = view.findViewById(R.id.tvTripCount);
        tvCountriesVisited = view.findViewById(R.id.tvCountriesVisited);
        tvFavoriteCount = view.findViewById(R.id.tvFavoriteCount);
        tvCurrentLanguage = view.findViewById(R.id.tvCurrentLanguage);
        tvAppVersion = view.findViewById(R.id.tvAppVersion);
        btnEditProfile = view.findViewById(R.id.btnEditProfile);
        btnLogout = view.findViewById(R.id.btnLogout);
        llPersonalInfo = view.findViewById(R.id.llPersonalInfo);
        llNotifications = view.findViewById(R.id.llNotifications);
        llOfflineMode = view.findViewById(R.id.llOfflineMode);
        llLanguage = view.findViewById(R.id.llLanguage);
        llHelp = view.findViewById(R.id.llHelp);
        llAbout = view.findViewById(R.id.llAbout);
        switchOfflineMode = view.findViewById(R.id.switchOfflineMode);

        // Load user data
        loadUserData();

        // Set app version
        tvAppVersion.setText("Version 1.0.0");

        // Set up click listeners
        setupClickListeners();

        return view;
    }

    private void loadUserData() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            // Set user email
            String email = currentUser.getEmail();
            tvUserEmail.setText(email);

            // Set user name (from Firestore or display name)
            String displayName = currentUser.getDisplayName();
            if (displayName != null && !displayName.isEmpty()) {
                tvUserName.setText(displayName);
            } else {
                // Try to get name from Firestore
                String userId = currentUser.getUid();
                db.collection("users").document(userId)
                        .get()
                        .addOnSuccessListener(documentSnapshot -> {
                            if (documentSnapshot.exists()) {
                                String name = documentSnapshot.getString("name");
                                if (name != null && !name.isEmpty()) {
                                    tvUserName.setText(name);
                                } else {
                                    tvUserName.setText("Utilisateur");
                                }
                            } else {
                                tvUserName.setText("Utilisateur");
                            }
                        })
                        .addOnFailureListener(e -> tvUserName.setText("Utilisateur"));
            }

            // Load user statistics
            loadUserStatistics(currentUser.getUid());
        } else {
            // User not logged in, show default values
            tvUserName.setText("Utilisateur");
            tvUserEmail.setText("Non connecté");
            tvTripCount.setText("0");
            tvCountriesVisited.setText("0");
            tvFavoriteCount.setText("0");
        }

        // Set offline mode switch
        boolean offlineMode = preferenceManager.getOfflineMode();
        switchOfflineMode.setChecked(offlineMode);

        // Set current language
        String language = preferenceManager.getLanguage();
        tvCurrentLanguage.setText(language);
    }

    private void loadUserStatistics(String userId) {
        // Load trip count
        db.collection("users").document(userId).collection("trips")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        int tripCount = task.getResult().size();
                        tvTripCount.setText(String.valueOf(tripCount));

                        // Count unique countries
                        int[] countriesCount = {0};
                        if (tripCount > 0) {
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                String country = document.getString("country");
                                if (country != null && !country.isEmpty()) {
                                    countriesCount[0]++;
                                }
                            }
                        }
                        tvCountriesVisited.setText(String.valueOf(countriesCount[0]));
                    } else {
                        tvTripCount.setText("0");
                        tvCountriesVisited.setText("0");
                    }
                });

        // Load favorite count
        db.collection("users").document(userId).collection("favorites")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        int favoriteCount = task.getResult().size();
                        tvFavoriteCount.setText(String.valueOf(favoriteCount));
                    } else {
                        tvFavoriteCount.setText("0");
                    }
                });
    }

    private void setupClickListeners() {
        // Edit profile button
        btnEditProfile.setOnClickListener(v -> {
            // In a real app, we would navigate to edit profile screen
            Toast.makeText(requireContext(), "Fonctionnalité à venir", Toast.LENGTH_SHORT).show();
        });

        // Logout button
        btnLogout.setOnClickListener(v -> {
            // Sign out from Firebase
            mAuth.signOut();
            
            // Navigate to login screen
            Intent intent = new Intent(requireActivity(), LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        // Personal info
        llPersonalInfo.setOnClickListener(v -> {
            // In a real app, we would navigate to personal info screen
            Toast.makeText(requireContext(), "Fonctionnalité à venir", Toast.LENGTH_SHORT).show();
        });

        // Notifications
        llNotifications.setOnClickListener(v -> {
            // In a real app, we would navigate to notifications settings screen
            Toast.makeText(requireContext(), "Fonctionnalité à venir", Toast.LENGTH_SHORT).show();
        });

        // Offline mode switch
        switchOfflineMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            // Save offline mode preference
            preferenceManager.setOfflineMode(isChecked);
            Toast.makeText(requireContext(), isChecked ? "Mode hors-ligne activé" : "Mode hors-ligne désactivé", Toast.LENGTH_SHORT).show();
        });

        // Language
        llLanguage.setOnClickListener(v -> {
            // In a real app, we would show language selection dialog
            Toast.makeText(requireContext(), "Fonctionnalité à venir", Toast.LENGTH_SHORT).show();
        });

        // Help
        llHelp.setOnClickListener(v -> {
            // In a real app, we would navigate to help screen
            Toast.makeText(requireContext(), "Fonctionnalité à venir", Toast.LENGTH_SHORT).show();
        });

        // About
        llAbout.setOnClickListener(v -> {
            // In a real app, we would navigate to about screen
            Toast.makeText(requireContext(), "Fonctionnalité à venir", Toast.LENGTH_SHORT).show();
        });
    }
}
