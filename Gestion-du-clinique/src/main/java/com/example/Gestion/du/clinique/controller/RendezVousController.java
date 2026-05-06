package com.example.Gestion.du.clinique.controller;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Gestion.du.clinique.entity.rendezVous;
import com.example.Gestion.du.clinique.services.RendezVousService;

@RestController
@RequestMapping("/rendezvous")
public class RendezVousController {

    private final RendezVousService rendezVousService;

    public RendezVousController(RendezVousService rendezVousService) {
        this.rendezVousService = rendezVousService;
    }
    @PostMapping
    public rendezVous ajouterRendezVous(@RequestBody rendezVous rdv){
        return rendezVousService.saveRendezVous(rdv);
    }
    @GetMapping
    public List<rendezVous> getAllRendezVous() {
        return rendezVousService.getAll();
    }
    @GetMapping("/{id}")
    public rendezVous getRendezVousById(@PathVariable Long id) {
        return rendezVousService.findRendezVous(id);
    }
    @DeleteMapping("/{id}")
    public void supprimerRendezVous(@PathVariable Long id) {
        rendezVousService.deleteRendezVous(id);
    }
    @PutMapping("/{id}")
    public rendezVous modifierRendezVous(@PathVariable Long id, @RequestBody rendezVous rdv) {
        return rendezVousService.updatRendezVous(id, rdv);
    }
}