package com.example.spring_boot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring_boot.models.Task;

public interface TaskRepository extends  JpaRepository<Task,  Long> {
    
}
