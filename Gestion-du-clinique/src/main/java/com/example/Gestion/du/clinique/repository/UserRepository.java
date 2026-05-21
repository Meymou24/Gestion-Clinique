package com.example.Gestion.du.clinique.repository;

import com.example.Gestion.du.clinique.entity.user;

import org.springframework.data.jpa.repository.
JpaRepository;

import java.util.Optional;

public interface UserRepository
        extends JpaRepository<user,Long> {
    boolean existsByUsername(String username);
    Optional<user> findByUsername(String username);
}
