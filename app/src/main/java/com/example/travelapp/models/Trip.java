package com.example.travelapp.models;

public class Trip {
    private String id;
    private String destination;
    private String country;
    private String dates;
    private int imageResource;
    private boolean isFavorite;

    // Constructeur vide pour Firebase
    public Trip() {}

    // Constructeur avec paramètres essentiels
    public Trip(String id, String destination, String country, String dates, int imageResource) {
        this.id = id;
        this.destination = destination;
        this.country = country;
        this.dates = dates;
        this.imageResource = imageResource;
        this.isFavorite = false;
    }

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getDates() { return dates; }
    public void setDates(String dates) { this.dates = dates; }

    public int getImageResource() { return imageResource; }
    public void setImageResource(int imageResource) { this.imageResource = imageResource; }

    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}