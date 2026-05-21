package com.example.Gestion.du.clinique.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class user {
    @Id
    @GeneratedValue
    private long id;
    private String username;
    private String password;
    private String role;
}
