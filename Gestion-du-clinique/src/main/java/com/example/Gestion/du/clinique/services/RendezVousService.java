package com.example.Gestion.du.clinique.services;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.Gestion.du.clinique.entity.rendezVous;
import com.example.Gestion.du.clinique.repository.RendezVousRepo;

@Service
public class RendezVousService { 
     final RendezVousRepo rendezVousRepo;
     public RendezVousService(RendezVousRepo rendezVousRepo){
        this.rendezVousRepo=rendezVousRepo;
     }
    public  rendezVous saveRendezVous(rendezVous rendezVous ){
        return rendezVousRepo.save(rendezVous);
    } 
    public List<rendezVous> getAll(){
        return rendezVousRepo.findAll();
    } 
    public rendezVous findRendezVous(Long id){
        return rendezVousRepo.findById(id).orElse(null);
    }  
    public rendezVous updatRendezVous(Long id,rendezVous newRendezVous){
        return rendezVousRepo.findById(id)
        .map(rendezVous->
            {rendezVous.setDate(newRendezVous.getDate());
            return rendezVousRepo.save(rendezVous);
        }).orElse(null);
    } 
    public void deleteRendezVous(Long id){
        rendezVousRepo.deleteById(id);
    }

    
}
