package com.ironhack.modeling_complex_relationships.model;

import jakarta.persistence.*;

@Entity
@Table(name = "speakers")
public class Speaker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private Integer presentationDurationMinutes;

    @ManyToOne
    @JoinColumn(name = "conference_id", nullable = false)
    private Conference conference;

    public Speaker() {}
    public Speaker(String name, Integer presentationDurationMinutes) {
        this.name = name;
        this.presentationDurationMinutes = presentationDurationMinutes;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public Integer getPresentationDurationMinutes() { return presentationDurationMinutes; }
    public Conference getConference() { return conference; }

    public void setName(String name) { this.name = name; }
    public void setPresentationDurationMinutes(Integer minutes) { this.presentationDurationMinutes = minutes; }
    public void setConference(Conference conference) { this.conference = conference; }
}
