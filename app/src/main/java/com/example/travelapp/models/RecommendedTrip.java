package com.example.travelapp.models;

public class RecommendedTrip {
    private String name;
    private String duration;
    private float rating;
    private int reviewCount;
    private int price;
    private int imageResId;

    public RecommendedTrip(String name, String duration, float rating, int reviewCount, int price, int imageResId) {
        this.name = name;
        this.duration = duration;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.price = price;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public int getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(int reviewCount) {
        this.reviewCount = reviewCount;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }
}
