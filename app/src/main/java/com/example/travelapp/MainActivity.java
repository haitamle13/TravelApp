package com.example.travelapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

// Import pour l'activité d'introduction
import com.example.travelapp.OnboardingActivity;

public class MainActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private static final int SPLASH_DURATION = 2000; // 2 secondes
    private Button btnLogin, btnRegister;
    private boolean forceLogin = true; // Pour le développement uniquement

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialiser Firebase
        FirebaseApp.initializeApp(this);
        mAuth = FirebaseAuth.getInstance();
        
        // Pour le développement uniquement - déconnecter l'utilisateur actuel
        if (forceLogin) {
            mAuth.signOut();
            Toast.makeText(this, "Déconnecté pour le développement", Toast.LENGTH_SHORT).show();
        }
        
        // Initialiser les boutons mais les rendre invisibles pendant l'écran de démarrage
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        btnLogin.setVisibility(View.INVISIBLE);
        btnRegister.setVisibility(View.INVISIBLE);

        // Configurer un délai pour l'écran d'accueil
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Lancer directement l'activité d'introduction pour tester
                startActivity(new Intent(MainActivity.this, OnboardingActivity.class));
                finish();
                // Commentez la ligne ci-dessus et décommentez celle ci-dessous pour revenir au comportement normal
                // checkUserStatus();
            }
        }, SPLASH_DURATION);
    }

    private void checkUserStatus() {
        // Vérifier si l'utilisateur est déjà connecté
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null && !forceLogin) {
            // Utilisateur déjà connecté, rediriger vers HomeActivity
            startActivity(new Intent(MainActivity.this, HomeActivity.class));
            finish();
        } else {
            // Afficher et configurer les boutons après le délai
            setupButtons();
        }
    }

    private void setupButtons() {
        // Rendre les boutons visibles
        btnLogin.setVisibility(View.VISIBLE);
        btnRegister.setVisibility(View.VISIBLE);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, RegisterActivity.class));
            }
        });
    }
}