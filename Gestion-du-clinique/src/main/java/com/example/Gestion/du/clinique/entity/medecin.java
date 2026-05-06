package com.example.Gestion.du.clinique.entity; 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;
@Data
@Entity
public class medecin{ 
    @Id
    @GeneratedValue
    private long id;
    private String nom;
    private String prenom;
    private String spécialité;
    private double tel;
    @ManyToMany
    private List<patient> patients; 

    @OneToMany(mappedBy="medecin")
    private List<rendezVous> rendezVous;

    
    
}
