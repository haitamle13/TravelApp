package com.example.travelapp.models;

public class Recommendation {
    private String id;
    private String name;
    private String location;
    private String category; // "Restaurant", "Activité", "Hébergement", "Attraction"
    private float rating;
    private String description;
    private int imageResource;
    private boolean isFavorite;

    // Constructeur vide pour Firebase
    public Recommendation() {}

    // Constructeur avec paramètres essentiels
    public Recommendation(String id, String name, String location, String category, float rating, String description, int imageResource) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.category = category;
        this.rating = rating;
        this.description = description;
        this.imageResource = imageResource;
        this.isFavorite = false;
    }

    // Getters et Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getImageResource() {
        return imageResource;
    }

    public void setImageResource(int imageResource) {
        this.imageResource = imageResource;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }
}
