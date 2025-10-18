package com.ironhack.modeling_complex_relationships.model;

import jakarta.persistence.*;

@Entity
@Table(name = "guests")
public class Guest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Enumerated(EnumType.STRING)
    private GuestStatus status;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    public Guest() {}
    public Guest(String name, GuestStatus status) {
        this.name = name;
        this.status = status;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public GuestStatus getStatus() { return status; }
    public Event getEvent() { return event; }

    public void setName(String name) { this.name = name; }
    public void setStatus(GuestStatus status) { this.status = status; }
    public void setEvent(Event event) { this.event = event; }
}
