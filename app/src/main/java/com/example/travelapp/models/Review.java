package com.example.travelapp.models;

import java.util.Date;

public class Review {
    private String reviewId;
    private String userId;
    private String tripId;
    private int rating; // 1-5
    private String comment;
    private Date date;

    // Constructeur vide pour Firebase
    public Review() {}

    // Constructeur avec paramètres
    public Review(String reviewId, String userId, String tripId, int rating, String comment) {
        this.reviewId = reviewId;
        this.userId = userId;
        this.tripId = tripId;
        this.rating = rating;
        this.comment = comment;
        this.date = new Date();
    }

    // Getters et Setters
    // ... (les ajouter pour tous les champs)
}