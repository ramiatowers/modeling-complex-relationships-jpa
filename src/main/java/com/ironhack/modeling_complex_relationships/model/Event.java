package com.ironhack.modeling_complex_relationships.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "events")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate date;
    private Integer durationMinutes;
    private String location;
    private String title;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Guest> guests = new ArrayList<>();

    public Event() {}
    public Event(LocalDate date, Integer durationMinutes, String location, String title) {
        this.date = date;
        this.durationMinutes = durationMinutes;
        this.location = location;
        this.title = title;
    }

    public Integer getId() { return id; }
    public LocalDate getDate() { return date; }
    public Integer getDurationMinutes() { return durationMinutes; }
    public String getLocation() { return location; }
    public String getTitle() { return title; }

    public void setDate(LocalDate date) { this.date = date; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }
    public void setLocation(String location) { this.location = location; }
    public void setTitle(String title) { this.title = title; }

    public List<Guest> getGuests() { return guests; }
    public void addGuest(Guest g) {
        guests.add(g);
        g.setEvent(this);
    }
    public void removeGuest(Guest g) {
        guests.remove(g);
        g.setEvent(null);
    }
}
