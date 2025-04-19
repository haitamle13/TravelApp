package com.example.travelapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;

/**
 * Gestionnaire global d'erreurs Firebase
 * Cette classe intercepte les exceptions Firebase et affiche un message d'erreur convivial
 */
public class FirebaseErrorHandler implements Thread.UncaughtExceptionHandler {

    private static final String TAG = "FirebaseErrorHandler";
    private final Context context;
    private final Thread.UncaughtExceptionHandler defaultHandler;
    private View rootView;
    
    // Variable statique pour activer/désactiver le reporting des crashes
    private static boolean crashReportingEnabled = true;

    public FirebaseErrorHandler(Context context, View rootView) {
        this.context = context;
        this.rootView = rootView;
        // Conserver le gestionnaire d'exceptions par défaut
        defaultHandler = Thread.getDefaultUncaughtExceptionHandler();
    }

    @Override
    public void uncaughtException(Thread thread, Throwable throwable) {
        boolean handled = false;

        try {
            // Vérifier si la gestion des crashs est activée
            if (!crashReportingEnabled) {
                // Si le reporting est désactivé, on capture toutes les exceptions Firebase
                if (isFirebaseAuthException(throwable)) {
                    Log.e(TAG, "Exception Firebase interceptée (reporting désactivé): " + throwable.getMessage());
                    
                    // Afficher un message d'erreur sur le thread UI
                    new Handler(Looper.getMainLooper()).post(() -> {
                        showErrorMessage("Ce compte n'existe pas ou mot de passe incorrect");
                    });
                    
                    // On considère l'exception comme traitée, pas besoin de planter l'app
                    handled = true;
                }
            } else {
                // Fonctionnement normal - vérifier si c'est une exception Firebase
                if (isFirebaseAuthException(throwable)) {
                    Log.e(TAG, "Exception Firebase interceptée: " + throwable.getMessage());
                    
                    // Afficher un message d'erreur sur le thread UI
                    new Handler(Looper.getMainLooper()).post(() -> {
                        showErrorMessage("Ce compte n'existe pas ou mot de passe incorrect");
                    });
                    
                    handled = true;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Erreur dans le gestionnaire d'erreurs: " + e.getMessage());
        }

        // Si l'exception n'a pas été gérée et que le reporting est activé, utiliser le gestionnaire par défaut
        if (!handled && defaultHandler != null && crashReportingEnabled) {
            defaultHandler.uncaughtException(thread, throwable);
        } else if (!handled && !crashReportingEnabled) {
            // Si le reporting est désactivé, on log simplement l'erreur sans planter l'app
            Log.e(TAG, "Exception non traitée ignorée (reporting désactivé): " + throwable.getMessage());
        }
    }

    private boolean isFirebaseAuthException(Throwable throwable) {
        // Vérifier si l'exception est liée à l'authentification Firebase
        return throwable instanceof FirebaseException ||
               throwable instanceof FirebaseAuthInvalidUserException ||
               throwable instanceof FirebaseAuthInvalidCredentialsException ||
               (throwable.getCause() != null && isFirebaseAuthException(throwable.getCause())) ||
               (throwable.getMessage() != null && throwable.getMessage().contains("Firebase"));
    }

    private void showErrorMessage(String message) {
        if (rootView != null) {
            Snackbar.make(rootView, message, Snackbar.LENGTH_LONG).show();
        } else {
            Toast.makeText(context, message, Toast.LENGTH_LONG).show();
        }

        // Si dans une activité, réactiver les contrôles d'interface si nécessaire
        if (context instanceof LoginActivity) {
            ((LoginActivity) context).resetLoginControls();
        }
    }

    public static void install(Activity activity, View rootView) {
        Thread.setDefaultUncaughtExceptionHandler(new FirebaseErrorHandler(activity, rootView));
    }
    
    /**
     * Désactive temporairement le reporting des crashes
     * Utiliser cette méthode pour les opérations Firebase risquées
     */
    public static void disableCrashReporting() {
        crashReportingEnabled = false;
        Log.d(TAG, "Crash reporting désactivé");
    }
    
    /**
     * Réactive le reporting des crashes
     * Appeler cette méthode après avoir terminé les opérations risquées
     */
    public static void enableCrashReporting() {
        crashReportingEnabled = true;
        Log.d(TAG, "Crash reporting réactivé");
    }
}
