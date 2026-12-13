package com.example.user.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.user.model.entity.user;


public interface UserRepository extends JpaRepository<user, Long> {
    
}
