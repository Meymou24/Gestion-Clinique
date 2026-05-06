package com.example.Gestion.du.clinique.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Gestion.du.clinique.entity.patient;

public interface PatientRepository  extends JpaRepository<patient,Long>{
    
}
