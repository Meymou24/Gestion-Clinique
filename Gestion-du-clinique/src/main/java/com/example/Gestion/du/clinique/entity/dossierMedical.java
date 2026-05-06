package com.example.Gestion.du.clinique.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;
@Data
@Entity
public class dossierMedical {
    @Id
    @GeneratedValue
    private long id; 
    private String historique;
    @OneToOne
    private patient patient;
}
