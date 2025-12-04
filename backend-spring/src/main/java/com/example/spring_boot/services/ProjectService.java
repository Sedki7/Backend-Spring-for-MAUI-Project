package com.example.spring_boot.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.spring_boot.models.Project;
import com.example.spring_boot.models.User;
import com.example.spring_boot.repositories.ProjectRepository;
import com.example.spring_boot.repositories.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository, UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public Optional<Project> getProjectById(Long id) {
        return projectRepository.findById(id);
    }

    

    public Project updateProject(Long id, Project projectDetails) {
        return projectRepository.findById(id)
                .map(project -> {
                    project.setName(projectDetails.getName());
                    project.setDescription(projectDetails.getDescription());

                    if (projectDetails.getCreator() != null) {
                        project.setCreator(projectDetails.getCreator());
                    }
                    // Note: For updating contributors, use the separate endpoint
                    // Don't update contributors here to avoid unintended modifications

                    return projectRepository.save(project);
                })
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }

    public void deleteProject(Long id) {
        if (!projectRepository.existsById(id)) {
            throw new RuntimeException("Project not found");
        }
        projectRepository.deleteById(id);
    }
    
    
    @Transactional
public Project createProject(Project project, Long creatorId, List<Long> contributorIds) {
    // Find and set creator
    User creator = userRepository.findById(creatorId)
            .orElseThrow(() -> new RuntimeException("Creator not found"));
    project.setCreator(creator);
    
    // Save project first to get an ID
    Project savedProject = projectRepository.save(project);
    
    // Add contributors if provided
    if (contributorIds != null && !contributorIds.isEmpty()) {
        List<User> contributors = userRepository.findAllById(contributorIds);
        
        // Add creator to contributors if not already included
        if (!contributorIds.contains(creatorId)) {
            contributors.add(creator);
        }
        
        // Use helper method to add contributors
        for (User user : contributors) {
            savedProject.addContributor(user);
        }
        
        // Save users
        for (User user : contributors) {
            userRepository.save(user);
        }
        
        savedProject = projectRepository.save(savedProject);
    } else {
        // Always add creator as a contributor
        savedProject.addContributor(creator);
        userRepository.save(creator);
        savedProject = projectRepository.save(savedProject);
    }
    
    return savedProject;
}

@Transactional
public Project addContributors(Long projectId, List<Long> userIds) {
    Project project = projectRepository.findById(projectId)
            .orElseThrow(() -> new RuntimeException("Project not found"));
    
    // Fetch all users by IDs
    List<User> users = userRepository.findAllById(userIds);

    // Use helper method to add contributors
    for (User user : users) {
        project.addContributor(user);
        userRepository.save(user);
    }
    
    return projectRepository.save(project);
}
}