package com.example.Gestion.du.clinique.entity;

import java.time.LocalDateTime;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
@Data
@Entity
public class rendezVous {
    @Id
    @GeneratedValue
    private long id;
    private LocalDateTime date ;
    @ManyToOne
    @JoinColumn(name="id_patient")
    private patient patient;

    @ManyToOne
    private medecin medecin;


}
