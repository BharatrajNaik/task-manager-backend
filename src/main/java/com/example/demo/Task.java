package com.example.demo;

import jakarta.persistence.*;

@Entity
public class Task {
    // --- FIELDS ---
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title; 
    private boolean completed;
    
    // --- CONSTRUCTOR (MANDATORY FOR JPA) ---
    public Task() {}

    // --- GETTERS & SETTERS (MANDATORY FOR JSON/JPA MAPPING) ---
    
    // Getter/Setter for ID
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    // Getter/Setter for Title
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    // Getter/Setter for Completed (boolean 'is' convention is often used)
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}