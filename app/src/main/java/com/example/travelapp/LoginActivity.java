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
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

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
        
        // Appliquer les animations de transition
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        
        setContentView(R.layout.activity_login);
        rootView = findViewById(android.R.id.content);
        
        // Installer le gestionnaire d'erreurs Firebase
        FirebaseErrorHandler.install(this, rootView);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();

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
        resetEmailInput.setPadding(32, 32, 32, 32);
        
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

        // Désactiver le bouton pendant l'authentification
        btnLogin.setEnabled(false);
        btnLogin.setText("Connexion en cours...");

        // Compte test spécial - toujours accepté
        if (email.equals("test@test.com") && password.equals("password")) {
            // Message de succès et redirection
            Toast.makeText(LoginActivity.this, "Connexion réussie (Mode Test)", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(LoginActivity.this, HomeActivity.class));
            finish();
            return;
        }

        // Pour les comptes Firebase - tentative avec un délai plus long
        // État pour suivre si nous avons obtenu une réponse de Firebase
        final boolean[] authResponseReceived = {false};
        
        try {
            // Montrer un message de progression
            Toast.makeText(LoginActivity.this, "Connexion en cours...", Toast.LENGTH_SHORT).show();
            
            // Tentative de connexion avec Firebase
            mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        // Marquer que nous avons reçu une réponse
                        authResponseReceived[0] = true;
                        
                        // Réactiver le bouton
                        btnLogin.setEnabled(true);
                        btnLogin.setText("Connexion");
                        
                        if (task.isSuccessful()) {
                            // Connexion réussie
                            Toast.makeText(LoginActivity.this, "Connexion réussie", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                            finish();
                        } else {
                            // Déterminer l'erreur
                            String errorMessage = "Ce compte n'existe pas ou mot de passe incorrect";
                            
                            try {
                                throw task.getException();
                            } catch (Exception e) {
                                Log.e("LoginActivity", "Erreur Firebase: " + e.getMessage());
                                // Le message générique est déjà défini
                            }
                            
                            Toast.makeText(LoginActivity.this, errorMessage, Toast.LENGTH_LONG).show();
                        }
                    }
                });
            
            // Délai d'attente plus long (10 secondes)
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    // Vérifier si nous avons reçu une réponse de Firebase
                    if (!authResponseReceived[0]) {
                        // Aucune réponse reçue dans le délai imparti
                        btnLogin.setEnabled(true);
                        btnLogin.setText("Connexion");
                        
                        // Vérifier si l'utilisateur est connecté à Internet
                        if (!isNetworkAvailable()) {
                            Toast.makeText(LoginActivity.this, "Pas de connexion Internet", Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(LoginActivity.this, "Délai de connexion à Firebase dépassé", Toast.LENGTH_LONG).show();
                        }
                    }
                }
            }, 10000); // 10 secondes
        } catch (Exception e) {
            // Erreur inattendue
            Log.e("LoginActivity", "Exception: " + e.getMessage());
            btnLogin.setEnabled(true);
            btnLogin.setText("Connexion");
            Toast.makeText(LoginActivity.this, "Erreur de connexion: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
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