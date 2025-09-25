package com.example.task2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task2.Entities.User;

public interface UserRepository extends JpaRepository <User, Long> {

    
} 
