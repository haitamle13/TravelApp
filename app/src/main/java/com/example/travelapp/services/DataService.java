package com.example.travelapp.services;

import android.content.Context;

import com.example.travelapp.R;
import com.example.travelapp.models.Destination;
import com.example.travelapp.models.Recommendation;
import com.example.travelapp.models.Trip;

import java.util.ArrayList;
import java.util.List;

/**
 * Service pour gérer les données de l'application
 * Dans une version réelle, ces données viendraient d'une API ou d'une base de données
 */
public class DataService {

    /**
     * Récupère la liste des destinations populaires
     * @param context Le contexte de l'application
     * @return Une liste de destinations
     */
    public static List<Destination> getPopularDestinations(Context context) {
        List<Destination> destinations = new ArrayList<>();
        
        // Ajouter des destinations d'exemple
        destinations.add(new Destination("1", "Paris", "France", 4.5f, 
                "La ville de l'amour avec la Tour Eiffel et de nombreux musées.", 
                R.drawable.paris));
        
        destinations.add(new Destination("2", "Rome", "Italie", 4.7f, 
                "La ville éternelle avec le Colisée et le Vatican.", 
                R.drawable.rome));
        
        destinations.add(new Destination("3", "Barcelone", "Espagne", 4.6f, 
                "Ville méditerranéenne avec l'architecture unique de Gaudí.", 
                R.drawable.barcelona));
        
        destinations.add(new Destination("4", "Tokyo", "Japon", 4.8f, 
                "Mélange fascinant de tradition et de modernité.", 
                R.drawable.tokyo));
        
        destinations.add(new Destination("5", "New York", "États-Unis", 4.6f, 
                "La ville qui ne dort jamais avec ses gratte-ciels emblématiques.", 
                R.drawable.new_york));
        
        destinations.add(new Destination("6", "Bali", "Indonésie", 4.7f, 
                "Île paradisiaque avec des plages magnifiques et une culture riche.", 
                R.drawable.bali));
        
        return destinations;
    }
    
    /**
     * Récupère la liste des voyages de l'utilisateur
     * @param context Le contexte de l'application
     * @return Une liste de voyages
     */
    public static List<Trip> getUserTrips(Context context) {
        List<Trip> trips = new ArrayList<>();
        
        // Ajouter des voyages d'exemple
        trips.add(new Trip("1", "Paris", "France", "12 juin - 18 juin 2025", 
                R.drawable.paris));
        
        trips.add(new Trip("2", "Rome", "Italie", "5 juillet - 12 juillet 2025", 
                R.drawable.rome));
        
        trips.add(new Trip("3", "Barcelone", "Espagne", "20 août - 27 août 2025", 
                R.drawable.barcelona));
        
        return trips;
    }
    
    /**
     * Récupère la liste des voyages à venir
     * @param context Le contexte de l'application
     * @return Une liste de voyages
     */
    public static List<Trip> getUpcomingTrips(Context context) {
        List<Trip> trips = new ArrayList<>();
        
        // Ajouter des voyages d'exemple
        trips.add(new Trip("1", "Paris", "France", "12 juin - 18 juin 2025", 
                R.drawable.paris));
        
        trips.add(new Trip("2", "Rome", "Italie", "5 juillet - 12 juillet 2025", 
                R.drawable.rome));
        
        return trips;
    }
    
    /**
     * Récupère la liste des voyages passés
     * @param context Le contexte de l'application
     * @return Une liste de voyages
     */
    public static List<Trip> getPastTrips(Context context) {
        List<Trip> trips = new ArrayList<>();
        
        // Ajouter des voyages d'exemple
        trips.add(new Trip("3", "Barcelone", "Espagne", "20 août - 27 août 2024", 
                R.drawable.barcelona));
        
        trips.add(new Trip("4", "Tokyo", "Japon", "10 mars - 20 mars 2024", 
                R.drawable.tokyo));
        
        return trips;
    }
    
    /**
     * Récupère la liste des recommandations pour l'utilisateur
     * @param context Le contexte de l'application
     * @return Une liste de recommandations
     */
    public static List<Recommendation> getRecommendations(Context context) {
        List<Recommendation> recommendations = new ArrayList<>();
        
        // Ajouter des recommandations d'exemple
        recommendations.add(new Recommendation("1", "Tour Eiffel", "Paris, France", 
                "Attraction", 4.6f, 
                "Le monument le plus emblématique de Paris, offrant une vue panoramique sur la ville.", 
                R.drawable.eiffel_tower));
        
        recommendations.add(new Recommendation("2", "Colisée", "Rome, Italie", 
                "Attraction", 4.7f, 
                "Amphithéâtre romain antique où se déroulaient des combats de gladiateurs.", 
                R.drawable.colosseum));
        
        recommendations.add(new Recommendation("3", "Sagrada Familia", "Barcelone, Espagne", 
                "Attraction", 4.8f, 
                "Basilique conçue par Antoni Gaudí, chef-d'œuvre de l'architecture moderniste.", 
                R.drawable.sagrada_familia));
        
        recommendations.add(new Recommendation("4", "Le Petit Italien", "Paris, France", 
                "Restaurant", 4.5f, 
                "Restaurant italien authentique proposant des pâtes fraîches et des pizzas au feu de bois.", 
                R.drawable.restaurant));
        
        recommendations.add(new Recommendation("5", "Hôtel Luxe", "Rome, Italie", 
                "Hébergement", 4.6f, 
                "Hôtel 5 étoiles avec vue sur le Colisée, spa et restaurant gastronomique.", 
                R.drawable.hotel));
        
        recommendations.add(new Recommendation("6", "Randonnée Mont Fuji", "Tokyo, Japon", 
                "Activité", 4.9f, 
                "Excursion guidée pour gravir le célèbre mont Fuji avec des vues spectaculaires.", 
                R.drawable.mount_fuji));
        
        return recommendations;
    }
    
    /**
     * Récupère la liste des recommandations par catégorie
     * @param context Le contexte de l'application
     * @param category La catégorie de recommandations (Restaurant, Attraction, Hébergement, Activité)
     * @return Une liste de recommandations filtrées par catégorie
     */
    public static List<Recommendation> getRecommendationsByCategory(Context context, String category) {
        List<Recommendation> allRecommendations = getRecommendations(context);
        List<Recommendation> filteredRecommendations = new ArrayList<>();
        
        for (Recommendation recommendation : allRecommendations) {
            if (recommendation.getCategory().equals(category)) {
                filteredRecommendations.add(recommendation);
            }
        }
        
        return filteredRecommendations;
    }
    
    /**
     * Récupère la liste des recommandations pour une destination spécifique
     * @param context Le contexte de l'application
     * @param location La destination (ville ou pays)
     * @return Une liste de recommandations filtrées par destination
     */
    public static List<Recommendation> getRecommendationsByLocation(Context context, String location) {
        List<Recommendation> allRecommendations = getRecommendations(context);
        List<Recommendation> filteredRecommendations = new ArrayList<>();
        
        for (Recommendation recommendation : allRecommendations) {
            if (recommendation.getLocation().contains(location)) {
                filteredRecommendations.add(recommendation);
            }
        }
        
        return filteredRecommendations;
    }
}
