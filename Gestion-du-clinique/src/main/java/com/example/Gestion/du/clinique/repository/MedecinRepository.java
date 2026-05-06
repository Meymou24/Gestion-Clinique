package com.example.Gestion.du.clinique.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Gestion.du.clinique.entity.medecin;

public interface MedecinRepository extends JpaRepository<medecin,Long>{
    
}
