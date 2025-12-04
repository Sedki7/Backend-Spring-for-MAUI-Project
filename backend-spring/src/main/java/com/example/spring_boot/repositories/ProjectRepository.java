package com.example.spring_boot.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring_boot.models.Project;

public interface ProjectRepository extends JpaRepository<Project,  Long> {
        List<Project> findByContributorsId(Long userId);
}
