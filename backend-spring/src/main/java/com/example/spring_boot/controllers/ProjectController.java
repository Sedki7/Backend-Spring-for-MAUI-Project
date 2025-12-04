package com.example.spring_boot.controllers;

import com.example.spring_boot.models.Project;
import com.example.spring_boot.request_dtos.CreateProject;
import com.example.spring_boot.services.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Project> createProject(@RequestBody CreateProject request) {
        Project project = new Project();
        project.setName(request.getName());
        project.setDescription(request.getDescription());
    
        Project saved = projectService.createProject(project, request.getCreatorId(), request.getContributorIds());
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(
            @PathVariable Long id,
            @RequestBody Project updatedProject) {
        try {
            return ResponseEntity.ok(projectService.updateProject(id, updatedProject));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        try {
            projectService.deleteProject(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}/contributors")
    public ResponseEntity<Boolean> addContributors(
            @PathVariable Long id,
            @RequestBody List<Long> userIds
    ) {
        try {
            Project updatedProject = projectService.addContributors(id, userIds);
            return ResponseEntity.ok(true);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}