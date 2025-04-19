package com.example.travelapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.view.ViewCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.example.travelapp.OnboardingActivity;

public class WelcomeActivity extends AppCompatActivity {

    private Button btnExplore;
    private ImageView ivMenu, ivSearch, ivNotification, ivBackground;
    private TextView tvWelcomeTitle, tvWelcomeSubtitle;
    private LinearLayout llBottomNav;
    private FirebaseAuth mAuth;
    private Handler animationHandler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();
        
        // Appliquer le thème avec les transitions avant de lancer l'activité d'introduction
        getWindow().setWindowAnimations(R.style.AppTheme_ActivityTransition);
        
        // Pour tester l'écran d'introduction, rediriger directement vers OnboardingActivity
        startActivity(new Intent(WelcomeActivity.this, OnboardingActivity.class));
        finish();
        
        // Code original commenté pour test
        /*
        // Check if user is already signed in
        if (mAuth.getCurrentUser() != null) {
            // User is already signed in, redirect to HomeActivity
            startActivity(new Intent(WelcomeActivity.this, HomeActivity.class));
            finish();
            return;
        }
        */
        
        // Appliquer le thème avec les transitions
        getWindow().setWindowAnimations(R.style.AppTheme_ActivityTransition);
        
        setContentView(R.layout.activity_welcome);

        // Initialize views
        btnExplore = findViewById(R.id.btnExplore);
        ivMenu = findViewById(R.id.ivMenu);
        ivSearch = findViewById(R.id.ivSearch);
        ivNotification = findViewById(R.id.ivNotification);
        llBottomNav = findViewById(R.id.llBottomNav);
        ivBackground = findViewById(R.id.ivBackground);
        tvWelcomeTitle = findViewById(R.id.tvWelcomeTitle);
        tvWelcomeSubtitle = findViewById(R.id.tvWelcomeSubtitle);
        
        // Animer l'interface utilisateur
        animateUI();

        // Set click listeners
        btnExplore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                android.util.Log.d("WelcomeActivity", "Explore button clicked");
                
                // Simplifier la transition pour le débogage
                Intent intent = new Intent(WelcomeActivity.this, LoginActivity.class);
                startActivity(intent);
                
                // Utiliser des animations simples pour la transition
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                
                android.util.Log.d("WelcomeActivity", "Started LoginActivity with simple transition");
            }
        });

        ivMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ouvrir le menu latéral (à implémenter)
                // Pour l'instant, afficher un message toast
                Toast.makeText(WelcomeActivity.this, "Menu ouvert", Toast.LENGTH_SHORT).show();
            }
        });

        ivSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ouvrir la recherche (à implémenter)
                Toast.makeText(WelcomeActivity.this, "Recherche ouverte", Toast.LENGTH_SHORT).show();
            }
        });

        ivNotification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Ouvrir les notifications (à implémenter)
                Toast.makeText(WelcomeActivity.this, "Notifications ouvertes", Toast.LENGTH_SHORT).show();
            }
        });

        // Configurer les écouteurs pour la barre de navigation du bas
        setupBottomNavigation();
    }

    /**
     * Anime les éléments de l'interface utilisateur lors du chargement de l'activité
     */
    private void animateUI() {
        // Simplification des animations pour le débogage
        // Rendre tous les éléments visibles immédiatement
        tvWelcomeTitle.setVisibility(View.VISIBLE);
        tvWelcomeSubtitle.setVisibility(View.VISIBLE);
        btnExplore.setVisibility(View.VISIBLE);
        llBottomNav.setVisibility(View.VISIBLE);
        
        // Ajouter des logs de débogage
        android.util.Log.d("WelcomeActivity", "UI elements set to visible");
        
        // Animation simple pour vérifier que les animations fonctionnent
        Animation fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        fadeIn.setDuration(500);
        
        // Appliquer l'animation à tous les éléments
        ivBackground.startAnimation(fadeIn);
        tvWelcomeTitle.startAnimation(fadeIn);
        tvWelcomeSubtitle.startAnimation(fadeIn);
        btnExplore.startAnimation(fadeIn);
        llBottomNav.startAnimation(fadeIn);
        
        android.util.Log.d("WelcomeActivity", "Simple animations applied");
    }
    
    /**
     * Configure la navigation inférieure
     */
    private void setupBottomNavigation() {
        // Configurer les écouteurs de clics pour chaque élément de la barre de navigation
        LinearLayout homeNav = (LinearLayout) ((LinearLayout) llBottomNav).getChildAt(0);
        LinearLayout searchNav = (LinearLayout) ((LinearLayout) llBottomNav).getChildAt(1);
        LinearLayout favoritesNav = (LinearLayout) ((LinearLayout) llBottomNav).getChildAt(2);
        LinearLayout bookingsNav = (LinearLayout) ((LinearLayout) llBottomNav).getChildAt(3);
        LinearLayout profileNav = (LinearLayout) ((LinearLayout) llBottomNav).getChildAt(4);

        // Configurer les écouteurs de clics
        homeNav.setOnClickListener(v -> Toast.makeText(this, "Accueil", Toast.LENGTH_SHORT).show());
        searchNav.setOnClickListener(v -> Toast.makeText(this, "Recherche", Toast.LENGTH_SHORT).show());
        favoritesNav.setOnClickListener(v -> Toast.makeText(this, "Favoris", Toast.LENGTH_SHORT).show());
        bookingsNav.setOnClickListener(v -> Toast.makeText(this, "Réservations", Toast.LENGTH_SHORT).show());
        profileNav.setOnClickListener(v -> {
            android.util.Log.d("WelcomeActivity", "Profile navigation clicked");
            
            // Simplifier la transition pour le débogage
            Intent intent = new Intent(WelcomeActivity.this, LoginActivity.class);
            startActivity(intent);
            
            // Utiliser des animations simples pour la transition
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            
            android.util.Log.d("WelcomeActivity", "Started LoginActivity from profile with simple transition");
        });
    }
    
    @Override
    protected void onPause() {
        super.onPause();
        // Supprimer les callbacks en attente pour éviter les fuites de mémoire
        animationHandler.removeCallbacksAndMessages(null);
    }
}
