package com.example.Gestion.du.clinique.controller;
import com.example.Gestion.du.clinique.entity.medecin;
import com.example.Gestion.du.clinique.services.MedecinService;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/medecins")
public class MedecinController { 
    private final MedecinService medecinService ;
    public MedecinController(MedecinService medecinService){
        this.medecinService= medecinService;
    } 
    @PostMapping
    public medecin add(medecin medecin){
        return medecinService.saveMedecin(medecin);
    } 
    @GetMapping 
    public List<medecin> getall(){
        return medecinService.getAllMedecins();
    } 
    @GetMapping("/{id}")
    public medecin getById(@PathVariable Long id){
        return  medecinService.getMedecinById(id);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        medecinService.deleteMedecin(id);
    }
    
    
}
