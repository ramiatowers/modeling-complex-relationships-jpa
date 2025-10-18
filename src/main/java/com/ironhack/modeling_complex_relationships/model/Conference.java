package com.ironhack.modeling_complex_relationships.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "conferences")
public class Conference extends Event {

    @OneToMany(mappedBy = "conference", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Speaker> speakers = new ArrayList<>();

    public Conference() {}
    public Conference(LocalDate date, Integer durationMinutes, String location, String title) {
        super(date, durationMinutes, location, title);
    }

    public List<Speaker> getSpeakers() { return speakers; }
    public void addSpeaker(Speaker s) {
        speakers.add(s);
        s.setConference(this);
    }
    public void removeSpeaker(Speaker s) {
        speakers.remove(s);
        s.setConference(null);
    }
}
