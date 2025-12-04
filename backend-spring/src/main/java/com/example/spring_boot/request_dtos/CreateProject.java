package com.example.spring_boot.request_dtos;

import java.util.List;

public class CreateProject {
    private String name;
    private String description;
    private Long creatorId;
    private List<Long> contributorIds;  // Add this field

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(Long creatorId) {
        this.creatorId = creatorId;
    }

    public List<Long> getContributorIds() {
        return contributorIds;
    }

    public void setContributorIds(List<Long> contributorIds) {
        this.contributorIds = contributorIds;
    }
}