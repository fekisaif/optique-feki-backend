package com.feki.optique.model;

import jakarta.persistence.Entity;

@Entity
public class OpticalGlasses extends Product {
    private String correctionType; // e.g., "myopia", "astigmatism"

    // Getters and setters
}
