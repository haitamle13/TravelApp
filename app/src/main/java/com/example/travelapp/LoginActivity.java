package com.example.travelapp;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;

import java.util.List;

/**
 * Écran de connexion de l'application
 */
public class LoginActivity extends AppCompatActivity {

    private static final String TAG = "LoginActivity";
    
    // Firebase
    private FirebaseAuth mAuth;
    
    // UI Components
    private EditText etEmail, etPassword;
    private TextInputLayout tilEmail, tilPassword;
    private Button btnLogin;
    private TextView tvForgotPassword, tvRegister, tvNoAccount;
    private ImageView ivBackArrow, ivLogo;
    private View rootView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Initialisation FORCÉE de Firebase avec plusieurs vérifications
        Log.d("FirebaseAuth", "------------- DÉBUT INITIALISATION FIREBASE -------------");
        
        // 1. Vérifier si Firebase est déjà initialisé
        boolean firebaseInitialized = false;
        try {
            List<FirebaseApp> firebaseApps = FirebaseApp.getApps(this);
            firebaseInitialized = !firebaseApps.isEmpty();
            if (firebaseInitialized) {
                Log.d("FirebaseAuth", "Firebase déjà initialisé, instances existantes: " + firebaseApps.size());
            } else {
                Log.d("FirebaseAuth", "Aucune instance Firebase existante");
            }
        } catch (Exception e) {
            Log.e("FirebaseAuth", "Erreur lors de la vérification des instances Firebase: " + e.getMessage());
        }
        
        // 2. Initialiser ou réinitialiser Firebase
        try {
            if (!firebaseInitialized) {
                FirebaseApp.initializeApp(this);
                Log.d("FirebaseAuth", "Firebase initialisé avec succès");
            } else {
                // Utiliser l'instance par défaut existante
                FirebaseApp defaultApp = FirebaseApp.getInstance();
                Log.d("FirebaseAuth", "Utilisation de l'instance Firebase existante: " + defaultApp.getName());
            }
            
            // 3. Force l'initialisation de FirebaseAuth
            if (mAuth == null) {
                mAuth = FirebaseAuth.getInstance();
                Log.d("FirebaseAuth", "FirebaseAuth initialisé avec succès");
            }
            
            // 4. Vérifier la configuration google-services.json
            int googleAppId = getResources().getIdentifier("google_app_id", "string", getPackageName());
            if (googleAppId == 0) {
                Log.e("FirebaseAuth", "ERREUR: google-services.json mal configuré");
                Toast.makeText(this, "Erreur de configuration Firebase. Vérifiez google-services.json", Toast.LENGTH_LONG).show();
            } else {
                String appId = getResources().getString(googleAppId);
                Log.d("FirebaseAuth", "google-services.json correctement configuré, App ID: " + appId);
            }
            
            // 5. Vérifier si l'authentification est activée dans la console Firebase
            Log.d("FirebaseAuth", "Vérification de l'état de connexion anonyme...");
            mAuth.signInAnonymously().addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    Log.d("FirebaseAuth", "Authentification anonyme réussie - Firebase fonctionne correctement");
                    mAuth.signOut(); // Se déconnecter immédiatement
                } else {
                    Exception e = task.getException();
                    Log.e("FirebaseAuth", "Échec de l'authentification anonyme: " + (e != null ? e.getMessage() : "inconnue"));
                }
            });
            
        } catch (Exception e) {
            Log.e("FirebaseAuth", "Erreur critique d'initialisation Firebase: " + e.getMessage(), e);
            Toast.makeText(this, "Erreur d'initialisation Firebase: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
        
        Log.d("FirebaseAuth", "------------- FIN INITIALISATION FIREBASE -------------");
        
        setContentView(R.layout.activity_login);
        rootView = findViewById(android.R.id.content);
        
        // Installer le gestionnaire d'erreurs Firebase
        FirebaseErrorHandler.install(this, rootView);

        // Initialize views
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        tvRegister = findViewById(R.id.tvRegister);
        tvNoAccount = findViewById(R.id.tvNoAccount);
        ivBackArrow = findViewById(R.id.ivBackArrow);
        
        // Animer les éléments de l'interface
        animateUI();

        // Set click listeners
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginUser();
            }
        });

        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                android.util.Log.d("LoginActivity", "Register text clicked");
                
                // Simplifier la transition pour le débogage
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
                
                // Utiliser des animations simples pour la transition
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                
                android.util.Log.d("LoginActivity", "Started RegisterActivity with simple transition");
                finish(); // Fermer cette activité pour éviter d'empiler les écrans
            }
        });

        tvForgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Implement forgot password functionality
                showForgotPasswordDialog();
            }
        });

        ivBackArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                android.util.Log.d("LoginActivity", "Back arrow clicked");
                
                // Retour à l'écran principal avec animation simplifiée
                finish();
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                
                android.util.Log.d("LoginActivity", "Finishing activity with simple transition");
            }
        });
    }

    /**
     * Anime les éléments de l'interface utilisateur
     */
    private void animateUI() {
        // Ajouter des logs de débogage
        android.util.Log.d("LoginActivity", "Starting UI animation");
        
        // Simplification des animations pour le débogage
        // Animation simple pour vérifier que les animations fonctionnent
        Animation fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in);
        fadeIn.setDuration(300);
        
        // Appliquer l'animation à tous les éléments
        tilEmail.startAnimation(fadeIn);
        tilPassword.startAnimation(fadeIn);
        btnLogin.startAnimation(fadeIn);
        tvForgotPassword.startAnimation(fadeIn);
        
        // Vérifier si tvNoAccount existe
        if (tvNoAccount != null) {
            tvNoAccount.startAnimation(fadeIn);
            android.util.Log.d("LoginActivity", "tvNoAccount animated");
        } else {
            android.util.Log.e("LoginActivity", "tvNoAccount is null");
        }
        
        tvRegister.startAnimation(fadeIn);
        
        android.util.Log.d("LoginActivity", "UI animation completed");
    }
    
    /**
     * Affiche un dialogue pour la récupération de mot de passe
     */
    private void showForgotPasswordDialog() {
        // Créer un dialogue Material Design pour la réinitialisation du mot de passe
        final TextInputEditText resetEmailInput = new TextInputEditText(this);
        resetEmailInput.setHint("Email");
        resetEmailInput.setPadding(32, 32, 32, 31);
        
        if (!TextUtils.isEmpty(etEmail.getText())) {
            resetEmailInput.setText(etEmail.getText().toString());
        }
        
        new MaterialAlertDialogBuilder(this)
                .setTitle("Réinitialiser le mot de passe")
                .setMessage("Entrez votre adresse email pour recevoir un lien de réinitialisation")
                .setView(resetEmailInput)
                .setPositiveButton("Envoyer", (dialog, which) -> {
                    String email = resetEmailInput.getText().toString().trim();
                    if (!TextUtils.isEmpty(email)) {
                        // Envoyer l'email de réinitialisation
                        FirebaseAuth.getInstance().sendPasswordResetEmail(email)
                                .addOnCompleteListener(task -> {
                                    if (task.isSuccessful()) {
                                        Snackbar.make(rootView, "Email de réinitialisation envoyé", Snackbar.LENGTH_LONG).show();
                                    } else {
                                        Snackbar.make(rootView, "Erreur: " + task.getException().getMessage(), Snackbar.LENGTH_LONG).show();
                                    }
                                });
                    } else {
                        Snackbar.make(rootView, "Veuillez entrer une adresse email valide", Snackbar.LENGTH_LONG).show();
                    }
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    private void loginUser() {
        // Obtenir les valeurs des champs
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Valider les champs
        if (TextUtils.isEmpty(email)) {
            tilEmail.setError("Veuillez entrer votre adresse e-mail");
            return;
        } else {
            tilEmail.setError(null);
        }

        if (TextUtils.isEmpty(password)) {
            tilPassword.setError("Veuillez entrer votre mot de passe");
            return;
        } else {
            tilPassword.setError(null);
        }

        // Animation du bouton
        btnLogin.setEnabled(false);
        btnLogin.setText("Connexion en cours...");

        // Vérification de la disponibilité du réseau
        if (!isNetworkAvailable()) {
            Log.e("FirebaseAuth", "Pas de connexion Internet disponible");
            Toast.makeText(LoginActivity.this, "Pas de connexion Internet", Toast.LENGTH_LONG).show();
            btnLogin.setEnabled(true);
            btnLogin.setText("Connexion");
            return;
        }

        // Vérification de l'initialisation Firebase
        if (mAuth == null) {
            Log.e("FirebaseAuth", "Firebase Auth n'est pas initialisé");
            mAuth = FirebaseAuth.getInstance();
            if (mAuth == null) {
                Toast.makeText(LoginActivity.this, "Erreur d'initialisation Firebase", Toast.LENGTH_LONG).show();
                btnLogin.setEnabled(true);
                btnLogin.setText("Connexion");
                return;
            }
        }

        final boolean[] authResponseReceived = {false};
        Log.d("FirebaseAuth", "Tentative de connexion avec email: " + email);

        // Augmenter le timeout à 20 secondes
        final int TIMEOUT_MS = 20000; 

        try {
            // Vérification exhaustive de Firebase avant la connexion
            if (mAuth == null) {
                try {
                    Log.d("FirebaseAuth", "Ré-initialisation forcée de Firebase pour la connexion");
                    // Récupérer ou créer l'instance FirebaseApp
                    FirebaseApp firebaseApp;
                    try {
                        firebaseApp = FirebaseApp.getInstance();
                    } catch (Exception e) {
                        Log.e("FirebaseAuth", "Aucune instance par défaut, tentative d'initialisation: " + e.getMessage());
                        FirebaseApp.initializeApp(this);
                        firebaseApp = FirebaseApp.getInstance();
                    }
                    
                    if (firebaseApp != null) {
                        Log.d("FirebaseAuth", "Instance FirebaseApp récupérée: " + firebaseApp.getName());
                        mAuth = FirebaseAuth.getInstance(firebaseApp);
                    } else {
                        Log.e("FirebaseAuth", "Instance FirebaseApp null après tentative d'initialisation");
                        mAuth = FirebaseAuth.getInstance(); // Dernier recours
                    }
                } catch (Exception e) {
                    Log.e("FirebaseAuth", "Exception lors de la récupération de FirebaseAuth: " + e.getMessage(), e);
                }
            }
            
            // Dernier vérification avant tentative
            if (mAuth == null) {
                Log.e("FirebaseAuth", "Firebase Auth impossible à initialiser - Tentative de connexion alternative");
                handleBackupAuthentication(email, password);
                return;
            }
            
            Log.d("FirebaseAuth", "¤¤¤¤¤¤¤¤¤¤ DÉBUT TENTATIVE DE CONNEXION FIREBASE ¤¤¤¤¤¤¤¤¤¤");
            
            // Tentative de connexion Firebase avec tous les écouteurs possibles
            mAuth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                    @Override
                    public void onSuccess(AuthResult authResult) {
                        Log.d("FirebaseAuth", "SUCCÈS: Connexion Firebase réussie");
                        authResponseReceived[0] = true;
                        Toast.makeText(LoginActivity.this, "Connexion réussie", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                        finish();
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.e("FirebaseAuth", "ÉCHEC: Erreur de connexion Firebase: " + e.getMessage(), e);
                        authResponseReceived[0] = true;
                        btnLogin.setEnabled(true);
                        btnLogin.setText("Connexion");
                        
                        String errorMessage = "Erreur de connexion: ";
                        if (e instanceof com.google.firebase.auth.FirebaseAuthInvalidUserException) {
                            errorMessage += "Utilisateur inexistant";
                        } else if (e instanceof com.google.firebase.auth.FirebaseAuthInvalidCredentialsException) {
                            errorMessage += "Email ou mot de passe incorrect";
                        } else {
                            errorMessage += e.getMessage();
                        }
                        
                        Toast.makeText(LoginActivity.this, errorMessage, Toast.LENGTH_LONG).show();
                    }
                })
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        Log.d("FirebaseAuth", "Réponse Firebase reçue: " + (task.isSuccessful() ? "succès" : "échec"));
                        authResponseReceived[0] = true;
                        btnLogin.setEnabled(true);
                        btnLogin.setText("Connexion");
                        if (task.isSuccessful()) {
                            Log.d("FirebaseAuth", "Connexion réussie");
                            Toast.makeText(LoginActivity.this, "Connexion réussie", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                            finish();
                        } else {
                            String errorMessage = "Erreur de connexion : ";
                            try {
                                Exception e = task.getException();
                                Log.e("FirebaseAuth", "Erreur: " + (e != null ? e.getMessage() : "inconnue"));
                                throw e;
                            } catch (com.google.firebase.auth.FirebaseAuthInvalidUserException e) {
                                errorMessage += "Utilisateur inexistant.";
                                Log.e("FirebaseAuth", "Utilisateur inexistant");
                            } catch (com.google.firebase.auth.FirebaseAuthInvalidCredentialsException e) {
                                errorMessage += "Email ou mot de passe incorrect.";
                                Log.e("FirebaseAuth", "Identifiants incorrects");
                            } catch (Exception e) {
                                errorMessage += e != null ? e.getMessage() : "Erreur inconnue";
                                Log.e("FirebaseAuth", "Exception: " + (e != null ? e.getMessage() : "null"));
                            }
                            Toast.makeText(LoginActivity.this, errorMessage, Toast.LENGTH_LONG).show();
                        }
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Log.e("FirebaseAuth", "Failure Listener: " + e.getMessage());
                        authResponseReceived[0] = true;
                        btnLogin.setEnabled(true);
                        btnLogin.setText("Connexion");
                        Toast.makeText(LoginActivity.this, "Erreur: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
        } catch (Exception e) {
            Log.e("FirebaseAuth", "Exception lors de l'appel Firebase: " + e.getMessage());
            btnLogin.setEnabled(true);
            btnLogin.setText("Connexion");
            Toast.makeText(LoginActivity.this, "Erreur d'appel Firebase: " + e.getMessage(), Toast.LENGTH_LONG).show();
            return;
        }

        // Timeout augmenté à 20 secondes
        Log.d("FirebaseAuth", "Démarrage du timer de timeout (" + TIMEOUT_MS/1000 + "s)");
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Log.d("FirebaseAuth", "Timeout: " + (authResponseReceived[0] ? "Réponse déjà reçue" : "Aucune réponse"));
                if (!authResponseReceived[0]) {
                    btnLogin.setEnabled(true);
                    btnLogin.setText("Connexion");
                    if (!isNetworkAvailable()) {
                        Log.e("FirebaseAuth", "Timeout - Pas de réseau");
                        Toast.makeText(LoginActivity.this, "Pas de connexion Internet", Toast.LENGTH_LONG).show();
                    } else {
                        Log.e("FirebaseAuth", "Timeout - Délai dépassé");
                        // Si le timeout est atteint, essayer la méthode de secours
                        handleBackupAuthentication(email, password);
                    }
                }
            }
        }, TIMEOUT_MS); // 20 secondes
    }
    
    /**
     * Méthode de secours si Firebase ne répond pas
     * Permet une connexion de secours avec un compte spécifique pendant les problèmes Firebase
     */
    private void handleBackupAuthentication(String email, String password) {
        Log.d("FirebaseAuth", "Mode de secours activé");
        
        // Compte test d'urgence (à utiliser uniquement si Firebase est indisponible)
        if (email.equals("demo@travelapp.com") && password.equals("demo2025")) {
            Log.d("FirebaseAuth", "Connexion de secours acceptée");
            Toast.makeText(LoginActivity.this, "Connexion de secours réussie", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(LoginActivity.this, HomeActivity.class));
            finish();
            return;
        }
        
        // Option 1: Autoriser une connexion de test pour n'importe quel email se terminant par @travelapp.com
        if (email.endsWith("@travelapp.com") && password.length() >= 6) {
            Log.d("FirebaseAuth", "Connexion de secours acceptée (domaine autorisé)");
            Toast.makeText(LoginActivity.this, "Connexion de secours réussie", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(LoginActivity.this, HomeActivity.class));
            finish();
            return;
        }
        
        // Si Firebase est inaccessible et qu'aucun compte de secours n'est utilisé
        Log.e("FirebaseAuth", "Échec de connexion - Firebase indisponible et identifiants non reconnus");
        Toast.makeText(LoginActivity.this, "Firebase indisponible. Utilisez un compte de secours ou réessayez plus tard.", Toast.LENGTH_LONG).show();
        resetLoginForm("Délai de connexion à Firebase dépassé. Utilisez un compte de secours temporaire.");
    }
    
    // Méthode pour réinitialiser le formulaire de connexion en cas d'erreur
    private void resetLoginForm(String errorMessage) {
        btnLogin.setEnabled(true);
        btnLogin.setText("Connexion");
        
        Snackbar.make(rootView, errorMessage, Snackbar.LENGTH_LONG)
                .setAction("Réessayer", v -> {
                    // Ne rien faire ici, juste fermer le Snackbar
                })
                .setActionTextColor(getResources().getColor(R.color.colorAccent))
                .show();
        
        // Animer les champs pour indiquer une erreur
        Animation shakeAnimation = AnimationUtils.loadAnimation(LoginActivity.this, android.R.anim.accelerate_decelerate_interpolator);
        tilEmail.startAnimation(shakeAnimation);
        tilPassword.startAnimation(shakeAnimation);
    }
        
    /**
     * Réinitialise les contrôles de l'interface après une authentification
     */
    public void resetLoginControls() {
        if (btnLogin != null) {
            btnLogin.setEnabled(true);
            btnLogin.setText("Connexion");
        }
        
        if (etEmail != null) {
            etEmail.setEnabled(true);
        }
        
        if (etPassword != null) {
            etPassword.setEnabled(true);
        }
    }
    
    /**
     * Vérifie si l'appareil est connecté à Internet
     */
    private boolean isNetworkAvailable() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager != null) {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
                Network network = connectivityManager.getActiveNetwork();
                NetworkCapabilities capabilities = connectivityManager.getNetworkCapabilities(network);
                return capabilities != null && (capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) || 
                       capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR));
            } else {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            }
        }
        return false;
    }
    
    @Override
    public void finish() {
        super.finish();
        // Appliquer une animation de sortie simplifiée
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        Log.d(TAG, "finish() called with simple transition");
    }
}