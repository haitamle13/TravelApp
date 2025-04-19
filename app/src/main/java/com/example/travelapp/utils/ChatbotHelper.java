package com.example.travelapp.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class ChatbotHelper {

    // Mots-clés pour différentes catégories de questions
    private static final List<String> DESTINATION_KEYWORDS = Arrays.asList(
            "destination", "pays", "ville", "visiter", "aller", "voyage", "voyager", "endroit", "lieu"
    );
    
    private static final List<String> HOTEL_KEYWORDS = Arrays.asList(
            "hôtel", "hotel", "hébergement", "logement", "dormir", "chambre", "auberge", "loger"
    );
    
    private static final List<String> RESTAURANT_KEYWORDS = Arrays.asList(
            "restaurant", "manger", "nourriture", "cuisine", "gastronomie", "plat", "repas", "dîner", "déjeuner"
    );
    
    private static final List<String> ACTIVITY_KEYWORDS = Arrays.asList(
            "activité", "faire", "visite", "musée", "attraction", "monument", "parc", "plage", "randonnée"
    );
    
    private static final List<String> TRANSPORT_KEYWORDS = Arrays.asList(
            "transport", "avion", "train", "bus", "voiture", "vol", "billet", "réservation", "trajet"
    );
    
    private static final List<String> BUDGET_KEYWORDS = Arrays.asList(
            "budget", "prix", "coût", "cher", "économique", "argent", "dépense", "payer"
    );
    
    private static final List<String> WEATHER_KEYWORDS = Arrays.asList(
            "météo", "temps", "climat", "saison", "pluie", "soleil", "chaud", "froid", "température"
    );
    
    private static final List<String> GREETING_KEYWORDS = Arrays.asList(
            "bonjour", "salut", "hello", "hey", "coucou", "bonsoir"
    );
    
    private static final List<String> HELP_KEYWORDS = Arrays.asList(
            "aide", "aider", "help", "besoin", "question", "comment", "quoi"
    );

    // Réponses par catégorie
    private static final Map<String, List<String>> RESPONSES = new HashMap<>();
    
    static {
        // Réponses pour les salutations
        RESPONSES.put("greeting", Arrays.asList(
                "Bonjour ! Comment puis-je vous aider avec vos projets de voyage ?",
                "Salut ! Je suis votre assistant de voyage. Que puis-je faire pour vous aujourd'hui ?",
                "Bonjour ! Envie de voyager ? Je suis là pour vous aider !"
        ));
        
        // Réponses pour l'aide générale
        RESPONSES.put("help", Arrays.asList(
                "Je peux vous aider à planifier votre voyage, trouver des destinations, des hôtels, des restaurants et des activités. Que souhaitez-vous savoir ?",
                "Je suis là pour répondre à toutes vos questions sur les voyages. Vous pouvez me demander des informations sur les destinations, les transports, les hébergements, etc.",
                "Comment puis-je vous aider ? Je peux vous donner des conseils sur les destinations, vous aider à planifier votre itinéraire ou vous suggérer des activités."
        ));
        
        // Réponses pour les destinations
        RESPONSES.put("destination", Arrays.asList(
                "Voici quelques destinations populaires : Paris, Rome, Barcelone, New York, Tokyo, Bali. Laquelle vous intéresse ?",
                "Pour choisir une destination, pensez à vos centres d'intérêt : plage, montagne, ville, culture... Avez-vous une préférence ?",
                "Les destinations tendance cette année sont le Portugal, le Japon, la Croatie et le Mexique. Souhaitez-vous plus d'informations sur l'une d'entre elles ?"
        ));
        
        // Réponses pour les hôtels
        RESPONSES.put("hotel", Arrays.asList(
                "Pour trouver un bon hôtel, je vous conseille de vérifier les avis, l'emplacement et les équipements. Avez-vous une destination en tête ?",
                "Il existe différents types d'hébergements : hôtels, auberges, locations de vacances... Quel type préférez-vous ?",
                "Pour économiser sur l'hébergement, pensez à réserver à l'avance et à voyager hors saison. Puis-je vous aider à trouver un logement pour votre prochain voyage ?"
        ));
        
        // Réponses pour les restaurants
        RESPONSES.put("restaurant", Arrays.asList(
                "Pour découvrir la gastronomie locale, je vous recommande de vous éloigner des zones touristiques et de suivre les conseils des habitants. Quelle cuisine vous intéresse ?",
                "Chaque destination a ses spécialités culinaires. Avez-vous une préférence pour un type de cuisine en particulier ?",
                "Les applications comme TripAdvisor ou TheFork peuvent vous aider à trouver de bons restaurants. Recherchez-vous un restaurant dans une ville spécifique ?"
        ));
        
        // Réponses pour les activités
        RESPONSES.put("activity", Arrays.asList(
                "Les activités dépendent de la destination. Plages, musées, randonnées, parcs d'attractions... Quel type d'activité vous intéresse ?",
                "Pour découvrir une ville, je recommande les visites guidées, les musées et les promenades dans les quartiers historiques. Avez-vous une ville en tête ?",
                "Les activités de plein air comme la randonnée, le kayak ou le vélo sont excellentes pour découvrir un pays. Aimez-vous les activités sportives ?"
        ));
        
        // Réponses pour les transports
        RESPONSES.put("transport", Arrays.asList(
                "Pour trouver des vols pas chers, utilisez des comparateurs comme Skyscanner ou Kayak, et réservez à l'avance. Puis-je vous aider à planifier votre trajet ?",
                "Les transports en commun sont souvent le moyen le plus économique de se déplacer en ville. Avez-vous besoin d'informations sur les transports dans une ville spécifique ?",
                "Pour les longs trajets, comparez les prix entre l'avion, le train et le bus. Quel est votre prochain voyage ?"
        ));
        
        // Réponses pour le budget
        RESPONSES.put("budget", Arrays.asList(
                "Le budget dépend de la destination, de la durée du séjour et de votre style de voyage. Avez-vous une idée de votre budget pour votre prochain voyage ?",
                "Pour voyager à petit budget, pensez aux auberges de jeunesse, aux transports en commun et à cuisiner vous-même. Cherchez-vous des astuces pour économiser ?",
                "En général, prévoyez un budget pour l'hébergement, les transports, la nourriture, les activités et les imprévus. Puis-je vous aider à établir un budget ?"
        ));
        
        // Réponses pour la météo
        RESPONSES.put("weather", Arrays.asList(
                "La météo est un facteur important pour choisir quand voyager. Quelle destination vous intéresse ?",
                "Chaque destination a sa haute saison et sa basse saison, souvent liées aux conditions météorologiques. Quand prévoyez-vous de voyager ?",
                "Pour éviter la foule et les prix élevés, envisagez de voyager pendant l'épaule saison, juste avant ou après la haute saison. Avez-vous une période en tête ?"
        ));
        
        // Réponses par défaut
        RESPONSES.put("default", Arrays.asList(
                "Je ne suis pas sûr de comprendre votre question. Pouvez-vous me donner plus de détails sur ce que vous recherchez ?",
                "Désolé, je n'ai pas toutes les informations sur ce sujet. Puis-je vous aider avec autre chose ?",
                "Votre question est intéressante, mais j'aurais besoin de plus de précisions pour vous répondre correctement."
        ));
    }

    // Suggestions par catégorie
    private static final Map<String, List<String>> SUGGESTIONS = new HashMap<>();
    
    static {
        SUGGESTIONS.put("greeting", Arrays.asList(
                "Où partir en vacances ?",
                "Comment trouver un vol pas cher ?",
                "Quelles sont les destinations tendance ?"
        ));
        
        SUGGESTIONS.put("help", Arrays.asList(
                "Recommande-moi une destination",
                "Comment planifier un voyage ?",
                "Quels documents pour voyager ?"
        ));
        
        SUGGESTIONS.put("destination", Arrays.asList(
                "Parle-moi de Paris",
                "Destinations pour la plage ?",
                "Où voyager en famille ?"
        ));
        
        SUGGESTIONS.put("hotel", Arrays.asList(
                "Hôtels pas chers à Barcelone",
                "Comment choisir un bon hôtel ?",
                "Alternatives aux hôtels ?"
        ));
        
        SUGGESTIONS.put("restaurant", Arrays.asList(
                "Cuisine typique italienne",
                "Restaurants à petit budget",
                "Comment éviter les pièges à touristes ?"
        ));
        
        SUGGESTIONS.put("activity", Arrays.asList(
                "Activités gratuites à Londres",
                "Visites incontournables à Rome",
                "Activités en plein air"
        ));
        
        SUGGESTIONS.put("transport", Arrays.asList(
                "Meilleur moyen de transport à New York",
                "Comment économiser sur les vols ?",
                "Louer une voiture à l'étranger"
        ));
        
        SUGGESTIONS.put("budget", Arrays.asList(
                "Budget pour une semaine à Tokyo",
                "Voyager à petit prix",
                "Coût de la vie en Thaïlande"
        ));
        
        SUGGESTIONS.put("weather", Arrays.asList(
                "Quand visiter le Japon ?",
                "Meilleure saison pour Bali",
                "Destinations chaudes en hiver"
        ));
        
        SUGGESTIONS.put("default", Arrays.asList(
                "Destinations populaires",
                "Conseils pour voyager seul",
                "Comment faire sa valise ?"
        ));
    }

    /**
     * Génère une réponse en fonction du message de l'utilisateur
     * @param userMessage Le message de l'utilisateur
     * @return La réponse du chatbot
     */
    public static String generateResponse(String userMessage) {
        String category = identifyCategory(userMessage.toLowerCase());
        List<String> possibleResponses = RESPONSES.get(category);
        
        // Sélectionner une réponse aléatoire dans la catégorie
        Random random = new Random();
        return possibleResponses.get(random.nextInt(possibleResponses.size()));
    }
    
    /**
     * Génère des suggestions en fonction du message de l'utilisateur
     * @param userMessage Le message de l'utilisateur
     * @return Une liste de suggestions
     */
    public static List<String> generateSuggestions(String userMessage) {
        String category = identifyCategory(userMessage.toLowerCase());
        return SUGGESTIONS.get(category);
    }
    
    /**
     * Identifie la catégorie du message de l'utilisateur
     * @param userMessage Le message de l'utilisateur
     * @return La catégorie identifiée
     */
    private static String identifyCategory(String userMessage) {
        // Vérifier les salutations en premier
        for (String keyword : GREETING_KEYWORDS) {
            if (userMessage.contains(keyword)) {
                return "greeting";
            }
        }
        
        // Vérifier les demandes d'aide
        for (String keyword : HELP_KEYWORDS) {
            if (userMessage.contains(keyword)) {
                return "help";
            }
        }
        
        // Vérifier les autres catégories
        if (containsAnyKeyword(userMessage, DESTINATION_KEYWORDS)) {
            return "destination";
        } else if (containsAnyKeyword(userMessage, HOTEL_KEYWORDS)) {
            return "hotel";
        } else if (containsAnyKeyword(userMessage, RESTAURANT_KEYWORDS)) {
            return "restaurant";
        } else if (containsAnyKeyword(userMessage, ACTIVITY_KEYWORDS)) {
            return "activity";
        } else if (containsAnyKeyword(userMessage, TRANSPORT_KEYWORDS)) {
            return "transport";
        } else if (containsAnyKeyword(userMessage, BUDGET_KEYWORDS)) {
            return "budget";
        } else if (containsAnyKeyword(userMessage, WEATHER_KEYWORDS)) {
            return "weather";
        }
        
        // Par défaut
        return "default";
    }
    
    /**
     * Vérifie si le message contient l'un des mots-clés
     * @param message Le message à vérifier
     * @param keywords La liste des mots-clés
     * @return true si le message contient au moins un mot-clé, false sinon
     */
    private static boolean containsAnyKeyword(String message, List<String> keywords) {
        for (String keyword : keywords) {
            if (message.contains(keyword)) {
                return true;
            }
        }
        return false;
    }
}
