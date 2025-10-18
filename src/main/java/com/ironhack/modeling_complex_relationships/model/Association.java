package com.ironhack.modeling_complex_relationships.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "associations")
public class Association {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name; // opcional, útil para identificar

    @OneToMany(mappedBy = "association", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Chapter> chapters = new ArrayList<>();

    public Association() {}
    public Association(String name) { this.name = name; }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Chapter> getChapters() { return chapters; }
    public void addChapter(Chapter chapter) {
        chapters.add(chapter);
        chapter.setAssociation(this);
    }
    public void removeChapter(Chapter chapter) {
        chapters.remove(chapter);
        chapter.setAssociation(null);
    }
}