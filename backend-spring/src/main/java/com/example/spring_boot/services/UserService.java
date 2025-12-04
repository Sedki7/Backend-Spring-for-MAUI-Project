package com.example.spring_boot.services;

import com.example.spring_boot.models.Project;
import com.example.spring_boot.models.User;
import com.example.spring_boot.repositories.ProjectRepository;
import com.example.spring_boot.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository, ProjectRepository projectRepository) {
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User createUser(User user) {
        // You might want to add validations here (e.g., unique email)
        return userRepository.save(user);
    }

    public User updateUser(Long id, User userDetails) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setName(userDetails.getName());
                    user.setEmail(userDetails.getEmail());
                    user.setPassword(userDetails.getPassword());
                    user.setImageUrl(userDetails.getImageUrl());
                    user.setProjects(userDetails.getProjects());
                    return userRepository.save(user);
                })
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }
    public List<Project> getProjects(Long id){ 
            return projectRepository.findByContributorsId(id);
    }
}