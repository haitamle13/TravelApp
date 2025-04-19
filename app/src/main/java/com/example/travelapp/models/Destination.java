package com.example.travelapp.models;

public class Destination {
    private String id;
    private String name;
    private String country;
    private float rating;
    private String description;
    private int imageResource;
    private boolean isFavorite;

    // Constructeur vide pour Firebase
    public Destination() {}

    // Constructeur avec paramètres essentiels
    public Destination(String id, String name, String country, float rating, String description, int imageResource) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.rating = rating;
        this.description = description;
        this.imageResource = imageResource;
        this.isFavorite = false;
    }

    // Getters et Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getImageResource() { return imageResource; }
    public void setImageResource(int imageResource) { this.imageResource = imageResource; }

    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}
