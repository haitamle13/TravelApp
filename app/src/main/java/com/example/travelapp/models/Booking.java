package com.example.travelapp.models;

import java.util.Date;

public class Booking {
    private String bookingId;
    private String userId;
    private String tripId;
    private Date bookingDate;
    private int numberOfPersons;
    private double totalPrice;
    private String status; // "pending", "confirmed", "cancelled"

    // Constructeur vide pour Firebase
    public Booking() {}

    // Constructeur avec paramètres
    public Booking(String bookingId, String userId, String tripId,
                   int numberOfPersons, double totalPrice) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.tripId = tripId;
        this.bookingDate = new Date();
        this.numberOfPersons = numberOfPersons;
        this.totalPrice = totalPrice;
        this.status = "pending";
    }

    // Getters et Setters
    // ... (les ajouter pour tous les champs)
}