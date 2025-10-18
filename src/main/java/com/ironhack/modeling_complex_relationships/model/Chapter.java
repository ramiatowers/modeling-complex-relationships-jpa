package com.ironhack.modeling_complex_relationships.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "chapters")
public class Chapter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String district;

    // Capítulo -> Asociación (muchos capítulos en una asociación)
    @ManyToOne
    @JoinColumn(name = "association_id", nullable = false)
    private Association association;

    // Presidente del capítulo (también es Member)
    @OneToOne
    @JoinColumn(name = "president_id", unique = true)
    private Member president;

    // Lista de miembros del capítulo
    @OneToMany(mappedBy = "chapter", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Member> members = new ArrayList<>();

    public Chapter() {}
    public Chapter(String name, String district) {
        this.name = name;
        this.district = district;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getDistrict() { return district; }
    public void setName(String name) { this.name = name; }
    public void setDistrict(String district) { this.district = district; }

    public Association getAssociation() { return association; }
    public void setAssociation(Association association) { this.association = association; }

    public Member getPresident() { return president; }
    public void setPresident(Member president) { this.president = president; }

    public List<Member> getMembers() { return members; }
    public void addMember(Member m) {
        members.add(m);
        m.setChapter(this);
    }
    public void removeMember(Member m) {
        members.remove(m);
        m.setChapter(null);
    }
}
