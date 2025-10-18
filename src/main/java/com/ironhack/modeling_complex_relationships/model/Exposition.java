package com.ironhack.modeling_complex_relationships.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "expositions")
public class Exposition extends Event {

    public Exposition() {}
    public Exposition(java.time.LocalDate date, Integer durationMinutes, String location, String title) {
        super(date, durationMinutes, location, title);
    }
}
