package com.example.spring_boot.controllers;

import com.example.spring_boot.models.Task;
import com.example.spring_boot.request_dtos.CreateTask;
import com.example.spring_boot.services.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
@PostMapping
public ResponseEntity<Task> createTask(@RequestBody CreateTask createTask) {
    try {
        Task createdTask = taskService.createTask(
                createTask.getName(),
                createTask.getDescription(),
                createTask.getProjectId(),
                createTask.getAssignedToId(),
                createTask.getStatus()
        );
        return ResponseEntity.ok(createdTask);
    } catch (RuntimeException e) {
        return ResponseEntity.badRequest().body(null);
    }
}

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task updatedTask) {
        try {
            return ResponseEntity.ok(taskService.updateTask(id, updatedTask));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        try {
            taskService.deleteTask(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}