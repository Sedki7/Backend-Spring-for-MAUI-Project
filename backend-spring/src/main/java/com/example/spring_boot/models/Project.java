package com.example.spring_boot.models;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 2000)
    private String description;

    // Relationship: each project has a creator (user)
    @ManyToOne
    @JoinColumn(name = "creator_id", nullable = false)
    private User creator;

    @ManyToMany(mappedBy = "projects")
    private Set<User> contributors = new HashSet<>(); // Initialize here!

    public Project() {}

    public Project(String name, String description, User creator) {
        this.name = name;
        this.description = description;
        this.creator = creator;
        this.contributors = new HashSet<>(); // Initialize in constructor too
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public User getCreator() {
        return creator;
    }

    public Set<User> getContributors() {
        return contributors;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCreator(User creator) {
        this.creator = creator;
    }

    public void setContributors(Set<User> contributors) {
        this.contributors = contributors;
    }

    // Helper method to add contributor
    public void addContributor(User contributor) {
        this.contributors.add(contributor);
        if (contributor != null && !contributor.getProjects().contains(this)) {
            contributor.getProjects().add(this);
        }
    }

    // Helper method to remove contributor
    public void removeContributor(User contributor) {
        this.contributors.remove(contributor);
        if (contributor != null) {
            contributor.getProjects().remove(this);
        }
    }

    // Equality based on id
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Project project)) return false;
        return Objects.equals(id, project.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}