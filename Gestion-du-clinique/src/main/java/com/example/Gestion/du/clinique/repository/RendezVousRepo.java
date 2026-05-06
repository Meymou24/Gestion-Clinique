package com.example.Gestion.du.clinique.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Gestion.du.clinique.entity.rendezVous;

public interface RendezVousRepo extends JpaRepository<rendezVous,Long> {
    
}
