package com.example.spring_boot.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.spring_boot.models.Project;
import com.example.spring_boot.models.Task;
import com.example.spring_boot.models.User;
import com.example.spring_boot.repositories.ProjectRepository;
import com.example.spring_boot.repositories.TaskRepository;
import com.example.spring_boot.repositories.UserRepository;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;

    public TaskService(TaskRepository taskRepository,
                       UserRepository userRepository,
                       ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public Task createTask(String name , String description, Long projectId, Long assignedUserId, String status) {
        Project project = projectRepository.findById(projectId)
        .orElseThrow(() -> new RuntimeException("Project not found"));
        User assignedTo = userRepository.findById(assignedUserId)
            .orElseThrow(() -> new RuntimeException("Assigned user not found"));
        Task task = new Task(name , description , assignedTo , project,status );
        return taskRepository.save(task);
    }

    public Task updateTask(Long id, Task taskDetails) {
        return taskRepository.findById(id)
                .map(task -> {
                    task.setName(taskDetails.getName());
                    task.setStatus(taskDetails.getStatus());
                    task.setDescription(taskDetails.getDescription());
                    if (taskDetails.getAssignedTo() != null)
                        task.setAssignedTo(taskDetails.getAssignedTo());
                    if (taskDetails.getProject() != null)
                        task.setProject(taskDetails.getProject());
                    return taskRepository.save(task);
                })
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Task not found");
        }
        taskRepository.deleteById(id);
    }
}