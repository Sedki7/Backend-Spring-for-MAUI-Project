package com.example.spring_boot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.spring_boot.models.User;

public interface UserRepository extends  JpaRepository<User,  Long> {
    
}
