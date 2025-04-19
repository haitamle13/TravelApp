package com.example.travelapp.models;

public class ChatMessage {
    private String message;
    private long timestamp;
    private boolean isUser; // true si le message vient de l'utilisateur, false s'il vient du bot

    // Constructeur vide pour Firebase
    public ChatMessage() {}

    // Constructeur avec paramètres
    public ChatMessage(String message, long timestamp, boolean isUser) {
        this.message = message;
        this.timestamp = timestamp;
        this.isUser = isUser;
    }

    // Getters et Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isUser() {
        return isUser;
    }

    public void setUser(boolean user) {
        isUser = user;
    }
}
