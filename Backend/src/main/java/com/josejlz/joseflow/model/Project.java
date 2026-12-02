package com.josejlz.joseflow.model;

import jakarta.persistence.*;
import  java.time.LocalDateTime;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    private LocalDateTime createdAt = LocalDateTime.now();

    protected Project() {}

    public Project(String name, String description, User owner){
        this.name = name;
        this.description = description;
        this.owner = owner;
    }

    public void update(String name, String description){
        this.name = name;
        this.description = description;
    }

    public Long getId() {return id;}
    public String getName() {return name;}
    public String getDescription() {return description;}
    public User getOwner() {return owner;}
    public LocalDateTime getCreatedAt() {return createdAt;}



}








