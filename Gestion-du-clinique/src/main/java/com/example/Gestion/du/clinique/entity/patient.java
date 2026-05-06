package com.example.Gestion.du.clinique.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.util.List;
import java.time.*;
@Data
@Entity
public class patient {
    @Id
    @GeneratedValue 
    private long id ;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String sex;
    private double tel; 
    @OneToMany(mappedBy = "patient")
    private List<rendezVous> rendezVous; 
    @OneToOne
    private dossierMedical dossierMedical;
    @ManyToMany
    private List<medecin> medecines;
}
