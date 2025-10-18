package com.ironhack.modeling_complex_relationships.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Enumerated(EnumType.STRING)
    private MemberStatus status;

    private LocalDate renewalDate;

    @ManyToOne
    @JoinColumn(name = "chapter_id", nullable = false)
    private Chapter chapter;

    public Member() {}
    public Member(String name, MemberStatus status, LocalDate renewalDate) {
        this.name = name;
        this.status = status;
        this.renewalDate = renewalDate;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public MemberStatus getStatus() { return status; }
    public LocalDate getRenewalDate() { return renewalDate; }
    public Chapter getChapter() { return chapter; }

    public void setName(String name) { this.name = name; }
    public void setStatus(MemberStatus status) { this.status = status; }
    public void setRenewalDate(LocalDate renewalDate) { this.renewalDate = renewalDate; }
    public void setChapter(Chapter chapter) { this.chapter = chapter; }
}
